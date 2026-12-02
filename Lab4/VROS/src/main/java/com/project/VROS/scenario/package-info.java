@org.springframework.modulith.ApplicationModule(
        allowedDependencies = {
                "fleet",
                "fleet::api",
                "delivery",
                "delivery::api",
                "exception"
        }
)
package com.project.VROS.scenario;