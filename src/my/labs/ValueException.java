package my.labs;

public class ValueException extends Exception {
    private int intValue;
    private double doubleValue;
    private String strValue;
    private int valueType;

    public ValueException (int intValue, String msg) {
        super(msg);
        this.intValue = intValue;
        valueType = 1;
    }

    public ValueException (double doubleValue, String msg) {
        super(msg);
        this.doubleValue = doubleValue;
        valueType = 2;
    }

    public ValueException (String strValue, String msg) {
        super(msg);
        this.strValue = strValue;
        valueType = 3;
    }
    public String toString() {
        String msg = "";
        switch (valueType) {
            case 1: msg = super.toString() + "\nvalue=" + intValue;
                break;
            case 2: msg = super.toString() + "\nvalue=" + doubleValue;
                break;
            case 3: msg = super.toString() + "\nvalue=" + strValue;
                break;
            default:
                msg = super.toString() + "\nvalue=Object";
        }
        return msg;
    }
}
