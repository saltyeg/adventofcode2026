package solutions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

class Day01_2 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("src/inputs/day01.txt"));
        ArrayList<Integer> numbers = input.lines().map(Integer::parseInt).collect(Collectors.toCollection(ArrayList::new));
        HashMap<Integer, Integer> nums = new HashMap<>();
        System.out.println("Hello world!");
        for (Integer num : numbers) {
            if (nums.containsKey(num)) {
                nums.replace(num, nums.get(num)+1);
            }
            else {
                nums.put(num, 1);
            }
        }
        int total = 
        nums.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .peek(System.out::println)
                .reduce(1, (a,b) -> a*b);

        




        System.out.println("nums: " + nums);
        System.out.println("total:" + total);

    }
}
