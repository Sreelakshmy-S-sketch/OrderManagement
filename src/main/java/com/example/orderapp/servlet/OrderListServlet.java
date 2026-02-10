package com.example.orderapp.servlet;

import com.example.orderapp.model.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

@WebServlet("/orders")
public class OrderListServlet extends HttpServlet {
        private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullUrl = req.getScheme() + "://" + req.getServerName() + ":" + req.getServerPort()
                + req.getContextPath() + "/api/orders";
        URL url = new URL(fullUrl);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("Accept", "application/json");

        int code = con.getResponseCode();
        if (code == HttpURLConnection.HTTP_OK) {
            try (InputStream is = con.getInputStream()) {
                Order[] arr = mapper.readValue(is, Order[].class);
                List<Order> orders = Arrays.asList(arr);
                req.setAttribute("orders", orders);
                req.getRequestDispatcher("/WEB-INF/jsp/listOrders.jsp").forward(req, resp);
            }
        } else {
            resp.setContentType("text/plain;charset=UTF-8");
            resp.getWriter().write("Failed to fetch orders, HTTP code: " + code);
        }
    }
}
