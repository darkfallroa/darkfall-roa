import java.nio.file.*;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Change only the fallback iconst_0 at legacyPreference bytecode offset 78. */
public class BarsPatch {
    static final String ORIGINAL="986cd36c7ba5ee2dfd86fe884aaaa56458252a2bb69b6908b13316b298729787";
    static final String LEGACY="ca2bb05c2ca8a2f596e7c3b0aa632b2fc99fe2d1fb985fb1abeac01f255f335f";
    static String digest(byte[] bytes)throws Exception{
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    public static void main(String[] args)throws Exception{
        byte[] bytes=Files.readAllBytes(Path.of(args[0]));
        if(digest(bytes).equals(ORIGINAL))bytes[15073]=4;
        if(!digest(bytes).equals(LEGACY))throw new IllegalArgumentException("Unexpected action bar version");
        Files.write(Path.of(args[1]),bytes);
    }
}
