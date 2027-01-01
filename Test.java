abstract class Test1 {
    abstract void m1();
    abstract void m2();
    abstract void m3();
    void m4(){
        System.out.println("m4 method");
    }
}
abstract class Test2 extends Test1{
    void m1(){
        System.out.println("m1 method");
    }
}
abstract class Test3 extends Test2{
    void m2(){
        System.out.println("m2 method");
    }
}
class Test extends Test3{
    void m3(){
        System.out.println("m3 method");
    }
    public static void main(String args[]){
        Test t = new Test();
        t.m1();
        t.m2();
        t.m3();
        t.m4();
    }
}



