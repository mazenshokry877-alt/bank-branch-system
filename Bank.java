/*============================================================
  Data Structures - Final Project
  Bank Branch System

  Team members:
    1) ..............................  ID: .....
    2) ..............................  ID: .....
    3) ..............................  ID: .....
    4) ..............................  ID: .....

  File: Bank.java
  The bank itself. Holds the four structures and the bank rules.
============================================================*/

class Bank {

    // bank rules, change them here only
    static final int LINE_CAP = 3;
    static final int UNDO_CAP = 20;
    static final int LOG_CAP = 100;
    static final int FIRST_ACC = 5001;
    static final int FIRST_TNO = 1001;

    AccountList accounts;
    TellerLine line;
    UndoStack undo;
    TransLog log;
    int nextAcc;
    int nextTno;

    Bank() {
        accounts = new AccountList();
        line = new TellerLine(LINE_CAP);
        undo = new UndoStack(UNDO_CAP);
        log = new TransLog(LOG_CAP);
        nextAcc = FIRST_ACC;
        nextTno = FIRST_TNO;
    }

    // gives the next account number and adds the account with balance 0
    int openAccount(String name) {
        int no = nextAcc;
        nextAcc++;
        accounts.add(no, name);
        return no;
    }

    // 0 ok, 1 not found, 2 balance not zero, 3 in the line, 4 in undo stack
    int closeAccount(int no) {
        if (!accounts.exists(no)) {
            return 1;
        }
        if (accounts.balOf(no) != 0) {
            return 2;
        }
        if (line.contains(no)) {
            return 3;
        }
        if (undo.contains(no)) {
            return 4;
        }
        accounts.remove(no);
        return 0;
    }

    // returns the position in the line, -1 account not found, -2 line full
    int joinLine(int no, int typ, int amt) {
        if (!accounts.exists(no)) {
            return -1;
        }
        if (line.isFull()) {
            return -2;
        }
        return line.enqueue(no, typ, amt);
    }

    // 0 ok, 1 no customers, 2 insufficient balance, 3 undo full, 4 log full
    int serveNext() {
        if (line.isEmpty()) {
            return 1;
        }
        int a = line.frontAcc();
        int ty = line.frontTyp();
        int m = line.frontAmt();
        String req;
        if (ty == 1) {
            req = "Deposit";
        } else {
            req = "Withdraw";
        }
        System.out.println("Serving account " + a + " - " + accounts.nameOf(a)
                + " - " + req + " " + m);
        if (ty == 2 && m > accounts.balOf(a)) {
            // refused, the customer leaves the line and gets no number
            line.dequeue();
            return 2;
        }
        if (undo.isFull()) {
            return 3;
        }
        if (log.isFull()) {
            return 4;
        }
        int t = nextTno;
        nextTno++;
        if (ty == 1) {
            accounts.addMoney(a, m);
        } else {
            accounts.subMoney(a, m);
        }
        log.add(t, a, ty, m);
        undo.push(t, a, ty, m);
        line.dequeue();
        System.out.println("Receipt");
        System.out.println("  Trans No : " + t);
        System.out.println("  Account  : " + a);
        System.out.println("  Amount   : " + m + " (" + req + ")");
        System.out.println("  New bal  : " + accounts.balOf(a));
        return 0;
    }

    // 0 ok, 1 nothing to undo
    int undoLast() {
        if (undo.isEmpty()) {
            return 1;
        }
        int t = undo.peekTno();
        int a = undo.peekAcc();
        int ty = undo.peekTyp();
        int m = undo.peekAmt();
        if (ty == 1) {
            accounts.subMoney(a, m);
        } else {
            accounts.addMoney(a, m);
        }
        undo.pop();
        log.markReversed(t);
        String req;
        if (ty == 1) {
            req = "Deposit";
        } else {
            req = "Withdraw";
        }
        System.out.println("Undone transaction " + t);
        System.out.println("  Account  : " + a + " - " + accounts.nameOf(a));
        System.out.println("  Amount   : " + m + " (" + req + ")");
        System.out.println("  New bal  : " + accounts.balOf(a));
        return 0;
    }

    void dashboard() {
        System.out.println("Dashboard");
        System.out.println("-----------------------------------");
        System.out.println("Accounts          : " + accounts.count());
        System.out.println("Total money       : " + accounts.totalMoney());
        System.out.println("Customers waiting : " + line.count());
        if (line.isEmpty()) {
            System.out.println("Front account     : none");
        } else {
            System.out.println("Front account     : " + line.frontAcc()
                    + " - " + accounts.nameOf(line.frontAcc()));
        }
        System.out.println("Undo history size : " + undo.count());
        if (undo.isEmpty()) {
            System.out.println("Top transaction   : none");
        } else {
            System.out.println("Top transaction   : " + undo.peekTno());
        }
        System.out.println("Transactions      : " + log.count());
        System.out.println("Reversed          : " + log.reversedCount());
        System.out.println("-----------------------------------");
        System.out.println();
        System.out.println("Teller line");
        line.display();
        System.out.println();
        System.out.println("Undo history");
        undo.display();
        System.out.println();
        System.out.println("Transaction log");
        log.display();
    }
}
