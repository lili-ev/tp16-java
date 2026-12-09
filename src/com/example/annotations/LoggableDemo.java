
package com.example.annotations;

public class LoggableDemo {

    @Loggable
    public void afficherMessage() {
        System.out.println("Bonjour ! La méthode est exécutée.");
    }

    @Loggable(prefix = "TEMPS")
    public void effectuerCalcul() {
        long somme = 0;

        for (int i = 0; i < 1000000; i++) {
            somme += i;
        }

        System.out.println("Résultat du calcul : " + somme);
    }

    public static void main(String[] args) throws Exception {

        LoggableDemo demo = new LoggableDemo();

        AnnotationProcessor processor = new AnnotationProcessor();

        processor.execute(demo, "afficherMessage",
                          new Class<?>[0]);

        System.out.println("----------------------");

        processor.execute(demo, "effectuerCalcul",
                          new Class<?>[0]);
    }
}
