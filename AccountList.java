/*============================================================
  Data Structures - Final Project
  Bank Branch System

  Team members:
    1) ..............................  ID: .....
    2) ..............................  ID: .....
    3) ..............................  ID: .....
    4) ..............................  ID: .....

  File: AccountList.java
  Linked list of the bank accounts.
============================================================*/

class AccountList {

    // node of the list
    private static class Node {
        int no;
        String name;
        int bal;
        Node next;

        Node(int no, String name) {
            this.no = no;
            this.name = name;
            bal = 0;
            next = null;
        }
    }

    private Node head;
    private int n;

    AccountList() {
        head = null;
        n = 0;
    }

    int count() {
        return n;
    }

    // add at the end, account numbers go up so no need to sort
    void add(int no, String name) {
        Node nn = new Node(no, name);
        if (head == null) {
            head = nn;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = nn;
        }
        n++;
    }

    private Node find(int no) {
        Node temp = head;
        while (temp != null) {
            if (temp.no == no) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    boolean exists(int no) {
        if (find(no) == null) {
            return false;
        }
        return true;
    }

    String nameOf(int no) {
        Node t = find(no);
        if (t == null) {
            return null;
        }
        return t.name;
    }

    int balOf(int no) {
        Node t = find(no);
        if (t == null) {
            return 0;
        }
        return t.bal;
    }

    void addMoney(int no, int amount) {
        Node t = find(no);
        if (t != null) {
            t.bal = t.bal + amount;
        }
    }

    void subMoney(int no, int amount) {
        Node t = find(no);
        if (t != null) {
            t.bal = t.bal - amount;
        }
    }

    boolean remove(int no) {
        if (head == null) {
            return false;
        }
        if (head.no == no) {
            head = head.next;
            n--;
            return true;
        }
        Node temp = head;
        while (temp.next != null && temp.next.no != no) {
            temp = temp.next;
        }
        if (temp.next == null) {
            return false;
        }
        temp.next = temp.next.next;
        n--;
        return true;
    }

    int totalMoney() {
        int s = 0;
        Node temp = head;
        while (temp != null) {
            s = s + temp.bal;
            temp = temp.next;
        }
        return s;
    }

    void display() {
        if (head == null) {
            System.out.println("No accounts yet.");
            return;
        }
        System.out.println("Acc No    Holder                 Balance");
        System.out.println("-----------------------------------------");
        Node temp = head;
        while (temp != null) {
            String line = temp.no + "";
            while (line.length() < 10) {
                line = line + " ";
            }
            line = line + temp.name;
            while (line.length() < 31) {
                line = line + " ";
            }
            System.out.println(line + temp.bal);
            temp = temp.next;
        }
        System.out.println("-----------------------------------------");
        System.out.println("Accounts: " + n);
    }
}
