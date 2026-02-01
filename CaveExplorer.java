import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CaveExplorer {

    private char[][] cave;
    private int rows, cols;
    private int sr, sc;
    private String path = "";

    public CaveExplorer() {
        String[] layout = {
                "RRRRRR",
                "R..SRR",
                "R.RRRR",
                "R.MRRR",
                "RRRRRR"
        };

        rows = layout.length;
        cols = layout[0].length();
        cave = new char[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cave[r][c] = layout[r].charAt(c);
                if (cave[r][c] == 'S') {
                    sr = r;
                    sc = c;
                }
            }
        }
    }

    public CaveExplorer(String file) {
        try (Scanner scn = new Scanner(new File(file))) {
            rows = scn.nextInt();
            cols = scn.nextInt();
            scn.nextLine();
            cave = new char[rows][cols];

            for (int r = 0; r < rows; r++) {
                String line = scn.nextLine();
                for (int c = 0; c < cols; c++) {
                    cave[r][c] = line.charAt(c);
                    if (cave[r][c] == 'S') {
                        sr = r;
                        sc = c;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("File not found");
        }
    }

    public String toString() {
        String s = "";
        for (int r = 0; r < rows; r++) {
            s += new String(cave[r]) + "\n";
        }
        return s;
    }

    public boolean solve() {
        path = "";
        return dfs(sr, sc);
    }

    public String getPath() {
        return path;
    }

    private boolean dfs(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) return false;
        if (cave[r][c] == 'R' || cave[r][c] == 'x') return false;
        if (cave[r][c] == 'M') return true;

        if (cave[r][c] == '.') cave[r][c] = 'x';

        if (dfs(r, c - 1)) { path = "w" + path; return true; }
        if (dfs(r, c + 1)) { path = "e" + path; return true; }
        if (dfs(r - 1, c)) { path = "n" + path; return true; }
        if (dfs(r + 1, c)) { path = "s" + path; return true; }

        return false;
    }

    public static void main(String[] args) {
        CaveExplorer c1 = new CaveExplorer();
        System.out.println(c1);
        System.out.println("Solved: " + c1.solve());
        System.out.println("Path: " + c1.getPath());
        System.out.println(c1);

        CaveExplorer c2 = new CaveExplorer("cave2.txt");
        System.out.println(c2);
        System.out.println("Solved: " + c2.solve());
        System.out.println("Path: " + c2.getPath());
        System.out.println(c2);
    }
}