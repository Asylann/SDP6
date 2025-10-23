package Formatters;

import Strategy.TextFormatter;

public class ReverseFormatter implements TextFormatter {
    @Override
    public String format(String text) {
        if (text == null ) {
            return "";
        }
        String result = "";
        for (int i =text.length()-1;i>=0;i--){
            result = result + text.charAt(i);
        }
        return  result;
    }
}
