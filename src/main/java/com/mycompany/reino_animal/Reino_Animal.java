package com.mycompany.reino_animal;

// Interfaz general
interface Animal {
    void respirar();
    void caminar();
}

interface Volador {
    void volar();
}

interface Nadador {
    void nadar();
}

interface Hablar {
    void hablar();
}


// Mamíferos
class Perro implements Animal {
    @Override
    public void respirar() {
        System.out.println("El perro respira aire.");
    }

    @Override
    public void caminar() {
        System.out.println("El perro camina en 4 patas.");
    }
}

class Humano implements Animal, Hablar{
    @Override
    public void respirar() {
        System.out.println("El humano respira aire.");
    }

    @Override
    public void caminar() {
        System.out.println("El humano puede caminar.");
    }

    @Override
    public void hablar() {
        System.out.println("El humano puede hablar.");
    }
}

// Ave
class Canario implements Animal, Volador {
    @Override
    public void respirar() {
        System.out.println("El canario respira aire.");
    }

    @Override
    public void caminar() {
        System.out.println("El canario puede caminar saltando.");
    }

    @Override
    public void volar() {
        System.out.println("El canario puede volar por el cielo.");
    }
}

// Los Peces
class Pez implements Animal, Nadador {
    @Override
    public void respirar() {
        System.out.println("El pez  respira bajo el agua.");
    }

    @Override
    public void caminar() {
        System.out.println("El pez  no puede caminar.");
    }

    @Override
    public void nadar() {
        System.out.println("El pez  nada bajo el agua.");
    }
}

// Los Reptiles
class Lagarto implements Animal {
    @Override
    public void respirar() {
        System.out.println("El lagarto respira aire.");
    }

    @Override
    public void caminar() {
        System.out.println("El lagarto camina en 4 patas.");
    }
}

// Anfibio
class Rana implements Animal, Nadador {
    @Override
    public void respirar() {
        System.out.println("La rana puede respirar dentro y fuera del agua.");
    }

    @Override
    public void caminar() {
        System.out.println("La rana puede saltar.");
    }

    @Override
    public void nadar() {
        System.out.println("La rana tambien puede nadar.");
    }
}

public class Reino_Animal {
    public static void main(String[] args) {
        Animal perro = new Perro();
        Animal humano = new Humano();
        Animal canario = new Canario();
        Animal pez = new Pez();
        Animal lagarto = new Lagarto();
        Animal rana = new Rana();

        // Se ejecuta cada uno de los animales definidso
        System.out.println("=== PERRO ===");
        perro.respirar();
        perro.caminar();

        System.out.println("\n=== HUMANO ===");
        humano.respirar();
        humano.caminar();
        ((Humano)humano).hablar(); // Para Usar el Hablar()

        System.out.println("\n=== CANARIO ===");
        canario.respirar();
        canario.caminar();
        ((Canario)canario).volar();

        System.out.println("\n=== PEZ ===");
        pez.respirar();
        pez.caminar();
        ((Pez)pez).nadar();

        System.out.println("\n=== LAGARTO ===");
        lagarto.respirar();
        lagarto.caminar();

        System.out.println("\n=== RANA ===");
        rana.respirar();
        rana.caminar();
        ((Rana)rana).nadar();
    }
}
