
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
// Original class: DocumentValidator
public class Task5 {
 
    private static final Logger logger = LoggerFactory.getLogger(Task5.class); // FIX: use SLF4J logger instead of e.printStackTrace()
 
    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                throw new IllegalArgumentException("Document is null"); // FIX: specific exception type for an EXPECTED validation failure, instead of generic RuntimeException — lets us catch it separately from a genuinely unexpected error
            }
            String content = doc.extractContent();
            if (content.isEmpty()) {
                throw new IllegalArgumentException("Empty content"); // FIX: same reasoning — expected validation failure, not a real bug
            }
            return runValidationRules(content);
        } catch (IllegalArgumentException e) {
            logger.warn("Validation failed: {}", e.getMessage()); // FIX issue 1: expected failures logged at WARN with just the message, not a full stack trace — stops log flooding
            return new ValidationResult(false, e.getMessage()); // FIX issue 2: never return null — return a proper "invalid" result so callers don't get an NPE
        } catch (Exception e) {
            logger.error("Unexpected error during validation", e); // FIX: genuinely unexpected errors still get logged with full stack trace, at ERROR level, so they're easy to find
            return new ValidationResult(false, "Unexpected error: " + e.getMessage());
        }
    }
 
    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);
                if (r != null && r.isValid()) { // FIX issue 3: defensive null-check before calling isValid()
                    saveResult(r);
                }
            } catch (Exception e) {
                logger.error("Unexpected error while validating a document", e); // FIX issue 4: was silently swallowed (empty catch) — now logged so real failures are visible to the support team
            }
        }
    }
 