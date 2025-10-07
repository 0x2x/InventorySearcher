package org.nigel;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    private static inventory inv = new inventory();
    private static ArrayList<product> inventoryListData = new ArrayList<>();

    static void main() {
        init();
        Scanner scan = new Scanner(System.in);
        String Header = """
                  What do you want to do?
                  0 - Show this Menu
                  1 - List all products
                  2 - Loopup a product by its ID
                  3 - Find all products within a price range
                  4 - Add a new Product
                  5 - Quit Application 
                  """;
        System.out.println(Header);
        while (true) {
            System.out.print("Enter Command: ");
            switch (scan.nextLine()) {
                case "0": // Home Screen
                    System.out.println();
                    System.out.println(Header);
                    System.out.println();
                    break;
                case "1": // LIST ALL PRODUCTS
                    ListCMD("ALL", scan);
                    break;
                case "2": // LIST ALL PRODUCTS BY ID
                    ListCMD("ID", scan);
                    break;
                case "3":
                    ListCMD("PRICE", scan);
                    break;
                case "4":
                    AddProduct(scan);
                    break;
                case "5":
                    System.exit(0);
                    break;
                default:
                    break;
                }
            }
    }
    private static void ListCMD(String EVENT, Scanner scan) {
        switch (EVENT.toUpperCase()) {
            case "ALL": // don't filter
                System.out.println("==INVENTORY==");
                for (int i = 0; i < inv.getInventoryList().size(); i++) {
                    System.out.printf("PRODUCT_ID: %s | PRODUCT_NAME: %s| PRODUCT_COST: %s \n", inv.getInventoryList().get(i).getItemId(), inv.getInventoryList().get(i).getItem(), inv.getInventoryList().get(i).getItemPrice());
                }
                break;
            case "ID": // filter by id
                System.out.print("Enter PRODUCT ID: ");
                String IDFilter = scan.nextLine();
                System.out.println();
                System.out.println("==INVENTORY FILTER BY ID==");
                for (int i = 0; i < inv.getInventoryList().size(); i++) {
                    if(inv.getInventoryList().get(i).getItemId() == Integer.parseInt(IDFilter) || Integer.toString(inv.getInventoryList().get(i).getItemId()).startsWith(IDFilter)) {
                        System.out.printf("FILTERED RESULTS: PRODUCT_ID: %s | PRODUCT_NAME: %s| PRODUCT_COST: %s \n", inv.getInventoryList().get(i).getItemId(), inv.getInventoryList().get(i).getItem(), inv.getInventoryList().get(i).getItemPrice());
                    }
                }
                System.out.println();
                break;
            case "PRICE":
                System.out.print("Enter Price Range: ");
                String PriceRange = scan.nextLine();
                System.out.println();
                System.out.println(String.format("==INVENTORY FILTER BY PRICE RANGE LESS THAN $%s==", PriceRange));
                for (int i = 0; i < inv.getInventoryList().size(); i++) {
                    if(inv.getInventoryList().get(i).getItemPrice() <= Double.parseDouble(PriceRange)) {
                        System.out.printf("FILTERED RESULTS: PRODUCT_ID: %s | PRODUCT_NAME: %s| PRODUCT_COST: %s \n", inv.getInventoryList().get(i).getItemId(), inv.getInventoryList().get(i).getItem(), inv.getInventoryList().get(i).getItemPrice());
                    }
                }

                break;
        }
    }
    private static void AddProduct(Scanner scan) {
        System.out.println();
        System.out.println("ItemID:ItemName:ItemPrice");
        System.out.println("Would you like to parse?");
        System.out.print("[Yes/no]: ");

        String ParseOption = scan.nextLine();
        String ItemName = "";
        String ItemID = "";
        String ItemPrice = "";
        if(ParseOption.equalsIgnoreCase("yes")) {
            System.out.println("Parsing text");
            System.out.print("Enter pre-parsed text: ");
            String PreParsedText = scan.nextLine();
            String[] ParsedText = PreParsedText.split(":");
            ItemID = ParsedText[0];
            ItemName = ParsedText[1];
            ItemPrice = ParsedText[2];
            System.out.println();
        } else {
            System.out.print("Enter Product Name: ");
            ItemName = scan.nextLine();
            System.out.print("Enter Product ID: ");
            ItemID = scan.nextLine();
            System.out.print("Enter Product Price: ");
            ItemPrice = scan.nextLine();
        }
        System.out.printf("Added %s at cost %s with ID %s\n", ItemName, ItemPrice, ItemID);

        product Product = new product();
        Product.setItem(ItemName);
        Product.setItemId(Integer.parseInt(ItemID));
        Product.setItemPrice(Double.parseDouble(ItemPrice));
        inventoryListData.add(Product);
        inventoryListData.sort(Comparator.comparing(product::getItem)); // sort by alphabet
        inv.setInventoryList(inventoryListData);
        WriteFile("inventory.csv", Product.ToCsvFormat(), true);
        System.out.println("[Success] Written to file.");
    }
    private static void init() {
//        inventoryListData.add(new product("toy", 3.52, 001)); manually add data
        try { // load data from files
            FileReader fileReader = new FileReader("inventory.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);
            String input;
            while((input = bufReader.readLine()) != null) {
                String[] InputSplit = input.split("\\|");
                String ItemID = InputSplit[0];
                String ItemName = InputSplit[1];
                String ItemPrice = InputSplit[2];
                product Product = new product();
                Product.setItem(ItemName);
                Product.setItemId(Integer.parseInt(ItemID));
                Product.setItemPrice(Double.parseDouble(ItemPrice));
                inventoryListData.add(Product);
            }
            bufReader.close();
            fileReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File have not been found.");
        } catch (IOException e) {
            System.out.println("An error has occurred");
        }
        inventoryListData.sort(Comparator.comparing(product::getItem)); // sort by alphabet
        inv.setInventoryList(inventoryListData);
    }

    private static void WriteFile(String Path, String Text, Boolean Append) {
        try {
            FileWriter fileWriter = new FileWriter(Path, Append);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(String.format("%s\n", Text));
            bufferedWriter.close();
            fileWriter.close();

        }catch (Exception e) {
            System.out.println("A error has occurred.");
        }
    }
}
