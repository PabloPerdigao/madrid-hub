//JogadorResource.java — recebe as requisições e executa as operações.

package org.perdigao.resource;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.perdigao.dto.AtualizarJogadorDTO;
import org.perdigao.dto.CadastrarJogadorDTO;
import org.perdigao.model.Jogador;

import java.util.ArrayList;
import java.util.List;


@ApplicationScoped
@Path("/jogadores")
public class JogadorResource {

    // lista para armazenar jogadores
    private List<Jogador> jogadores = new ArrayList<>();

    // contador
    private Long proximoId = 1L;


    // CRIA JOGADOR
    @POST
    @Operation(summary = "Cadastrar jogador", description = "POST - Método para criar um jogador")
    @Tag(name = "Cadastrar Jogador")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @APIResponse(responseCode = "201", description = "Created")
    public Jogador cadastrarJogador(CadastrarJogadorDTO dto) {

        Jogador jogador = new Jogador();

//    Receber os dados do jogador.
        jogador.setId(proximoId++);
        jogador.setNome(dto.getNome());
        jogador.setNacionalidade(dto.getNacionalidade());
        jogador.setPosicao(dto.getPosicao());
        jogador.setNumeroCamisa(dto.getNumeroCamisa());

//    Adicionar o jogador à lista.
        jogadores.add(jogador);

//    Retornar o jogador cadastrado.
        return jogador;
    }

    // BUSCA TODOS JOGADORES
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "Busca Todos Jogadores")
    @Operation(summary = "Buscar todos jogadores cadastrados", description = "GET - Busca e lista todos jogadores cadastrados")
    @APIResponse(responseCode = "200", description = "OK")
    public List<Jogador> buscarJogadores() {
        return jogadores;
    }

    // BUSCA JOGADOR POR ID
    @GET
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    @Tag(name = "Busca Jogador por ID")
    @Operation(summary = "Busca jogador por ID", description = "GET - Busca jogador em lista dos que forma cadastrados pelo parâmetro ID")
    public Response buscarjogadorPorId(@PathParam("id") Long id) {

        Jogador jogadorEncontrado = jogadores.stream()
                .filter(contadorJogador -> contadorJogador.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (jogadorEncontrado == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(jogadorEncontrado).build();

    }

    // ATUALIZAR JOGADOR POR ID
    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "Atualiza Jogador por ID")
    @Operation(summary = "Busca jogador por ID", description = "Busca jogador cadastrador por ID passado comm parâmetro na URL")
    @APIResponse(responseCode = "200", description = "OK")
    public Response atualizarJogadorPorId(@PathParam("id") Long id, AtualizarJogadorDTO dto) {


        //    percorrer lista buscando pelo id

        for (Jogador contadorJogador : jogadores) {

            if (contadorJogador.getId().equals(id)) {

                contadorJogador.setNome(dto.getNome());
                contadorJogador.setNacionalidade(dto.getNome());
                contadorJogador.setPosicao(dto.getPosicao());
                contadorJogador.setNumeroCamisa(dto.getNumeroCamisa());

                    return  Response.ok(contadorJogador).build();
            }
        }


        //    Retornar o jogador cadastrado.
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    // DELETA POR ID
    @DELETE
    @Path("/{id}")
    @Tag(name = "Deletar Jogador por ID")
    @Operation(summary = "Busca jogador por ID", description = "Busca Jogador cadastrado por ID passado como parâmetro na URL" )
    public Response deletarJogadorPorId(@PathParam("id") Long id) {
        boolean removido = jogadores.removeIf(
                jogador -> jogador.getId().equals(id)
        );
        if(!removido) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.noContent().build();
    }

}
