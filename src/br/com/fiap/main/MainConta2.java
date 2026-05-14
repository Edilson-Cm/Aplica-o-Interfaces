package br.com.fiap.main;

import br.com.fiap.bean.ContaEspecial;

import javax.swing.*;

public class MainConta2 {
    public static void main(String[] args) {
        int numConta, opcao;
        float saldo, limite, valor;
        do {
            try {
                numConta = Integer.parseInt(JOptionPane.showInputDialog("Digite numero de conta"));
                saldo = Float.parseFloat(JOptionPane.showInputDialog("Digite saldo da conta"));
                limite = Float.parseFloat(JOptionPane.showInputDialog("Digite limite da conta"));
                ContaEspecial ce = new ContaEspecial();
                ce.setConta(numConta);
                ce.setLimite(limite);
                opcao = Integer.parseInt(JOptionPane.showInputDialog("Escolha uma Operação: \n1. Sacar \n2. Depositar"));


                switch (opcao){
                    case 1:
                        valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor a ser sacado"));
                        JOptionPane.showMessageDialog(null, String.format("N  Conta: %d \nLimite: R$ %.2f \nSaldo Atualizado: R$ %.2f", ce.getConta(), ce.getLimite(), ce.sacar(valor)),"Saque,", JOptionPane.INFORMATION_MESSAGE);

                        break;
                    case 2:
                        valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor a ser Depositado"));
                        JOptionPane.showMessageDialog(null, String.format("N  Conta: %d \nLimite: R$ %.2f \nSaldo Atualizado: R$ %.2f", ce.getConta(), ce.getLimite(), ce.depositar(valor)),"Deposito,", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    default:
                }

            }catch (Exception e ){
                JOptionPane.showMessageDialog(null,e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
        while (JOptionPane.showConfirmDialog(null, "Deseja Continuar?","Atenção",JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)== 0);
        JOptionPane.showMessageDialog(null, "Fim do programa", "Adeus", JOptionPane.WARNING_MESSAGE);

    }
}
