
package com.broker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MessageRepository {

    public void saveMessage(Message message) {

        String sql = "INSERT INTO messages (id, content, status) VALUES (?, ?, ?)";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, message.getId());
            statement.setString(2, message.getContent());
            statement.setString(3, "PENDING");

            statement.executeUpdate();

            System.out.println("Saved in MySQL: " + message.getContent());

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to save message", e);
        }
    }

    public void markProcessed(String messageId) {

        String sql = "UPDATE messages SET status = ? WHERE id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, "PROCESSED");
            statement.setString(2, messageId);

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Unable to update message", e);
        }
    }

    public void incrementRetryCount(String messageId) {

        String sql = "UPDATE messages SET retry_count = retry_count + 1 WHERE id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, messageId);

            statement.executeUpdate();

            System.out.println("Retry count updated for: " + messageId);

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Unable to increment retry count", e
            );
        }
    }
}
