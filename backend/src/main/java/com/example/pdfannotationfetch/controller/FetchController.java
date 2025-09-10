
package com.example.pdfannotationfetch.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/app_admin/api")
public class FetchController {

    @PostMapping(value = "/fetch-create-table/", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Map<String, Object>> fetchCreateTable(@RequestBody Map<String, Object> body) {
        // For demo: return a sample response similar to what you provided.
        Map<String, Object> item = new HashMap<>();
        item.put("id", 124);

        Map<String, Object> annotation = new HashMap<>();
        Map<String, Object> bbox = new HashMap<>();
        bbox.put("x1", 0.1757);
        bbox.put("x2", 0.2654);
        bbox.put("y1", 0.0139);
        bbox.put("y2", 0.0159);
        annotation.put("bbox", bbox);
        annotation.put("page", 1);
        annotation.put("field_id", 124);
        annotation.put("field_name", "Application_Date");
        annotation.put("field_header", "Account Details");
        annotation.put("process", 49);
        annotation.put("form_id", 20);

        item.put("annotation", annotation);
        item.put("table_name", "table_49_qc");
        item.put("field_name", "Application_Date");
        item.put("field_type", "DateField");
        item.put("max_length", 0);
        item.put("relation_type", "");
        item.put("related_table_name", "");
        item.put("related_field", "");
        item.put("group", 1);
        item.put("field_header", "Account Details");
        item.put("placeholder", "Application Date");
        item.put("required", false);
        item.put("field_options", "[]");
        item.put("types", "date");
        item.put("validation_code", null);
        item.put("required_if", null);
        item.put("regex_ptn", null);
        item.put("form_id", 20);
        item.put("process_id", "49");

        return Arrays.asList(item);
    }
}
