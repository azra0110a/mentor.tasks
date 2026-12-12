//collections
package az.itbrains;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner daxiletme = new Scanner(System.in);

        int secim = daxiletme.nextInt();

        switch (secim) {
            case 1:
                int yas1 = daxiletme.nextInt();
                checkTicket(yas1);
                break;
            case 2:
                double eded1 = daxiletme.nextDouble();
                double eded2 = daxiletme.nextDouble();
                char emeliyyat = daxiletme.next().charAt(0);
                calculate(eded1, eded2, emeliyyat);
                break;
            case 3:
                int xal = daxiletme.nextInt();
                checkLevel(xal);
                break;
            case 4:
                double balans = daxiletme.nextDouble();
                double mebleg = daxiletme.nextDouble();
                withdraw(balans, mebleg);
                break;
            case 5:
                int temp = daxiletme.nextInt();
                checkWeather(temp);
                break;
            case 6:
                int reqem = daxiletme.nextInt();
                checkLuckyNumber(reqem);
                break;
            case 7:
                int bal = daxiletme.nextInt();
                checkAdmission(bal);
                break;
            case 8:
                int k1 = daxiletme.nextInt();
                int k2 = daxiletme.nextInt();
                checkWinner(k1, k2);
                break;
            case 9:
                int yas2 = daxiletme.nextInt();
                String kat = daxiletme.next().toUpperCase();
                checkMovieAccess(yas2, kat);
                break;
        }
    }

    public static void checkTicket(int yas) {
        if (yas < 7) {
            System.out.println("Bilet pulsuzdur.");
        } else if (yas <= 17) {
            System.out.println("Bilet: 5 AZN");
        } else {
            System.out.println("Bilet: 10 AZN");
        }
    }

    public static void calculate(double eded1, double eded2, char emeliyyat) {
        switch (emeliyyat) {
            case '+':
                System.out.println(eded1 + eded2);
                break;
            case '-':
                System.out.println(eded1 - eded2);
                break;
            case '*':
                System.out.println(eded1 * eded2);
                break;
            case '/':
                if (eded2 == 0) {
                    System.out.println("Xəta");
                } else {
                    System.out.println(eded1 / eded2);
                }
                break;
            default:
                System.out.println("Yanlış əməliyyat");
        }
    }

    public static void checkLevel(int xal) {
        if (xal <= 49) {
            System.out.println("Beginner");
        } else if (xal <= 99) {
            System.out.println("Advanced");
        } else if (xal <= 149) {
            System.out.println("Expert");
        } else {
            System.out.println("Master");
        }
    }

    public static void withdraw(double balans, double mebleg) {
        if (mebleg <= 0) {
            System.out.println("Yanlış məbləğ");
        } else if (mebleg <= balans) {
            System.out.println("Əməliyyat uğurludur");
        } else {
            System.out.println("Balans kifayət etmir");
        }
    }

    public static void checkWeather(int temperatur) {
        if (temperatur < 0) {
            System.out.println("Çox soyuq");
        } else if (temperatur <= 15) {
            System.out.println("Soyuq");
        } else if (temperatur <= 25) {
            System.out.println("Normal hava");
        } else if (temperatur <= 35) {
            System.out.println("İsti");
        } else {
            System.out.println("Çox isti");
        }
    }

    public static void checkLuckyNumber(int reqem) {
        if (reqem < 1 || reqem > 10) {
            System.out.println("Yanlış seçim");
        } else if (reqem == 7) {
            System.out.println("Təbriklər, şanslı rəqəmi tapdınız!");
        } else {
            System.out.println("Bu dəfə şanslı deyilsiniz!");
        }
    }

    public static void checkAdmission(int bal) {
        if (bal >= 0 && bal <= 100) {
            System.out.println("Qəbul olmadınız.");
        } else if (bal <= 150) {
            System.out.println("Ödənişli qəbul.");
        } else if (bal <= 200) {
            System.out.println("Dövlət sifarişli qəbul.");
        } else {
            System.out.println("Yanlış bal.");
        }
    }

    public static void checkWinner(int komanda1Qol, int komanda2Qol) {
        if (komanda1Qol > komanda2Qol) {
            System.out.println("Birinci komanda qalibdir.");
        } else if (komanda2Qol > komanda1Qol) {
            System.out.println("İkinci komanda qalibdir.");
        } else {
            System.out.println("Oyun heç-heçədir.");
        }
    }

    public static void checkMovieAccess(int yas, String kateqoriya) {
        switch (kateqoriya) {
            case "U":
                System.out.println("Baxa bilər");
                break;
            case "PG":
                if (yas >= 13) {
                    System.out.println("Baxa bilər");
                } else {
                    System.out.println("Yaş çatımır");
                }
                break;
            case "R":
                if (yas >= 18) {
                    System.out.println("Baxa bilər");
                } else {
                    System.out.println("Yaş çatımır");
                }
                break;
        }
    }
}
