package com.ebac.anotacao;

/**
 * Esta é uma classe de exemplo que usa a anotação 'Tabela' para
 * indicar o nome da tabela no banco de dados.
 */
@Tabela("clientes")
public class Cliente {

    // Atributos de exemplo para a classe Cliente.
    private String nome;
    private String cpf;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
