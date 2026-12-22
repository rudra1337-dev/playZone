import java.util.function.*;

public class FunctionalInterface{

    public static void main(String[] args) {
        System.out.println("Welcome to functional interfaces...");

        Predicate<Integer> isEven = num -> num%2 == 0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(9));

        Function<String, Integer> getLength = (str) -> str.length();
        System.out.println(getLength.apply("Rudra"));


        Consumer<String> greetConsumer = (userName) -> System.out.println("Welcome "+userName);
        greetConsumer.accept("Tony");

        Supplier<String> generateUserName = () -> String.valueOf(Math.random());
        System.out.println(generateUserName.get());
        System.out.println(generateUserName.get());
        System.out.println(generateUserName.get());
    }
}
