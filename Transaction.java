import java.time.LocalDateTime;

public record Transaction(
        LocalDateTime timestamp,
        String type,
        double amount,
        double resultingBalance
) {}
