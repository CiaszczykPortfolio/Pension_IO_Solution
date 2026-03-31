import java.io.*;
import java.nio.file.*;

public class PensjeTest {
    public static void main(String[] args) throws Exception {
        File dir = new File("tests");
        String[] files = new File("tests").list((d, name) -> name.endsWith(".in"));

        if (files == null) {
            System.out.println("Directory not found: " + dir.getAbsolutePath());
            return;
        }

        for (String inFile : files) {
            String base = inFile.replace(".in", "");
            String outFile = "tests/" + base + ".out";

            Process p = new ProcessBuilder(
                    "/home/damian/.jdks/openjdk-26/bin/java",
                    "-cp",
                    "/home/damian/IdeaProjects/plakatowanie/out/production/plakatowanie",
                    "Pensje"
            )
                    .redirectInput(new File("/home/damian/IdeaProjects/plakatowanie/tests/" + inFile))
                    .redirectOutput(ProcessBuilder.Redirect.PIPE)
                    .start();

            String result = new String(p.getInputStream().readAllBytes());
            String expected = Files.readString(Path.of(outFile));

            if (result.equals(expected)) {
                System.out.println(base + ": PASS");
            } else {
                System.out.println(base + ": FAIL");
            }
        }
    }
}
