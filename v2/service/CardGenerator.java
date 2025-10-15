package service;

import model.Achievement;
import template.SvgTemplate;
import java.io.IOException;
import java.nio.file.*;

public class CardGenerator {

    private final SvgTemplate template;

    public CardGenerator(SvgTemplate template) {
        this.template = template;
    }

    public String generateCard(Achievement a, String inconPath) {
        String bg1, bg2, accent1, accent2;
        switch (a.getType().toLowerCase()) {
            case "gold" -> { bg1 = bg2 = "#FFD700"; accent1 = accent2 = "#B8860B"; }
            case "silver" -> { bg1 = bg2 = "#C0C0C0"; accent1 = accent2 = "#6E7F80"; }
            case "bronze" -> { bg1 = bg2 = "#CD7F32"; accent1 = accent2 = "#8B4513"; }
            default -> { bg1="#0F172A"; bg2="#111827"; accent1="#22C55E"; accent2="#16A34A";}
        }

        SvgTemplate template = SvgTemplate.createCustom(bg1, bg2, accent1, accent2);

        String[] parts = a.getTitle().split(" ", 2);
        String title1 = parts[0];
        String title2 = (parts.length > 1) ? parts[1] : "";

        return template.render(title1, title2, a.getName(), a.getReason(), inconPath);
    }

    public void saveCard(Path outputDir, String studentName, String svgContent) throws IOException {
        Files.createDirectories(outputDir);
        String fileName = studentName.replaceAll("\\s+", "_") + ".svg";
        Files.writeString(outputDir.resolve(fileName), svgContent);
    }
}
