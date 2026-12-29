package az.itbrains;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Hobbies {

    Set<Integer> hobiler = new LinkedHashSet<>();
    Set<String> on = new LinkedHashSet<>();
    Set<String> onbir = new LinkedHashSet<>();
    Set<String> oniki = new LinkedHashSet<>();
    Set<String> onuc = new LinkedHashSet<>();
    Set<String> ondord = new LinkedHashSet<>();
    Set<String> onbes = new LinkedHashSet<>();

    public void hobby(ArrayList<Student> studentArray, Scanner sc) {
        if (hobiler.isEmpty()) {
            hobiler.add(10);
            hobiler.add(11);
            hobiler.add(12);
            hobiler.add(13);
            hobiler.add(14);
            hobiler.add(15);
        }
        while (true) {
            System.out.println("-----------------------------------------");
            System.out.println("10:art   11:guitar   12:photo    13:piano   14:cooking    15:kneeting");
            System.out.println("hobilerin daxili veziyyeti ucun H");
            System.out.println("elave olunsun yoxsa silinsin  +/- , enter ele");
            System.out.println("telebe id.ni ve istenilen hobbi kodunu yazin");
            System.out.println("cixmaq ucun *");
            System.out.println("-----------------------------------------");


            String elavesil = sc.nextLine().trim();
            if (elavesil.equals("*")) {
                System.out.println("dayandirildi");
                break; // DEYISIKLIK: * yazanda Hobbies dovresinden cixmaq ucun
            } else if (elavesil.equals("H")) {
                // ...
            } else if (elavesil.equals("1")) { // DEYISIKLIK: sherhdeki 1-4 kecidleri aktivlesdirildi
                Tekrarlar tekrarlar = new Tekrarlar();
                tekrarlar.yoxla(studentArray, sc);
            } else if (elavesil.equals("2")) {
                Yolka yolka = new Yolka();
                yolka.yolkaYoxla(studentArray, sc);
            } else if (elavesil.equals("4")) {
                ExamQueue examQueue = new ExamQueue();
                examQueue.novbeniIdareEt(studentArray, sc);
            } else {
             if (elavesil.equals("H")) {
                    System.out.println("10: " + on);
                    System.out.println("11: " + onbir);
                    System.out.println("12: " + oniki);
                    System.out.println("13: " + onuc);
                    System.out.println("14: " + ondord);
                    System.out.println("15: " + onbes);
                } else {
                    String[] hisseler = elavesil.split("\\s+");
                    String isare;
                    int aydi;
                    int hobi;

                    if (hisseler.length == 3 && (hisseler[0].equals("+") || hisseler[0].equals("-"))) {
                        isare = hisseler[0];
                        aydi = Integer.parseInt(hisseler[1]);
                        hobi = Integer.parseInt(hisseler[2]);
                    } else if (hisseler.length == 1 && (hisseler[0].equals("+") || hisseler[0].equals("-"))) {
                        isare = hisseler[0];
                        aydi = sc.nextInt();
                        hobi = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("duzgun secim edilmeyib");
                        continue;
                    }


                    Student tapilan = null;

                    for (int i = 0; i < studentArray.size(); i++) {
                        if (studentArray.get(i).id == aydi) {
                            tapilan = studentArray.get(i);
                            break;
                        }
                    }
                    if (tapilan == null || !hobiler.contains(hobi)) {
                        System.out.println("hobi kodu ve ya telebe id yanlisdir");
                        continue;
                    }
                    String hobiAdi = "";
                    boolean ugurlu = false;


                    if (isare.equals("+")) {
                        if (hobi == 10) {
                            ugurlu = on.add(tapilan.name);
                            hobiAdi = "art";
                        } // DEYISIKLIK: ugurlu ve hobiAdi dolduruldu
                        else if (hobi == 11) {
                            ugurlu = onbir.add(tapilan.name);
                            hobiAdi = "guitar";
                        } else if (hobi == 12) {
                            ugurlu = oniki.add(tapilan.name);
                            hobiAdi = "photo";
                        } else if (hobi == 13) {
                            ugurlu = onuc.add(tapilan.name);
                            hobiAdi = "piano";
                        } else if (hobi == 14) {
                            ugurlu = ondord.add(tapilan.name);
                            hobiAdi = "cooking";
                        } else if (hobi == 15) {
                            ugurlu = onbes.add(tapilan.name);
                            hobiAdi = "kneeting";
                        }

                        if (ugurlu) { // DEYISIKLIK: tekrara gore ayri mesaj
                            System.out.println(tapilan.name + " adli telebe " + hobiAdi + " hobisine elave olundu");
                        } else {
                            System.out.println(tapilan.name + " adli telebe zaten " + hobiAdi + " hobisinde var");
                        }
                    } else {
                        if (hobi == 10) {
                            ugurlu = on.remove(tapilan.name);
                            hobiAdi = "art";
                        } // DEYISIKLIK: ugurlu ve hobiAdi dolduruldu
                        else if (hobi == 11) {
                            ugurlu = onbir.remove(tapilan.name);
                            hobiAdi = "guitar";
                        } else if (hobi == 12) {
                            ugurlu = oniki.remove(tapilan.name);
                            hobiAdi = "photo";
                        } else if (hobi == 13) {
                            ugurlu = onuc.remove(tapilan.name);
                            hobiAdi = "piano";
                        } else if (hobi == 14) {
                            ugurlu = ondord.remove(tapilan.name);
                            hobiAdi = "cooking";
                        } else if (hobi == 15) {
                            ugurlu = onbes.remove(tapilan.name);
                            hobiAdi = "kneeting";
                        }

                        if (ugurlu) { // DEYISIKLIK: olmayan/silinmis telebeye gore ayri mesaj
                            System.out.println(tapilan.name + " adli telebe " + hobiAdi + " hobisinden silindi");
                        } else {
                            System.out.println("zaten " + tapilan.name + " adli telebe " + hobiAdi + " hobisinde yox idi");
                        }
                    }

                }
//            if(elavesil.equals("1")){
//                Tekrarlar tekrarlar=new Tekrarlar();
//                tekrarlar.yoxla(studentArray,sc);
//            }else if(elavesil.equals("4")){
//                ExamQueue examQueue=new ExamQueue();
//                examQueue.novbeniIdareEt(studentArray,sc);
//            }
//            else if(elavesil.equals("2")){
//                Yolka yolka=new Yolka();
//                yolka.yolkaYoxla(studentArray,sc);
//            }
//            else{
//                System.out.println("duzgun secim edilmeyib");
//            }

            }
        }
    }}
