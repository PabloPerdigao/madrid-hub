//CadastrarJogadorDTO.java — representa os dados recebidos no cadastro.

package org.perdigao.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "CadastrarJogadorDTO", description = "Representa dados apra cadastro de um jogador")
public class CadastrarJogadorDTO {

    // atributos
    @Schema(description = "Nome principal do jogador", examples= "Cristiano Ronaldo")
    public String nome;

    @Schema(description = "nacionalidade do jogador", examples="Português")
    public String nacionalidade;

    @Schema(description = "Posição em campo do jogador", examples = "ATA")
    public String posicao;
    @Schema(description = "Número da camisa no clube", examples = "7")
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
