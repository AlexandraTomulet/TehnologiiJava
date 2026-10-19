
package lab3.homework.injection;

import org.springframework.stereotype.Component;

@Component
public class SetterDependency {

    public void show() {
        System.out.println("Setter injection works!");
    }
}
