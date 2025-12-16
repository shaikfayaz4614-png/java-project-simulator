package com.practice;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;


interface DisplayStrategy {
    void display(int[] data);
}

class SimpleDisplay implements DisplayStrategy {
    @Override
    public void display(int[] data) {
        System.out.print("Table values: ");
        for (int value : data) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}


abstract class Table {
    protected int[] data;
    protected DisplayStrategy displayStrategy;

    Table(int size, DisplayStrategy strategy) {
        data = new int[size];
        this.displayStrategy = strategy;
    }

    abstract void insert(int index, int value);
    abstract void update(int index, int value);

    final void showTable() {
        displayStrategy.display(data);
    }

   
    void exportToCSV(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.append("Index,Value\n");
            for (int i = 0; i < data.length; i++) {
                writer.append(i + "," + data[i] + "\n");
            }
            System.out.println("CSV file created successfully: " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing CSV file!");
        }
    }
}


class SimpleTable extends Table {

    SimpleTable(int size, DisplayStrategy strategy) {
        super(size, strategy);
    }

    @Override
    void insert(int index, int value) {
        if (index >= 0 && index < data.length) {
            data[index] = value;
        } else {
            System.out.println("Index out of range!");
        }
    }

    @Override
    void update(int index, int value) {
        if (index >= 0 && index < data.length) {
            data[index] = value;
            System.out.println("Value updated successfully!");
        } else {
            System.out.println("Index out of range!");
        }
    }
}

class TableFactory {
    public static Table createTable(int size) {
        return new SimpleTable(size, new SimpleDisplay());
    }
}


public class tablesimulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter table size: ");
        int size = sc.nextInt();

        Table table = TableFactory.createTable(size);

        for (int i = 0; i < size; i++) {
            System.out.print("Enter value for index " + i + ": ");
            table.insert(i, sc.nextInt());
        }

        int choice;

        do {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Update value");
            System.out.println("2. Display table");
            System.out.println("3. Update and Display table");
            System.out.println("4. Export table to CSV");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter index to update: ");
                    int index = sc.nextInt();
                    System.out.print("Enter new value: ");
                    int value = sc.nextInt();
                    table.update(index, value);
                    break;

                case 2:
                    table.showTable();
                    break;

                case 3:
                    System.out.print("Enter index to update: ");
                    index = sc.nextInt();
                    System.out.print("Enter new value: ");
                    value = sc.nextInt();
                    table.update(index, value);
                    table.showTable();
                    break;

                case 4:
                    table.exportToCSV("table_data.csv");
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
