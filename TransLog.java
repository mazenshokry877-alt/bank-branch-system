/*============================================================
  Data Structures - Final Project
  Bank Branch System

  Team members:
    1) ..............................  ID: .....
    2) ..............................  ID: .....
    3) ..............................  ID: .....
    4) ..............................  ID: .....

  File: TransLog.java
  Array of the transactions, sorted by transaction number.
  Has the two searches: linear by account, binary by trans no.
============================================================*/

class TransLog {

    private int[] tno;
    private int[] acc;
    private int[] typ;     // 1 = deposit, 2 = withdraw
    private int[] amt;
    private int[] st;      // 0 = done, 1 = reversed
    private int cap;
    private int n;

    TransLog(int cap) {
        this.cap = cap;
        tno = new int[cap];
        acc = new int[cap];
        typ = new int[cap];
        amt = new int[cap];
        st = new int[cap];
        n = 0;
    }

    int count() {
        return n;
    }

    boolean isFull() {
        if (n == cap) {
            return true;
        }
        return false;
    }

    // always added at the end, the numbers go up so the array stays sorted
    boolean add(int t, int a, int ty, int m) {
        if (isFull()) {
            return false;
        }
        tno[n] = t;
        acc[n] = a;
        typ[n] = ty;
        amt[n] = m;
        st[n] = 0;
        n++;
        return true;
    }

    int getTno(int i) {
        return tno[i];
    }

    int getAcc(int i) {
        return acc[i];
    }

    int getTyp(int i) {
        return typ[i];
    }

    int getAmt(int i) {
        return amt[i];
    }

    int getSt(int i) {
        return st[i];
    }

    int reversedCount() {
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (st[i] == 1) {
                c++;
            }
        }
        return c;
    }

    // an undone transaction stays in the log, we only change the status
    void markReversed(int t) {
        for (int i = 0; i < n; i++) {
            if (tno[i] == t) {
                st[i] = 1;
                return;
            }
        }
    }

    // linear search, the account numbers are not sorted in the log
    // idx[0] = how many found, the positions are in idx[1..]
    int linearSearch(int a, int[] idx) {
        int c = 0;
        int k = 0;
        for (int i = 0; i < n; i++) {
            c++;
            if (acc[i] == a) {
                k++;
                idx[k] = i;
            }
        }
        idx[0] = k;
        return c;
    }

    // binary search, the log is sorted by transaction number
    // idx[0] = position or -1
    int binarySearch(int t, int[] idx) {
        int low = 0;
        int high = n - 1;
        int c = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            c++;
            if (tno[mid] == t) {
                idx[0] = mid;
                return c;
            } else if (tno[mid] < t) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        idx[0] = -1;
        return c;
    }

    void display() {
        if (n == 0) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("Trans No  Acc No   Type        Amount    Status");
        System.out.println("-----------------------------------------------");
        for (int i = 0; i < n; i++) {
            String t;
            if (typ[i] == 1) {
                t = "Deposit";
            } else {
                t = "Withdraw";
            }
            String s;
            if (st[i] == 1) {
                s = "Reversed";
            } else {
                s = "Done";
            }
            String a = tno[i] + "";
            while (a.length() < 10) {
                a = a + " ";
            }
            String b = acc[i] + "";
            while (b.length() < 9) {
                b = b + " ";
            }
            String tt = t;
            while (tt.length() < 12) {
                tt = tt + " ";
            }
            String m = amt[i] + "";
            while (m.length() < 10) {
                m = m + " ";
            }
            System.out.println(a + b + tt + m + s);
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Transactions: " + n + "   Reversed: " + reversedCount());
    }
}
