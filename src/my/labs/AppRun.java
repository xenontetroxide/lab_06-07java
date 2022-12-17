package my.labs;

import java.util.HashSet;

public class AppRun {
    public static void main(String[] args) throws CloneNotSupportedException {
        var items = new HashSet<AbstractDictionaryItem>();
        Theme th = new Theme("New theme");
        User u = new User("New User");
        items.add(th);
        items.add(u);
        // вызов метода невиртуального базового класса, вызывающего виртуальный метод
        for (var i : items) {
            i.getInfo();
        }

        CardList clist = new CardList();

        for (int i = 0; i < 3; i++) {
            Card obj = new Card("question #" + i + 1, "answer #" + i + 1, 11);
            clist.addCard(obj);
        }

        // sort cardlist by name in descending order
        System.out.println("\n--- sort cardlist by name in descending order ---\n");
        clist.sortcards(CardsComparator.cardCompareByNameRev);
        System.out.println(clist);
        CardList clist2 = (CardList)clist.clone();
        Card value = clist2.findCard(2);
        if (value != null) {
            value.question = "--";
        }

        // sort list by id in ascending order
        System.out.println("\n--- sort cardlist by id in ascending order ---\n");
        clist2.sortcards(CardsComparator.cardCompareById);
        System.out.println(clist2);
        System.out.println(clist);

        // searching for card by it's id
        System.out.println("\n--- searching for card by it's id ---\n");
        value = clist.findCard(3);
        if (value != null) {
            value.print();
        }

        CardCollection col = new CardCollection(clist, u, th, u, false);
        col.print();
        clist.clear();
    }
}