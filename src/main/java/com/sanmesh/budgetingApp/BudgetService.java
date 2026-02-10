package com.sanmesh.budgetingApp;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class BudgetService {

    private final MonthlyBudgetRepository budgetRepo;
    private final BudgetComponentRepository compRepo;
    private final BillRepository billRepo;

    public BudgetService(MonthlyBudgetRepository budgetRepo, BudgetComponentRepository compRepo, BillRepository billRepo) {
        this.budgetRepo = budgetRepo;
        this.compRepo = compRepo;
        this.billRepo = billRepo;
    }

    public MonthlyBudget createOrUpdateBudget(String username, Double total) {
        MonthlyBudget mb = budgetRepo.findByUsername(username).orElse(new MonthlyBudget(username, total));
        mb.setTotalBudget(total);
        mb.setUsername(username);
        return budgetRepo.save(mb);
    }

    public MonthlyBudget editBudget(String username, Double total) {
        return createOrUpdateBudget(username, total);
    }

    public BudgetComponent addComponent(String username, String category, Double amount) {
        // if exists update
        List<BudgetComponent> existing = compRepo.findByUsername(username).stream()
                .filter(c -> c.getCategory().equals(category))
                .collect(Collectors.toList());
        if (!existing.isEmpty()) {
            BudgetComponent c = existing.get(0);
            c.setAmount(amount);
            return compRepo.save(c);
        }
        BudgetComponent comp = new BudgetComponent(username, category, amount);
        return compRepo.save(comp);
    }

    public List<BudgetComponent> addComponents(String username, List<BudgetComponent> comps) {
        List<BudgetComponent> out = new ArrayList<>();
        for (BudgetComponent c : comps) {
            out.add(addComponent(username, c.getCategory(), c.getAmount()));
        }
        return out;
    }

    public void editComponents(String username, List<BudgetComponent> comps, List<String> deleteCategories) {
        if (deleteCategories != null) {
            for (String cat : deleteCategories) compRepo.deleteByUsernameAndCategory(username, cat);
        }
        if (comps != null) {
            addComponents(username, comps);
        }
    }

    public List<BudgetComponent> listComponents(String username) {
        return compRepo.findByUsername(username);
    }

    public MonthlyBudget getBudget(String username) {
        return budgetRepo.findByUsername(username).orElse(null);
    }

    public Map<String, Double> getExpensesByCategoryForRange(String username, LocalDate start, LocalDate end) {
        List<Bill> bills = billRepo.findByUsernameAndDateBetween(username, start, end);
        Map<String, Double> map = new HashMap<>();
        for (Bill b : bills) {
            map.put(b.getCategory(), map.getOrDefault(b.getCategory(), 0.0) + (b.getPrice() == null ? 0.0 : b.getPrice()));
        }
        return map;
    }

    public ExpenseSummary getMonthlyExpenseSummary(String username, int month, int year) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();
        return buildExpenseSummary(username, start, end);
    }

    public ExpenseSummary getQuarterExpenseSummary(String username, int quarter, int year) {
        int startMonth = (quarter - 1) * 3 + 1;
        LocalDate start = YearMonth.of(year, startMonth).atDay(1);
        LocalDate end = YearMonth.of(year, startMonth + 2).atEndOfMonth();
        return buildExpenseSummary(username, start, end);
    }

    private ExpenseSummary buildExpenseSummary(String username, LocalDate start, LocalDate end) {
        Map<String, Double> byCat = getExpensesByCategoryForRange(username, start, end);
        double total = byCat.values().stream().mapToDouble(Double::doubleValue).sum();
        ExpenseSummary s = new ExpenseSummary();
        s.totalExpenses = total;
        s.byCategory = byCat.entrySet().stream().map(e -> new ExpenseSummary.CategoryAmount(e.getKey(), e.getValue())).collect(Collectors.toList());
        return s;
    }

    public Bill addBill(String username, String billName, Double price, String category, LocalDate date) {
        Bill b = new Bill(username, billName, price, category, date == null ? LocalDate.now() : date);
        return billRepo.save(b);
    }

    public Bill editBill(Long billId, String billName, Double price, String category, LocalDate date) {
        return billRepo.findById(billId).map(b -> {
            if (billName != null) b.setBillName(billName);
            if (price != null) b.setPrice(price);
            if (category != null) b.setCategory(category);
            if (date != null) b.setDate(date);
            return billRepo.save(b);
        }).orElse(null);
    }

    public List<Bill> getBills(String username, LocalDate start, LocalDate end) {
        if (start != null && end != null) return billRepo.findByUsernameAndDateBetween(username, start, end);
        return billRepo.findByUsername(username);
    }

    public void deleteBill(Long id) { billRepo.deleteById(id); }

    public static class ExpenseSummary {
        public double totalExpenses;
        public List<CategoryAmount> byCategory;
        public static class CategoryAmount { public String category; public double amount; public CategoryAmount(String c, double a) { this.category = c; this.amount = a; } }
    }
}
