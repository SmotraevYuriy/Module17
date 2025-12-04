package hard;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class UserModel {


    public void encrypt(String inputPath, String outputPath, int shift) throws Exception {
        String content = readFile(inputPath);
        String encrypted = shiftText(content, shift);
        writeFile(outputPath, encrypted);
    }


    public void decrypt(String inputPath, String outputPath, int shift) throws Exception {
        String content = readFile(inputPath);
        String decrypted = shiftText(content, -shift);
        writeFile(outputPath, decrypted);
    }


    private String shiftText(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                int offset = c - base;
                int newOffset = (offset + shift + 26) % 26;
                result.append((char) (base + newOffset));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    private String readFile(String path) throws IOException {
        return new String(Files.readAllBytes(Paths.get(path)));
    }

    private void writeFile(String path, String content) throws IOException {
        Files.write(Paths.get(path), content.getBytes());
    }
}

