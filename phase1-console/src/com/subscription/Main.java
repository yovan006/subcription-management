package com.subscription;

import com.subscription.manager.SubscriptionManager;
import com.subscription.model.Subscription;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final SubscriptionManager manager = new SubscriptionManager();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Subscription Management System");
        System.out.println("===========================================\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addSubscription();
                    break;
                case 2:
                    viewAllSubscriptions();
                    break;
                case 3:
                    updateSubscription();
                    break;
                case 4:
                    deleteSubscription();
                    break;
                case 5:
                    searchByName();
                    break;
                case 6:
                    filterByStatus();
                    break;
                case 0:
                    running = false;
                    System.out.println("\nThank you for using Subscription Management System!");
                    break;
                default:
                    System.out.println("\n❌ Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│           MAIN MENU                     │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│ 1. Add New Subscription                 │");
        System.out.println("│ 2. View All Subscriptions               │");
        System.out.println("│ 3. Update Subscription                  │");
        System.out.println("│ 4. Delete Subscription                  │");
        System.out.println("│ 5. Search by Subscriber Name            │");
        System.out.println("│ 6. Filter by Status                     │");
        System.out.println("│ 0. Exit                                 │");
        System.out.println("└─────────────────────────────────────────┘");
    }

    private static void addSubscription() {
        System.out.println("\n--- Add New Subscription ---");
        
        String name = getStringInput("Subscriber Name: ");
        String email = getStringInput("Email: ");
        String planType = getPlanTypeInput();
        LocalDate startDate = getDateInput("Start Date (yyyy-MM-dd): ");
        LocalDate endDate = getDateInput("End Date (yyyy-MM-dd): ");
        String status = getStatusInput();

        try {
            Subscription subscription = manager.addSubscription(name, email, planType, startDate, endDate, status);
            System.out.println("\n✅ Subscription created successfully!");
            System.out.println("Subscription ID: " + subscription.getSubscriptionId());
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void viewAllSubscriptions() {
        System.out.println("\n--- All Subscriptions ---");
        List<Subscription> subscriptions = manager.getAllSubscriptions();
        
        if (subscriptions.isEmpty()) {
            System.out.println("No subscriptions available.");
        } else {
            displaySubscriptions(subscriptions);
        }
        System.out.println();
    }

    private static void updateSubscription() {
        System.out.println("\n--- Update Subscription ---");
        
        Long id = getLongInput("Enter Subscription ID: ");
        Subscription existing = manager.getSubscriptionById(id);
        
        if (existing == null) {
            System.out.println("\n❌ Subscription with ID " + id + " not found.");
            System.out.println();
            return;
        }

        System.out.println("\nCurrent Details:");
        System.out.println(existing);
        System.out.println("\nEnter new details (press Enter to keep current value):");

        String name = getStringInputOptional("Subscriber Name [" + existing.getSubscriberName() + "]: ", existing.getSubscriberName());
        String email = getStringInputOptional("Email [" + existing.getEmail() + "]: ", existing.getEmail());
        String planType = getPlanTypeInputOptional(existing.getPlanType());
        LocalDate startDate = getDateInputOptional("Start Date [" + existing.getSubscriptionStartDate() + "]: ", existing.getSubscriptionStartDate());
        LocalDate endDate = getDateInputOptional("End Date [" + existing.getSubscriptionEndDate() + "]: ", existing.getSubscriptionEndDate());
        String status = getStatusInputOptional(existing.getSubscriptionStatus());

        try {
            boolean updated = manager.updateSubscription(id, name, email, planType, startDate, endDate, status);
            if (updated) {
                System.out.println("\n✅ Subscription updated successfully!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void deleteSubscription() {
        System.out.println("\n--- Delete Subscription ---");
        
        Long id = getLongInput("Enter Subscription ID: ");
        
        try {
            boolean deleted = manager.deleteSubscription(id);
            if (deleted) {
                System.out.println("\n✅ Subscription deleted successfully!");
            } else {
                System.out.println("\n❌ Subscription with ID " + id + " not found.");
            }
        } catch (Exception e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void searchByName() {
        System.out.println("\n--- Search by Subscriber Name ---");
        
        String searchTerm = getStringInput("Enter search term: ");
        List<Subscription> results = manager.searchByName(searchTerm);
        
        if (results.isEmpty()) {
            System.out.println("No subscriptions found matching '" + searchTerm + "'.");
        } else {
            System.out.println("\nFound " + results.size() + " subscription(s):");
            displaySubscriptions(results);
        }
        System.out.println();
    }

    private static void filterByStatus() {
        System.out.println("\n--- Filter by Status ---");
        
        String status = getStatusInput();
        List<Subscription> results = manager.filterByStatus(status);
        
        if (results.isEmpty()) {
            System.out.println("No subscriptions found with status '" + status + "'.");
        } else {
            System.out.println("\nFound " + results.size() + " subscription(s):");
            displaySubscriptions(results);
        }
        System.out.println();
    }

    private static void displaySubscriptions(List<Subscription> subscriptions) {
        System.out.println("\n" + "=".repeat(120));
        System.out.printf("%-5s %-20s %-30s %-10s %-12s %-12s %-10s %-20s%n",
                "ID", "Name", "Email", "Plan", "Start Date", "End Date", "Status", "Created");
        System.out.println("=".repeat(120));
        
        for (Subscription sub : subscriptions) {
            String statusDisplay = sub.getSubscriptionStatus();
            if ("Expired".equals(sub.getSubscriptionStatus())) {
                statusDisplay = "⚠️ " + statusDisplay;
            }
            
            System.out.printf("%-5d %-20s %-30s %-10s %-12s %-12s %-10s %-20s%n",
                    sub.getSubscriptionId(),
                    truncate(sub.getSubscriberName(), 20),
                    truncate(sub.getEmail(), 30),
                    sub.getPlanType(),
                    sub.getSubscriptionStartDate(),
                    sub.getSubscriptionEndDate(),
                    statusDisplay,
                    sub.getCreatedDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }
        System.out.println("=".repeat(120));
    }

    private static String truncate(String str, int length) {
        return str.length() > length ? str.substring(0, length - 3) + "..." : str;
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static String getStringInputOptional(String prompt, String defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
            }
        }
    }

    private static Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid ID.");
            }
        }
    }

    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Please use yyyy-MM-dd.");
            }
        }
    }

    private static LocalDate getDateInputOptional(String prompt, LocalDate defaultValue) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return input.isEmpty() ? defaultValue : LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Please use yyyy-MM-dd.");
            }
        }
    }

    private static String getPlanTypeInput() {
        while (true) {
            System.out.println("Plan Type (1=Basic, 2=Standard, 3=Premium): ");
            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();
            
            switch (input) {
                case "1":
                    return "Basic";
                case "2":
                    return "Standard";
                case "3":
                    return "Premium";
                default:
                    System.out.println("❌ Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }

    private static String getPlanTypeInputOptional(String defaultValue) {
        System.out.println("Plan Type (1=Basic, 2=Standard, 3=Premium) [Current: " + defaultValue + "]: ");
        System.out.print("Enter choice (or press Enter to keep current): ");
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            return defaultValue;
        }
        
        switch (input) {
            case "1":
                return "Basic";
            case "2":
                return "Standard";
            case "3":
                return "Premium";
            default:
                System.out.println("❌ Invalid choice. Keeping current value.");
                return defaultValue;
        }
    }

    private static String getStatusInput() {
        while (true) {
            System.out.println("Status (1=Active, 2=Expired, 3=Cancelled): ");
            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();
            
            switch (input) {
                case "1":
                    return "Active";
                case "2":
                    return "Expired";
                case "3":
                    return "Cancelled";
                default:
                    System.out.println("❌ Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }

    private static String getStatusInputOptional(String defaultValue) {
        System.out.println("Status (1=Active, 2=Expired, 3=Cancelled) [Current: " + defaultValue + "]: ");
        System.out.print("Enter choice (or press Enter to keep current): ");
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            return defaultValue;
        }
        
        switch (input) {
            case "1":
                return "Active";
            case "2":
                return "Expired";
            case "3":
                return "Cancelled";
            default:
                System.out.println("❌ Invalid choice. Keeping current value.");
                return defaultValue;
        }
    }
}
