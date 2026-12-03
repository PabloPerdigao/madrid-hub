//CadastrarJogadorDTO.java — representa os dados recebidos no cadastro.

package org.perdigao.dto;

public class CadastrarJogadorDTO {

    // atributos
    public String nome;
    public String nacionalidade;
    public String posicao;
    public Integer numeroCamisa;

    // construtor
    public CadastrarJogadorDTO() {}

    // métodos getters and setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public Integer getNumeroCamisa() {
        return numeroCamisa;
    }

    public void setNumeroCamisa(Integer numeroCamisa) {
        this.numeroCamisa = numeroCamisa;
    }
}
