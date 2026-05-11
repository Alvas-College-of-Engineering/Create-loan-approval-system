/**
 * SampleDataLoader - Populates database with sample data for testing
 * Run this class after compilation to load sample customers and loan requests
 */
public class SampleDataLoader {
    public static void main(String[] args) {
        DatabaseHandler dbHandler = new DatabaseHandler();
        
        System.out.println("Loading sample data...");
        
        // Add sample customers
        Customer[] customers = {
            new Customer(0, "John", "Smith", "john.smith@email.com", "555-0101", 
                        85000, 750, 15000, "Employed", 5),
            new Customer(0, "Sarah", "Johnson", "sarah.j@email.com", "555-0102", 
                        95000, 720, 20000, "Employed", 8),
            new Customer(0, "Michael", "Brown", "m.brown@email.com", "555-0103", 
                        65000, 680, 25000, "Self-Employed", 3),
            new Customer(0, "Emily", "Davis", "emily.d@email.com", "555-0104", 
                        110000, 800, 10000, "Employed", 12),
            new Customer(0, "Robert", "Wilson", "r.wilson@email.com", "555-0105", 
                        55000, 620, 30000, "Employed", 2),
            new Customer(0, "Jennifer", "Martinez", "jen.m@email.com", "555-0106", 
                        75000, 700, 18000, "Employed", 6),
            new Customer(0, "David", "Anderson", "d.anderson@email.com", "555-0107", 
                        120000, 780, 12000, "Self-Employed", 10),
            new Customer(0, "Lisa", "Taylor", "lisa.t@email.com", "555-0108", 
                        70000, 650, 35000, "Employed", 4),
        };
        
        for (Customer customer : customers) {
            dbHandler.addCustomer(customer);
            System.out.println("✓ Added customer: " + customer.getFullName());
        }
        
        System.out.println("\nSample data loaded successfully!");
        System.out.println("Total customers added: " + customers.length);
        
        dbHandler.closeConnection();
    }
}
