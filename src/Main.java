import Editor.TextEditor;
import Formatters.LowerCaseFormatter;
import Formatters.ReplaceFormatter;
import Formatters.ReverseFormatter;
import Formatters.UpperCaseFormatter;

public class Main {
    public static void main(String[] args) {
        UpperCaseFormatter upperCaseFormatter = new UpperCaseFormatter();
        LowerCaseFormatter lowerCaseFormatter = new LowerCaseFormatter();
        ReverseFormatter reverseFormatter = new ReverseFormatter();
        ReplaceFormatter replaceFormatter = new ReplaceFormatter('K','G');

        TextEditor editor = new TextEditor(upperCaseFormatter);

        System.out.println(editor.publish("let's goooooo!"));

        editor.switchTextFormatter(lowerCaseFormatter);

        System.out.println(editor.publish("IT IS ALL MUST BE LOWERCASE!"));

        editor.switchTextFormatter(reverseFormatter);

        System.out.println(editor.publish("KAZAK ANA banana!"));

        editor.switchTextFormatter(replaceFormatter);

        System.out.println(editor.publish("AlKAAAAA! ALKA ALGA"));
    }
}
