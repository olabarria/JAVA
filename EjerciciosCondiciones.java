package Practica1;

public class EjerciciosCondiciones {
    // ESTE MÉTODO NI TOCAR
    public static void main(String[] args) throws Exception {
        // Si no queréis que se ejecute un método (ejercicio) en concreto comentadlo usando la barra de comentar --> // 
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
    }

    // A partir de este punto empiezan los ejercicios, los nombres de cada método indican a que ejercicio pertenecen.
    // Dadle caña y no dudeis en preguntar vuestras dudas :)

    private static void ejercicio1(){
        /*
            Programa Java que declare una variable A de tipo entero y asígnale un valor. A continuación muestra 
            un mensaje indicando si A es par o impar. Utiliza el operador condicional ( ? : ) dentro del println 
            para resolverlo.
        */

        System.out.println("Ejercicio número 1");

        // Vuestro código va aquí
        int A=11;

        System.out.println(A % 2 == 0 ? "A es par" : "A es impar");

        //Final del ejercicio
        System.out.println("Final del ejercicio número 1");
    }

    private static void ejercicio2(){
        /* 
            Programa Java que declare una variable B de tipo entero y asígnale un valor. A continuación muestra un 
            mensaje indicando si el valor de B es positivo o negativo. Consideraremos el 0 como positivo. 
            Utiliza el operador condicional (? : ) dentro del println para resolverlo.
        */

        System.out.println("Ejercicio número 2");

        // Vuestro código va aquí
        int B=-8;

        System.out.println(B >= 0 ? "Es positivo" : "Es negativo");

        //Final del ejercicio
        System.out.println("Final del ejercicio número 2");
    }

    private static void ejercicio3(){
        /*
            Programa Java que declare una variable C de tipo entero y asígnale un valor. A continuación muestra un 
            mensaje indicando si el valor de C es positivo o negativo, si es par o impar, si es múltiplo de 5, si 
            es múltiplo de 10 y si es mayor o menor que 100. Consideraremos el 0 como positivo. Utiliza el operador 
            condicional ( ? : ) dentro del println para resolverlo. 
        */

        System.out.println("Ejercicio número 3");

        // Vuestro código va aquí
        int C=-25;

        System.out.println(C >= 0 ? "C es positivo" : "C es negativo");
        System.out.println(C % 2 == 0 ? "C es par" : "C es impar");
        System.out.println(C % 5 == 0 ? "C es múltiplo de 5" : "C no es múltiplo de 5");
        System.out.println(C % 10 == 0 ? "C es múltiplo de 10" : "C no es múltiplo de 10");
        System.out.println(C > 100 ? "C es mayor que 100" : "C es menor o igual que 100");

        //Final del ejercicio
        System.out.println("Final del ejercicio número 3");
    }

    private static void ejercicio4(){
        /*
            Programa java que declare una variable numérica de 8 cifras. La idea de este programa es calcular la letra del DNI 
            asociada a esos ocho números, para ello vais a tener que seguir el pequeño tutorial de la siguiente página: 
            https://www.interior.gob.es/opencms/es/servicios-al-ciudadano/tramites-y-gestiones/dni/calculo-del-digito-de-control-del-nif-nie/
        */

        System.out.println("Ejercicio número 4");

        // Vuestro código va aquí
        int dni = 79004038;

        char[] letras = {
            'T','R','W','A','G','M','Y','F','P','D','X','B',
            'N','J','Z','S','Q','V','H','L','C','K','E'
        };

        int resto = dni % 23;
        char letra = letras[resto];

        System.out.println("El DNI completo es: " + dni + letra);

        //Final del ejercicio
        System.out.println("Final del ejercicio número 4");
    }

    private static void ejercicio5(){
        /*
            Programa java que declare una variable entera y asignale un valor que vaya del 1 al 10. A continuación desarrolla un programa 
            que printee ese número pero con palabras, por ejemplo si le asignas el valor número 7 el programa debería printear Siete.
        */

        System.out.println("Ejercicio número 5");

        // Vuestro código va aquí
        int numero = 8;

        switch (numero) {
            case 1: System.out.println("Uno"); break;
            case 2: System.out.println("Dos"); break;
            case 3: System.out.println("Tres"); break;
            case 4: System.out.println("Cuatro"); break;
            case 5: System.out.println("Cinco"); break;
            case 6: System.out.println("Seis"); break;
            case 7: System.out.println("Siete"); break;
            case 8: System.out.println("Ocho"); break;
            case 9: System.out.println("Nueve"); break;
            case 10: System.out.println("Diez"); break;
            default: System.out.println("Número fuera de rango (1-10)");
        }
        //Final del ejercicio
        System.out.println("Final del ejercicio número 5");
    }

    private static void ejercicio6(){
        /*
            Programa java que declare dos variables de tipo entero y asignales un valor. A continuación indica vía println si
            el primer número es mayor, menor o los dos números son iguales. 
        */

        System.out.println("Ejercicio número 6");

        // Vuestro código va aquí
        
        int a = 8; 
        int b = 5;   

        if (a > b) {
            System.out.println("El primer número es mayor que el segundo.");
        } else if (a < b) {
            System.out.println("El primer número es menor que el segundo.");
        } else {
            System.out.println("Los dos números son iguales.");
        }

        //Final del ejercicio
        System.out.println("Final del ejercicio número 6");
    }
}
