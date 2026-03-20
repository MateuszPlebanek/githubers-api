package com.matpleb.githubersapi.resource;

import com.matpleb.githubersapi.model.Githuber;

import com.matpleb.githubersapi.security.JWTTokenNeeded;
import com.matpleb.githubersapi.service.GithuberService;

import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.net.URI;
import java.util.List;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
public class GithuberResource {

    private static final GithuberService githuberService = new GithuberService();

    @Context
    private UriInfo uriInfo;

    @GET
    @Path("/githubers")
    @JWTTokenNeeded
    public Response getAllGithubers() {
        List<Githuber> githubers = githuberService.findAll();
        return Response.ok(githubers).build();
    }

    @GET
    @Path("/githuber/{login}")
    @JWTTokenNeeded
    public Response getGithuberByLogin(@PathParam("login") String login) {
        Githuber githuber = githuberService.findByLogin(login);

        if (githuber == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Githuber introuvable")
                    .build();
        }

        return Response.ok(githuber).build();
    }

    @POST
    @Path("/githuber/{login}")
    @JWTTokenNeeded
    public Response trackGithuber(@PathParam("login") String login) {
        Githuber existingGithuber = githuberService.findByLogin(login);

        if (existingGithuber != null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Ce githuber est déjà tracké")
                    .build();
        }

        Githuber createdGithuber = githuberService.track(login);

        URI location = uriInfo.getAbsolutePathBuilder().build();

        return Response.created(location)
                .entity(createdGithuber)
                .build();
    }

    @DELETE
    @Path("/githuber/{id}")
    @JWTTokenNeeded
    public Response untrackGithuber(@PathParam("id") Long id) {
        Githuber githuber = githuberService.findById(id);

        if (githuber == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Githuber introuvable")
                    .build();
        }

        boolean deleted = githuberService.untrack(id);

        if (!deleted) {
            return Response.status(Response.Status.GONE)
                    .entity("Impossible de supprimer ce githuber")
                    .build();
        }

        return Response.noContent().build();
    }
}