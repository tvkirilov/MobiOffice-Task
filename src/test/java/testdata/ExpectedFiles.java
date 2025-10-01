package testdata;


import java.util.List;

/**
 * Holds static test data for validation of expected files.
 */
public class ExpectedFiles {

    /**
     * Provides a predefined list of file names expected to appear
     * in the "Recent Files" section of the app.
     *
     * @return an immutable {@link List} of expected file names
     */
    public static List<String> expectedRecentFiles() {
        return List.of(
                "AttachFilePDF.pdf",
                "Slideshow.pptx",
                "Bold Italic Underline.docx",
                "CellStyle.xlsx"
        );
    }
}