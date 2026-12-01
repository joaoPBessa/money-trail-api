package com.moneytrail.api.expensetype;

class ExpenseTypeTestRequests {

    private ExpenseTypeTestRequests() {
    }

    record Request(String title, String description, String color) {
    }

    record RequestNoDescription(String title, String color) {
    }
}
