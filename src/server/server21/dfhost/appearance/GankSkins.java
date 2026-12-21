package dfhost.appearance;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;


public final class GankSkins {
    public static final String EZ_NOOB="ez-noob", COFFIN="coffin", NONE="none";
    private final Path file;
    private final Properties values=new Properties();
    public GankSkins(Path root)throws IOException{
        file=root.resolve("gank-skins.properties");
        if(Files.isRegularFile(file))try(InputStream in=Files.newInputStream(file)){values.load(in);}
    }
    public synchronized String selected(int character){String value=values.getProperty(""+character);return EZ_NOOB.equals(value)?EZ_NOOB:COFFIN.equals(value)?COFFIN:NONE;}
    public synchronized void select(int character,String skin)throws IOException{
        if(character<50000||character>=0x100000||(!EZ_NOOB.equals(skin)&&!COFFIN.equals(skin)&&!NONE.equals(skin)))
            throw new IllegalArgumentException("Unknown gank skin");
        Properties next=new Properties();next.putAll(values);
        if(NONE.equals(skin))next.remove(""+character);else next.setProperty(""+character,skin);
        Files.createDirectories(file.toAbsolutePath().getParent());
        Path temp=Files.createTempFile(file.toAbsolutePath().getParent(),"gank-skins-",".tmp");
        try{
            try(OutputStream out=Files.newOutputStream(temp)){next.store(out,"Gank cosmetic selections");}
            try{Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
            catch(AtomicMoveNotSupportedException e){Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING);}
            values.clear();values.putAll(next);
        }finally{Files.deleteIfExists(temp);}
    }
}
