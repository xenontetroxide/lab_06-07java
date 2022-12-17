package my.labs;

class CardCollection {
    CardList cards;
    User author;
    Theme theme;
    User sharedWith;
    private boolean archived;

    CardCollection (CardList cards, User author, Theme theme, User sharedWith, boolean archived)
    {
        this.cards = cards;
        this.author = author;
        this.theme = theme;
        this.sharedWith = sharedWith;
        this.archived = archived;
    }

    void print() {
        System.out.println("Коллекция:\n" +
                "\tАвтор:");
        author.print();
        System.out.println("\tИмеет доступ:");
        sharedWith.print();
        System.out.println("\tКарточки:");
        cards.printCardList();
    }

    void modify(User shared_with, Theme theme, boolean archived) {
        this.theme = theme;
        this.sharedWith = shared_with;
        this.archived = archived;
    }

    void delete() {
        // created for the compatibility purposes only
    }

    protected boolean isArchived() {
        return archived;
    }

    void setArchived(boolean archived) {
        this.archived = archived;
    }

    @Override
    public String toString() {
        return
                "Коллекция: {\n"
                        + "Автор: " + author
                        + "Имеет доступ: " + sharedWith
                        + "Тема: " + theme
                        + "Карточки {\n"
                        + cards
                        + "}\n"
                        + "}\n";
    }
};

