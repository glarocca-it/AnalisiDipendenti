import java.util.List;

public class FiltroPerDipendente {

    public static void filtraPerDati(List<Dipendente> lista, Filtro.FiltroDipendente filtro) {
        for(Dipendente d : lista) {
            if(filtro.test(d)){
                System.out.print(d);
            }
        }

    }




}
