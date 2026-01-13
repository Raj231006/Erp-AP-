package edu.univ.erp.util;

import edu.univ.erp.data.GradeDAO;
import edu.univ.erp.service.StudentService;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Generates official transcript PDF for a student
 */
public class PDFTranscriptExporter {

    private static final StudentService studentService = new StudentService();

    public static boolean exportTranscript(int studentId, String studentName) {

        GradeDAO dao = new GradeDAO();
        List<String[]> rows = dao.getGrades(studentId);

        if (rows.isEmpty()) return false;

        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream stream = new PDPageContentStream(doc, page);
            PDFont font = PDType1Font.HELVETICA;

            int y = 750;

            write(stream, font, 18, 200, y, "UNIVERSITY TRANSCRIPT");
            y -= 40;

            write(stream, font, 12, 50, y,
                    "Student: " + studentName + " (ID: " + studentId + ")");
            y -= 30;

            write(stream, font, 12, 50, y,
                    String.format("%-10s %-26s %-8s %-12s %-10s",
                            "Course", "Title", "Credits", "Grade", "Points"));
            y -= 20;

            for (String[] row : rows) {

                if (y < 50) {
                    stream.close();
                    page = new PDPage();
                    doc.addPage(page);
                    stream = new PDPageContentStream(doc, page);
                    y = 750;
                }

                String code = row[0];
                String title = row[1];
                String grade = row[2];
                String credits = row[3];
                double points = studentService.getPointsForGrade(grade);

                write(stream, font, 12, 50, y,
                        String.format("%-10s %-26s %-8s %-12s %-10.1f",
                                code, title, credits, grade, points));
                y -= 20;
            }

            stream.close();
            String file = "transcript_" + studentName + ".pdf";
            doc.save(new File(file));
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void write(PDPageContentStream s, PDFont f, int size, int x, int y, String txt)
            throws IOException {

        s.beginText();
        s.setFont(f, size);
        s.newLineAtOffset(x, y);
        s.showText(txt);
        s.endText();
    }
}
