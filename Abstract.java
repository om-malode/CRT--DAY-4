abstract class Test{
    abstract void m1();
    void m4(){
        System.out.println("m4 non-abstract method");
    }
}
class Myjava extends Test {
    void m1(){
        System.out.println("m1 abstract method");
    }
    public static void main(String []args){
        Myjava t = new Myjava();
        t.m1();
        t.m4();
    }

}



