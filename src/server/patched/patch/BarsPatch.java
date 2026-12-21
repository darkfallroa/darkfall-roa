import java.nio.file.*;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Change only the fallback iconst_0 at legacyPreference bytecode offset 78. */
public class BarsPatch {
    static final String ORIGINAL="866ae0a1511bce8eddac4d530df5e06b7354319a3c2562f0bc4ea467fdc74730";
    static final String LEGACY="c8862e2c0765072e5a76d4b043a1131889d6029f08f5e6cec40eecd6171cb298";
    static String digest(byte[] bytes)throws Exception{
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    public static void main(String[] args)throws Exception{
        byte[] bytes=Files.readAllBytes(Path.of(args[0]));
        if(digest(bytes).equals(ORIGINAL))bytes[15061]=4;
        if(!digest(bytes).equals(LEGACY))throw new IllegalArgumentException("Unexpected action bar version");
        Files.write(Path.of(args[1]),bytes);
    }
}
