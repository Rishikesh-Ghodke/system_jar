import UpperCaseModule.*;

class UpperCaseImpl extends UpperCasePOA {
    public String uppercase_string(String str) {
        return str.toUpperCase();
    }
}