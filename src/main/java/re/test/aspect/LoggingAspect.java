package re.test.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before(
            "execution(* com.example.medication.service.impl.MedicationServiceImpl.create(..)) || " +
                    "execution(* com.example.medication.service.impl.MedicationServiceImpl.update(..)) || " +
                    "execution(* com.example.medication.service.impl.MedicationServiceImpl.patch(..))"
    )
    public void logMethod(JoinPoint joinPoint) {

        System.out.println(
                "Method called: " +
                        joinPoint.getSignature().getName()
        );
    }
}