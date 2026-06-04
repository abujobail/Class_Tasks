class ProductFilter {

    
    void filterProducts(String category) {// Search by category only
        System.out.println("Searching products in category: " + category);
    }

    void filterProducts(int minPrice, int maxPrice) {// Search by price range only
        System.out.println("Searching products in price range: " 
                + minPrice + " to " + maxPrice);
    }

    
    void filterProductsByBrand(String brand) {// Search by brand only
        System.out.println("Searching products of brand: " + brand);
    }

    void filterProducts(String category, int minPrice, int maxPrice) {// Search by category and price range
        System.out.println("Searching products in category: " + category +
                ", price range: " + minPrice + " to " + maxPrice);
    }

    void filterProducts(String category, int minPrice, int maxPrice, String brand) {// Search by category, price range, and brand   
        System.out.println("Searching products in category: " + category +
                ", price range: " + minPrice + " to " + maxPrice +
                ", brand: " + brand);
    }
}

public class ProductFilteringSystem {

    public static void main(String[] args) {

        ProductFilter pf = new ProductFilter();

        pf.filterProducts("electronics");                  // category only
        pf.filterProducts(100, 500);                       // price range only
        pf.filterProductsByBrand("Nike");                  // brand only
        pf.filterProducts("fashion", 200, 1000);           // category + price
        pf.filterProducts("electronics", 300, 1500, "Apple"); // all filters
    }
}