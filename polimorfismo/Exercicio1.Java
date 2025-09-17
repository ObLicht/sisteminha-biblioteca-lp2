//Está tudo atualizado no sistema da biblioteca.

/*Exercício 0: Um ItemDoAcervo não deve ser instanciado diretamente, pois ele é uma classe genérica, para
melhor resultado e mais realista deve ser uma classe abstrata, servindo apenas de modelo para seus filhos.
*/

public class DVD extends ItemDoAcervo{
    private int duracaoMinutos;

    public DVD(String titulo, int ano, int duracaoMinutos){
        super(titulo, ano)
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public int getPrazoEmprestimoDias(){
        return 3;
    }

    @Override
    public double getValorMultaPorDiaAtraso(){
        return 2.0;
    }

    @Override
    public String toString() {
        return "DVD '" + getTitulo() + "', de (" + getAno() + ") - " 
               + duracaoMinutos + " min - Status: " + getStatus();
    }
}