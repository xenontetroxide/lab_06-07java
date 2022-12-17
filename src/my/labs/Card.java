package my.labs;

import java.util.Scanner;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import static java.time.LocalTime.now;

class Card implements Usable {
    protected Counter<Card> id;
    public String question;
    public String answer;
    int box;
    private Date lastChecked;
    private Date lastBoxUpdated;

    static int daysBeforeBoxUpdate = 10;

    public Card(String question, String answer, int box)  {
        id = new Counter<Card>(getClass().getName());
        this.question = question;
        this.answer = answer;
        this.box = box;
        lastChecked = new Date();
        lastBoxUpdated = new Date();
    }

    public void readCard() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите вопрос: ");
        question = scan.nextLine();
        System.out.println("Введите ответ: ");
        answer = scan.nextLine();

        try {
            System.out.println("Введите номер коробки: ");
            int b = Integer.parseInt(scan.nextLine());
            setBox(b);
        }
        catch (ValueException exc) {
            System.err.println(exc);
        }
    }

    public void print() {
        System.out.println(this);
    };

    public void modify(String question, String answer)
    {
        this.question = question;
        this.answer = answer;
    }
    public void modify(String question)
    {
        this.question = question;
    }

    void deleteCard(){
        // created for the compatibility purposes only
    }

    public int getId() {
        return id.getId();
    }
    public String getName() {
        return question;
    }

    public void updateBox(HelperInt newBox) {
        Date now = new Date();
        long lastAccess = now.getTime() - lastChecked.getTime();
        TimeUnit time = TimeUnit.DAYS;
        long lastUpdate = now.getTime() - lastBoxUpdated.getTime();
        int lastAccessDays = (int) time.convert(lastAccess, TimeUnit.MILLISECONDS);
        int lastUpdateDays = (int) time.convert(lastUpdate, TimeUnit.MILLISECONDS);
        if ((lastAccessDays > daysBeforeBoxUpdate) && (lastUpdateDays > daysBeforeBoxUpdate)) {
            lastBoxUpdated = new Date();
            if (box > 0) box--;
        }
        newBox.value = box;
    }

    public int getBox() {
        return box;
    }

    public void setBox(int box) throws ValueException {
        if (box > 0)
            this.box = box;
        else
            //throw new IllegalArgumentException("Ошибочное значение для корзины: " + box);
            throw new ValueException(box, "Ошибочное значение для корзины");
    }

    @Override
    public String toString() {
        return "Card{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", answer='" + answer + '\'' +
                ", box=" + box +
                ", lastChecked=" + lastChecked +
                "}\n";
    }

}
