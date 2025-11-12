package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args)
    {
        String fichier = "src/resources/data.txt";
        int total = 0 ;
        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (SafetyController.checkLine(ligne)) {
                    System.out.println("Safe");
                    total ++ ;
                } else {
                    System.out.println("Unsafe");
                }
            }
            System.out.println("Total Safe files : " + total);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}