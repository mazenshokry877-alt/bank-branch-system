/*============================================================
  Data Structures - Final Project
  Bank Branch System

  Team members:
    1) ..............................  ID: .....
    2) ..............................  ID: .....
    3) ..............................  ID: .....
    4) ..............................  ID: .....

  File: Main.java
  The screens of the program (screen 1 to screen 12).
============================================================*/

import java.util.Scanner;

class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Bank bank = new Bank();
        while (true) {
            System.out.println();
            System.out.println("==== Bank Branch System ====");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            int c = readMenu(1, 3);
            if (c == 1) {
                adminMenu(bank);
            } else if (c == 2) {
                customerMenu(bank);
            } else if (c == 3) {
                System.out.println("Good bye.");
                break;
            }
        }
    }

    // ---------------- admin side ----------------

    static void adminMenu(Bank b) {
        while (true) {
            System.out.println();
            System.out.println("---- Admin ----");
            System.out.println("1. Open account");
            System.out.println("2. Close account");
            System.out.println("3. View accounts");
            System.out.println("4. Serve next customer");
            System.out.println("5. Undo last transaction");
            System.out.println("6. Dashboard");
            System.out.println("7. Back");
            int c = readMenu(1, 7);
            if (c == 1) {
                openScreen(b);
            } else if (c == 2) {
                closeScreen(b);
            } else if (c == 3) {
                System.out.println();
                b.accounts.display();
                waitKey();
            } else if (c == 4) {
                System.out.println();
                serveScreen(b);
            } else if (c == 5) {
                System.out.println();
                undoScreen(b);
            } else if (c == 6) {
                System.out.println();
                b.dashboard();
                waitKey();
            } else if (c == 7) {
                return;
            }
        }
    }

    // screen 3
    static void openScreen(Bank b) {
        while (true) {
            System.out.println();
            System.out.println("--- Open account ---");
            String name = readName();
            int no = b.openAccount(name);
            System.out.println("Account opened. Account number is " + no
                    + " and the balance is 0.");
            System.out.println("1. Open another    0. Stop");
            int c = readMenu(0, 1);
            if (c != 1) {
                return;
            }
        }
    }

    // screen 4
    static void closeScreen(Bank b) {
        while (true) {
            System.out.println();
            System.out.println("--- Close account ---");
            int no = readInt("Account number: ");
            int r = b.closeAccount(no);
            if (r == 0) {
                System.out.println("Account " + no + " closed.");
            } else if (r == 1) {
                System.out.println("Account not found.");
            } else if (r == 2) {
                System.out.println("Balance is not zero.");
            } else if (r == 3) {
                System.out.println("Customer is waiting in the line.");
            } else {
                System.out.println("Account has a transaction that can be undone.");
            }
            System.out.println("1. Continue    0. Stop");
            int c = readMenu(0, 1);
            if (c != 1) {
                return;
            }
        }
    }

    // screen 6
    static void serveScreen(Bank b) {
        int r = b.serveNext();
        if (r == 1) {
            System.out.println("No customers waiting.");
        } else if (r == 2) {
            System.out.println("Insufficient balance.");
            System.out.println("The customer leaves the line without a transaction.");
        } else if (r == 3) {
            System.out.println("Undo history is full.");
            System.out.println("The customer was not served and stays in the line.");
        } else if (r == 4) {
            System.out.println("Transaction log is full.");
            System.out.println("The customer was not served and stays in the line.");
        }
        waitKey();
    }

    // screen 7
    static void undoScreen(Bank b) {
        int r = b.undoLast();
        if (r == 1) {
            System.out.println("Nothing to undo.");
        }
        waitKey();
    }

    // ---------------- customer side ----------------

    static void customerMenu(Bank b) {
        while (true) {
            System.out.println();
            System.out.println("---- Customer ----");
            System.out.println("1. Join the teller line");
            System.out.println("2. Check balance");
            System.out.println("3. Find transaction");
            System.out.println("4. Back");
            int c = readMenu(1, 4);
            if (c == 1) {
                joinScreen(b);
            } else if (c == 2) {
                balanceScreen(b);
            } else if (c == 3) {
                findScreen(b);
            } else if (c == 4) {
                return;
            }
        }
    }

    // screen 10
    static void joinScreen(Bank b) {
        while (true) {
            System.out.println();
            System.out.println("--- Join the teller line ---");
            int no = readInt("Account number: ");
            int t = 0;
            while (t != 1 && t != 2) {
                System.out.println("1. Deposit    2. Withdraw");
                t = readMenu(1, 2);
            }
            int amt = readAmount();
            int r = b.joinLine(no, t, amt);
            if (r == -1) {
                System.out.println("Account not found.");
            } else if (r == -2) {
                System.out.println("Line is full, please come back later.");
            } else {
                System.out.println("You are in the line. Position " + r
                        + " of " + Bank.LINE_CAP + ".");
            }
            System.out.println("1. Continue    0. Back");
            int c = readMenu(0, 1);
            if (c != 1) {
                return;
            }
        }
    }

    // screen 11
    static void balanceScreen(Bank b) {
        System.out.println();
        System.out.println("--- Check balance ---");
        int no = readInt("Account number: ");
        if (b.accounts.exists(no)) {
            System.out.println("Holder : " + b.accounts.nameOf(no));
            System.out.println("Balance: " + b.accounts.balOf(no));
        } else {
            System.out.println("Account not found.");
        }
        waitKey();
    }

    // screen 12
    static void findScreen(Bank b) {
        System.out.println();
        System.out.println("--- Find transaction ---");
        System.out.println("1. By account number");
        System.out.println("2. By transaction number");
        int c = readMenu(1, 2);
        if (c == 1) {
            int no = readInt("Account number: ");
            int[] idx = new int[Bank.LOG_CAP + 1];
            int comp = b.log.linearSearch(no, idx);
            if (idx[0] == 0) {
                System.out.println("Not found.");
            } else {
                System.out.println("Transactions of account " + no + ": " + idx[0]);
                System.out.println();
                for (int i = 1; i <= idx[0]; i++) {
                    printTrans(b, idx[i]);
                }
            }
            System.out.println("Comparisons: " + comp);
        } else if (c == 2) {
            int t = readInt("Transaction number: ");
            int[] idx = new int[1];
            int comp = b.log.binarySearch(t, idx);
            if (idx[0] == -1) {
                System.out.println("Not found.");
            } else {
                printTrans(b, idx[0]);
            }
            System.out.println("Comparisons: " + comp);
        }
        waitKey();
    }

    static void printTrans(Bank b, int i) {
        String t;
        if (b.log.getTyp(i) == 1) {
            t = "Deposit";
        } else {
            t = "Withdraw";
        }
        String s;
        if (b.log.getSt(i) == 1) {
            s = "Reversed";
        } else {
            s = "Done";
        }
        System.out.println("Trans " + b.log.getTno(i) + " | Acc " + b.log.getAcc(i)
                + " | " + t + " " + b.log.getAmt(i) + " | " + s);
    }

    // ---------------- input ----------------

    static String readLine() {
        if (sc.hasNextLine()) {
            return sc.nextLine().trim();
        }
        // end of input, leave the program
        System.out.println();
        System.out.println("End of input.");
        System.exit(0);
        return "";
    }

    // reads a choice from 'from' to 'to', -1 if it is wrong
    static int readMenu(int from, int to) {
        System.out.print("Choice: ");
        String s = readLine();
        int v;
        try {
            v = Integer.parseInt(s);
        } catch (Exception e) {
            System.out.println("Invalid choice");
            waitKey();
            return -1;
        }
        if (v < from || v > to) {
            System.out.println("Invalid choice");
            waitKey();
            return -1;
        }
        return v;
    }

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            String s = readLine();
            try {
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.println("Invalid input, enter a whole number.");
            }
        }
    }

    static int readAmount() {
        while (true) {
            System.out.print("Amount: ");
            String s = readLine();
            int v;
            try {
                v = Integer.parseInt(s);
            } catch (Exception e) {
                System.out.println("Amount must be a positive whole number.");
                continue;
            }
            if (v <= 0) {
                System.out.println("Amount must be a positive whole number.");
                continue;
            }
            if (v > 1000000) {
                System.out.println("The most you can put in one request is 1000000.");
                continue;
            }
            return v;
        }
    }

    static String readName() {
        while (true) {
            System.out.print("Holder name: ");
            String s = readLine();
            if (s.length() == 0) {
                System.out.println("Name can not be empty.");
                continue;
            }
            if (s.length() > 40) {
                System.out.println("Name is too long, 40 letters is the most.");
                continue;
            }
            return s;
        }
    }

    static void waitKey() {
        System.out.print("Press any key to continue...");
        readLine();
    }
}
