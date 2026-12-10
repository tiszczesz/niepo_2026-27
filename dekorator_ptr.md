# Wzorzec Dekorator w C++ z klasycznymi wskaźnikami

Tak, ten sam wzorzec można napisać z użyciem klasycznych (surowych) wskaźników. Trzeba jednak samodzielnie pilnować własności obiektów i ich usuwania. W tym przykładzie każdy dekorator przejmuje własność przekazanego mu napoju, a jego destruktor usuwa opakowany obiekt.

## Przykład

```cpp
#include <iomanip>
#include <iostream>
#include <string>

class Napoj {
public:
    virtual ~Napoj() = default;
    virtual std::string opis() const = 0;
    virtual double cena() const = 0;

    Napoj(const Napoj&) = delete;
    Napoj& operator=(const Napoj&) = delete;

protected:
    Napoj() = default;
};

class Kawa final : public Napoj {
public:
    std::string opis() const override {
        return "Kawa";
    }

    double cena() const override {
        return 5.00;
    }
};

class DekoratorNapoj : public Napoj {
protected:
    explicit DekoratorNapoj(Napoj* napoj)
        : napoj_(napoj) {
    }

    ~DekoratorNapoj() override {
        delete napoj_;
    }

    Napoj* napoj_;
};

class ZCukrem final : public DekoratorNapoj {
public:
    explicit ZCukrem(Napoj* napoj)
        : DekoratorNapoj(napoj) {
    }

    std::string opis() const override {
        return napoj_->opis() + ", cukier";
    }

    double cena() const override {
        return napoj_->cena() + 0.50;
    }
};

class ZMlekiem final : public DekoratorNapoj {
public:
    explicit ZMlekiem(Napoj* napoj)
        : DekoratorNapoj(napoj) {
    }

    std::string opis() const override {
        return napoj_->opis() + ", mleko";
    }

    double cena() const override {
        return napoj_->cena() + 1.50;
    }
};

int main() {
    Napoj* zamowienie = new ZMlekiem(
        new ZCukrem(
            new Kawa()));

    std::cout << zamowienie->opis() << ": "
        << std::fixed << std::setprecision(2)
        << zamowienie->cena() << " zl\n";

    delete zamowienie;
}
```

Wynik:

```text
Kawa, cukier, mleko: 7.00 zl
```

## Jak działa zarządzanie pamięcią?

- `new Kawa()` tworzy kawę, a kolejne wywołania `new` opakowują ją cukrem i mlekiem.
- `delete zamowienie` wywołuje wirtualny destruktor. Destruktor dekoratora usuwa opakowany napój; w ten sposób usuwane są wszystkie warstwy aż do `Kawa`.
- Kopiowanie napojów jest wyłączone, aby uniknąć dwóch obiektów próbujących usuwać ten sam wskaźnik.
- W tym przykładzie konstruktor dekoratora przejmuje własność otrzymanego wskaźnika. Po przekazaniu wskaźnika nie należy osobno usuwać ani używać obiektu przez poprzednią zmienną.

Surowe wskaźniki wymagają ręcznego zarządzania pamięcią, więc łatwiej popełnić błąd, np. zapomnieć o `delete`. W nowoczesnym C++ zalecane jest użycie `std::unique_ptr`, które automatycznie zwalnia pamięć i jawnie pokazuje przenoszenie własności za pomocą `std::move`.

Zapisz kod jako `dekorator.cpp` i skompiluj kompilatorem obsługującym C++11 lub nowszy:

```sh
g++ -std=c++11 -Wall -Wextra -pedantic dekorator.cpp -o dekorator
./dekorator
```
