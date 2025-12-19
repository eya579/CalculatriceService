package com.exemple.CalculatriceService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/calculatrice")
public class CalculRest {

    // On instancie la logique métier
    private Calculatrice service = new Calculatrice();

    // Endpoint pour l'Addition : /api/calculatrice/add?a=10&b=5
    @GET
    @Path("/add")
    @Produces(MediaType.APPLICATION_JSON)
    public Operation add(@QueryParam("a") double a, @QueryParam("b") double b) {
        double res = service.addition(a, b);
        return new Operation("Addition", a, b, res);
    }

    // Endpoint pour la Soustraction : /api/calculatrice/sub?a=10&b=5
    @GET
    @Path("/sub")
    @Produces(MediaType.APPLICATION_JSON)
    public Operation sub(@QueryParam("a") double a, @QueryParam("b") double b) {
        double res = service.soustraction(a, b);
        return new Operation("Soustraction", a, b, res);
    }

    // Endpoint pour la Multiplication : /api/calculatrice/mul?a=10&b=5
    @GET
    @Path("/mul")
    @Produces(MediaType.APPLICATION_JSON)
    public Operation mul(@QueryParam("a") double a, @QueryParam("b") double b) {
        double res = service.multiplication(a, b);
        return new Operation("Multiplication", a, b, res);
    }

    // Endpoint pour la Division : /api/calculatrice/div?a=10&b=2
    @GET
    @Path("/div")
    @Produces(MediaType.APPLICATION_JSON)
    public Operation div(@QueryParam("a") double a, @QueryParam("b") double b) {
        double res = 0;
        // Petite gestion d'erreur simple pour éviter le crash
        if (b != 0) {
            res = service.division(a, b);
        }
        return new Operation("Division", a, b, res);
    }
}
