package tests;

import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;
import pages.HomePage;
import testdata.ExpectedFiles;
import java.util.List;

public class RecentFilesTest extends BaseTest {

    @Test(description = "Verify that expected files appear in the Recent Files list")
    public void testRecentFilesContainExpected() {
        HomePage home = new HomePage(driver);

        // Retrieve file names
        List<String> files = home.getRecentFileNames();


        List<String> expected = ExpectedFiles.expectedRecentFiles();


        // assert: same set of files, order doesn’t matter
        Assertions.assertThat(files)
                .as("Last opened should contain exactly the expected files (any order)")
                .containsExactlyInAnyOrderElementsOf(expected);
    }
}
