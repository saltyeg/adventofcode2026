package solutions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Day00 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("src/inputs/___"));
//        Stream<String> stream = input.lines();
        System.out.println("Hello world!");
    }
}
