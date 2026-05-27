// Make a data structure to put all the data in a unique way
// we will use arraylist for now

// List to store the transactions

public static ArrayList<Transactions> transactions = new ArrayList<>();
        public static Scanner sc = new Scanner(System.in);

        void main() {
            boolean running = true;

            while (running) {
                IO.println("\n--------Personal Finance Tracker--------\n");
                IO.println("1. Add Income");
                IO.println("2. Add Expense");
                IO.println("3. View Summary");
                IO.println("4. Exit");
                IO.print("Choose an option: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addTransactions("Income");
                        break;

                    case 2:
                        addTransactions("Expense");
                        break;

                    case 3:
                        displayTransactions();
                        break;

                    case 4:
                        running = false;
                        IO.println("Goodbye!");
                        break;

                    default:
                        IO.println("Invalid choice");
                }
            }
        }

        private static void addTransactions(String type) {
            IO.print("Enter the amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            IO.print("Enter the description: ");
            String description = sc.nextLine();

            Transactions t = new Transactions(amount, description, type);
            transactions.add(t);
            IO.println("Transactions added successfully!");
        }

        private static void displayTransactions() {
            double balance = 0;
            IO.println("\n--- Transaction History ---");
            for (Transactions t : transactions) {
                IO.println(t); // requires toString() in transactions class
                if (t.getType().equals("Income")) {
                    balance += t.getAmount();
                } else {
                    balance -= t.getAmount();
                }
            }
            IO.println("---------------------------");
            System.out.printf("Current Balance: ₹%.2f%n", balance);
        }
