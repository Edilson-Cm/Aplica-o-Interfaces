package fiap.com.br.fiap.com.br.bean;

import fiap.com.br.Funcionario;

public class Freelancer implements Funcionario {
    private String nome;
    private float valorHoraTrabalho;
    private long cNPJ;

    public Freelancer() {
    }

    public Freelancer(String nome, float valorHoraTrabalho, long cNPJ) {
        this.nome = nome;
        this.valorHoraTrabalho = valorHoraTrabalho;
        this.cNPJ = cNPJ;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getValorHoraTrabalho() {
        return valorHoraTrabalho;
    }

    public void setValorHoraTrabalho(float valorHoraTrabalho) {
        this.valorHoraTrabalho = valorHoraTrabalho;
    }

    public long getcNPJ() {
        return cNPJ;
    }

    public void setcNPJ(long cNPJ) {
        this.cNPJ = cNPJ;
    }


    public float calcularSalario() {
        return ((valorHoraTrabalho *40)*4)*1.5f;
    }
}
