import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama kamu: ");
        String nama = input.nextLine();

        System.out.print("Masukkan asal kamu: ");
        String asal = input.nextLine();

        System.out.println("Halo, " + nama + "! Semangat terus belajarnya ya 💪");
    }
}
