package az.itbrains;
import java.util.*;

public class ExamQueue {
    private final Queue<Student> novbe=new ArrayDeque<>();
    public void novbeniIdareEt(ArrayList<Student> studentArray, Scanner sc){
        while(true){
            System.out.println("novbeye telebe elave etmek ucun -> add");
            System.out.println("novbede silmak ucun -> del");
            System.out.println("novbedeki birinci telebe ucun -> first");
            System.out.println("novbedeki son telebe ucun -> last");
            System.out.println("butun novbeni gormek ucun -> L");
            System.out.println("butun telebeleri novbeye yigmaq ucun -> A");
            System.out.println("");
            System.out.println("cixmaq ucun -> * ");

            String secim=sc.nextLine().trim();

            if(secim.equals("*")){
                System.out.println("dovrden cixildi");
                break;
            }
            //elave edir, eger evvelceden varsa -> zaten elave edilib
            //            eger evvelceden yoxdursa -> elave edildi
            //silinir , eger evvelceden yoxdursa -> zaten yoxdur
            //        , eger evvelceden varsa -> silindi

            else if(secim.equals("A")){
                novbe.clear();
                for(int i=0;i<studentArray.size();i++){
                    novbe.offer(studentArray.get(i));
                }
                System.out.println("novbeye elave olundu.say: "+novbe.size());
            }else if(secim.equals("add")){
                System.out.println("novbeye elave edilceke telebe id-ni yazin");
                String idMetni=sc.nextLine().trim();
                int aydi;
                try{
                    aydi=Integer.parseInt(idMetni);
                }catch (NumberFormatException e){
                    System.out.println("id reqem formatinda daxil edilmeyib");
                    continue;
                }
                Student tapilan = null;
                for(int i=0;i< studentArray.size();i++){
                    if(studentArray.get(i).id==aydi){
                        tapilan=studentArray.get(i);
                        break;
                    }
                }if(tapilan==null){
                    System.out.println("uygun id tapilmadi");
                }else if(novbe.contains(tapilan)){
                    System.out.println(tapilan.name + " "+ tapilan.id+" zaten evvelcede novbededir");
                }
                else{
                    novbe.offer(tapilan);
                    System.out.println(tapilan.name+" "+tapilan.id+ " novbeye elave olundu");
                }
        }
            else if(secim.equals("del")){
                Student novbedeki=novbe.poll();
                if(novbedeki==null){
                    System.out.println("novbe bosdur, imtahana girecek telebe yoxdur");
                }else{
                    System.out.println("Imtahana gitdi: "+novbedeki.id+" .li telebe | isim: "+novbedeki.name);
                }
                }else if(secim.equals("peek")){
                Student ilk=novbe.peek();
                if(ilk==null){
                    System.out.println("novbe bosdur");
                }else{
                    System.out.println("novbedeki ilk telebe: "+ilk.id+" "+ilk.name);
                }
            }else if(secim.equals("L")){
                if(novbe.isEmpty()){
                    System.out.println("novbe bosdur");
                }else{
                    int sira=1;
                    for(Student s:novbe){
                        System.out.println(sira + ". id: " + s.id + " | " + s.name + " " + s.surname + " (" + s.groupName + ")");
                        sira++;
                    }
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
            else if(secim.equals("2")){
                sc.nextLine();
                Yolka yolka=new Yolka();
                yolka.yolkaYoxla(studentArray,sc);
            }
            else{
                System.out.println("duzgun secim edilmeyib");
            }
            }
    }

}
