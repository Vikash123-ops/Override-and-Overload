class student{
    int id;
    String name;
    float stipend;
    student(){}
    student(int id, String name){
        this.id=id;
        this.name=name;
    }
    student(int id, String name, float stipend){
        this.id=id;
        this.name=name;
        this.stipend=stipend;
    }
    void displayDetails(){
        System.out.println(this.id+" "+this.name+" "+this.stipend);
    }
}
public class StudentDetails{
    public static void main(String[] args) {
        student s1=new student();
        student s2=new student(25,"Vikash");
        student s3=new student(54, "Aparna", 5000);
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}