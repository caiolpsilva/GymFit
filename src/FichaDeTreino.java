public class FichaDeTreino {
    // atributos
    Aluno aluno;
    Treino [] treinos;
    double mensalidadeOriginal;
    double mensalidadeFinal;
    double volumeTotalFicha;

    // construtor
    public FichaDeTreino(Aluno aluno, Treino [] treinos, double mensalidadeOriginal){
        this.aluno = aluno;
        this.treinos = treinos;
        this.mensalidadeOriginal = mensalidadeOriginal;
        this.volumeTotalFicha = calcularVolumeTotal();
        this.mensalidadeFinal = calcularMensalidadeFinal();
    }

    private double calcularVolumeTotal() {
        double soma = 0;
        for (Treino t : treinos) {
            soma += t.volumeTotal;
        }
        return soma;
    }
    private double calcularMensalidadeFinal(){
        if(aluno.elegivelDesconto()){
            System.out.println("desconto fidelidade 15% aplicado para você!");
            return mensalidadeOriginal * 0.85;
        }
        return mensalidadeOriginal;

    }

    public void imprimirResumo(){
        System.out.println("\nFICHA DE TREINO - " );
        System.out.println("Aluno: " + aluno.nome + " | Idade: " + aluno.idade);
        System.out.println("Plano: " + aluno.plano + " | Limite aulas/semana: "
                + aluno.getLimiteAulasSemana());
        System.out.println("IMC: " + CalculadoraAcademia.classificarIMC(
                aluno.peso, aluno.altura));
        System.out.println("\nEXERCÍCIOS:");
        for (int i = 0; i < treinos.length; i++) {
            System.out.println((i + 1) + ". " + treinos[i].nomeExercicio
                    + " | " + treinos[i].series + "x" + treinos[i].repeticoes
                    + " @ " + treinos[i].carga + "kg"
                    + " | Volume: " + CalculadoraAcademia.formatarVolume(
                    treinos[i].volumeTotal));
        }

        System.out.println("\nVolume Total: "
                + CalculadoraAcademia.formatarVolume(volumeTotalFicha));
        System.out.println("Mensalidade: R$ "
                + String.format("%.2f", mensalidadeOriginal)
                + (mensalidadeFinal < mensalidadeOriginal
                ? " → R$ " + String.format("%.2f", mensalidadeFinal) + " (com desconto)"
                : " (sem desconto)"));
        System.out.println("=================================");
    }

}
