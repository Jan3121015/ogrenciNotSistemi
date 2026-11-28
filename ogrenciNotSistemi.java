package ogrencinotsistemi;
import java.util.Scanner;
public class ogrenciNotSistemi {
    public static void main(String[] args) {
        Scanner klavye = new Scanner(System.in);
        System.out.println("Öğrenci adı ve soyadı:");
        String adSoyad = klavye.nextLine();
        System.out.println("Öğrenci no giriniz (9 haneli):");
        String okulno = klavye.nextLine();

        if (okulno.length() != 9) {
            System.out.println("Hata: Öğrenci no 9 haneli olmalıdır! İşlem sonlandırıldı.");
            klavye.close();
            return; 

        }

        System.out.println("Öğrenci: " + adSoyad + " | No: " + okulno);

        System.out.println("Vize notunuzu giriniz (0-100):");
        double vizenot = klavye.nextDouble();

        System.out.println("Final notunuzu giriniz (0-100):");
        double finalnot = klavye.nextDouble();

        if (vizenot < 0 || vizenot > 100 || finalnot < 0 || finalnot > 100) {
            System.out.println("Hata: Yanlış not girdiniz! Notlar 0 ile 100 arasında olmalıdır.");
            klavye.close();
            return; 
        }

        double ort = (vizenot * 40 + finalnot * 60) / 100;

        if (finalnot < 50) {
            System.out.println("Sınıfta kaldınız! (Final notu 50'nin altında: " + finalnot + ") - FF (0.00)");
        } else if (ort < 50) {
            System.out.println("Sınıfta kaldınız! (Ortalama 50'nin altında: " + ort + ") - FF (0.00)");
        } else {
            System.out.println("Sınıfı geçtiniz! Ortalamanız: " + ort);

            if (ort >= 90 && ort <= 100) {
                System.out.println("Harf Notu: AA (90-100) - 4.00 Başarılı");
            } else if (ort >= 85 && ort < 90) {
                System.out.println("Harf Notu: BA (85-89) - 3.50 Başarılı");
            } else if (ort >= 75 && ort < 85) {
                System.out.println("Harf Notu: BB (75-84) - 3.00 Başarılı");
            } else if (ort >= 70 && ort < 75) {
                System.out.println("Harf Notu: CB (70-74) - 2.50 Başarılı");
            } else if (ort >= 60 && ort < 70) {
                System.out.println("Harf Notu: CC (60-69) - 2.00 Başarılı");
            } else if (ort >= 55 && ort < 60) {
                System.out.println("Harf Notu: DC (55-59) - 1.50 Koşullu Başarılı");
            } else if (ort >= 50 && ort < 55) {
                System.out.println("Harf Notu: DD (50-54) - 1.00 Koşullu Başarılı");
            }
        }
        klavye.close();
    }
}
	 