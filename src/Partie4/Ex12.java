package Partie4;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch = sc.nextLine().toLowerCase();

        int count = 0;

        for (int i = 0; i < ch.length(); i++) {
            char c = ch.charAt(i);
            if ("aeiouy".indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println("Voyelles = " + count);
    }
}