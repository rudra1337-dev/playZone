import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class StreanAPI {

    public static void main(String[] args){
        System.out.println("Welcome to Stream API");

        List<Integer> numbers = List.of(5, 10, 15, 20, 25, 30, 35, 40);

        List<Integer> nums = numbers.stream()
            .filter(num -> num>15)
            .map(num -> num/2)
            .distinct()
            .sorted((a, b) -> Integer.compare(b, a))
            .toList();

        Consumer<List<Integer>> printList = list -> {for(int num : list) System.out.print(num);};

        printList.accept(nums);

        List<Integer> nums1 = List.of(2, 3, 4, 5);

        System.out.println("Product :- "+nums1.stream().reduce(1, (a, b) -> a*b));
        System.out.println("Maxc num :- "+nums1.stream().reduce(Integer.MIN_VALUE, (a, b) -> Math.max(a, b)));


        List<Integer> nums2 = List.of(10, 20, 30, 40, 50);

        System.out.println("Numbers > 20 :- "+nums2.stream().filter(num -> num > 20).count());
        System.out.println("Minimum num :- "+nums2.stream().min((a, b) -> Integer.compare(a, b)));
        System.out.println("Are all > 5 :- "+nums2.stream().noneMatch(num -> num<5));
        System.out.println("Divisible by 7 :- "+nums2.stream().filter(num -> num%7==0).findAny().orElse(-1));
        System.out.println("First > 25 num :- "+nums2.stream().filter(num -> num>25).findFirst().orElse(-1));



        List<String> names = List.of(
            "Rudra", "Rahul", "Tony", "Rudra",
            "Steve", "Tony", "Peter"
        );

        System.out.println(names.stream().filter(name -> name.length()>4).collect(Collectors.toList()));
        System.out.println(names.stream().collect(Collectors.toSet()));

        List<String> names1 = List.of("Rudra", "Rahul", "Tony", "Steve");
        System.out.println(names1.stream().collect(Collectors.toMap(name -> name, name -> name.length(), (e, r) -> e)));
        System.out.println(names1.stream().collect(Collectors.groupingBy(name -> name.length())));

        List<Integer> marks = List.of(35, 80, 45, 90, 25, 70, 55);
        System.out.println(marks.stream().collect(Collectors.partitioningBy(mark -> mark>=50)));

        List<String> technologies = List.of(
            "Java", "Spring Boot", "MySQL", "Docker"
        );
        System.out.println(technologies.stream().collect(Collectors.joining("|", "[", "]")));
        
    }
}