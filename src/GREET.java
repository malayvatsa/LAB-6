import java.util.Scanner;

interface Greeting {
    void sayHello();
}

class greetDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();

        Greeting g = new Greeting() {
            public void sayHello() {
                System.out.println("Hello " + name + ", Welcome!");
            }
        };

        g.sayHello();
    }
}