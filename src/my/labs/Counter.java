package my.labs;

import java.util.HashMap;

public class Counter<T> {
    protected int id;
    private static final HashMap<String, Integer> maxIds = new HashMap<String, Integer>();
    protected int nextId(String className) {
        if (!maxIds.containsKey(className)) {
            maxIds.put(className, 0);
        }
        var maxId = maxIds.get(className);
        maxId++;
        maxIds.put(className, maxId);
        return maxId;
    }
    public Counter(String className) {
        id = nextId(className);
    }
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.valueOf(getId());
    }
};
