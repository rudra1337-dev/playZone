import java.util.HashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReference {

    public static void main(String[] args){
        System.out.println("Welcom to Method References ...");


        Function<String, Integer> f = Integer::parseInt;
        System.out.println(f.apply("1947"));

        Consumer<String> c = System.out::println;
        c.accept("Hello");

        Function<String, String> fun = String::toLowerCase;
        c.accept(fun.apply("HELLO"));
        

        Supplier<HashMap<Integer, String>> s = HashMap::new;
        HashMap<Integer, String> map = s.get();
    }
}