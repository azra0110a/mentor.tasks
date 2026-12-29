package az.itbrains;

import java.util.ArrayList;
import java.util.Scanner;

public class Tekrarlar {
    public void yoxla(ArrayList<Student> stuArray, Scanner sc) {

        for (int i = 0; i < stuArray.size(); i++) {
            Student t = stuArray.get(i);
            System.out.println((i + 1) + ". id: " + t.id + " Ad: " + t.name + " Soyad: " + t.surname + " Qrupu: " + t.groupName + " Grade: " + t.grade);
        }

        while (true) {
            System.out.println("-----------------------------------------");
            System.out.println("Tekrarlanan adlari gormey ucun: A");
            System.out.println("Tekrarlanan hem ad hem de soyad gormey ucun B");
            System.out.println("sonlandirmaq ucun C");
            System.out.println("-----------------------------------------");

            String text = sc.nextLine().trim();

            if (text.equals("C")) {
                System.out.println("Dayandirildi.");
                break;
            }

            if (text.equals("A")) {
                System.out.println("----------------------------------------------------------------------------");
                System.out.println("Tekrarlanan adlar ve saylari");
                ArrayList<String> yoxlanilarAdlar = new ArrayList<>();
                boolean tekrar = false;

                for (int i = 0; i < stuArray.size(); i++) {
                    String ad = stuArray.get(i).name;
                    if (yoxlanilarAdlar.contains(ad)) {
                        continue;
                    }
                    int tekrarSayi = 1;
                    for (int j = i + 1; j < stuArray.size(); j++) {
                        if (ad.equals(stuArray.get(j).name)) {
                            tekrarSayi++;
                        }
                    }
                    if (tekrarSayi > 1) {
                        System.out.println("Tekrarlanan ad:" + ad + " |  tekrarlanma sayi:" + tekrarSayi);
                        tekrar = true;
                    }
                    yoxlanilarAdlar.add(ad);
                }
                if (!tekrar) {
                    System.out.println("tekrarlanan ad yoxdur");
                }
            } else if (text.equals("B")) {
                System.out.println("-----------------------------------------------");
                System.out.println("Hem adi , hem de soyadi eyni olan telebeler ve id.leri");

                ArrayList<String> yoxlanilanTamAd = new ArrayList<>();
                ArrayList<Integer> eyniIdler = new ArrayList<>();

                boolean tekrarlar = false;

                for (int i = 0; i < stuArray.size(); i++) {
                    String ad = stuArray.get(i).name;
                    String soyad = stuArray.get(i).surname;
                    String tamAd = ad + " " + soyad;

                    if (yoxlanilanTamAd.contains(tamAd)) {
                        continue;
                    }
                    int tekrarSayi = 1;
                    eyniIdler.clear();
                    eyniIdler.add(stuArray.get(i).id);
                    for (int j = i + 1; j < stuArray.size(); j++) {
                        if (ad.equals(stuArray.get(j).name) && soyad.equals(stuArray.get(j).surname)) {
                            tekrarSayi++;
                            eyniIdler.add(stuArray.get(j).id);
                        }
                    }
                    if (tekrarSayi > 1) {
                        System.out.println("Ad Soyad: " + tamAd + " | tekrarlanma sayi: " + tekrarSayi + " | id-ler: " + eyniIdler);
                        tekrarlar = true;
                    }
                    yoxlanilanTamAd.add(tamAd);
                }
                if (!tekrarlar) {
                    System.out.println("Tekrarlanan hem ad hem de soyad yoxdur");
                }
            } if(text.equals("2")){
                sc.nextLine();
                Yolka yolka=new Yolka();
                yolka.yolkaYoxla(stuArray,sc);
            }else if(text.equals("3")){
                sc.nextLine();
                Hobbies hobbies=new Hobbies();
                hobbies.hobby(stuArray,sc);
            }
            else {
                System.out.println("Yanlis secim! A, B ve ya C daxil edin.");
            }
        }
    }
}
