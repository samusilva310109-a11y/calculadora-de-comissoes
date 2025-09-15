package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {

    String nomeVendedor;
    double totalVendas;
    double percentualComissao;
    double valorComissao;

    public void obterDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("*****CALCULADORA DE COMISSÕES*****");
        System.out.println("----------------------------------");

        System.out.print("Nome do vendedor: ");
        nomeVendedor  = leitor.nextLine();

        System.out.print("Número total de vendas do(a) " + nomeVendedor + ": ");
        totalVendas = leitor.nextDouble();

        leitor.close();
        calcularComissao();

    }
    public void calcularComissao(){
        if (totalVendas < 20000){
            percentualComissao = 5;
        }else {
            percentualComissao = 10;
        }
        valorComissao = totalVendas * (percentualComissao/100);

        exibirDados();
    }
    public void exibirDados(){
        System.out.println("----------------------------------");
        System.out.println("Nome do Vendedor: " + nomeVendedor);
        System.out.println("Total de Vendas: R$" + totalVendas);
        System.out.println("Percentual da Comissão: " + percentualComissao + "%");
        System.out.println("Valor da Comissão: R$" + valorComissao);
        System.out.println("----------------------------------");
    }


}
