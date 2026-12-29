package az.itbrains;

public abstract class UniveristyMember{
    String name;
    String surname;
    int id;
    UniveristyMember(String name, String surname, int id){
        this.name=name;
        this.surname=surname;
        this.id=id;
    }
    public void showInfo(){
        System.out.println();
    }

    public abstract void showTeachInfo();
}





//oyp
//public class TreasureHunt{
//    String name;
//    String city;
//    double budget;
//    int members;
//    boolean found;
//
//    public TreasureHunt(String name, String turkiye, double budget, int members, boolean found) {
//        this.name = name;
//        this.city=city;
//        this.budget=budget;
//        this.members=members;
//        this.found=found;
//    }
//    public void startMission(){
//        if(budget>5000){
//            System.out.println("started");
//        }else{
//            System.out.println("not enough budget");
//        }
//    }
//    public void findTreasure(){
//        if(members>5){
//            System.out.println("good");
//        }else{
//            System.out.println("Team is too small");
//        }
//    }
//    public void displayResult(){
//        if(found){
//            System.out.println("oooo");
//        }else{
//            System.out.println("nooo");
//        }
//    }
//}
//public class Main{
//    public static void main() {
//        TreasureHunt first=new TreasureHunt("coin","turkiye",3432,12, true);
//        first.displayResult();
//        first.findTreasure();
//        first.startMission();
//    }
//}





//class Philosopher {
//    String name;
//    int age;
//    String country;
//    String philosophy;
//    int bookCount;
//
//    public Philosopher(String name, int age, String country, String philosophy, int bookCount) {
//        this.name = name;
//        this.age = age;
//        this.country = country;
//        this.philosophy = philosophy;
//        this.bookCount = bookCount;
//    }
//
//    public void introduce() {
//        System.out.println(name + " " + age + " " + country + " " + bookCount);
//    }
//
//    public void shareThought() {
//        System.out.println(philosophy);
//    }
//
//    public void writeBook() {
//        bookCount++;
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Philosopher p1 = new Philosopher("Sokrat", 71, "Yunanıstan", "Özünü dərk etmək hikmətin başlanğıcıdır.", 0);
//        Philosopher p2 = new Philosopher("Mark Avreli", 58, "Roma İmperiyası", "Daxili sakitliyi qorumaq vacibdir.", 12);
//
//        p1.introduce();
//        p1.shareThought();
//        p1.writeBook();
//        p1.introduce();
//
//        p2.introduce();
//        p2.shareThought();
//        p2.writeBook();
//        p2.introduce();


//    }
//}


//class Account {
//    String username;
//    int followers;
//    boolean isVerified;
//
//    public Account(String username, int followers, boolean isVerified) {
//        this.username = username;
//        this.followers = followers;
//        this.isVerified = isVerified;
//    }
//
//    public void showProfile() {
//        System.out.println(username + " " + followers + " " + isVerified);
//    }
//}
//
//class PersonalAccount extends Account {
//    String bio;
//
//    public PersonalAccount(String username, int followers, boolean isVerified, String bio) {
//        super(username, followers, isVerified);
//        this.bio = bio;
//    }
//
//    @Override
//    public void showProfile() {
//        super.showProfile();
//        System.out.println(bio);
//    }
//
//    public void shareStory() {
//        System.out.println("Story shared");
//    }
//}
//
//class BusinessAccount extends Account {
//    String businessName;
//    String category;
//
//    public BusinessAccount(String username, int followers, boolean isVerified, String businessName, String category) {
//        super(username, followers, isVerified);
//        this.businessName = businessName;
//        this.category = category;
//    }
//
//    @Override
//    public void showProfile() {
//        super.showProfile();
//        System.out.println(businessName + " " + category);
//    }
//
//    public void promoteProduct() {
//        System.out.println("Product promoted");
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        PersonalAccount p1 = new PersonalAccount("azra_dev", 1200, true, "Java & Backend");
//        PersonalAccount p2 = new PersonalAccount("nigar_art", 850, false, "Illustration & Design");
//
//        BusinessAccount b1 = new BusinessAccount("tech_store", 15400, true, "TechStore", "Electronics");
//        BusinessAccount b2 = new BusinessAccount("green_cafe", 4300, false, "GreenCafe", "Food");
//
//        p1.showProfile();
//        p1.shareStory();
//
//        p2.showProfile();
//        p2.shareStory();
//
//        b1.showProfile();
//        b1.promoteProduct();
//
//        b2.showProfile();
//        b2.promoteProduct();
//    }
//}


