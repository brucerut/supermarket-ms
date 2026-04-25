public class SupermarketSystem {

    public static void main(String[] args) {
        printBanner();


        printSection("PRODUCT REGISTRATION");
        String category = InputValidator.getValidCategory(
                "  Category (Food/Beverage/Electronic/Clothing/Cleaning/PersonalCare): ");

        String productId   = InputValidator.getUniqueId("  Product ID   : ");
        String productName = InputValidator.getNonEmptyString("  Product Name : ");
        double price       = InputValidator.getPositiveDouble("  Price (RWF)  : ");
        int    quantity    = InputValidator.getNonNegativeInt("  Qty in Stock : ");
        String supplier    = InputValidator.getNonEmptyString("  Supplier     : ");
        String location    = InputValidator.getNonEmptyString("  Storage Loc. : ");
        String extra       = collectExtraAttribute(category);

        InventoryManager product = ProductFactory.createProduct(
                category, productId, productName, price, quantity, supplier, location, extra);

        if (!product.validateProduct()) {
            System.out.println("\n  [!] Product validation failed. Exiting.");
            return;
        }

        printSection("PRODUCT DETAILS");
        System.out.println("  ID        : " + product.getProductId());
        System.out.println("  Name      : " + product.getProductName());
        System.out.printf ("  Price     : %.2f RWF%n", product.getPrice());
        System.out.println("  Qty       : " + product.getQuantity());
        System.out.println("  Category  : " + product.getCategoryDescription());
        System.out.println("  Report    : " + product.generateReport());
        System.out.printf ("  Total Val : %.2f RWF%n", product.calculateTotalValue());
        System.out.printf ("  Tax Price : %.2f RWF%n", product.applyTax());
        System.out.printf ("  Discount  : %.2f RWF%n", product.calculateDiscount());
        System.out.println("  Available : " + (product.checkAvailability() ? "Yes" : "No"));

        // 2. Customer Registration
        printSection("CUSTOMER REGISTRATION");
        String customerId   = InputValidator.getUniqueId("  Customer ID   : ");
        String customerName = InputValidator.getAlphaString("  Customer Name : ");
        String phone        = InputValidator.getValidPhone("  Phone Number  : ");

        Customer customer = new Customer(customerId, customerName, phone);
        printSection("CUSTOMER DETAILS");
        System.out.println("  " + customer);

        // 3. Order Processing
        printSection("ORDER PROCESSING");
        int orderQty;
        while (true) {
            orderQty = InputValidator.getPositiveInt("  Quantity to purchase : ");
            if (orderQty > product.getQuantity()) {
                System.out.println("  [!] Only " + product.getQuantity() + " units available. Try again.");
            } else {
                break;
            }
        }

        String orderId = InputValidator.getUniqueId("  Order ID : ");
        product.processSale(orderQty);

        Order order = new Order(orderId, product, orderQty);

        // 4. Order Summary
        printSection("ORDER SUMMARY");
        System.out.println("  " + order);
        System.out.println("  Remaining Stock : " + product.getQuantity() + " units");

        System.out.println();
        product.printReceipt(customer.getCustomerName(), orderQty);
        printFooter();
    }

    private static String collectExtraAttribute(String category) {
        return switch (category.toLowerCase()) {
            case "food"         -> InputValidator.getNonEmptyString("  Expiry Date (e.g. 2025-12-31) : ");
            case "beverage"     -> String.valueOf(InputValidator.getPositiveDouble("  Volume (ml) : "));
            case "electronic"   -> String.valueOf(InputValidator.getPositiveInt("  Warranty (months) : "));
            case "clothing"     -> InputValidator.getNonEmptyString("  Size (S/M/L/XL) : ");
            case "cleaning"     -> InputValidator.getNonEmptyString("  Hazard Level (Low/Medium/High) : ");
            case "personalcare" -> InputValidator.getNonEmptyString("  Skin Type (Oily/Dry/Normal) : ");
            default             -> "";
        };
    }

    private static void printBanner() {
        System.out.println("================================================");
        System.out.println("   ADVANCED SUPERMARKET MANAGEMENT SYSTEM");
        System.out.println("================================================");
        System.out.println();
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    private static void printFooter() {
        System.out.println("================================================");
        System.out.println("         Thank you for your purchase!");
        System.out.println("================================================");
    }
}
