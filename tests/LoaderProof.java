import com.bigpicturegames.loader.LocalUiClassLoader;
import java.nio.file.*;

class LoaderProof {
    public static void main(String[] args) throws Exception {
        ClassLoader parent = LoaderProof.class.getClassLoader();
        Path empty = Files.createTempDirectory("empty-ui");
        try {
            var loader = new LocalUiClassLoader(parent);
            for (String name : new String[]{"ihr","ihv","spenefett.gui.darkfall.SFWindowHotbar"}) {
                System.setProperty("roa.localUiOverride",empty.toString());
                try {
                    Class.forName(name,false,new LocalUiClassLoader(parent));
                    throw new AssertionError("Unexpected fallback for "+name);
                } catch (ClassNotFoundException expected) {
                    if (!(expected.getCause() instanceof IllegalStateException) || !expected.getCause().getMessage().contains("Missing/invalid local UI override")) throw expected;
                }
                System.setProperty("roa.localUiOverride",args[0]);
                if (Class.forName(name,false,loader).getClassLoader()!=loader)
                    throw new AssertionError("Unexpected delegation for "+name);
                System.out.println("Checked absent and present override for "+name);
            }
        } finally {
            Files.delete(empty);
        }
    }
}
