import java.util.Scanner;

public class main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shape shape = null;

        System.out.println("-------Program Menghitung Bangun Ruang-------");
        System.out.println("1. Lingkaran");
        System.out.println("2. Persegi");
        System.out.println("3. Persegi panjang");
        System.out.println("4. Segitiga Siku-siku");
        System.out.println("5. Keluar");
        System.out.print("Pilih: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("-------Lingkaran-------");
                System.out.print("Masukan jari-jari: ");
                double radius = scanner.nextDouble();
                System.out.print("Masukan warna: ");
                scanner.nextLine();
                String color = scanner.nextLine();
                shape = new Circle(radius, color);
                break;
            
            case 2:
                System.out.println("-------Persegi-------");
                System.out.print("Masukkan panjang sisi: ");
                double side = scanner.nextDouble();
                System.out.print("Masukkan warna: ");
                scanner.nextLine();  
                color = scanner.nextLine();
                shape = new Rectangle(side, side, color);
                break;
            
            case 3:
                System.out.println("-------Persegi Panjang-------");
                System.out.print("Masukkan panjang: ");
                double length = scanner.nextDouble();
                System.out.print("Masukkan Lebar: ");
                double width = scanner.nextDouble();
                System.out.print("Masukan warna: ");
                scanner.nextLine();
                color = scanner.nextLine();
                shape = new Rectangle(length, width, color);
                break;
            
            case 4:
                System.out.println("-------Segitiga Siku-Siku-------");
                System.out.print("Masukkan alas: ");
                double base = scanner.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double height = scanner.nextDouble();
                System.out.print("Masukan warna: ");
                scanner.nextLine();
                color = scanner.nextLine();
                shape = new Triangle(base, height, color);
                break;
            
            case 5:
                System.out.println("keluar program");
                System.exit(0);
                break;
            
            default:
                System.out.println("Input tidak valid");
                break;
        }

        if (shape != null) {
            System.out.println("Warna: " + shape.getColor());
            System.out.println("Keliling: " + shape.getPerimeter());
            System.out.println("Luas: " + shape.getArea());
        }

        scanner.close();
    }
}