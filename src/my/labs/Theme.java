package my.labs;

public class Theme extends AbstractDictionaryItem implements Usable {
    private Counter<Theme> id;

    Theme(String name) {
        super(name);
        id = new Counter<Theme>(getClass().getName());
    }

    Theme(AbstractDictionaryItem src) {
        super(src.name);
        id = new Counter<Theme>(getClass().getName());
    }
    public void modify(String newName) {
        if (newName != "")
            this.name = newName;
    }

    public void print() {
        System.out.println(this);
    }

    public int getId() {
        return id.getId();
    }

    @Override
    public String toString() {
        return "Theme {" +
                "#" + id + ": " + name +
                "}\n";
    }
}
