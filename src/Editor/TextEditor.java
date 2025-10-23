package Editor;

import Strategy.TextFormatter;

public class TextEditor {
    private TextFormatter textFormatter;

    public TextEditor(TextFormatter textFormatter) {
        this.textFormatter = textFormatter;
    }

    public void switchTextFormatter(TextFormatter NewtextFormatter) {
        this.textFormatter = NewtextFormatter;
    }

    public String publish(String text) {
        return textFormatter.format(text);
    }
}
