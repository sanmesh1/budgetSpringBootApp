package com.sanmesh.budgetingApp.dto;

import java.time.LocalDate;

public class BillDtos {
    public static class AddBillRequest {
        public String username;
        public String billName;
        public Double price;
        public String category;
        public LocalDate date;
    }

    public static class EditBillRequest {
        public String billName;
        public Double price;
        public String category;
        public LocalDate date;
    }
}
