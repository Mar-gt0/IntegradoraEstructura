package com.example.biblioteca.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoryActions {
    private String actionType;  // "CREATE_LOAN" o "ADD_TO_WAITLIST" // Enum
    private Integer userId;
    private Integer bookId;
    private Integer loanId;     // solo aplica para CREATE_LOAN
    
    // Para revertir CREATE_LOAN:
    private Integer previousAvailableCopies;
}
