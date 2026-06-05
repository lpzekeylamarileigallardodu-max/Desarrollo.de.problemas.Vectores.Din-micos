//2. Mostrar elementos de un vector de flotantes
import java.util.ArrayList;
public class Ejercicio2 {
    // Función que recibe float y no tiene numero límite porque el ejercicio no especifica alguno.
    public static void mostrarElementos(ArrayList<Float> vector) {
        for (int i = 0; i < vector.size(); i++) {
            System.out.println(vector.get(i));
        }
    }
    public static void main(String[] args) {
        ArrayList<Float> vector = new ArrayList<>();
        vector.add(2.5f);
        vector.add(4.7f);
        vector.add(1.8f);
        vector.add(9.3f);
        vector.add(6.2f);
        mostrarElementos(vector);
    }
}