//class Transport {
//    String brand;
//    String model;
//    double rentalPrice;
//
//    public Transport(String brand, String model, double rentalPrice) {
//        this.brand = brand;
//        this.model = model;
//        this.rentalPrice = rentalPrice;
//    }
//
//    public void showInfo() {
//        System.out.println(brand + " " + model + " " + rentalPrice);
//    }
//}
//
//class Car extends Transport {
//    int passengerCount;
//
//    public Car(String brand, String model, double rentalPrice, int passengerCount) {
//        super(brand, model, rentalPrice);
//        this.passengerCount = passengerCount;
//    }
//
//    @Override
//    public void showInfo() {
//        super.showInfo();
//        System.out.println(passengerCount);
//    }
//
//    public double calculateRental(int days) {
//        return rentalPrice * days;
//    }
//}
//
//class Motorcycle extends Transport {
//    int engineCapacity;
//
//    public Motorcycle(String brand, String model, double rentalPrice, int engineCapacity) {
//        super(brand, model, rentalPrice);
//        this.engineCapacity = engineCapacity;
//    }
//
//    @Override
//    public void showInfo() {
//        super.showInfo();
//        System.out.println(engineCapacity);
//    }
//
//    public double calculateRental(int days) {
//        return rentalPrice * days;
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Car car1 = new Car("Toyota", "Camry", 80.0, 5);
//        Car car2 = new Car("Hyundai", "Tucson", 95.0, 5);
//
//        Motorcycle moto1 = new Motorcycle("Yamaha", "MT-07", 50.0, 689);
//        Motorcycle moto2 = new Motorcycle("Honda", "CB500F", 45.0, 471);
//
//        car1.showInfo();
//        System.out.println(car1.calculateRental(3));
//
//        car2.showInfo();
//        System.out.println(car2.calculateRental(5));
//
//        moto1.showInfo();
//        System.out.println(moto1.calculateRental(2));
//
//        moto2.showInfo();
//        System.out.println(moto2.calculateRental(4));
//    }
//}


//class Online{
//    String name;
//    double price;
//    int stock;
//    public Online(String name,double price,int stock){
//        this.name=name;
//        this.price=price;
//        this.stock=stock;
//    }
//    public void showInfo(){
//        System.out.println(name+" "+price+" "+stock);
//    }
//
//}
//class Clothing extends Online{
//    int size;
//    String color;
//
//    public Clothing(String name, double price, int stock,String color, int size) {
//        super(name, price, stock);
//        this.color=color;
//        this.size=size;
//    }
//    public void tryOn(){
//        System.out.println("try on oldu");
//    }
//    @Override
//    public void showInfo(){
//        super.showInfo();
//        System.out.println(color+" "+size);
//    }
//}
//class Electronics extends Online{
//    String brand;
//    int warranty;
//    public Electronics(String name, double price, int stock,String brand, int warranty) {
//        super(name, price, stock);
//        this.brand=brand;
//        this.warranty=warranty;
//    }
//    public void turnOn(){
//        System.out.println("turn on oldu");
//    }
//    @Override
//    public void showInfo(){
//        super.showInfo();
//        System.out.println(brand+" "+warranty);
//    }
//}
//public class Main{
//    public static void main() {
//        Clothing cl1=new Clothing("blazer",165,120,"red",36);
//        Electronics elec1=new Electronics("phone",2200,70,"Samsung",12);
//        cl1.showInfo();
//        cl1.tryOn();
//
//        elec1.showInfo();
//        elec1.turnOn();
//    }
//}





