
package lab3.homework.injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InjectionDemo {

    private final ConstructorDependency constructorDependency;

    @Autowired
    private FieldDependency fieldDependency;

    private SetterDependency setterDependency;
    private MethodDependency methodDependency;

    public InjectionDemo(ConstructorDependency constructorDependency) {
        System.out.println("1. Constructor injection started");

        this.constructorDependency = constructorDependency;

        System.out.println("2. Constructor injection completed");
    }

    @Autowired
    public void setSetterDependency(SetterDependency setterDependency) {
        this.setterDependency = setterDependency;

        System.out.println(
                "4. Setter injection completed. Field injected: "
                        + (fieldDependency != null)
        );
    }

    @Autowired
    public void configureMethod(MethodDependency methodDependency) {
        this.methodDependency = methodDependency;

        System.out.println(
                "5. Method injection completed. Field injected: "
                        + (fieldDependency != null)
        );
    }

    public void runDemo() {
        System.out.println("\n--- Dependency Injection Demo ---");

        constructorDependency.show();
        fieldDependency.show();
        setterDependency.show();
        methodDependency.show();

        System.out.println("\n--- Injection Verification ---");
        System.out.println("Constructor dependency: "
                + (constructorDependency != null));
        System.out.println("Field dependency: "
                + (fieldDependency != null));
        System.out.println("Setter dependency: "
                + (setterDependency != null));
        System.out.println("Method dependency: "
                + (methodDependency != null));
    }
}
