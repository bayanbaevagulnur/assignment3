public class Main {
    public static void main(String[] args) {
        System.out.println("Part 1: HashTable Test");
        int M = 11;
        MyHashTable<MyTestingClass, Integer> table = new MyHashTable<>(M);
        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(i, "name" + i);
            table.put(key, i);
        }
        System.out.println("Inserted 10000 elements.");

        MyTestingClass testKey = new MyTestingClass(500, "name500");
        System.out.println("Get key 500: " + table.get(testKey));

        System.out.println("Contains value 9999; " + table.contains(9999));

        System.out.println("Remove key 500: " + table.remove(testKey));
        System.out.println("Get after remove: " + table.get(testKey));

        System.out.println("\nBucket distribution:");
        int[] buckets = new int[M];
        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(i, "name" + i);
            int index = Math.abs(key.hashCode()) % M;
            buckets[index]++;
        }
        for (int i = 0; i < M; i++) {
            System.out.println("Bucket" + i + ": " + buckets[i]);
        }

        System.out.println("\n= Part2: BST Test =");
        BST<Integer, String> tree = new BST<>();
        tree.put(2, "Almaty");
        tree.put(1, "Astana");
        tree.put(9, "Karaganda");
        tree.put(6, "Atyrau");
        tree.put(20, "Ulytau");
        tree.put(11, "Kyzylorda");
        tree.put(4, "Aktobe");

        System.out.println("Get key 4: " + tree.get(4));
        tree.delete(11);
        System.out.println("Deleted key 11");
        System.out.println("Tree size: " + tree.size());
        System.out.println("\nIn-order traversal:");
        for (BST<Integer, String>.Entry elem : tree.iterator()) {
            System.out.println("key = " + elem.getKey() + ", value = " + elem.getValue());
        }
        System.out.println("\n= Done =");
    }
}