package resumescreening;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class ResumeAnalyzer {

    // Score = matched required skills / total required skills * 100
    public double analyzeResume(String resumePath, String requiredSkills)
            throws Exception {
        String resumeText = Files.readString(Path.of(resumePath))
                                 .toLowerCase(Locale.ROOT);

        String[] skills = requiredSkills.split(",");
        int total = 0;
        int matched = 0;

        for (String skill : skills) {
            String cleanSkill = skill.trim().toLowerCase(Locale.ROOT);
            if (!cleanSkill.isEmpty()) {
                total++;
                if (resumeText.contains(cleanSkill)) {
                    matched++;
                }
            }
        }

        if (total == 0) {
            throw new IllegalArgumentException("Enter at least one required skill.");
        }

        return (matched * 100.0) / total;
    }
}
