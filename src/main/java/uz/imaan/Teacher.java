package uz.imaan;

public class Teacher {
    String firstName;
    String lastName;
    int age;
    String subject;
    int students;
    int classs;

    public void Teacher(String firstName, String lastName){
        this.firstName=firstName;
        this.lastName=lastName;
    }
    public void Teacher(String firstName, String lastName, int age, String subject){
        this.firstName=firstName;
        this.lastName=lastName;
        this.age=age;
        this.subject=subject;
    }
    public void Teacher(String firstName, String lastName, int age, String subject,int students ){
        this.firstName=firstName;
        this.lastName=lastName;
        this.age=age;
        this.subject=subject;
        this.students=students;
    }
    public void Teacher (String firstName, String lastName, int age, String subject, int students , int classs){
        this.firstName=firstName;
        this.lastName=lastName;
        this.age=age;
        this.subject=subject;
        this.students=students;
        this.classs=classs;
    }


}
