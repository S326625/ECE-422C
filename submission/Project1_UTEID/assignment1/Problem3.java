package assignment1;

import edu.stanford.nlp.tagger.maxent.MaxentTagger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Scanner;

public class Problem3 {

    private static String resolveModelPath() {
        String[] candidatePaths = {
            "models/english-left3words-distsim.tagger",
            "./models/english-left3words-distsim.tagger",
            "/models/english-left3words-distsim.tagger"
        };

        for (String candidate : candidatePaths) {
            File file = new File(candidate);
            if (file.exists()) {
                return file.getAbsolutePath();
            }
        }

        URL resource = Problem3.class.getClassLoader().getResource("models/english-left3words-distsim.tagger");
        if (resource != null) {
            try {
                File tempFile = File.createTempFile("english-left3words-distsim", ".tagger");
                tempFile.deleteOnExit();
                try (InputStream in = resource.openStream(); OutputStream out = new FileOutputStream(tempFile)) {
                    byte[] buffer = new byte[8192];
                    int bytesRead;
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                }
                return tempFile.getAbsolutePath();
            } catch (IOException e) {
                System.err.println("Error extracting POS tagger model: " + e.getMessage());
            }
        }

        return "models/english-left3words-distsim.tagger";
    }

    public static String tagSentence(String sentence) {
        try {
            MaxentTagger tagger = new MaxentTagger(resolveModelPath());
            return tagger.tagString(sentence).trim();
        } catch (Exception e) {
            System.err.println("Error initializing POS tagger: " + e.getMessage());
            return "";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            String taggedResult = tagSentence(input);
            System.out.println(taggedResult);
        }
    }
}