//class University {
//    String name;
//    String surname;
//    int id;
//
//    public University(String name, String surname, int id) {
//        this.name = name;
//        this.surname = surname;
//        this.id = id;
//    }
//
//    public void showInfo() {
//        System.out.println(name + " " + surname + " " + id);
//    }
//}
//
//class Student extends University {
//    int group;
//    double point;
//
//    public Student(String name, String surname, int id, int group, double point) {
//        super(name, surname, id);
//        this.group = group;
//        this.point = point;
//    }
//
//    public void showInfoStu() {
//        System.out.println(name + " " + surname + " " + id + " " + group + " " + point);
//    }
//}
//
//class Teacher extends University {
//    String subject;
//    int experience;
//
//    public Teacher(String name, String surname, int id, String subject, int experience) {
//        super(name, surname, id);
//        this.subject = subject;
//        this.experience = experience;
//    }
//
//    public void showInfoTch() {
//        System.out.println(name + " " + surname + " " + id + " " + subject + " " + experience);
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Student st1 = new Student("Azra", "Shkrva", 24010890, 5164, 98);
//        Student st2 = new Student("Celal", "Demirov", 191891, 789, 123);
//
//        Teacher tch1 = new Teacher("Zuleyha", "Qafarzade", 8199110, "English", 7);
//
//        st1.showInfoStu();
//        st2.showInfoStu();
//        tch1.showInfoTch();
//    }
//}








//class Person{
//    String name;
//    String surname;
//    String age;
//
//    public Person(String name, String surname, String age) {
//        this.name=name;
//        this.surname=surname;
//        this.age= age;
//    }
//}
//class Teacher extends Person{
//    String subject;
//    double salary;
//    public Teacher(String name, String surname, String age, String subject, double salary) {
//        super(name, surname, age);
//        this.subject=subject;
//        this.salary=salary;
//    }
//
//    public void showInfo(){
//        System.out.println(name+age+surname+subject+salary);
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        Teacher tch1=new Teacher("Elnure mlm", "Necefova", "no info", "backend", 90000000);
//        tch1.showInfo();
//    }
//}





//  class Animal{
//    String name;
//    int age;
//
//    public Animal(String name, int age) {
//    this.name=name;
//    this.age= age;
//    }
//}
// class Dog extends Animal{
//    String breed;
//    public Dog(String name, int age, String breed) {
//        super(name, age);
//        this.breed=breed;
//    }
//    public void bark(){
//        System.out.println("is barking");
//    }
//    public void showInfo(){
//        System.out.println(name+age+breed);
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        Dog dog = new Dog("Bolt", 3, "Goldenretriever");
//        dog.showInfo();
//        dog.bark();
//
//    }
//}




//public static class Film{
//    String title;
//    String director;
//    String genre;
//    int rating;
//
//    public Film(String inception, String christopherNolan, String s, double v) {
//    }
//
//    public Film(String title) {
//        this.title = title;
//        this.director=director;
//        this.genre=genre;
//        this.rating=rating;
//    }
//    public void checkRaring(int i){
//        if(rating>=8){
//            System.out.println("very okey");
//        }else{
//            System.out.println("average rating");
//        }
//    }
//    public void shorInfo(){
//        System.out.println(title+director+genre+rating);
//    }
//}
//
//public static void main(String[] args) {
//    Film f1=new Film("Inception", "Christopher Nolan", "Sci-Fi", 8.8);
//    Film f2=new Film("The Shawshank Redemption", "Frank Darabont", "Drama", 9.3);
//
//    f1.checkRaring(10);
//    f1.shorInfo();
//
//    f2.checkRaring(6);
//    f2.shorInfo();
//}




//public static class Product{
//    String name;
//    String category;
//    double price;
//
//    public Product(String s, String aksesuar, double v, int i){
//        name="lcw";
//        category="t-shirt";
//        price=25;
//    }
//    public  Product(String name,String category, double price){
//        this.name=name;
//        this.category=category;
//        this.price=price;
//    }
//
//    public void chechStock(int count){
//        if(count>0){
//            System.out.println("okeydi");
//        }else{
//            System.out.println("mehsul  bitib");
//        }
//    }
//
//        public void showInfo() {
//            System.out.println("Məhsulun adı: " + name);
//            System.out.println("Kateqoriya: " + category);
//            System.out.println("Qiymət: " + price + " AZN");
//
//    }
//}
//
//public static void main(String[] args) {
//    Product product1 = new Product();
//    Product product2 = new Product("Mexaniki Klaviatura", "Elektronika", 85.0, 12);
//    Product product3 = new Product("USB-C Kabel", "Aksesuar", 14.5, 0);
//
//    product1.showInfo();
//    product2.showInfo();
//    product3.showInfo();
//
//}







