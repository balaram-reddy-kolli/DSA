import java.util.*;
public class Main {
    public static void main(String[] args) {
        HashSet<int[]> h = new HashSet<>();
        h.add(new int[]{1,2});
        int[] a={1,2};
        System.out.println(h.contains(a));

    }
}