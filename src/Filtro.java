public interface Filtro {
    @FunctionalInterface
    interface FiltroDipendente {
        boolean test(Dipendente d);
    }
}
