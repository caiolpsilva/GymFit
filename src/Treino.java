public class Treino {
    // atributos
    String nomeExercicio;
    int series;
    int repeticoes;
    double carga;
    double volumeTotal;

    // construtor
    public Treino(String nomeExercicio, int series, int repeticoes, double carga){
        this.nomeExercicio = nomeExercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
        this.volumeTotal = calcularVolume();

        if(carga > 100){
            System.out.println("Carga alta! Supervisão recomendada");
    }
    }
    // método privado de cálculo
    private double calcularVolume(){
        if (series <0 || repeticoes < 0 || carga < 0){
            System.out.println("Valores inválidos" + nomeExercicio);
            return 0;
        }
        return series * repeticoes * carga;
    }
}
