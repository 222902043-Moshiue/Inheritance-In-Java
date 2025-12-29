class Person {
    String name;
    int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println();
    }
}

class Teacher extends Person {
    String qualification;

    Teacher(String n, int a, String q) {
        super(n, a); // calls Person constructor
        qualification = q;
    }
    
    @Override
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Qualification: " + qualification);
        System.out.println();
    }
}

public class MethodOverRiding {
    public static void main(String[] args) {
        Person t1=new Person("Moshiur",30);
        t1.display();

        Teacher p1 = new Teacher("JIBON", 25, "CSE");
        p1.display();

        Teacher p2 = new Teacher("Jannat", 24, "Medical Technologist");
        p2.display();
    }
}
