import java.util.Scanner;
public class ATMProgram {
static int numUsers = 0;
static int[] accountNumbers;
static int[] pins;
static float[] balances;
static float atmCash = 0;

final static String ADMIN_PASSWORD = "admin123";

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

while (true) {
System.out.println("\n=== Welcome to the ATM ===");
System.out.print("Login as (1) Admin, (2) User, (3) Exit: ");
int loginChoice = sc.nextInt();

if (loginChoice == 1) {
if (!adminLogin(sc)) {
System.out.println("Invalid Admin Password.");
continue;
}
adminMenu(sc);

22
} else if (loginChoice == 2) {
if (numUsers == 0) {
System.out.println("ATM not initialized yet. Please contact admin.");
continue;
}
userLogin(sc);
} else if (loginChoice == 3) {
System.out.println("Exiting program. Goodbye!");
break;
} else {
System.out.println("Invalid choice. Try again.");
}
}
sc.close();
}

static boolean adminLogin(Scanner sc) {
System.out.print("Enter Admin Password: ");
sc.nextLine(); // consume leftover newline
String enteredPassword = sc.nextLine();
return enteredPassword.equals(ADMIN_PASSWORD);
}

static void adminMenu(Scanner sc) {
int adminChoice;
do {
System.out.println("\n--- Admin Menu ---");
System.out.println("1. Initialize ATM and Users (only once)");

23

System.out.println("2. Check ATM Cash"); // Only admin can see atmCash
System.out.println("3. Add Cash to ATM");
System.out.println("4. Exit Admin Menu");
System.out.print("Enter your choice: ");
adminChoice = sc.nextInt();

switch (adminChoice) {
case 1:
if (numUsers > 0) {
System.out.println("ATM and users already initialized.");
} else {
initializeATMandUsers(sc);
}
break;
case 2:
System.out.printf("ATM currently has: Rs. %.2f\n", atmCash);
break;
case 3:
System.out.print("Enter amount to add to ATM: Rs. ");
float addCash = sc.nextFloat();
if (addCash > 0) {
atmCash += addCash;
System.out.printf("Cash added successfully. ATM cash: Rs.

%.2f\n", atmCash);
} else {
System.out.println("Invalid amount.");
}
break;

24

case 4:
System.out.println("Exiting Admin Menu.");
break;
default:
System.out.println("Invalid choice.");
}
} while (adminChoice != 4);
}

static void initializeATMandUsers(Scanner sc) {
System.out.print("Enter total cash available in ATM (in INR): ");
atmCash = sc.nextFloat();

System.out.print("Enter number of users: ");
numUsers = sc.nextInt();

accountNumbers = new int[numUsers];
pins = new int[numUsers];
balances = new float[numUsers];

for (int i = 0; i < numUsers; i++) {
System.out.println("\nEnter details for user " + (i + 1) + ":");
System.out.print("Account Number: ");
accountNumbers[i] = sc.nextInt();
System.out.print("PIN (4-digit): ");
pins[i] = sc.nextInt();
System.out.print("Initial Balance (in INR): ");
balances[i] = sc.nextFloat();

25

}

System.out.println("\nATM and users initialized successfully.");
}

static void userLogin(Scanner sc) {
System.out.println("\n=== ATM Login ===");
System.out.print("Enter Account Number: ");
int enteredAccount = sc.nextInt();
System.out.print("Enter PIN: ");
int enteredPin = sc.nextInt();

int userIndex = -1;
for (int i = 0; i < numUsers; i++) {
if (accountNumbers[i] == enteredAccount && pins[i] == enteredPin) {
userIndex = i;
break;
}
}

if (userIndex == -1) {
System.out.println("Invalid account number or PIN.");
return;
}

int choice;
float amount;
do {

26

System.out.println("\n--- ATM Menu ---");
System.out.println("1. Check Balance");
System.out.println("2. Deposit");
System.out.println("3. Withdraw");
System.out.println("4. Exit");
System.out.print("Enter your choice: ");
choice = sc.nextInt();

switch (choice) {
case 1:
// Only show user balance, never ATM cash
System.out.printf("Your current balance is: Rs. %.2f\n",

balances[userIndex]);
break;
case 2:
System.out.print("Enter amount to deposit: Rs. ");
amount = sc.nextFloat();
if (amount > 0) {
balances[userIndex] += amount;
atmCash += amount;
System.out.printf("Deposit successful. New balance: Rs. %.2f\n",

balances[userIndex]);
} else {
System.out.println("Invalid deposit amount.");
}
break;
case 3:
System.out.print("Enter amount to withdraw: Rs. ");

27
amount = sc.nextFloat();
if (amount <= 0) {
System.out.println("Invalid withdrawal amount.");
} else if (amount > balances[userIndex]) {
System.out.println("Insufficient balance in your account.");
} else if (amount > atmCash) {
System.out.printf("ATM has insufficient cash. Available cash: Rs.

%.2f. Please try a smaller amount.\n", atmCash);

} else {
balances[userIndex] -= amount;
atmCash -= amount;
System.out.printf("Withdrawal successful. New balance: Rs.

%.2f\n", balances[userIndex]);

}
break;
case 4:
System.out.println("Thank you for using the ATM. Goodbye!");
break;
default:
System.out.println("Invalid choice.");
}

} while (choice != 4);
}
}