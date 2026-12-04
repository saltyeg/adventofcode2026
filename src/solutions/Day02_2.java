package solutions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

class Day02_2 {
    private static int distance(char a, char b) {
        String rainbow = "roygbv";
        int currentIndex = rainbow.indexOf(a);
        int targetIndex = rainbow.indexOf(b);
        int distance = Math.floorMod(targetIndex-currentIndex, rainbow.length());
        if (distance == 0) distance = 6;
        return distance;
    }
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("src/inputs/day02.txt"));
//        Stream<String> stream = input.lines();
        // roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
        //current color = r
        // target = g
        // indexoftarget = 3
        // indexofcurrent = 0
        // dist = 3-0
        
        //current = g
        //target = r
        //indexoftarget = 0
        //indexofcurrent = 3
        // Math.floorMod(indexOfTarget-indexOfCurrent, 7)
        List<String> letters = Arrays.stream(input.split("")).toList();
        List<Character> order = List.of('r', 'v', 'b', 'g', 'y', 'o');
        List<String> lettersSorted = new ArrayList<>();
        String rainbow = "roygbv";
        for (Character c : order) {
            for (String letter : letters) {
                if (letter.equals(c+"")) lettersSorted.add(letter);
            }
        }
        char current = 'r';
        int totalDist = 0;
        for (String target : lettersSorted) {
            int distance = distance(current, target.charAt(0));
            System.out.println(distance);
            totalDist += distance;
            
            current = target.charAt(0);
        }
        System.out.println("Total: " + totalDist);
        

    }
}
