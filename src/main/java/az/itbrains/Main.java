package az.itbrains;

import java.util.*;

public class Main{
    public static void main(String[] args) {
        Student t1 = new Student("Azra", "Shukurova", 101, "5164A1", 95);
        Student t2 = new Student("Hafize", "Lezgiyeva", 102, "5164A1", 96);
        Student t3 = new Student("Busra", "Huseynova", 103, "5162A1", 91);
        Student t4 = new Student("Azra", "Qedirova", 104, "5164A1", 99);
        Student t5 = new Student("Murad", "Aliyev", 105, "5162A1", 84);
        Student t6 = new Student("Leyla", "Mammadova", 106, "5163A2", 88);
        Student t7 = new Student("Elnur", "Karimov", 107, "5163A2", 77);
        Student t8 = new Student("Zeliha", "Rzayeva", 108, "5165A1", 93);
        Student t9 = new Student("Kamran", "Jafarov", 109, "5165A1", 82);
        Student t10 = new Student("Fidan", "Ismayilova", 110, "5162A2", 90);
        Student t11 = new Student("Kamran", "Jafarov", 111, "5165A1", 80);
        Student t12 = new Student("Fidan", "Haciyeva", 112, "5162A2", 90);
        Student t13 = new Student("Fidan", "Haciyeva", 113, "5162A1", 95);
        Student t14 = new Student("Murad", "Quliyev", 114, "5162A1", 80);
        Student t15= new Student("Azerina", "Qedirova", 115, "5164A1", 87);


        Teacher m1=new Teacher("Rashad","Quliyev",201,"Java Backend",2500.0);


        System.out.println("-----------------------------------------");
        System.out.println("telebeler arrayList-de -> 1");
        System.out.println("qrup deyisme, yolka, melumat -> 2");
        System.out.println("hobbiler haqda melumat -> 3");
        System.out.println("3-imtahan novbeleri queue-de");
        System.out.println("4-telebe id+qiymeti hashmap-de");
        System.out.println("5-id-e uygun melumat gosterilmesi");
        System.out.println("-----------------------------------------");
        System.out.println("neticeni gormek ucun reqemi daxil edin");

//funksiyalara class.lar duzelt
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();

        ArrayList<Student> stuArray=new ArrayList<>();
        Student[] telebelerSiyahisi={t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t11,t12,t13,t14,t15};
        Collections.addAll(stuArray,telebelerSiyahisi);

        System.out.println();

        if(n==1) {
            sc.nextLine();
            Tekrarlar tekrarlar=new Tekrarlar();
            tekrarlar.yoxla(stuArray,sc);
        }
        System.out.println();
        System.out.println("***************************************************************************************");
        if(n==2){
            sc.nextLine();
           Yolka yolka=new Yolka();
           yolka.yolkaYoxla(stuArray,sc);
            System.out.println();
            }
        System.out.println();
        System.out.println("***************************************************************************************");
        if(n==3){
            sc.nextLine();
            Hobbies hobbies=new Hobbies();
            hobbies.hobby(stuArray,sc);
        }
        }
}


