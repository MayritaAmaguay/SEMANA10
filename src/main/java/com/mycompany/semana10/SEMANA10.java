import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public class VacunacionCOVID {

    public static void main(String[] args) {
        // Generar 500 ciudadanos
        Set<String> todos = new HashSet<>();
        for (int i = 1; i <= 500; i++) {
            todos.add("Ciudadano " + i);
        }

        // Generar 75 ciudadanos vacunados con Pfizer
        Set<String> pfizer = generarVacunados(todos, 75);

        // Generar 75 ciudadanos vacunados con AstraZeneca
        Set<String> astraZeneca = generarVacunados(todos, 75);

        // Ciudadanos vacunados con ambas dosis (intersección)
        Set<String> ambasDosis = new HashSet<>(pfizer);
        ambasDosis.retainAll(astraZeneca);

        // Ciudadanos solo Pfizer
        Set<String> soloPfizer = new HashSet<>(pfizer);
        soloPfizer.removeAll(astraZeneca);

        // Ciudadanos solo AstraZeneca
        Set<String> soloAstra = new HashSet<>(astraZeneca);
        soloAstra.removeAll(pfizer);

        // Ciudadanos no vacunados
        Set<String> noVacunados = new HashSet<>(todos);
        noVacunados.removeAll(pfizer);
        noVacunados.removeAll(astraZeneca);

        // Mostrar resultados
        System.out.println("Ciudadanos no vacunados: " + noVacunados.size());
        System.out.println("Ciudadanos vacunados con ambas dosis: " + ambasDosis.size());
        System.out.println("Ciudadanos solo Pfizer: " + soloPfizer.size());
        System.out.println("Ciudadanos solo AstraZeneca: " + soloAstra.size());
    }

    // Función para generar N ciudadanos aleatorios de un conjunto
    private static Set<String> generarVacunados(Set<String> todos, int n) {
        Set<String> vacunados = new HashSet<>();
        Random rand = new Random();
        Object[] array = todos.toArray();

        while (vacunados.size() < n) {
            String ciudadano = (String) array[rand.nextInt(array.length)];
            vacunados.add(ciudadano);
        }
        return vacunados;
    }
}
