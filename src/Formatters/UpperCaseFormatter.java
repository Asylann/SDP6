package Formatters;

import Strategy.TextFormatter;

public class UpperCaseFormatter implements TextFormatter {

    @Override
    public String format(String text) {
        if (text == null) {
            return "";
        }
        return text.toUpperCase();
    }
}
