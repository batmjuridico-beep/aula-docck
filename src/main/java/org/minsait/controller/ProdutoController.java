package org.minsait.controller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.minsait.dto.ProdutoRequestDTO;
import org.minsait.dto.ProdutoResponseDTO;
import org.minsait.service.ProdutoService;

import java.net.URI;
import java.util.List;

@Path("/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoController {

    @Inject
    ProdutoService service;

    @GET
    public List<ProdutoResponseDTO> listar(@QueryParam("nome") String nome) {
        return (nome == null || nome.isBlank())
                ? service.listar()
                : service.buscarPorNome(nome);
    }

    @GET
    @Path("/{id}")
    public ProdutoResponseDTO buscar(@PathParam("id") Long id) {
        return service.buscar(id);
    }

    @POST
    public Response criar(@Valid ProdutoRequestDTO dto) {
        ProdutoResponseDTO criado = service.criar(dto);
        return Response.created(URI.create("/produtos/" + criado.id()))
                .entity(criado)
                .build();
    }

    @PUT
    @Path("/{id}")
    public ProdutoResponseDTO atualizar(@PathParam("id") Long id,
                                        @Valid ProdutoRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @DELETE
    @Path("/{id}")
    public Response remover(@PathParam("id") Long id) {
        service.remover(id);
        return Response.noContent().build();
    }
}