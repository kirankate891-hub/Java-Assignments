import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 3, 9, 5, 1};

        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> treeSet = new TreeSet<>();
        for (int x : arr) {
            hashSet.add(x);
            treeSet.add(x);
        }
        System.out.println("HashSet (unique): " + hashSet);
        System.out.println("TreeSet (sorted): " + treeSet);
    }
}
