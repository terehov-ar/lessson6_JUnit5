package data;

public enum Language {
    RUB("Российский рубль"),
    BYN("Белорусский рубль"),
    KZT("Казахстанский тенге"),
    AMD("Армянский драм"),
    KGS("Кыргызский сом");

    public final String description;

    Language(String description) {
        this.description = description;
    }
}