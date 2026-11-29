import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

/** Checks the actual saved plan and workbook; it does not test a live portal. */
public class Lab2DesignCheck {
    private static Document xml(ZipFile zip, String path) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        return factory.newDocumentBuilder().parse(zip.getInputStream(zip.getEntry(path)));
    }
    private static String value(Document doc, String address, List<String> strings) {
        NodeList cells = doc.getElementsByTagNameNS("*", "c");
        for (int i = 0; i < cells.getLength(); i++) {
            Element c = (Element) cells.item(i);
            if (!c.getAttribute("r").equals(address)) continue;
            NodeList v = c.getElementsByTagNameNS("*", "v");
            if (v.getLength() == 0) return c.getTextContent();
            String text = v.item(0).getTextContent();
            return c.getAttribute("t").equals("s") ? strings.get(Integer.parseInt(text)) : text;
        }
        return "";
    }
    public static void main(String[] args) throws Exception {
        long sections = Files.readAllLines(Path.of("test-plan.md")).stream().filter(s -> s.matches("## \\d+\\..*")).count();
        if (sections != 11) throw new IllegalStateException("The plan must have 11 sections");
        System.out.println("PLAN: " + sections + " required sections found");
        try (ZipFile zip = new ZipFile("lab02-course-registration.xlsx")) {
            List<String> strings = new ArrayList<>();
            Document shared = xml(zip, "xl/sharedStrings.xml");
            NodeList entries = shared.getElementsByTagNameNS("*", "si");
            for (int i = 0; i < entries.getLength(); i++) strings.add(entries.item(i).getTextContent());
            Document tc = xml(zip, "xl/worksheets/sheet1.xml");
            Document rtm = xml(zip, "xl/worksheets/sheet2.xml");
            System.out.println("\nTEST CASE     REQUIREMENT    TYPE        PORTAL STATUS");
            int positive = 0, negative = 0;
            for (int row = 2; row <= 13; row++) {
                String type = value(tc, "D" + row, strings);
                String status = value(tc, "J" + row, strings);
                if (!status.equals("Not Run")) throw new IllegalStateException("Unexpected portal result");
                if (type.equals("Positive")) positive++; else if (type.equals("Negative")) negative++;
                System.out.printf("%-13s %-14s %-11s %s%n",value(tc,"A"+row,strings),value(tc,"B"+row,strings),type,status);
            }
            System.out.println("Cases: " + (positive+negative) + " | Positive: " + positive + " | Negative: " + negative);
            System.out.println("\nRTM: REQUIREMENT   TEST COUNT   COVERED");
            int[] expected = {4, 1, 2, 1, 4};
            for (int row = 2; row <= 6; row++) {
                int count = (int) Double.parseDouble(value(rtm,"D"+row,strings));
                if (count != expected[row-2]) throw new IllegalStateException("Unexpected RTM count");
                System.out.printf("%-18s %-12d %s%n",value(rtm,"A"+row,strings),count,value(rtm,"E"+row,strings));
            }
            double coverage = Double.parseDouble(value(rtm,"G2",strings));
            if (coverage != 1.0) throw new IllegalStateException("Coverage is incomplete");
            System.out.printf("Requirement design coverage: %.1f%%%n",100*coverage);
            System.out.println("DESIGN CHECK PASSED. Portal cases have not been executed.");
        }
    }
}
