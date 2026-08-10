public class AppAcademia {
    public static void main(String[] args) {

        Aluno benjamin = new Aluno("Benjamin Ferraz", 28, "premium", 8, 62.0, 1.65);
        Aluno bruno = new Aluno("Bruno Costa", 35, "basico", 3, 95.0, 1.80);


        Treino agachamento = new Treino("Agachamento Livre", 4, 10, 80.0);
        Treino supino = new Treino("Supino Reto", 3, 12, 60.0);
        Treino terra = new Treino("Levantamento Terra", 3, 8, 120.0);
        Treino rosca = new Treino("Rosca Direta", 3, 15, 20.0);

        Treino[] treinosBenjamin = {agachamento, supino, terra};
        Treino[] treinosBruno = {supino, rosca};

        FichaDeTreino fichaBenjamin = new FichaDeTreino(benjamin, treinosBenjamin, 189.90);
        FichaDeTreino fichaBruno = new FichaDeTreino(bruno, treinosBruno, 99.90);

        fichaBenjamin.imprimirResumo();
        fichaBruno.imprimirResumo();

        // método estático
        System.out.println("\nIMC individual (chamada direta):");
        System.out.println("Benjamin: " + CalculadoraAcademia.classificarIMC(62.0, 1.65));
        System.out.println("Bruno: " + CalculadoraAcademia.classificarIMC(95.0, 1.80));
    }
}