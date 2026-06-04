import java.util.*;

public class Main {
    public static void main(String[] args) {

        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("fuego", "fire");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("cielo", "sky");
        diccionario.put("árbol", "tree");
        diccionario.put("flor", "flower");
        diccionario.put("niño", "boy");
        diccionario.put("niña", "girl");
        diccionario.put("madre", "mother");
        diccionario.put("padre", "father");
        diccionario.put("hermano", "brother");
        diccionario.put("hermana", "sister");
        diccionario.put("comida", "food");

        List<String> palabras = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabras);
        List<String> seleccionadas = palabras.subList(0, 5);

        Scanner sc = new Scanner(System.in);
        int aciertos = 0;

        System.out.println("Traduce las siguientes palabras al inglés:");

        for (String palabra : seleccionadas) {
            System.out.print(palabra + " - ");
            String respuesta = sc.nextLine().trim().toLowerCase();

            if (respuesta.equals(diccionario.get(palabra))) {
                System.out.println("Correcto!");
                aciertos++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta es: " + diccionario.get(palabra));
            }
        }

        System.out.println("\nTu puntuación final: " + aciertos + " de 5.");
        sc.close();
    }
}
