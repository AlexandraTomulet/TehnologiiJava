
package lab3.homework.injection;

import org.springframework.stereotype.Component;

@Component
public class FieldDependency {

    public FieldDependency() {
        System.out.println("FieldDependency created");
    }

    public void show() {
        System.out.println("Field injection works!");
    }
}
