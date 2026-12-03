package solutions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class Day02_1 {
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

        char[] letters = input.toCharArray();
        String rainbow = "roygbv";
        char current = 'r';
        int totalDist = 0;
        for (char target : letters) {
            int currentIndex = rainbow.indexOf(current);
            int targetIndex = rainbow.indexOf(target);
            int distance = Math.floorMod(targetIndex-currentIndex, rainbow.length());
            if (distance == 0) distance = 6;
            System.out.println(distance);
            totalDist += distance;
            
            current = target;
        }
        System.out.println("Total: " + totalDist);
        

    }
}
