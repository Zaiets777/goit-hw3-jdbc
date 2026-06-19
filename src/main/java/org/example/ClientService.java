package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClientService {
    private Connection connection;

    public ClientService(Connection connection) {
        this.connection = connection;
    }

    // Перевірка імені (валідація)
    private void validateName(String name) {
        if (name == null || name.length() < 2 || name.length() > 1000) {
            throw new IllegalArgumentException("Ім'я клієнта має бути від 2 до 1000 символів.");
        }
    }

    // 1. СТВОРЕННЯ (Create)
    public long create(String name) {
        validateName(name);
        String sql = "INSERT INTO client (name) VALUES (?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }

    // 2. ЧИТАННЯ (Read)
    public String getById(long id) {
        String sql = "SELECT name FROM client WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("name");
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        throw new IllegalArgumentException("Клієнта з ID " + id + " не знайдено.");
    }

    // 3. ОНОВЛЕННЯ (Update)
    public void setName(long id, String name) {
        validateName(name);
        String sql = "UPDATE client SET name = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setLong(2, id);
            int updatedRows = pstmt.executeUpdate();

            if (updatedRows == 0) {
                throw new IllegalArgumentException("Клієнта з ID " + id + " не знайдено.");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 4. ВИДАЛЕННЯ (Delete)
    public void deleteById(long id) {
        String sql = "DELETE FROM client WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            int deletedRows = pstmt.executeUpdate();

            if (deletedRows == 0) {
                throw new IllegalArgumentException("Клієнта з ID " + id + " не знайдено.");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 5. СПИСОК УСІХ (List All)
    public List<Client> listAll() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT id, name FROM client";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                clients.add(new Client(rs.getLong("id"), rs.getString("name")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return clients;
    }

    // ТЕСТУВАННЯ
    public static void main(String[] args) {
        // Отримуємо підключення (тут автоматично спрацює Flyway)
        Connection conn = Database.getInstance().getConnection();
        ClientService clientService = new ClientService(conn);

        System.out.println("--- Початок тестування CRUD ---");

        // Тест 1: Створення
        long newId = clientService.create("NVIDIA");
        System.out.println("Створено нового клієнта з ID: " + newId);

        // Тест 2: Отримання по ID
        System.out.println("Ім'я клієнта під ID " + newId + ": " + clientService.getById(newId));

        // Тест 3: Оновлення
        clientService.setName(newId, "NVIDIA Corporation");
        System.out.println("Оновлене ім'я: " + clientService.getById(newId));

        // Тест 4: Список усіх
        System.out.println("Усі клієнти в базі:");
        clientService.listAll().forEach(System.out::println);

        // Тест 5: Видалення
        clientService.deleteById(newId);
        System.out.println("Клієнта NVIDIA видалено.");
    }
}