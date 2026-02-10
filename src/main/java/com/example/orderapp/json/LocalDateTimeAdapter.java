package com.example.orderapp.json;

import javax.json.bind.adapter.JsonbAdapter;
import java.time.LocalDateTime;

public class LocalDateTimeAdapter implements JsonbAdapter<LocalDateTime, String> {

    @Override
    public String adaptToJson(LocalDateTime obj) {
        return obj.toString(); // ISO-8601 format
    }

    @Override
    public LocalDateTime adaptFromJson(String obj) {
        return LocalDateTime.parse(obj);
    }
}