
public static void main(String[] args) {
    Product [] products = new Product[5];

    products[0] = new Product();
    products[1] = new Product("Bag", "School", 100000.0 );
    products[2] = new Product("HotWheel", "Toys", 150000.0 );

    products[0].setName("Bottle");
    products[0].setCategory("Private");
    products[0].setPrice(50000.0);

    products[3] = new Product();
    products[3].setName("Notebook");
    products[3].setCategory("Stationery");
    products[3].setPrice(25000.0);

    products[4] = new Product("Mouse", "Electronics", 200000.0);

    for (Product product : products) {
        System.out.println(product);

    }
}
