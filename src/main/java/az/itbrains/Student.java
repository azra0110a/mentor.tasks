package az.itbrains;

public class Student extends UniveristyMember {
    String groupName;
    int grade;

    public Student(String name, String surname, int id, String groupName, int grade) {
        super(name, surname, id);
        this.groupName = groupName;
        this.grade = grade;
    }
    @Override
    public void showInfo() {
        System.out.println();
    }

    @Override
    public void showTeachInfo() {

    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}
