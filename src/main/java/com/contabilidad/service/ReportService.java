package com.contabilidad.service;

import com.contabilidad.model.Contribuyente;
import com.contabilidad.model.Movimiento;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class ReportService {

    public void generarReportePDF(String ruta, Contribuyente c, List<Movimiento> movimientos) throws Exception {
        PdfWriter writer = new PdfWriter(ruta);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph("ESTADO FINANCIERO / RESUMEN FISCAL").setBold().setFontSize(16));
        document.add(new Paragraph("Contribuyente: " + c.getNombre()));
        document.add(new Paragraph("RFC: " + c.getRfc()));
        document.add(new Paragraph("\n"));

        Table table = new Table(5);
        table.addCell("Fecha");
        table.addCell("Tipo");
        table.addCell("Concepto");
        table.addCell("Monto");
        table.addCell("Categora");

        double ingresos = 0, egresos = 0;
        for (Movimiento m : movimientos) {
            table.addCell(m.getFecha().toString());
            table.addCell(m.getTipo());
            table.addCell(m.getConcepto());
            table.addCell("$" + m.getMonto());
            table.addCell(m.getCategoria());

            if (m.getTipo().equals("Ingreso")) ingresos += m.getMonto();
            else egresos += m.getMonto();
        }

        document.add(table);
        document.add(new Paragraph("\nResumen:"));
        document.add(new Paragraph("Total Ingresos: $" + ingresos));
        document.add(new Paragraph("Total Egresos: $" + egresos));
        document.add(new Paragraph("Utilidad: $" + (ingresos - egresos)));

        document.close();
    }

    public void generarReporteExcel(String ruta, List<Contribuyente> contribuyentes) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Contribuyentes");

        Row header = sheet.createRow(0);
        String[] columns = {"ID", "Nombre", "RFC", "CURP", "Regimen", "Email"};
        for (int i = 0; i < columns.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(columns[i]);
        }

        int rowNum = 1;
        for (Contribuyente c : contribuyentes) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(c.getId());
            row.createCell(1).setCellValue(c.getNombre());
            row.createCell(2).setCellValue(c.getRfc());
            row.createCell(3).setCellValue(c.getCurp());
            row.createCell(4).setCellValue(c.getRegimen());
            row.createCell(5).setCellValue(c.getEmail());
        }

        try (FileOutputStream fileOut = new FileOutputStream(ruta)) {
            workbook.write(fileOut);
        }
        workbook.close();
    }
}
