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