//public static class BankAccount{
//    String owner;
//    long accountNumber;
//    double balance;
//
//    public  BankAccount(String owner, long accountNumber, double balance){
//        this.owner=owner;
//        this.accountNumber=accountNumber;
//        this.balance=balance;
//    }
//    public void deposit(double amount){
//        if(balance>0){
//            balance+=amount;
//            System.out.println(balance +"artdi");
//        }else{
//            System.out.println("sifirdan kici olmaz balance");
//        }
//    }
//    public void shofBalance(){
//        System.out.println(balance);
//    }
//    public void showInfo(){
//        System.out.println(owner+accountNumber+balance);
//    }
//}
//
//public static void main(String[] args) {
//    BankAccount account1 = new BankAccount("Aysel Məmmədova", "AZ21NABZ0000000012345678", 1250.50);
//    BankAccount account2 = new BankAccount("Murad Əliyev", "AZ45IBAZ0000000087654321", 500.00);
//
//    account1.showInfo();
//    account2.showInfo();
//
//    account1.deposit(300.00);
//    account1.showInfo();
//
//
//}




//public static class Game{
//    String name;
//    String genre;
//    int rating;
//    double price;
//
//    public void play(){
//        System.out.println(name+"    oyunu başladı!");
//    }
//}
//
//public static void main(String[] args) {
//    Game mine=new Game();
//    Game fifa=new Game();
//
//    mine.name="Minecraft";
//    fifa.name="FiFa";
//    mine.play();
//    fifa.play();
//
//
//}






//public static class Laptop{
//    String brand;
//    String model;
//    int ram;
//    double price;
//
//    public void runProgram(){
//        System.out.println(brand+"    proqramı işə saldı!");
//    }
//}
//
//public static void main(String[] args) {
//    Laptop aplle=new Laptop();
//    Laptop macbook=new Laptop();
//
//
//    aplle.brand="Harry Potter";
//    macbook.brand="The bo";
//
//    aplle.runProgram();
//    macbook.runProgram();
//}






//public static class Book{
//    String title;
//    String author;
//    int pageCount;
//    double price;
//
//    public void read(){
//        System.out.println(title+"   kitabini oxuyur");
//    }
//}
//
//public static void main(String[] args) {
//    Book harry=new Book();
//    Book hobbit=new Book();
//
//
//    harry.title="Harry Potter";
//    hobbit.title="The bo";
//
//    harry.read();
//    hobbit.read();
//}
//


//public static class Student{
//    String name;
//    String surname;
//    int age;
//    int group;
//    double bali;
//
//    public void showInfo(){
//        System.out.println(name+surname+age+group+bali);
//    }
//    public void showResult(){
//        if(bali>=50){
//            System.out.println("kecdiniz");
//        }else{
//            System.out.println("kecmediniz");
//        }
//    }
//}
//
//public static void main(String[] args) {
//    Student st1=new Student();
//    st1.name="Azra";
//    st1.surname="Shrva";
//    st1.bali=556;
//    st1.age=20;
//
//    st1.showInfo();
//    st1.showResult();
//}
//*****************************************************************************************************************
//*****************************************************************************************************************
//*****************************************************************************************************************
//*****************************************************************************************************************
//*****************************************************************************************************************
//*****************************************************************************************************************
//*****************************************************************************************************************
//*****************************************************************************************************************




