# Wzorzec Dekorator w C++

## Na czym polega?

**Dekorator (Decorator)** to wzorzec strukturalny, który pozwala dodawać obiektowi kolejne funkcje bez zmieniania jego klasy. Dekorator opakowuje obiekt i udostępnia ten sam interfejs, więc z punktu widzenia kodu korzystającego może być używany tak jak oryginalny obiekt.

Dekoratory można nakładać jeden na drugi, wybierając potrzebne zachowania podczas działania programu. Jest to alternatywa dla tworzenia wielu podklas opisujących każdą kombinację funkcji.

### Problem

Załóżmy, że program obsługuje napoje. Każdy napój ma opis i cenę, a klient może dodać mleko lub cukier. Tworzenie klas `KawaZCukrem`, `KawaZMlekiem`, `KawaZMlekiemICukrem` oraz analogicznych klas dla innych napojów szybko prowadzi do eksplozji liczby podklas.

### Rozwiązanie

Tworzymy wspólny interfejs napoju oraz dekorator, który przechowuje inny napój. Dekorator może rozszerzyć jego opis i cenę, a następnie przekazać mu pozostałe wywołania. Konkretne dekoratory, takie jak mleko i cukier, dodają własne elementy.

```text
Napoj (interfejs)
├── Kawa
└── DekoratorNapoj (opakowuje Napoj)
    ├── ZCukrem
    └── ZMlekiem
```

### Diagram klas UML

Poniższy diagram pokazuje relacje między klasami z przykładu: `Kawa` i `DekoratorNapoj` implementują interfejs `Napoj`, konkretne dekoratory dziedziczą po `DekoratorNapoj`, a dekorator przechowuje opakowany napój.

```mermaid
classDiagram
    class Napoj {
        <<interface>>
        +opis() string
        +cena() double
    }
    class Kawa {
        +opis() string
        +cena() double
    }
    class DekoratorNapoj {
        #napoj_ : unique_ptr~Napoj~
    }
    class ZCukrem {
        +opis() string
        +cena() double
    }
    class ZMlekiem {
        +opis() string
        +cena() double
    }

    Napoj <|.. Kawa
    Napoj <|.. DekoratorNapoj
    DekoratorNapoj <|-- ZCukrem
    DekoratorNapoj <|-- ZMlekiem
    DekoratorNapoj *-- Napoj : opakowuje
```

## Przykład w C++

Poniższy program buduje kawę z cukrem i mlekiem. Każdy dodatek jest osobnym obiektem opakowującym napój, a więc dodatki można dowolnie łączyć.

```cpp
#include <iomanip>
#include <iostream>
#include <memory>
#include <string>
#include <utility>

class Napoj {
public:
    virtual ~Napoj() = default;
    virtual std::string opis() const = 0;
    virtual double cena() const = 0;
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
    explicit DekoratorNapoj(std::unique_ptr<Napoj> napoj)
        : napoj_(std::move(napoj)) {
    }

    std::unique_ptr<Napoj> napoj_;
};

class ZCukrem final : public DekoratorNapoj {
public:
    explicit ZCukrem(std::unique_ptr<Napoj> napoj)
        : DekoratorNapoj(std::move(napoj)) {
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
    explicit ZMlekiem(std::unique_ptr<Napoj> napoj)
        : DekoratorNapoj(std::move(napoj)) {
    }

    std::string opis() const override {
        return napoj_->opis() + ", mleko";
    }

    double cena() const override {
        return napoj_->cena() + 1.50;
    }
};

int main() {
    std::unique_ptr<Napoj> zamowienie = std::make_unique<ZMlekiem>(
        std::make_unique<ZCukrem>(
            std::make_unique<Kawa>()));

    std::cout << zamowienie->opis() << ": "
        << std::fixed << std::setprecision(2)
        << zamowienie->cena() << " zl\n";
}
```

Przykładowy wynik:

```text
Kawa, cukier, mleko: 7.00 zl
```

Kod można zapisać jako `dekorator.cpp` i skompilować kompilatorem obsługującym C++14 lub nowszy:

