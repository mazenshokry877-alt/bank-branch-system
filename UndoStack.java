/*============================================================
  Data Structures - Final Project
  Bank Branch System

  Team members:
    1) ..............................  ID: .....
    2) ..............................  ID: .....
    3) ..............................  ID: .....
    4) ..............................  ID: .....

  File: UndoStack.java
  Stack of the transactions that can still be undone.
============================================================*/

class UndoStack {

    private int[] tno;
    private int[] acc;
    private int[] typ;
    private int[] amt;
    private int cap;
    private int top;      // index of the last transaction, -1 when empty

    UndoStack(int cap) {
        this.cap = cap;
        tno = new int[cap];
        acc = new int[cap];
        typ = new int[cap];
        amt = new int[cap];
        top = -1;
    }

    int count() {
        return top + 1;
    }

    boolean isEmpty() {
        if (top == -1) {
            return true;
        }
        return false;
    }

    boolean isFull() {
        if (top == cap - 1) {
            return true;
        }
        return false;
    }

    boolean push(int t, int a, int ty, int m) {
        if (isFull()) {
            return false;
        }
        top++;
        tno[top] = t;
        acc[top] = a;
        typ[top] = ty;
        amt[top] = m;
        return true;
    }

    int peekTno() {
        if (isEmpty()) {
            return 0;
        }
        return tno[top];
    }

    int peekAcc() {
        if (isEmpty()) {
            return 0;
        }
        return acc[top];
    }

    int peekTyp() {
        if (isEmpty()) {
            return 0;
        }
        return typ[top];
    }

    int peekAmt() {
        if (isEmpty()) {
            return 0;
        }
        return amt[top];
    }

    void pop() {
        if (isEmpty()) {
            return;
        }
        top--;
    }

    // used by close account: the account must not have a transaction here
    boolean contains(int no) {
        for (int i = 0; i <= top; i++) {
            if (acc[i] == no) {
                return true;
            }
        }
        return false;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Undo history is empty.");
            return;
        }
        System.out.println("Order  Trans No   Acc No   Type       Amount");
        System.out.println("---------------------------------------------");
        int k = 1;
        for (int i = top; i >= 0; i--) {
            String t;
            if (typ[i] == 1) {
                t = "Deposit";
            } else {
                t = "Withdraw";
            }
            String line = k + "";
            while (line.length() < 7) {
                line = line + " ";
            }
            String a = tno[i] + "";
            while (a.length() < 11) {
                a = a + " ";
            }
            String b = acc[i] + "";
            while (b.length() < 9) {
                b = b + " ";
            }
            String tt = t;
            while (tt.length() < 11) {
                tt = tt + " ";
            }
            System.out.println(line + a + b + tt + amt[i]);
            k++;
        }
        System.out.println("---------------------------------------------");
        System.out.println("History size: " + count());
    }
}
