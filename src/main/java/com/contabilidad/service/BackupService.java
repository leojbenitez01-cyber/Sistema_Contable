package com.contabilidad.service;

import com.contabilidad.model.Contribuyente;
import com.contabilidad.model.Movimiento;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BackupService {
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void exportarRespaldo(String ruta, List<Contribuyente> contribuyentes, List<Movimiento> movimientos) throws IOException {
        Map<String, Object> data = new HashMap<>();
        data.put("contribuyentes", contribuyentes);
        data.put("movimientos", movimientos);

        try (FileWriter writer = new FileWriter(ruta)) {
            gson.toJson(data, writer);
        }
    }

    public Map<String, Object> importarRespaldo(String ruta) throws IOException {
        try (FileReader reader = new FileReader(ruta)) {
            Type type = new TypeToken<Map<String, Object>>() {}.getType();
            return gson.fromJson(reader, type);
        }
    }
}
