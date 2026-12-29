package az.itbrains;

public class Teacher extends UniveristyMember{
    String subject;
    double salary;

    public Teacher(String name, String surname, int id, String subject, double salary) {
        super(name, surname, id);
        this.subject = subject;
        this.salary=salary;
    }
    @Override
    public void showInfo() {
        System.out.println();
    }

    @Override
    public void showTeachInfo() {

    }


    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
