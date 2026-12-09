package tn.esprit.tpautoloc.web.controller;

import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import tn.esprit.tpautoloc.exception.InvalidDateRangeException;
import tn.esprit.tpautoloc.exception.ResourceNotFoundException;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erreurs de validation Bean Validation : { "champ": "message", ... }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> erreurs = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err ->
                erreurs.put(err.getField(), err.getDefaultMessage())
        );

        return ResponseEntity.badRequest().body(erreurs);
    }

    // Paramètre de requête invalide (enum, date, nombre...)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        Class<?> type = ex.getRequiredType();
        String message;

        if (type != null && type.isEnum()) {
            String valeurs = Arrays.stream(type.getEnumConstants())
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));

            message = "Valeur '" + ex.getValue() + "' invalide pour le paramètre '"
                    + ex.getName() + "'. Valeurs acceptées : " + valeurs;
        } else {
            message = "Valeur '" + ex.getValue() + "' invalide pour le paramètre '"
                    + ex.getName() + "'.";
        }

        return build(HttpStatus.BAD_REQUEST, message);
    }

    // Paramètre de requête manquant
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, String>> handleMissingParam(
            MissingServletRequestParameterException ex) {

        return build(HttpStatus.BAD_REQUEST,
                "Le paramètre '" + ex.getParameterName() + "' est obligatoire.");
    }

    // Période de dates invalide (début après fin)
    @ExceptionHandler(InvalidDateRangeException.class)
    public ResponseEntity<Map<String, String>> handleInvalidDateRange(
            InvalidDateRangeException ex) {

        return build(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // Ressource introuvable
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            ResourceNotFoundException ex) {

        return build(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // Mauvaise requête
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(
            IllegalArgumentException ex) {

        return build(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // Conflit
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleConflict(
            IllegalStateException ex) {

        return build(HttpStatus.CONFLICT, ex.getMessage());
    }

    // Plusieurs résultats pour une méthode qui retourne un Optional
    @ExceptionHandler(IncorrectResultSizeDataAccessException.class)
    public ResponseEntity<Map<String, String>> handleNonUnique(
            IncorrectResultSizeDataAccessException ex) {

        return build(HttpStatus.CONFLICT,
                "Plusieurs résultats correspondent à cette recherche. Utilisez l'endpoint de recherche qui retourne une liste.");
    }

    private ResponseEntity<Map<String, String>> build(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("message", message));
    }
}