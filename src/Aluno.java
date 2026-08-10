public class Aluno {
    // Atributos
    String nome;
    int idade;
    String plano;
    int qntdMesesAtivos;
    double peso;
    double altura;


    public Aluno(String nome, int idade, String plano, int qntdMesesAtivos, double peso, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.plano = plano.toLowerCase();
        this.qntdMesesAtivos = qntdMesesAtivos;
        this.peso = peso;
        this.altura = altura;
    }

    public boolean elegivelDesconto(){
       return qntdMesesAtivos > 6 && !plano.equals("basico");
    }

    public int getLimiteAulasSemana(){
        switch(plano){
            case "basico" : return 3;
            case "intermediario" : return 5;
            case "premium" : return 99;
            default:
            System.out.println("Plano inválido");
        }
        return 3;
    }
}
