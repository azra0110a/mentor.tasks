package az.itbrains;

import java.util.ArrayList;
import java.util.Scanner;

public class Yolka {
    public void yolkaYoxla(ArrayList<Student> studentArray, Scanner sc){

     while(true){
         System.out.println("-----------------------------------------");
        System.out.println("Yolka ucun D");
         System.out.println("Qrupunu deyismek ucun F");
         System.out.println("verilen id-e uygun melumatlari gormek ucun -> G");
         System.out.println("dayandirmaq ucun *");
         System.out.println("-----------------------------------------");
        String secim= sc.nextLine().trim();
        if(secim.equals("*")){
            System.out.println("dayandirildi");
            break;
        }

        else if(secim.equals("D")){
            int index=0;
            for(int i=1;i<=studentArray.size() && index < studentArray.size();i++) {
                for (int j = i; j < 5; j++) {
                    System.out.print("      ");
                }
                for (int j = 1; j < i && index<studentArray.size(); j++) {
                    System.out.print(String.format("%-8s",studentArray.get(index).name));
                    index++;
                }
                System.out.println();
            }
        }
       else if(secim.equals("F")){
            System.out.println("deyismek istediyiniz sagirdin id.sini yazin");
            int aydi= sc.nextInt();
            sc.nextLine();
            boolean tapildi=false;
            for(int i=0;i< studentArray.size();i++){
                if(aydi==studentArray.get(i).id){
                    Student s=studentArray.get(i);
                    if(s.groupName.equals("5164A1")){
                        s.groupName = s.groupName.replace("5164A1","5164A2"); // DEYISIKLIK: deyisen yadda saxlanildi (evvel sadece cap olunurdu)
                    }
                    else if(s.groupName.equals("5164A2")){ // DEYISIKLIK: else -> else if (diger qruplar sehven 5164A1-e cevrilmesin deye)
                        s.groupName = s.groupName.replace("5164A2","5164A1"); // DEYISIKLIK: deyisen yadda saxlanildi
                    }else{
                        System.out.println("Yeni qrup daxil edin");
                        s.groupName=sc.nextLine().trim();
                    }
                    System.out.println("Yeni qrup: "+s.groupName);
                    tapildi=true;
                    break;
                }
            }
            if(!tapildi){
                System.out.println("bu id-e uygun telebe tapilmadi");
            }
        }
        else if(secim.equals("G")) {
            System.out.println("axtarilan id-ni yazin");
            int aydi = sc.nextInt();
            sc.nextLine();
            boolean tapildi = false;
            for (int i = 0; i < studentArray.size(); i++) {
                if (aydi == studentArray.get(i).id) {
                    Student s = studentArray.get(i);
                    System.out.println(s.name + " " +
                            s.surname + " " +
                            s.grade + " " +
                            s.groupName);
                    tapildi = true;
                    break;
                }
            }
            if (!tapildi) {
                System.out.println("bu id-e uygun telebe tapilmadi");
            }
        }
        else if(secim.equals("1")){
            Tekrarlar tekrarlar=new Tekrarlar();
            tekrarlar.yoxla(studentArray,sc);
        }else if(secim.equals("3")){
            sc.nextLine();
            Hobbies hobbies=new Hobbies();
            hobbies.hobby(studentArray,sc);
        }
        else if(secim.equals("4")){
            sc.nextLine();
            ExamQueue examQueue=new ExamQueue();
            examQueue.novbeniIdareEt(studentArray,sc);
        }
        else{
            System.out.println("duzgun secim edilmeyib");
        }
    }
}
}