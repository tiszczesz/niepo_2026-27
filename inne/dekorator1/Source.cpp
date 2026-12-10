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
    std::cout << "Tworzenie napoju z mlekiem i z cukrem " << std::endl;
    std::unique_ptr<Napoj> zamowienie = std::make_unique<ZMlekiem>(
        std::make_unique<ZCukrem>(
            std::make_unique<Kawa>()));

    std::cout << zamowienie->opis() << ": "
        << std::fixed << std::setprecision(2)
        << zamowienie->cena() << " zl\n";
}