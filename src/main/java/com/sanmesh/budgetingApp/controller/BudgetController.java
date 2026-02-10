package com.sanmesh.budgetingApp;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sanmesh.budgetingApp.dto.BudgetDtos;

@RestController
@RequestMapping("/api/budget")
public class BudgetController {

    private final BudgetService service;

    public BudgetController(BudgetService service) { this.service = service; }

    @PostMapping("/createMonthlyBudget")
    public ResponseEntity<?> createMonthlyBudget(@RequestBody BudgetDtos.CreateBudgetRequest req) {
        MonthlyBudget mb = service.createOrUpdateBudget(req.username, req.totalBudget);
        return ResponseEntity.ok(mb);
    }

    @PutMapping("/editMonthlyBudget")
    public ResponseEntity<?> editMonthlyBudget(@RequestBody BudgetDtos.EditBudgetRequest req) {
        MonthlyBudget mb = service.editBudget(req.username, req.totalBudget);
        return ResponseEntity.ok(mb);
    }

    @PostMapping("/addBudgetComponents")
    public ResponseEntity<?> addBudgetComponents(@RequestBody BudgetDtos.AddComponentsRequest req) {
        List<BudgetComponent> comps = req.components.stream().map(c -> new BudgetComponent(req.username, c.category, c.amount)).collect(Collectors.toList());
        List<BudgetComponent> out = service.addComponents(req.username, comps);
        return ResponseEntity.ok(out);
    }

    @GetMapping("/getBudgetInfo")
    public ResponseEntity<?> getBudgetInfo(@RequestParam String username) {
        MonthlyBudget mb = service.getBudget(username);
        List<BudgetComponent> comps = service.listComponents(username);
        BudgetDtos.BudgetInfoResponse resp = new BudgetDtos.BudgetInfoResponse();
        resp.totalBudget = mb == null ? 0.0 : mb.getTotalBudget();
        resp.components = comps.stream().map(c -> { BudgetDtos.ComponentDto d = new BudgetDtos.ComponentDto(); d.category = c.getCategory(); d.amount = c.getAmount(); return d; }).collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/users/{username}/budget")
    public ResponseEntity<?> getBudgetForUser(@PathVariable String username) {
        MonthlyBudget mb = service.getBudget(username);
        if (mb == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mb);
    }

    @GetMapping("/users/{username}/components")
    public ResponseEntity<?> getComponentsForUser(@PathVariable String username) {
        List<BudgetComponent> comps = service.listComponents(username);
        List<BudgetDtos.ComponentDto> resp = comps.stream().map(c -> {
            BudgetDtos.ComponentDto d = new BudgetDtos.ComponentDto(); d.category = c.getCategory(); d.amount = c.getAmount(); return d;
        }).collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/editBudgetComponents")
    public ResponseEntity<?> editBudgetComponents(@RequestBody BudgetDtos.EditComponentsRequest req) {
        List<BudgetComponent> comps = req.components == null ? null : req.components.stream().map(c -> new BudgetComponent(req.username, c.category, c.amount)).collect(Collectors.toList());
        service.editComponents(req.username, comps, req.deleteCategories);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/monthlyExpense")
    public ResponseEntity<?> getMonthlyExpense(@RequestParam String username, @RequestParam int month, @RequestParam int year) {
        BudgetService.ExpenseSummary s = service.getMonthlyExpenseSummary(username, month, year);
        return ResponseEntity.ok(s);
    }

    @GetMapping("/quarterExpense")
    public ResponseEntity<?> getQuarterExpense(@RequestParam String username, @RequestParam int quarter, @RequestParam int year) {
        BudgetService.ExpenseSummary s = service.getQuarterExpenseSummary(username, quarter, year);
        return ResponseEntity.ok(s);
    }
}
