package solutions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Day03_1 {
    
    public static void main(String[] args) throws IOException {
        char[][] grid = Files.readString(Path.of("src/inputs/day03.txt")).lines().map(String::toCharArray).toArray(char[][]::new);
        System.out.println(Arrays.deepToString(grid));
        int squares = 0;
        for (int x0 = 0; x0 < grid[0].length - 1; x0++) {
            for (int y0 = 0; y0 < grid.length - 1; y0++) {
                for (int x1 = x0 + 1; x1 < grid[0].length; x1++) {
                    for (int y1 = y0 + 1; y1 < grid.length; y1++) {
                        char UL = grid[y0][x0];
                        char UR = grid[y0][x1];
                        char DL = grid[y1][x0];
                        char DR = grid[y1][x1];
                        if (
                                UL == '#' &&
                                UR == '#' &&
                                DL == '#' &&
                                DR == '#' &&
                                x1-x0 == y1-y0
                        ) {
                            squares++;
                            System.out.println("Square at: " + x0 + " " + y0 + " " + x1 + " " + y1 + " ");
                        }
                    }
                }
            }
        }
        System.out.println(squares);
    }
}
