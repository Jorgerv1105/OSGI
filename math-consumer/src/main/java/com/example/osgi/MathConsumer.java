package com.example.osgi;

import com.example.osgi.service.MathService;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component
public class MathConsumer {

    private MathService mathService;

    @Reference
    public void setMathService(MathService mathService) {
        this.mathService = mathService;
        System.out.println("MathConsumer listo: resultado de 5 + 3 = " + this.mathService.add(5, 3));
    }

}
