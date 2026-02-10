package com.example.orderapp.rest;

import com.example.orderapp.model.Order;
import com.example.orderapp.service.OrderService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.core.Context;
import java.net.URI;
import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {
    private final OrderService service;

    public OrderResource() {
        try {
            this.service = new OrderService();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @POST
    public Response create(Order order, @Context UriInfo uriInfo) {
        try {
            int id = service.placeOrder(order);
            URI location = uriInfo.getAbsolutePathBuilder().path(Integer.toString(id)).build();
            return Response.created(location).entity(java.util.Collections.singletonMap("id", id)).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(java.util.Collections.singletonMap("error", e.getMessage())).build();
        } catch (Exception e) {
            return Response.serverError().entity(java.util.Collections.singletonMap("error", e.getMessage())).build();
        }
    }

    @GET
    public Response list() {
        try {
            List<Order> list = service.listOrders();
            return Response.ok(list).build();
        } catch (Exception e) {
            return Response.serverError().entity(java.util.Collections.singletonMap("error", e.getMessage())).build();
        }
    }

    @GET
    @Path("{id}")
    public Response get(@PathParam("id") int id) {
        try {
            Order o = service.getOrder(id);
            if (o == null) return Response.status(Response.Status.NOT_FOUND).build();
            return Response.ok(o).build();
        } catch (Exception e) {
            return Response.serverError().entity(java.util.Collections.singletonMap("error", e.getMessage())).build();
        }
    }
}
