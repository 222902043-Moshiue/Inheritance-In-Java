
class Person{
    String name;
    int age;

    void printInfo1(){
        System.out.println("Name :"+name);
        System.out.println("Age :"+age);
    }
}
class Teacher extends Person {

    String qualification;
    void printInfo_2(){ 
         printInfo1();
         System.out.println("Qualification :"+qualification);
    }
}
public class Inheritance{
    public static void main(String[] args) {

        Teacher t1=new Teacher();
        t1.name="Sulaiman Mia";
        t1.age=35;
        t1.qualification="MSC in CSE";
        t1.printInfo_2();

        Teacher t2=new Teacher();
        t2.name="Mamun Mia";
        t2.age=40;
        t2.qualification="MSC in CSE";
        t2.printInfo_2();
    }
}