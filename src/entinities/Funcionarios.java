package entinities;

public class Funcionarios {
    public String nome;
    public double salarioBruto;
    public double imposto;

        public double aumentoSalarial(double porcentagem){
            return salarioBruto += salarioBruto * porcentagem / 100;
        }
        public double salarioLiquido (){
            return salarioBruto - imposto;
        }
}
