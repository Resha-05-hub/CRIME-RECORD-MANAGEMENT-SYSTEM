package com.wipro.crms.entity;

public class InvestigationUpdate {
    private String updateId;
    private String caseId;
    private String date;
    private String description;

    public InvestigationUpdate(String updateId, String caseId, String date, String description) {
        this.updateId = updateId;
        this.caseId = caseId;
        this.date = date;
        this.description = description;
    }

    public String getCaseId() { 
    	return caseId; 
    	}
    public String getDescription() {
    	return description;
    	}
}