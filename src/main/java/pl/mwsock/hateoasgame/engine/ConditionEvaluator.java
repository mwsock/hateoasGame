package pl.mwsock.hateoasgame.engine;

import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Serwis do ewaluacji warunków SpEL na podstawie zmiennych gry
 */
@Service
@Slf4j
public class ConditionEvaluator {
    
    private final SpelExpressionParser parser = new SpelExpressionParser();
    
    /**
     * Ewaluuj warunek SpEL na podstawie zmiennych gry
     * @param condition Warunek do ewaluacji (np. "puzzle_solved == true" lub "always")
     * @param variables Zmienne gry
     * @return true jeśli warunek jest spełniony
     */
    public boolean evaluate(String condition, Map<String, String> variables) {
        if (condition == null || condition.equalsIgnoreCase("always")) {
            return true;
        }
        
        try {
            Expression expr = parser.parseExpression(condition);
            StandardEvaluationContext context = new StandardEvaluationContext();
            
            // Dodaj zmienne do kontekstu, konwertując stringi na odpowiednie typy
            variables.forEach((key, value) -> {
                Object convertedValue = convertValue(value);
                context.setVariable(key, convertedValue);
            });
            
            Object result = expr.getValue(context);
            boolean evaluation = (Boolean) result;
            
            log.debug("Condition '{}' evaluated to: {}", condition, evaluation);
            return evaluation;
            
        } catch (Exception e) {
            log.error("Failed to evaluate condition '{}': {}", condition, e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Konwertuj string value na odpowiedni typ
     */
    private Object convertValue(String value) {
        if (value == null) {
            return null;
        }
        
        // Konwertuj na boolean
        if ("true".equalsIgnoreCase(value)) {
            return true;
        }
        if ("false".equalsIgnoreCase(value)) {
            return false;
        }
        
        // Konwertuj na number
        if (value.matches("-?\\d+")) {
            return Integer.parseInt(value);
        }
        if (value.matches("-?\\d+\\.\\d+")) {
            return Double.parseDouble(value);
        }
        
        // Zwróć jako string
        return value;
    }
}