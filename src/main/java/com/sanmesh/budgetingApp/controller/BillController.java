package com.sanmesh.budgetingApp;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanmesh.budgetingApp.dto.BillDtos;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BudgetService service;

    public BillController(BudgetService service) { this.service = service; }

    @PostMapping("/addBill")
    public ResponseEntity<?> addBill(@RequestBody BillDtos.AddBillRequest req) {
        Bill b = service.addBill(req.username, req.billName, req.price, req.category, req.date);
        return ResponseEntity.ok(b);
    }

    @PutMapping("/editBill/{id}")
    public ResponseEntity<?> editBill(@PathVariable Long id, @RequestBody BillDtos.EditBillRequest req) {
        Bill b = service.editBill(id, req.billName, req.price, req.category, req.date);
        if (b == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(b);
    }

    @GetMapping("/getBills")
    public ResponseEntity<List<Bill>> getBills(@RequestParam String username,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<Bill> bills = service.getBills(username, startDate, endDate);
        return ResponseEntity.ok(bills);
    }

    @DeleteMapping("/deleteBill/{id}")
    public ResponseEntity<?> deleteBill(@PathVariable Long id) {
        service.deleteBill(id);
        return ResponseEntity.ok().build();
    }
}
