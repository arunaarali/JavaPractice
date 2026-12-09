package javapractice2026;


interface Printable{
    void print();
}

interface Showable extends Printable{
    void show();
}

class Test implements Showable{
    public void show() {
        System.out.println("Show");
    }

    public void print() {
        System.out.println("Print");

    }
}


public class InterafacePractice{
public static void main(String[] args){
    Test t = new Test();
    t.print();
    t.show();
    }
}


