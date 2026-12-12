package com.orangehrm.models;

/** Employee test data from testData.json. Fields that a case does not need stay null. */
public record EmployeeData(String firstName, String lastName, String fullName) {
}