```sh
g++ -std=c++14 -Wall -Wextra -pedantic dekorator.cpp -o dekorator
./dekorator
```

## move
std::move(napoj) pozwala przenieść własność napoju zamiast go kopiować. W tym przykładzie napoj jest typu std::unique_ptr<Napoj>, który nie da się skopiować — może mieć tylko jednego właściciela.

Na przykład:
```C++

: napoj_(std::move(napoj))
```
przenosi wskaźnik z parametru konstruktora do pola napoj_. Po przeniesieniu parametr napoj jest pusty. Samo std::move nie przenosi danych — oznacza dla kompilatora: „można użyć tej wartości jak tymczasowej, więc przenieś ją”.

Podobnie  `DekoratorNapoj(std::move(napoj))` przekazuje własność napoju do konstruktora klasy bazowej.


## Jak działa przykład?

- `Napoj` definiuje wspólny interfejs: `opis()` i `cena()`. Wirtualny destruktor pozwala bezpiecznie usuwać obiekty klas pochodnych przez wskaźnik do interfejsu.
- `Kawa` jest konkretnym komponentem — podstawowym napojem, który można dekorować.
- `DekoratorNapoj` również implementuje interfejs `Napoj` i przechowuje opakowany obiekt w `std::unique_ptr`. Każdy dekorator przejmuje wyłączną własność przekazanego napoju.
- `ZCukrem` i `ZMlekiem` dopisują informację do opisu i doliczają własną cenę.
- Wyrażenie tworzące zamówienie buduje warstwy od środka: najpierw kawę, potem cukier, a na końcu mleko. Wywołanie `opis()` lub `cena()` przechodzi przez kolejne warstwy.

Można zmienić kolejność lub pominąć dodatek, np. utworzyć samo `Kawa` albo opakować ją tylko w `ZMlekiem`. Nie trzeba dodawać nowej klasy dla każdej kombinacji.

## Kiedy warto użyć Dekoratora?

Wybierz ten wzorzec, gdy:

- chcesz elastycznie łączyć kilka niezależnych funkcji obiektu;
- funkcje mają być dobierane w czasie działania programu;
- nie chcesz modyfikować klasy bazowej ani tworzyć podklasy dla każdej kombinacji zachowań.

Dekorator dodaje jednak kolejne obiekty i warstwy wywołań, co może utrudnić debugowanie, jeśli opakowań jest dużo. Przy jednej prostej, stałej funkcji zwykła metoda lub prosty warunek mogą być czytelniejsze.

W przykładzie cena jest typu `double` dla zwięzłości. W rzeczywistym systemie finansowym kwoty zwykle przechowuje się jako całkowitą liczbę najmniejszych jednostek waluty (np. groszy), by uniknąć błędów zaokrągleń zmiennoprzecinkowych.


## Explicit - wytłumaczenie
W C++ słowo kluczowe explicit oznacza, że konstruktor lub operator konwersji nie może być używany do automatycznej (niejawnej) konwersji typów.

Najczęściej spotkasz je przy konstruktorach.
1. Przykład bez explicit
```cpp

class Number {
public:
    Number(int x) {
        // ...
    }
};

int main() {
    Number n = 10; // OK – niejawna konwersja int -> Number
}
```
Co się dzieje?

C++ automatycznie wywołuje konstruktor Number(int), mimo że przypisujemy zwykłego inta.
2. Przykład z explicit
```cpp

class Number {
public:
    explicit Number(int x) {
        // ...
    }
};

int main() {
    Number n = 10;   // BŁĄD
    Number n2(10);  // OK
    Number n3{10};  // OK
}
```
Teraz kompilator nie pozwoli na niejawne przekształcenie int w Number.
3. Po co używać explicit?

Żeby uniknąć przypadkowych konwersji i błędów.

Przykład:
```cpp

class User {
public:
    explicit User(int id) {}
};

void login(User user) {}

int main() {
    login(123);      // BŁĄD
    login(User(123)); // OK
}
```
Bez explicit można byłoby przypadkowo przekazać zwykłą liczbę zamiast obiektu User.
