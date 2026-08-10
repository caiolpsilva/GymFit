public class CalculadoraAcademia {
    //Classe utilitária

    public static String classificarIMC(double peso, double altura) {
        if (peso <= 0 || altura <= 0) {
            return "Dados inválidos";
        }
        double imc = peso / (altura * altura);

        if (imc < 18.5) return "Abaixo do peso (IMC: " + String.format("%.1f", imc) + ")";
        else if (imc < 25.0) return "Normal (IMC: " + String.format("%.1f", imc) + ")";
        else if (imc < 30.0) return "Sobrepeso (IMC: " + String.format("%.1f", imc) + ")";
        else return "Obesidade (IMC: " + String.format("%.1f", imc) + ")";
    }


    public static String formatarVolume(double volume) {
        return String.format("%,.0fkg", volume).replace(",", ".");
    }
}