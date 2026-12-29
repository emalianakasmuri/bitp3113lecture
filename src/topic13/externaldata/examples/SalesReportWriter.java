/*
 * File name : SalesReportWriter.java
 * Purpose   : Writes the lines of an order and the total sales into a
 *             plain text report file.
 * Topic     : Topic 13 - External Data Sources (13.1.2)
 * Component : McDonald's Order and Sales System - sales report file
 */
package topic13.externaldata.examples;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * This class writes a simple daily sales report to a text file. If the file
 * already exists, its old content is replaced.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class SalesReportWriter {

    // Line used to separate the parts of the report
    private static final String SEPARATOR = "-".repeat(44);

    /**
     * Writes the sales report to a file.
     *
     * @param reportFile the path of the report file to create
     * @param lines      the order lines to include in the report
     * @return the total sales in RM
     * @throws IOException if the folder or the file cannot be created or written
     */
    public double writeReport(Path reportFile, ArrayList<OrderedProduct> lines)
            throws IOException {

        // Step 1: Make sure the folder exists before the file is created
        Path folder = reportFile.toAbsolutePath().getParent();
        Files.createDirectories(folder);

        double total = 0.0;

        // Step 2: Open the file for writing. newBufferedWriter() creates the
        // file, or empties it first if it already exists.
        try (BufferedWriter writer = Files.newBufferedWriter(reportFile)) {

            // Step 3: Write the heading. newLine() ends each line correctly
            // for the operating system (Windows, macOS or Linux).
            writer.write("McDonald's Daily Sales Report");
            writer.newLine();
            writer.write("Date: " + LocalDate.now());
            writer.newLine();
            writer.write(SEPARATOR);
            writer.newLine();
            writer.write(String.format("%-18s %8s %14s", "Product", "Qty", "Subtotal (RM)"));
            writer.newLine();

            // Step 4: Write one line for every OrderedProduct
            for (OrderedProduct line : lines) {
                writer.write(String.format("%-18s %8d %14.2f",
                        line.getOrderedProduct().getName(),
                        line.getQuantity(),
                        line.getSubTotal()));
                writer.newLine();
                total += line.getSubTotal();
            }

            // Step 5: Write the total at the end of the report
            writer.write(SEPARATOR);
            writer.newLine();
            writer.write(String.format("%-27s %14.2f", "Total sales (RM)", total));
            writer.newLine();
        }
        // The writer is closed here, so all text is saved to the disk
        return total;
    }
}
