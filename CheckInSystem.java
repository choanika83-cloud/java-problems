import java.util.ArrayList;
import java.util.List;

class Product {
    private String id;
    private String productName;
    private double pricePerUnit;

    public Product(String id, String productName, double pricePerUnit) {
        this.id = id;
        this.productName = productName;
        this.pricePerUnit = pricePerUnit;
    }

   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(double pricePerUnit) { this.pricePerUnit = pricePerUnit; }
}


class ShoppingCart {
    private String cartId;
    private String userId;
    private List<Product> productList;

    public ShoppingCart(String cartId, String userId) {
        this.cartId = cartId;
        this.userId = userId;
        this.productList = new ArrayList<>();
    }

    public void createCart() {
        System.out.println("Shopping Cart " + cartId + " created successfully for User: " + userId);
    }

    public void addProduct(Product product) {
        productList.add(product);
        System.out.println("Added " + product.getProductName() + " to Cart " + cartId);
    }


    public String getCartId() { return cartId; }
    public void setCartId(String cartId) { this.cartId = cartId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public List<Product> getProductList() { return productList; }
    public void setProductList(List<Product> productList) { this.productList = productList; }
}


class Customer {
    private String userId;
    private String name;
    private String phoneNo;
    private List<ShoppingCart> carts; // 1 to n relationship

    public Customer(String userId, String name, String phoneNo) {
        this.userId = userId;
        this.name = name;
        this.phoneNo = phoneNo;
        this.carts = new ArrayList<>();
    }

    public void registerUser() {
        System.out.println("Customer " + name + " registered successfully with ID: " + userId);
    }

    public ShoppingCart createNewCart(String cartId) {
        ShoppingCart cart = new ShoppingCart(cartId, this.userId);
        cart.createCart();
        carts.add(cart);
        return cart;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
}


class Payment {
    private String paymentId;
    private double totalAmount;
    private String status;

    public Payment(String paymentId) {
        this.paymentId = paymentId;
        this.status = "Pending";
        this.totalAmount = 0.0;
    }

    public void calculatePrice(ShoppingCart cart) {
        double sum = 0.0;
        for (Product p : cart.getProductList()) {
            sum += p.getPricePerUnit();
        }
        this.totalAmount = sum;
        System.out.println("Calculated Total Amount for Cart " + cart.getCartId() + ": $" + this.totalAmount);
    }

    public void makePayment() {
        this.status = "Completed";
        System.out.println("Payment " + paymentId + " processed successfully. Status: " + this.status);
    }


    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}


public class CheckInsystem {
    public static void main(String[] args) {
   
        Customer customer = new Customer("U101", "Alice Smith", "555-0199");
        customer.registerUser();

        ShoppingCart cart = customer.createNewCart("C202");

        Product p1 = new Product("P01", "Wireless Mouse", 25.50);
        Product p2 = new Product("P02", "Mechanical Keyboard", 75.00);
        
        cart.addProduct(p1);
        cart.addProduct(p2);

        Payment payment = new Payment("PAY-999");
        payment.calculatePrice(cart);
        payment.makePayment();
    }
}