package my.labs;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

class CardList implements Cloneable {
    Counter<CardList> id;
    protected LinkedList<Card> cards;
    private int index;

    public Card card(int index) {
        return cards.get(index);
    }

    public CardList() {
        id = new Counter<CardList>(getClass().getName());
        cards = new LinkedList<Card>();
    }

    public void printCardList() {
        System.out.println("Список карточек:");
        for (Card v: cards) {
            v.print();
        }
    }

    public void addCard(Card card)  {
        cards.addLast(card);
    }

    public boolean deleteCard(int cardCode) {
        for (Card v:cards)
            if (v.getId() == cardCode) {
                cards.remove(v);
                return true;
            }
        return false;
    }

    protected LinkedList<Card> getCards() {
        return cards;
    }

    protected int getIndex() {
        return index;
    }

    private void setIndex(int index) {
        this.index = index;
    }

    // передача 2D массива
    public void addCards(Card[][] a2d, int rows, int cols ) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) {
                this.addCard(a2d[i][j]);
            }
    }

    @Override
    public String toString() {
        String r = "Список карточек #" + id + " {\n";
        for (Card c:cards) {
            r += c;
        }
        r += "}\n";
        return r;
    }

    void print() {
        System.out.print(this);
    }
    public void sortcards(Comparator<Card> f) {
        cards.sort(f);
    }
    public Card findCard(int id) {
        Iterator<Card> iterator = cards.iterator();
        while (iterator.hasNext()) {
            Card c = iterator.next();
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    public void clear(){
        cards.clear();
    }

    /* shallow copy clone method */
  /* @Override
  protected Object clone() throws CloneNotSupportedException {
    CardList newObj = (CardList) super.clone();
    return newObj;
  } */

    /* deep copy clone method */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        CardList newObj = (CardList) super.clone();
        newObj.id = new Counter<CardList>(getClass().getName());
        newObj.cards = new LinkedList<Card>();
        for (Card c: cards)
            newObj.cards.add(c);
        return newObj;
    }
}
