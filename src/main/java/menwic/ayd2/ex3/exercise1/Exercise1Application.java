package menwic.ayd2.ex3.exercise1;

public class Exercise1Application {

    public static void main(String[] args) {
        GreetingInterpolator greetingInterpolator = new GreetingInterpolator();
        String name = args.length > 0 ? args[0] : null;
        System.out.println(greetingInterpolator.greet(name));
    }
}
