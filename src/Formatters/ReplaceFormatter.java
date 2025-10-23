package Formatters;

import Strategy.TextFormatter;

public class ReplaceFormatter implements TextFormatter {
    private char replacedWord;
    private char pastedWord;


    public ReplaceFormatter(char replacedWord, char pastedWord) {
        this.replacedWord = replacedWord;
        this.pastedWord = pastedWord;
    }

    @Override
    public String format(String text) {
        String result = "";
        for (int i=0;i<text.length();i++){
            if (text.charAt(i)==this.replacedWord) {
                result += this.pastedWord;
                continue;
            }
            result += text.charAt(i);
        }
        return result;
    }
}
