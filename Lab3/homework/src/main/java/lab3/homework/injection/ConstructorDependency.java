
package lab3.homework.injection;

import org.springframework.stereotype.Component;

@Component
public class ConstructorDependency {

    public ConstructorDependency() {
        System.out.println("1. ConstructorDependency created");
    }

    public void show() {
        System.out.println("Constructor injection works!");
    }
}
