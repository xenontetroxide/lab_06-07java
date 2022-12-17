package my.labs;

public class User extends AbstractDictionaryItem implements Usable {
    private Counter<User> id;
    User(String name) {
        super(name);
        id = new Counter<User>(getClass().getName());
    }
    public void modify(String newName) {
        this.name = newName;
    }

    public void print() {
        System.out.println("Информация о пользователе:\n\t"+"Имя пользователя: " + name);
    }

    public int getId() {
        return id.getId();
    }

    @Override
    public String toString() {
        return "User {" +
                "#" + id + ": " + name +
                "}\n";
    }
}
