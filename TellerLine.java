/*============================================================
  Data Structures - Final Project
  Bank Branch System

  Team members:
    1) ..............................  ID: .....
    2) ..............................  ID: .....
    3) ..............................  ID: .....
    4) ..............................  ID: .....

  File: TellerLine.java
  Circular queue for the customers waiting at the teller.
============================================================*/

class TellerLine {

    private int[] acc;    // account number of the customer
    private int[] typ;    // 1 = deposit, 2 = withdraw
    private int[] amt;
    private int cap;
    private int front;
    private int size;

    TellerLine(int cap) {
        this.cap = cap;
        acc = new int[cap];
        typ = new int[cap];
        amt = new int[cap];
        front = 0;
        size = 0;
    }

    int count() {
        return size;
    }

    boolean isFull() {
        if (size == cap) {
            return true;
        }
        return false;
    }

    boolean isEmpty() {
        if (size == 0) {
            return true;
        }
        return false;
    }

    // returns the position of the customer, 0 if the line is full
    int enqueue(int a, int t, int m) {
        if (isFull()) {
            return 0;
        }
        int rear = (front + size) % cap;
        acc[rear] = a;
        typ[rear] = t;
        amt[rear] = m;
        size++;
        return size;
    }

    int frontAcc() {
        if (size == 0) {
            return -1;
        }
        return acc[front];
    }

    int frontTyp() {
        if (size == 0) {
            return 0;
        }
        return typ[front];
    }

    int frontAmt() {
        if (size == 0) {
            return 0;
        }
        return amt[front];
    }

    // the first customer leaves the line
    void dequeue() {
        if (size == 0) {
            return;
        }
        front = (front + 1) % cap;
        size--;
    }

    boolean contains(int no) {
        for (int i = 0; i < size; i++) {
            if (acc[(front + i) % cap] == no) {
                return true;
            }
        }
        return false;
    }

    void display() {
        if (size == 0) {
            System.out.println("Line is empty.");
            return;
        }
        System.out.println("Pos  Acc No    Request       Amount");
        System.out.println("-----------------------------------");
        for (int i = 0; i < size; i++) {
            int p = (front + i) % cap;
            String t;
            if (typ[p] == 1) {
                t = "Deposit";
            } else {
                t = "Withdraw";
            }
            String line = (i + 1) + "";
            while (line.length() < 5) {
                line = line + " ";
            }
            String a = acc[p] + "";
            while (a.length() < 9) {
                a = a + " ";
            }
            String tt = t;
            while (tt.length() < 14) {
                tt = tt + " ";
            }
            System.out.println(line + a + tt + amt[p]);
        }
        System.out.println("-----------------------------------");
        System.out.println("Waiting: " + size);
    }
}
