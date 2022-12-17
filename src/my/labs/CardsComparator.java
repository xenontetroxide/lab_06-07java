package my.labs;

import java.util.Comparator;

public class CardsComparator {
    public static Comparator<Card> cardCompareById = Comparator.comparing(Card::getId);

    public static Comparator<Card> cardCompareByIdRev = Comparator.comparing(Card::getId).reversed();

    public static Comparator<Card> cardCompareByBox = Comparator.comparing(Card::getBox);

    public static Comparator<Card> cardCompareByBoxRev = Comparator.comparing(Card::getBox).reversed();

    public static Comparator<Card> cardCompareByName = Comparator.comparing(Card::getName);

    public static Comparator<Card> cardCompareByNameRev = Comparator.comparing(Card::getName).reversed();
}
