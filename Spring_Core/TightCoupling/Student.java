package TightCoupling;

public class Student {
    JAVA j= new JAVA();
    DSA d= new DSA();
    void Learn()
    {
        System.out.println("Learning is Started........!!");
        j.start();
        d.start();
    }
}
