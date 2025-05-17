import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Dipendente> dipendenti = Arrays.asList(
                new Dipendente("Ginevra Bulone", 25, 80.000, Dipendente.Dipartimento.IT),
                new Dipendente("Francesco Totti", 34, 50.000, Dipendente.Dipartimento.HR),
                new Dipendente("Andrea Curella", 31, 70.000, Dipendente.Dipartimento.FINANCE),
                new Dipendente("Antonio Rossi", 33, 65.500, Dipendente.Dipartimento.SALES),
                new Dipendente("Eva Bianchi", 41, 75.000, Dipendente.Dipartimento.FINANCE)
        );

        System.out.print("Dipendenti che hanno più di 30 anni:\n");
        dipendenti.stream()
                        .sorted(Comparator.comparing(Dipendente :: getEta))
                                .forEach(System.out ::println);



        System.out.print("Dipendenti che hanno uno stipendio maggiore di 50.000:\n");
        dipendenti.stream()
                .filter(d -> d.getStipendio() > 50.000)
                .forEach(System.out :: println);


        double media = dipendenti.stream()
                .mapToDouble(Dipendente :: getStipendio)
                .average()
                .orElse(0.0);
        System.out.println("Media degli stipendi: " + media);

        System.out.println("Raggruppati per i dipartimenti di competenza ");
        Map<Dipendente.Dipartimento, List<Dipendente>> gruppi = dipendenti.stream()
                .collect(Collectors.groupingBy(Dipendente :: getDipartimento));
        gruppi.forEach((dip, list) -> {
            System.out.println(dip + ":");
            list.forEach(System.out :: println);
        });

    }

}
