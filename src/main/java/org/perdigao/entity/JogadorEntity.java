// Jogador.java — representa o modelo para criar o jogador.
package org.perdigao.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "jogador")
public class JogadorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_jogador")
    public Long id;

    @Column(name="nome_completo")
    public String nome;

    public String nacionalidade;

    @Column(name = "posicao_campo", length = 3)
    public String posicao;

    @Column(name = "numero_camisa")
    public Integer numeroCamisa;

    public JogadorEntity() {

    }
    public JogadorEntity(Long id, String nome, String nacionalidade, String posicao, Integer numeroCamisa) {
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
