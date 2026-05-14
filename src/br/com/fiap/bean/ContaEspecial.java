package br.com.fiap.bean;

/**
 * Classe para objetos do tipo conta Especial
 * @author Astrobomba Planetario Celeste
 * @version 1.0
 * @since JDK 21
 */
public class ContaEspecial implements ContaBancaria {
    //atributos
    private int conta;
    private int saldo;
    private float limite;

    public ContaEspecial() {
    }

    public int getConta() {
        return conta;
    }

    public void setConta(int conta) {
        this.conta = conta;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) {
        this.limite = limite;
    }

    //esse verde que fica ao lado e uma IMPLEMENTAÇÃO!

    /**
     * Permite sacar um valor informado
     * Valor informado deve ser menor ou igual ao saldo + limite.
     * @param valor indica o valor a ser sacado
     * @return float como o valor do saldo atualizado
     */
    public float sacar(float valor) {
        try {
            if (valor<=(saldo + limite)) {
                saldo -= valor;
            }else{
                throw new RuntimeException("Saldo insuficiente");
            }
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        return saldo;
    }

    /**
     * Permite depositar um valor informado.
     * @param valor indica o vlaor a ser depositado
     * @return float como o valor atualizado
     */
    public float depositar(float valor) {
        saldo += valor;
        return  saldo;
    }


}

