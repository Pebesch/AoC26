package ch.bbcag.day1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FileParserImpl implements FileParser {
    private final String filename;
    private final List<Integer> instructions;

    public FileParserImpl(String filename) {
        this.filename = filename;
        this.instructions = new ArrayList<>();
    }

    private int parseInstruction(String instruction) {
        if(instruction == null || instruction.isBlank()) {
            return 0;
        } else {
            return Integer.parseInt(instruction);
        }
    }

    @Override
    public List<Integer> parseInstructions() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/" + filename))))) {
            String line;
            while ((line = br.readLine()) != null) {
                instructions.add(parseInstruction(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
            System.out.println(e.getMessage());
        }
        return instructions;
    }
}
