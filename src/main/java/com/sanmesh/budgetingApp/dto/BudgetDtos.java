package com.sanmesh.budgetingApp.dto;

import java.util.List;

public class BudgetDtos {

    public static class CreateBudgetRequest {
        public String username;
        public Double totalBudget;
    }

    public static class EditBudgetRequest {
        public String username;
        public Double totalBudget;
    }

    public static class ComponentDto {
        public String category;
        public Double amount;
    }

    public static class AddComponentsRequest {
        public String username;
        public List<ComponentDto> components;
    }

    public static class EditComponentsRequest {
        public String username;
        public List<ComponentDto> components;
        public List<String> deleteCategories;
    }

    public static class BudgetInfoResponse {
        public Double totalBudget;
        public List<ComponentDto> components;
    }

    public static class ExpenseCategoryDto {
        public String category;
        public Double amount;
    }

    public static class ExpenseSummaryResponse {
        public Double totalExpenses;
        public List<ExpenseCategoryDto> byCategory;
    }
}
