public class StringHashTable {

    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets;
    private int size;
    private int capacity;

    public StringHashTable() {
        this.capacity = 8;
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    private int hash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = 31 * h + key.charAt(i);
        }
        return Math.floorMod(h, capacity);
    }

    public void put(String key, String value) {
        int index = hash(key);
        Node current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Node newNode = new Node(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        size++;

        if ((double) size / capacity > 0.75) {
            resize();
        }
    }

    public String get(String key) {
        int index = hash(key);
        Node current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(String key) {
        return get(key) != null;
    }

    public boolean remove(String key) {
        int index = hash(key);
        Node current = buckets[index];
        Node prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    private void resize() {
        capacity *= 2;
        Node[] newBuckets = new Node[capacity];

        for (int i = 0; i < buckets.length; i++) {
            Node current = buckets[i];
            while (current != null) {
                Node next = current.next;

                int newIndex = Math.floorMod(hash(current.key), capacity);
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;

                current = next;
            }
        }
        buckets = newBuckets;
    }
}
