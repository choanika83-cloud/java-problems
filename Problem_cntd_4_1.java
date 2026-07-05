public class Problem_cntd_4_1 {
    
    public void filterProduct(String category)
    {
        System.out.println("searching for products in category" + category);
    }

    public void filterProduct(int minPrice, int maxPrice)
    {
        System.out.println("searching for products in price range" + minPrice + maxPrice);
    }

    public void filterProduct(String brand, boolean isBreand)
    {
        System.out.println("searching for " + brand);
    }

    public void filterProduct(String category, int minPrice, int maxPrice)
    {
        System.out.println("searching for " + category + " and, " + minPrice + " from " + maxPrice);
    }

    public void filterProduct(String category, int minPrice, int maxPrice, String brand)
    {
        System.out.println("searching for " + category + ", "  + brand + "from " + minPrice + "to " + maxPrice);
    }

    public static void main(String[] args)
    {
        Problem_cntd_4_1 filter = new Problem_cntd_4_1();
        filter.filterProduct("electronics");
        filter.filterProduct(100, 500);
        filter.filterProduct("Apple", true);
        filter.filterProduct("Fashion", 50, 200);
        filter.filterProduct("electronics", 50, 200, "Apple");

    }








}