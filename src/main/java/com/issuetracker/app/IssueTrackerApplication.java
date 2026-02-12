package com.issuetracker.app;

import com.issuetracker.config.AppConfig;
import com.issuetracker.config.LogInitializer;
import com.issuetracker.dao.IssueDAO;
import com.issuetracker.dao.IssueHistoryDAO;
import com.issuetracker.dao.UserDAO;
import com.issuetracker.dao.impl.IssueDAOImpl;
import com.issuetracker.dao.impl.IssueHistoryDAOImpl;
import com.issuetracker.dao.impl.UserDAOImpl;
import com.issuetracker.enums.IssueStatus;
import com.issuetracker.enums.Priority;
import com.issuetracker.model.Issue;
import com.issuetracker.model.User;
import com.issuetracker.service.IssueHistoryService;
import com.issuetracker.service.IssueService;
import com.issuetracker.service.UserService;
import com.issuetracker.service.impl.IssueHistoryServiceImpl;
import com.issuetracker.service.impl.IssueServiceImpl;
import com.issuetracker.service.impl.UserServiceImpl;

import java.util.List;
import java.util.Scanner;

public class IssueTrackerApplication {

    private final Scanner scanner = new Scanner(System.in);

    private final UserService userService;
    private final IssueService issueService;

    private User loggedInUser;

    public IssueTrackerApplication() {
        UserDAO userDAO = new UserDAOImpl();
        IssueDAO issueDAO = new IssueDAOImpl();
        IssueHistoryDAO historyDAO = new IssueHistoryDAOImpl();

        IssueHistoryService historyService = new IssueHistoryServiceImpl(historyDAO);
        this.userService = new UserServiceImpl(userDAO);
        this.issueService = new IssueServiceImpl(issueDAO, historyService);
    }

    public static void main(String[] args) {
        LogInitializer.init();
        System.out.println("=== " + AppConfig.getAppName() + " v" +
                AppConfig.getAppVersion() + " ===");
        new IssueTrackerApplication().run();
    }

    private void run() {
        while (true) {
            if (loggedInUser == null) {
                showAuthMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private void showAuthMenu() {
        System.out.println("\n1. Register");
        System.out.println("2. Login");
        System.out.println("0. Exit");
        System.out.print("Choice: ");

        String input = scanner.nextLine();
        int choice;
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice");
            return;
        }

        switch (choice) {
            case 1 -> register();
            case 2 -> login();
            case 0 -> {
                System.out.println("Bye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice");
        }
    }

    private void register() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String pwd = scanner.nextLine();

            User u = userService.registerUser(name, email, pwd);
            System.out.println("Registered: " + u);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void login() {
        try {
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String pwd = scanner.nextLine();
            loggedInUser = userService.login(email, pwd);
            System.out.println("Welcome, " + loggedInUser.getName());
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    private void showMainMenu() {
        System.out.println("\nLogged in as: " + loggedInUser.getEmail());
        System.out.println("1. Create Issue");
        System.out.println("2. List All Issues");
        System.out.println("3. Update Issue Status");
        System.out.println("4. Assign Issue");
        System.out.println("5. Logout");
        System.out.print("Choice: ");

        String input = scanner.nextLine();
        int choice;
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice");
            return;
        }

        switch (choice) {
            case 1 -> createIssue();
            case 2 -> listIssues();
            case 3 -> updateStatus();
            case 4 -> assignIssue();
            case 5 -> loggedInUser = null;
            default -> System.out.println("Invalid choice");
        }
    }

    private void createIssue() {
        try {
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Description: ");
            String desc = scanner.nextLine();
            System.out.print("Priority (LOW/MEDIUM/HIGH/CRITICAL): ");
            Priority priority = Priority.valueOf(scanner.nextLine().toUpperCase());

            Issue issue = issueService.createIssue(
                    title, desc, priority, loggedInUser.getUserId(), null);
            System.out.println("Created: " + issue);
        } catch (Exception e) {
            System.out.println("Error creating issue: " + e.getMessage());
        }
    }

    private void listIssues() {
        List<Issue> issues = issueService.getAllIssues();
        if (issues.isEmpty()) {
            System.out.println("No issues found.");
        } else {
            issues.forEach(System.out::println);
        }
    }

    private void updateStatus() {
        try {
            System.out.print("Issue ID: ");
            Long id = Long.parseLong(scanner.nextLine());
            System.out.print("New Status (OPEN/IN_PROGRESS/RESOLVED/CLOSED): ");
            IssueStatus status = IssueStatus.valueOf(scanner.nextLine().toUpperCase());
            Issue issue = issueService.updateStatus(id, status, loggedInUser.getUserId());
            System.out.println("Updated: " + issue);
        } catch (Exception e) {
            System.out.println("Error updating status: " + e.getMessage());
        }
    }

    private void assignIssue() {
        try {
            System.out.print("Issue ID: ");
            Long id = Long.parseLong(scanner.nextLine());
            System.out.print("Assign To User ID: ");
            Long userId = Long.parseLong(scanner.nextLine());
            Issue issue = issueService.assignIssue(id, userId);
            System.out.println("Assigned: " + issue);
        } catch (Exception e) {
            System.out.println("Error assigning issue: " + e.getMessage());
        }
    }
}
