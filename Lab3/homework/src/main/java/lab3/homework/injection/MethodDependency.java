
package lab3.homework.injection;

import org.springframework.stereotype.Component;

@Component
public class MethodDependency {

    public void show() {
        System.out.println("Method injection works!");
    }
}
