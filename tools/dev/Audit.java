// One compiler task per source. Reuse only the classpath cache.
import javax.tools.*;
import java.io.*;
import java.util.*;
import java.nio.charset.StandardCharsets;

public class Audit {
    public static void main(String[] a) throws Exception {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        StandardJavaFileManager files = javac.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8);
        List<String> options = Arrays.asList(Arrays.copyOfRange(a, 1, a.length));
        BufferedReader paths = new BufferedReader(new InputStreamReader(new FileInputStream(a[0]), "UTF-8"));
        String path;
        while ((path = paths.readLine()) != null) {
            DiagnosticCollector<JavaFileObject> errors = new DiagnosticCollector<>();
            String result = "failed";
            try {
                if (javac.getTask(null, files, errors, options, null, files.getJavaFileObjects(path)).call()) {
                    result = "ok";
                } else {
                    for (Diagnostic<?> error : errors.getDiagnostics()) {
                        if (error.getKind() == Diagnostic.Kind.ERROR) {
                            result = error.getLineNumber() + " " + error.getCode();
                            break;
                        }
                    }
                }
            } catch (RuntimeException | StackOverflowError e) {
                result = e.getClass().getSimpleName();
            }
            System.out.println(path + "\t" + result);
        }
        files.close();
    }
}
