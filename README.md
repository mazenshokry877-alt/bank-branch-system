# Bank Branch System

Final project for the data structures course.

A console program for a bank branch. The accounts are kept in a linked list,
the customers waiting at the teller in a circular queue, the transactions in an
array log, and the last transactions in a stack so they can be undone.

## Files

- AccountList.java - linked list of accounts
- TellerLine.java - circular queue for the customers
- UndoStack.java - stack of the last transactions
- TransLog.java - array log of all the transactions
- Bank.java - the bank and its rules
- Main.java - the menus and the screens

## How to compile and run

    javac *.java
    java Main

The report is in report.pdf. report.docx is the same report, editable.
