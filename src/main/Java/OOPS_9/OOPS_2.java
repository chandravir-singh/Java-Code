package OOPS_9;

public class OOPS_2 {

    //constructor and this

    public static class Prsn{
        int age;
        String name;

        void saysHi(){
            System.out.println(name + "["+age+"]");
        }

        //if we forget, java provides our class a default constructor
        //constructor means vo function hota h jo tb call hota h jb class ka object bn rha hota h
        Prsn(){
            //constructor
        }

        //parameterized constructor
        Prsn(int age, String name){
            this.age = age;
            this.name = name;

        }

    }

    public static void main(String[] args) {
        Prsn p1 = new Prsn();
        p1.age = 10;
        p1.name = "A";
        p1.saysHi();

        Prsn p2 = new Prsn(45, "C");
        p2.saysHi();
    }
}
