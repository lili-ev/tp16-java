
package com.example.annotations;

import java.lang.reflect.Method;

public class LoggerProxy {

    public Object invoke(Object target, Method method, Object... args)
            throws Exception {

        Loggable loggable = method.getAnnotation(Loggable.class);

        if (loggable != null) {

            long debut = System.currentTimeMillis();

            System.out.println("[" + loggable.prefix()
                    + "] Heure d'appel : " + new java.util.Date());

            Object resultat = method.invoke(target, args);

            long fin = System.currentTimeMillis();

            System.out.println("[" + loggable.prefix()
                    + "] Durée d'exécution : " + (fin - debut) + " ms");

            return resultat;
        }

        return method.invoke(target, args);
    }
}
