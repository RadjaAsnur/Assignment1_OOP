public class Product {
    private int id;
    private String name;
    private String category;
    private double price;

    private static int idGenerator = 1;

    public Product(){
        id = idGenerator++;
    }

    public Product(String name, String category, double price) {
        id = idGenerator++;
        setName(name);
        setCategory(category);
        setPrice(price);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            return;
        }
        this.name = name;
    }

    public void setCategory(String category) {
        if (category == null || category.isBlank()) {
            return;
        }

        this.category = category;
    }

    public void setPrice(double price) {
        if (price <= 0.0 ){
            return;
        }

        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Category: %s | Price: %.2f",
            id, name, category, price);
    }
}

