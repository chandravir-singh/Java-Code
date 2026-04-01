package OOPS_9;

public class OOPS_1 {


    //encapsulation means putting together data members and functions in an entity
    public static class Person{
        int age;
        String name;

        void saysHi(){
            System.out.println(name + " [" + age + "] says Hi");

        }
    }

    public static void main(String[] args) {
        Person p1 = new Person();
        p1.age = 10;
        p1.name = "A";
//        p1.saysHi();

        Person p2 = new Person();
        p2.age = 20;
        p2.name = "B";
//        p2.saysHi();

//        Person p3 = p1;
//        p3.age = 30;
//        p3.saysHi();
//        p1.saysHi();

        p1.saysHi();
        p2.saysHi();
        swap(p1, p2);
        p1.saysHi();
        p2.saysHi();
    }

    public static void swap(Person p1, Person p2){

        //isse change nhi hoga kyuki isme sirf memory/reference change huyi h
        // or ya phir isme sirf stack m change ho rha h
//        Person temp = p1;
//        p1 = p2;
//        p2 = temp;

        //isme change instance m hua h or ya phir isme change heap m hua h
//        int age = p1.age;
//        p1.age = p2.age;
//        p2.age = age;
//
//        String name = p1.name;
//        p1.name = p2.name;
//        p2.name = name;

        p1 = new Person();
        int age = p1.age;
        p1.age = p2.age;
        p2.age = age;

        p2 = new Person();
        String name = p1.name;
        p1.name = p2.name;
        p2.name = name;

    }

}
