public class HashTable<V> {
    private static final Object BRIDGE = new String("[BRIDGE]".toCharArray());
    private int size;
    private int capacity;
    private String[] keys;
    private V[] values;

    public HashTable() {
        this.size = 0;
        this.capacity = 4;
        this.keys = new String[4];
        this.values = (V[]) new Object[4];
    }

    private int findKeyIndex(String k) {
        if (k == null) {
            throw new NullPointerException("findKeyIndex(String k): key is null");
        }

        int startIndex = getHashIndex(k);
        int probed = 0;

        while (probed < capacity) {
            if (keys[startIndex] == null) {
                return -1;
            }

            if (keys[startIndex] != BRIDGE && keys[startIndex].equals(k)) {
                return startIndex;
            }

            startIndex = (startIndex + 1) % capacity;
            probed++;
        }

        return -1;
    }

    public int getHashIndex(String k) {
        if (k == null) {
            throw new NullPointerException("getHashIndex(String k): key is null");
        }

        int hashValue = 0;
        for (int i = 0; i < k.length(); i++) {
            hashValue = 31 * hashValue + k.charAt(i);
        }

        return (hashValue & 0x7fffffff) % capacity;
    }

    public V lookup(String k) {
        if (k == null) {
            throw new NullPointerException("lookup(String key): key is null");
        }

        int idx = findKeyIndex(k);
        return (idx == -1) ? null : values[idx];
    }

    public int insert(String k, V v) {
        if (k == null) {
            throw new NullPointerException("insert(String k, V v): k is null");
        }
        if (v == null) {
            throw new NullPointerException("insert(String k, V v): v is null");
        }

        int existing = findKeyIndex(k);
        if (existing != -1) {
            values[existing] = v;
            return existing;
        }

        if (!rehashcheck && ((float) (size + 1) / capacity) >= 0.55f) {
            sizeUp();
        }

        int probe = getHashIndex(k);
        for (int probed = 0; probed < capacity; probed++) {
            if (keys[probe] == null || keys[probe] == BRIDGE) {
                keys[probe] = k;
                values[probe] = v;
                size++;
                return probe;
            }
            probe = (probe + 1) % capacity;
        }

        sizeUp();
        return insert(k, v);
    }

    private boolean rehashcheck = false;

    public void sizeUp() {
        String[] holdKeys = keys;
        V[] holdValues = values;

        capacity = capacity * 2;
        keys = new String[capacity];
        values = (V[]) new Object[capacity];
        size = 0;

        rehashcheck = true;
        for (int i = 0; i < holdKeys.length; i++) {
            if (holdKeys[i] != null && holdKeys[i] != BRIDGE) {
                insert(holdKeys[i], holdValues[i]);
            }
        }
        rehashcheck = false;
    }

    public void sizeDown() {
        String[] holdKeys = keys;
        V[] holdValues = values;

        int newCapacity = capacity / 2;
        if (newCapacity < 4) {
            newCapacity = 4;
        }
        if (newCapacity == capacity) {
            return;
        }

        capacity = newCapacity;
        keys = new String[capacity];
        values = (V[]) new Object[capacity];
        size = 0;

        rehashcheck = true;
        for (int i = 0; i < holdKeys.length; i++) {
            if (holdKeys[i] != null && holdKeys[i] != BRIDGE) {
                insert(holdKeys[i], holdValues[i]);
            }
        }
        rehashcheck = false;
    }

    public int delete(String k) {
        if (k == null) {
            throw new NullPointerException("delete(String k): key is null");
        }

        int idx = findKeyIndex(k);
        if (idx == -1) {
            return -1;
        }

        keys[idx] = (String) BRIDGE;
        values[idx] = null;
        size--;

        if (!rehashcheck && capacity > 4 && ((float) size / capacity) <= 0.3f) {
            sizeDown();
        }

        return idx;
    }

    public String[] getValidKeys() {
        String[] validKeys = new String[size];
        int j = 0;

        for (int i = 0; i < capacity; i++) {
            if (keys[i] != null && keys[i] != BRIDGE) {
                validKeys[j++] = keys[i];
            }
        }

        return validKeys;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("printing the hash table ...\n==================\n");
        for (int i = 0; i < capacity; i++) {
            sb.append("index:\t").append(i)
                    .append(",\tkey:\t").append(keys[i])
                    .append(",\tdata:\t").append(String.valueOf(values[i])).append("\n");
        }
        return sb.toString();
    }

    public int getSize() { return size; }
    public int getCapacity() { return capacity; }

    public String[] getKeyArray() {
        String[] keyCopy = new String[capacity];
        for (int i = 0; i < capacity; i++) {
            keyCopy[i] = keys[i];
        }
        return keyCopy;
    }

    public V[] getDataArray() {
        V[] valueCopy = (V[]) new Object[capacity];
        for (int i = 0; i < capacity; i++) {
            valueCopy[i] = values[i];
        }
        return valueCopy;
    }
}