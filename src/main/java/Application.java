import com.sun.tools.javac.Main;
import io.micronaut.runtime.Micronaut;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Application {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        Micronaut.run(Application.class, args);

    }
}