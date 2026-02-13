class Test {
    static int x = 10;

    static void m1() {
        System.out.println(x);
    }

    void m2() {
        System.out.println(x);
    }

    public static void main(String[] args){
        m1();
        new Test().m2();
    }
}


