package com.api.api.exeception;

import com.api.api.model.Cours;

public class CoursNotFoundException extends RuntimeException {
    public CoursNotFoundException(Long id) {
        super("Cours non trouvé avec l'ID: " + id);
    }
    
}

public class BusinessValidationException extends RuntimeException {
    public BusinessValidationException(String message) {
        super(message);
    }
}

