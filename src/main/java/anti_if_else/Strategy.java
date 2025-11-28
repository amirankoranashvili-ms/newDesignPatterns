package anti_if_else;

import java.util.HashMap;
import java.util.Map;

public class Strategy {

    public static void main(String[] args) {
        ReportService rs = new ReportService();
        rs.exportAs("text.txt", "excel");
        rs.exportAs("process.txt", "pdf");
    }

    interface ExportStrategy {
        void export(String file);
    }

    static class PdfExportStrategy implements ExportStrategy {
        @Override
        public void export(String file) {
            System.out.println("Exporting as Pdf");
        }
    }

    static class CsvExportStrategy implements ExportStrategy {
        @Override
        public void export(String file) {
            System.out.println("Exporting as Csv");
        }
    }

    static class ExcelExportStrategy implements ExportStrategy {
        @Override
        public void export(String file) {
            System.out.println("Exporting as Excel");
        }
    }

    static class ReportService {
        static Map<String, ExportStrategy> map;

        static {
            map = new HashMap<>();
            map.put("PDF", new PdfExportStrategy());
            map.put("CSV", new CsvExportStrategy());
            map.put("EXCEL", new ExcelExportStrategy());
        }

        void exportAs(String file, String format) {
            String up = format.toUpperCase();
            if (!map.containsKey(up)) {
                System.out.println("No such format.");
                return;
            }

            map.get(up).export(file);
        }
    }
}
