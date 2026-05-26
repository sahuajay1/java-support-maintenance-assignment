import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class DocumentValidator {

    // FIX: Use SLF4J logger instead of printStackTrace
    private static final Logger logger =
            LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {

        try {

            // FIX: Use IllegalArgumentException for expected validation failures
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            // FIX: Check null and empty content safely
            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {

            // FIX: Log validation failures without stack trace flooding
            logger.warn("Validation failed: {}", e.getMessage());

            // FIX: Return ValidationResult instead of null
            ValidationResult result = new ValidationResult();
            return result;

        } catch (Exception e) {

            // FIX: Log unexpected runtime errors properly
            logger.error("Unexpected validation error", e);

            // FIX: Return ValidationResult instead of null
            ValidationResult result = new ValidationResult();
            return result;
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Prevent NullPointerException before calling isValid()
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // FIX: Do not silently swallow exceptions
                logger.error("Batch validation failed", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        // existing validation logic
        return null;
    }

    private void saveResult(ValidationResult result) {
        // existing save logic
    }
}