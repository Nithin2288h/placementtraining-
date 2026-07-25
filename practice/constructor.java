package practice;

public class constructor {
    static class Emp {
        public Emp(){
            System.out.println("From default  constructor");
        }
        public Emp(String Ename){
            System.out.println("from parametersised constructor" +  Ename);
        }
    }
    class Main{
        public static void main(String[] args){
            Emp e = new Emp();
            e = new Emp("Bunny");
        }
    }
}
