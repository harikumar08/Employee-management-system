package EMS;
import java.util.*;
import java.io.*;

class MainMenu {
    public void menu() {
        System.out.println("\t\t*******************************************");
        System.out.println("\t\t\t  EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("\t\t*******************************************");
        System.out.println("\t\t\t       -------------------");
        System.out.println("\t\t\t         ~ By Sathwik");
        System.out.println("\t\t\t       -------------------");
        System.out.println("\n\nPress 1 : To Add Employee Details");
        System.out.println("Press 2 : To View Employee Details");
        System.out.println("Press 3 : To Remove an Employee");
        System.out.println("Press 4 : To Update Employee Details");
        System.out.println("Press 5 : To Exit");
    }
}

class EmployeeAdd {
    public void createFile() {
        Scanner sc = new Scanner(System.in);
        EmployeeDetail emp = new EmployeeDetail();
        emp.getInfo();

        try {
            String fileName = "file" + emp.employ_id + ".txt";
            File file = new File(fileName);
            if (file.createNewFile()) {
                FileWriter writer = new FileWriter(fileName);
                writer.write("Employee ID       : " + emp.employ_id + "\n" +
                             "Name              : " + emp.name + "\n" +
                             "Father's Name     : " + emp.father_name + "\n" +
                             "Contact           : " + emp.employ_contact + "\n" +
                             "Email             : " + emp.email + "\n" +
                             "Position          : " + emp.position + "\n" +
                             "Salary            : " + emp.employ_salary);
                writer.close();
                System.out.println("\nEmployee added successfully!\n");
            } else {
                System.out.println("\nEmployee with this ID already exists.\n");
            }
            System.out.print("Press Enter to continue...");
            sc.nextLine();
        } catch (IOException e) {
            System.out.println("An error occurred: " + e);
        }
    }
}

class EmployeeDetail {
    String name, father_name, email, position, employ_id, employ_salary, employ_contact;

    public void getInfo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name        : ");
        name = sc.nextLine();
        System.out.print("Enter Father's Name        : ");
        father_name = sc.nextLine();
        System.out.print("Enter Employee ID          : ");
        employ_id = sc.nextLine();
        System.out.print("Enter Email                : ");
        email = sc.nextLine();
        System.out.print("Enter Position             : ");
        position = sc.nextLine();
        System.out.print("Enter Contact Number       : ");
        employ_contact = sc.nextLine();
        System.out.print("Enter Salary               : ");
        employ_salary = sc.nextLine();
    }
}

class EmployeeShow {
    public void viewFile(String id) {
        try {
            File file = new File("file" + id + ".txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("\nEmployee not found.\n");
        }
    }
}

class EmployeeRemove {
    public void removeFile(String id) {
        File file = new File("file" + id + ".txt");
        if (file.exists() && file.delete()) {
            System.out.println("\nEmployee removed successfully.");
        } else {
            System.out.println("\nEmployee does not exist.");
        }
    }
}

class EmployeeUpdate {
    public void updateFile(String id, String oldData, String newData) throws IOException {
        File file = new File("file" + id + ".txt");
        Scanner sc = new Scanner(file);
        StringBuilder fileContent = new StringBuilder();
        while (sc.hasNextLine()) {
            fileContent.append(sc.nextLine()).append("\n");
        }
        FileWriter writer = new FileWriter(file);
        writer.write(fileContent.toString().replace(oldData, newData));
        writer.close();
    }
}

class ExitSystem {
    public void out() {
        System.out.println("\n*****************************************");
        System.out.println("        Thank You For Using the EMS :)");
        System.out.println("*****************************************");
        System.out.println("\t\t     ~ By Sathwik\n");
        System.exit(0);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeShow show = new EmployeeShow();
        MainMenu menu = new MainMenu();

        int choice = 0;
        while (true) {
            System.out.print("\033[H\033[2J"); // clear screen
            menu.menu();

            System.out.print("\nEnter your choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    EmployeeAdd add = new EmployeeAdd();
                    add.createFile();
                }
                case 2 -> {
                    System.out.print("\nEnter Employee ID to view details: ");
                    String id = sc.nextLine();
                    show.viewFile(id);
                    System.out.print("\nPress Enter to continue...");
                    sc.nextLine();
                }
                case 3 -> {
                    System.out.print("\nEnter Employee ID to remove: ");
                    String id = sc.nextLine();
                    EmployeeRemove remove = new EmployeeRemove();
                    remove.removeFile(id);
                    System.out.print("\nPress Enter to continue...");
                    sc.nextLine();
                }
                case 4 -> {
                    System.out.print("\nEnter Employee ID to update: ");
                    String id = sc.nextLine();
                    show.viewFile(id);

                    System.out.print("Enter text to update: ");
                    String oldData = sc.nextLine();
                    System.out.print("Enter new text: ");
                    String newData = sc.nextLine();

                    EmployeeUpdate update = new EmployeeUpdate();
                    try {
                        update.updateFile(id, oldData, newData);
                        System.out.println("\nEmployee details updated successfully.");
                    } catch (IOException e) {
                        System.out.println("Error updating file: " + e);
                    }

                    System.out.print("\nPress Enter to continue...");
                    sc.nextLine();
                }
                case 5 -> {
                    ExitSystem exit = new ExitSystem();
                    exit.out();
                }
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    System.out.print("\nPress Enter to continue...");
                    sc.nextLine();
                }
            }
        }
    }
}
