package com.example.orderapp.servlet;

import com.example.orderapp.model.Order;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;

@WebServlet("/placeOrder")
public class OrderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/placeOrder.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String productName = req.getParameter("productName");
        String quantity = req.getParameter("quantity");
        String price = req.getParameter("price");

        Order order = new Order();
        order.setProductName(productName);
        try {
            order.setQuantity(Integer.parseInt(quantity));
        } catch (NumberFormatException e) {
            order.setQuantity(0);
        }
        try {
            order.setPrice(new BigDecimal(price));
        } catch (Exception e) {
            order.setPrice(BigDecimal.ZERO);
        }

        String fullUrl = req.getScheme() + "://" + req.getServerName() + ":" + req.getServerPort()
                + req.getContextPath() + "/api/orders";

        URL url = new URL(fullUrl);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        con.setDoOutput(true);
        ObjectMapper mapper = new ObjectMapper();
        try (OutputStream os = con.getOutputStream()) {
            mapper.writeValue(os, order);
        }

        int code = con.getResponseCode();
        if (code == HttpURLConnection.HTTP_CREATED) {
            resp.sendRedirect(req.getContextPath() + "/orders");
        } else {
            resp.setContentType("text/plain;charset=UTF-8");
            resp.getWriter().write("Failed to create order, HTTP code: " + code);
        }
    }
}
