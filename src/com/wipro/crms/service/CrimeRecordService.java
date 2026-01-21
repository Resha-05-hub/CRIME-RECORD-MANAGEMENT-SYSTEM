package com.wipro.crms.service;

import java.util.ArrayList;
import com.wipro.crms.entity.*;
import com.wipro.crms.util.*;

public class CrimeRecordService {
    private ArrayList<CrimeCase> cases;
    private ArrayList<Suspect> suspects;
    private ArrayList<InvestigationUpdate> updates;

    public CrimeRecordService(ArrayList<CrimeCase> cases, ArrayList<Suspect> suspects, ArrayList<InvestigationUpdate> updates) {
        this.cases = cases;
        this.suspects = suspects;
        this.updates = updates;
    }

    public void addCrimeCase(CrimeCase crime) {
        if (crime.getDescription() != null && !crime.getDescription().trim().isEmpty()) {
            String status = crime.getStatus();
            if (status.equals("OPEN") || status.equals("UNDER INVESTIGATION") || status.equals("CLOSED")) {
                this.cases.add(crime);
            }
        }
    }

    public CrimeCase findCrimeCase(String caseId) throws CaseNotFoundException {
        for (CrimeCase c : cases) {
            if (c.getCaseId().equals(caseId)) {
                return c;
            }
        }
        throw new CaseNotFoundException();
    }

    public void addSuspectToCase(String caseId, Suspect suspect) throws CaseNotFoundException, InvalidCrimeOperationException {
        findCrimeCase(caseId); 
        for (Suspect s : suspects) {
            if (s.getSuspectId().equals(suspect.getSuspectId())) {
                throw new InvalidCrimeOperationException();
            }
        }
        suspects.add(suspect);
    }

    public void updateCaseStatus(String caseId, String newStatus) throws CaseNotFoundException, InvalidCrimeOperationException {
        CrimeCase c = findCrimeCase(caseId);
        String current = c.getStatus();

        boolean isValidFlow = false;
        if (current.equals("OPEN") && newStatus.equals("UNDER INVESTIGATION")) isValidFlow = true;
        else if (current.equals("UNDER INVESTIGATION") && newStatus.equals("CLOSED")) isValidFlow = true;
        
        if (!isValidFlow) {
            throw new InvalidCrimeOperationException();
        }
        c.setStatus(newStatus);
    }

    public void addInvestigationUpdate(InvestigationUpdate update) throws CaseNotFoundException, InvalidCrimeOperationException {
        findCrimeCase(update.getCaseId());
        if (update.getDescription() == null || update.getDescription().trim().isEmpty()) {
            throw new InvalidCrimeOperationException();
        }
        updates.add(update);
    }

    public ArrayList<Suspect> getCaseSuspects(String caseId) throws CaseNotFoundException {
        findCrimeCase(caseId);
        return this.suspects; 
    }

    public ArrayList<InvestigationUpdate> getCaseUpdates(String caseId) throws CaseNotFoundException {
        findCrimeCase(caseId);
        ArrayList<InvestigationUpdate> caseSpecificUpdates = new ArrayList<>();
        for (InvestigationUpdate iu : updates) {
            if (iu.getCaseId().equals(caseId)) {
                caseSpecificUpdates.add(iu);
            }
        }
        return caseSpecificUpdates;
    }

    public String generateCaseSummary(String caseId) {
        try {
            CrimeCase c = findCrimeCase(caseId);
            String summary = "Summary for " + c.getCaseId() + ":\n";
            summary += "Type: " + c.getCrimeType() + "\n";
            summary += "Status: " + c.getStatus() + "\n";
            
            summary += "Suspects: ";
            for (Suspect s : suspects) {
                summary += s.getName() + " ";
            }
            
            summary += "\nUpdates: ";
            for (InvestigationUpdate iu : getCaseUpdates(caseId)) {
                summary += iu.getDescription() + ". ";
            }
            
            return summary;
        } catch (CaseNotFoundException e) {
            return "Case not found.";
        }
    }
}
