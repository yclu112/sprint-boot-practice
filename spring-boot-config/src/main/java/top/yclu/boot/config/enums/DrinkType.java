package top.yclu.boot.config.enums;

public enum DrinkType {
    COFFEE("咖啡", 30),TEA("奶茶", 20),JUICE("果汁",25 );
    private final String label;
    private final float price;
    DrinkType(String label, float price) {
        this.label = label;
        this.price = price;
    }
    public String getLabel() {
        return label;
    private final String description;
    private final float price;
    DrinkType(String description, float price) {
        this.description = description;
        this.price = price;
    }
    public String getDescription() {
        return description;
    }
    public float getPrice() {
        return price;
    }
}
