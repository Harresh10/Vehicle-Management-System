package com.example.vehicle_rental_management;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Ensures the {@code Data} directory and backing text files exist before any controller reads or writes them.
 */
public final class DataStore {

    public static final String DATA_DIR = "Data";

    private static final String[] DATA_FILES = {
            "users.txt",
            "userdetails.txt",
            "security_questions.txt",
            "vehicles.txt",
            "vehicle_owners.txt",
            "added_cars.txt",
            "reports.txt",
            "booking_confirmation.txt",
            "rented_cars.txt",
            "admins.txt"
    };

    private DataStore() {
    }

    private static Path dataRoot() {
        return Paths.get(DATA_DIR);
    }

    /**
     * Creates {@code Data/} and any missing data files as empty files.
     */
    public static void ensureDataFiles() throws IOException {
        Files.createDirectories(dataRoot());
        for (String name : DATA_FILES) {
            Path file = dataRoot().resolve(name);
            if (!Files.exists(file)) {
                Files.createFile(file);
            }
        }
    }
}
