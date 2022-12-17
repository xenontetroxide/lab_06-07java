package my.labs;

public abstract class AbstractDictionaryItem {
    String name;
    public AbstractDictionaryItem() { name = ""; }
    public AbstractDictionaryItem(String itemName) {
        name = itemName;
    }

    String getName() {
        return name;
    }
    void modify(String itemName) {
        name = itemName;
    }
    void print() {

    }
    int getId() { return 0;  };

    void getInfo() { print(); }

    @Override
    public String toString() {
        return "AbstractDictionaryItem{" +
                "name='" + name + '\'' +
                '}';
    }
}
