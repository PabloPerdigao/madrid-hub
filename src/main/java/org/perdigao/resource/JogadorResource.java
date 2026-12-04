//JogadorResource.java — recebe as requisições e executa as operações.

package org.perdigao.resource;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.perdigao.dto.AtualizarJogadorDTO;
import org.perdigao.dto.CadastrarJogadorDTO;
import org.perdigao.entity.JogadorEntity;
import org.perdigao.repository.JogadorRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@ApplicationScoped
@Path("/jogadores")
public class JogadorResource {

    @Inject
    JogadorRepository jogadorRepository;


    // CRIA JOGADOR
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    @Operation(summary = "Cadastrar jogador", description = "POST - Método para criar um jogador")
    @Tag(name = "Cadastrar Jogador")
    @APIResponse(responseCode = "201", description = "Created")
    public JogadorEntity cadastrarJogador(CadastrarJogadorDTO dto) {

        JogadorEntity jogador = new JogadorEntity();

//    Receber os dados do jogador.
        jogador.setNome(dto.getNome());
        jogador.setNacionalidade(dto.getNacionalidade());
        jogador.setPosicao(dto.getPosicao());
        jogador.setNumeroCamisa(dto.getNumeroCamisa());


        jogadorRepository.persist(jogador); //  persiste nova entidade.

//    Retornar o jogador cadastrado.
        return jogador;
    }

    // BUSCA TODOS JOGADORES
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "Busca Todos Jogadores")
    @Operation(summary = "Buscar todos jogadores cadastrados", description = "GET - Busca e lista todos jogadores cadastrados")
    @APIResponse(responseCode = "200", description = "OK")
    public List<JogadorEntity> buscarJogadores() {
        return jogadorRepository.listAll(); // 	Retorna todas as entidades.
    }

    // BUSCA JOGADOR POR ID
    @GET
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    @Tag(name = "Busca Jogador por ID")
    @Operation(summary = "Busca jogador por ID", description = "GET - Busca jogador em lista dos que forma cadastrados pelo parâmetro ID")
    @APIResponse(responseCode = "200", description = "Jogador encontrado")
    @APIResponse(responseCode = "404", description = "Jogador não encontrado")
    public Response buscarjogadorPorId(@PathParam("id") Long id) {

        Optional<JogadorEntity> jogador = jogadorRepository.findByIdOptional(id);

        if(jogador.isEmpty()) {
          return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(jogador.get()).build();

    }

    // ATUALIZAR JOGADOR POR ID
    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    @Tag(name = "Atualiza Jogador por ID")
    @Operation(summary = "Busca jogador por ID", description = "Busca jogador cadastrador por ID passado comm parâmetro na URL")
    @APIResponse(responseCode = "200", description = "OK")
    public JogadorEntity atualizarJogadorPorId(@PathParam("id") Long id, AtualizarJogadorDTO dto) {

        Optional<JogadorEntity> resultado = jogadorRepository.findByIdOptional(id);

        JogadorEntity jogador = resultado.get();


        jogador.setNome(dto.getNome());
        jogador.setNacionalidade(dto.getNacionalidade());
        jogador.setPosicao(dto.getPosicao());
        jogador.setNumeroCamisa(dto.getNumeroCamisa());

        return jogador;

    }

    // DELETA POR ID
    @DELETE
    @Path("/{id}")
    @Transactional
    @Tag(name = "Deletar Jogador por ID")
    @Operation(summary = "Busca jogador por ID", description = "Busca Jogador cadastrado por ID passado como parâmetro na URL")
    @APIResponse(responseCode = "204", description = "Jogador excluído")
    @APIResponse(responseCode = "404", description = "Jogador não encontrado")
    public Response deletarJogadorPorId(@PathParam("id") Long id) {
        boolean jogadorRemovido = jogadorRepository.deleteById(id);

        if(!jogadorRemovido) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.noContent().build();

    }

}
