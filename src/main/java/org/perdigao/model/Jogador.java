// Jogador.java — representa o modelo para criar o jogador.
package org.perdigao.model;


import org.eclipse.microprofile.openapi.annotations.media.Schema;

public class Jogador {
    public Long id;

    public String nome;
    public String nacionalidade;
    public String posicao;
    public Integer numeroCamisa;

    public Jogador() {

    }
    public Jogador(Long id, String nome, String nacionalidade, String posicao, Integer numeroCamisa) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.posicao = posicao;
        this.numeroCamisa = numeroCamisa;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
