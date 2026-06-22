package uz.imaan;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal an = new Cat ();
        an.animal("Mushuk");
        an.eat("gosht");
        an.sleep(4);
        an.fly(" yoq");
        System.out.println("======================");

        Animal al = new Dog();
        al.animal("Kuchuk");
        al.eat("gosht");
        al.sleep(7);
        al.fly("yoq");
        System.out.println("========================");

        Animal ai = new Kaptar();
        ai.animal("Kaptar");
        ai.eat("don");
        ai.sleep(5);
        ai.fly(" ha ");






    }
}