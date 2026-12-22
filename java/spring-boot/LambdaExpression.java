@FunctionalInterface
public interface Operation {
    int execute(int a, int b);
}

public class LambdaExpression {

    public static void main(String[] args){
        System.out.println("Welcome to Lambda Expressions...");

        Operation add = (a, b) -> a+b;
        Operation substract = (a, b) -> a-b;
        Operation multiply = (a, b) -> a*b;
        Operation divide = (a, b) -> a/b;

        System.out.println(add.execute(2, 2));
        System.out.println(substract.execute(2, 2));
        System.out.println(multiply.execute(2, 2));
        System.out.println(divide.execute(2, 2));
    }
}