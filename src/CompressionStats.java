public class CompressionStats {
    public static String generateReport(String original, String compressed) {
        int originalSize = original.length();
        int compressedSize = compressed.length();
        int spaceSaved = originalSize - compressedSize;
        double percentageSaved = 0;
        if (originalSize > 0) {
            percentageSaved = (double) spaceSaved / originalSize * 100;
        }
        String report = "=== COMPRESSION REPORT ===\n";
        report += "Input Size: " + originalSize + " chars\n";
        report += "Output Size: " + compressedSize + " chars\n";
        report += "Space Saved: " + spaceSaved + " chars\n";
        report += "Percentage Saved: " + String.format("%.2f", percentageSaved) + "%\n";
        if (compressedSize > originalSize) {
            report += "Warning: Compression increased file size!\n";
            report += "Status: EXPANDED\n";
        } else {
            report += "Status: SUCCESS\n";
        }
        return report;
    }
}