////collections
//package az.itbrains;
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void main(String[] args) {
//        Scanner daxiletme = new Scanner(System.in);
//
//        int secim = daxiletme.nextInt();
//
//        switch (secim) {
//            case 1:
//                int yas1 = daxiletme.nextInt();
//                checkTicket(yas1);
//                break;
//            case 2:
//                double eded1 = daxiletme.nextDouble();
//                double eded2 = daxiletme.nextDouble();
//                char emeliyyat = daxiletme.next().charAt(0);
//                calculate(eded1, eded2, emeliyyat);
//                break;
//            case 3:
//                int xal = daxiletme.nextInt();
//                checkLevel(xal);
//                break;
//            case 4:
//                double balans = daxiletme.nextDouble();
//                double mebleg = daxiletme.nextDouble();
//                withdraw(balans, mebleg);
//                break;
//            case 5:
//                int temp = daxiletme.nextInt();
//                checkWeather(temp);
//                break;
//            case 6:
//                int reqem = daxiletme.nextInt();
//                checkLuckyNumber(reqem);
//                break;
//            case 7:
//                int bal = daxiletme.nextInt();
//                checkAdmission(bal);
//                break;
//            case 8:
//                int k1 = daxiletme.nextInt();
//                int k2 = daxiletme.nextInt();
//                checkWinner(k1, k2);
//                break;
//            case 9:
//                int yas2 = daxiletme.nextInt();
//                String kat = daxiletme.next().toUpperCase();
//                checkMovieAccess(yas2, kat);
//                break;
//        }
//    }
//
//    public static void checkTicket(int yas) {
//        if (yas < 7) {
//            System.out.println("Bilet pulsuzdur.");
//        } else if (yas <= 17) {
//            System.out.println("Bilet: 5 AZN");
//        } else {
//            System.out.println("Bilet: 10 AZN");
//        }
//    }
//
//    public static void calculate(double eded1, double eded2, char emeliyyat) {
//        switch (emeliyyat) {
//            case '+':
//                System.out.println(eded1 + eded2);
//                break;
//            case '-':
//                System.out.println(eded1 - eded2);
//                break;
//            case '*':
//                System.out.println(eded1 * eded2);
//                break;
//            case '/':
//                if (eded2 == 0) {
//                    System.out.println("Xəta");
//                } else {
//                    System.out.println(eded1 / eded2);
//                }
//                break;
//            default:
//                System.out.println("Yanlış əməliyyat");
//        }
//    }
//
//    public static void checkLevel(int xal) {
//        if (xal <= 49) {
//            System.out.println("Beginner");
//        } else if (xal <= 99) {
//            System.out.println("Advanced");
//        } else if (xal <= 149) {
//            System.out.println("Expert");
//        } else {
//            System.out.println("Master");
//        }
//    }
//
//    public static void withdraw(double balans, double mebleg) {
//        if (mebleg <= 0) {
//            System.out.println("Yanlış məbləğ");
//        } else if (mebleg <= balans) {
//            System.out.println("Əməliyyat uğurludur");
//        } else {
//            System.out.println("Balans kifayət etmir");
//        }
//    }
//
//    public static void checkWeather(int temperatur) {
//        if (temperatur < 0) {
//            System.out.println("Çox soyuq");
//        } else if (temperatur <= 15) {
//            System.out.println("Soyuq");
//        } else if (temperatur <= 25) {
//            System.out.println("Normal hava");
//        } else if (temperatur <= 35) {
//            System.out.println("İsti");
//        } else {
//            System.out.println("Çox isti");
//        }
//    }
//
//    public static void checkLuckyNumber(int reqem) {
//        if (reqem < 1 || reqem > 10) {
//            System.out.println("Yanlış seçim");
//        } else if (reqem == 7) {
//            System.out.println("Təbriklər, şanslı rəqəmi tapdınız!");
//        } else {
//            System.out.println("Bu dəfə şanslı deyilsiniz!");
//        }
//    }
//
//    public static void checkAdmission(int bal) {
//        if (bal >= 0 && bal <= 100) {
//            System.out.println("Qəbul olmadınız.");
//        } else if (bal <= 150) {
//            System.out.println("Ödənişli qəbul.");
//        } else if (bal <= 200) {
//            System.out.println("Dövlət sifarişli qəbul.");
//        } else {
//            System.out.println("Yanlış bal.");
//        }
//    }
//
//    public static void checkWinner(int komanda1Qol, int komanda2Qol) {
//        if (komanda1Qol > komanda2Qol) {
//            System.out.println("Birinci komanda qalibdir.");
//        } else if (komanda2Qol > komanda1Qol) {
//            System.out.println("İkinci komanda qalibdir.");
//        } else {
//            System.out.println("Oyun heç-heçədir.");
//        }
//    }
//
//    public static void checkMovieAccess(int yas, String kateqoriya) {
//        switch (kateqoriya) {
//            case "U":
//                System.out.println("Baxa bilər");
//                break;
//            case "PG":
//                if (yas >= 13) {
//                    System.out.println("Baxa bilər");
//                } else {
//                    System.out.println("Yaş çatımır");
//                }
//                break;
//            case "R":
//                if (yas >= 18) {
//                    System.out.println("Baxa bilər");
//                } else {
//                    System.out.println("Yaş çatımır");
//                }
//                break;
//        }
//    }
//}
