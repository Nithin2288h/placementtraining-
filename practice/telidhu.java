package practice;

public class telidhu {
    class A {
        int def1;
        private int pri1;
        protected int pro1;
        public int pub1;

        void display(){
            System.out.println("From Class A :");
            System.out.println("Default : " + def1);
            System.out.println("private : " + pri1);
            System.out.println("protected : " + pro1);
            System.out.println("public : " + pub1);
        }
    }
}
