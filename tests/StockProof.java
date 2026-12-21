import java.nio.file.*;
import java.util.zip.*;

class StockProof {
    public static void main(String[] args) throws Exception {
        Path root=Path.of(args[0]);
        int count=0;
        try(var jar=new ZipFile(root.resolve("client-api.jar").toFile());
            var paths=Files.walk(root.resolve("ui-overrides"))){
            for(Path file:paths.filter(x->x.toString().endsWith(".class")).toList()){
                String relative=root.resolve("ui-overrides").relativize(file).toString().replace('\\','/');
                String cls=relative.substring(0,relative.length()-6).replace('/','.');
                var resolved=Class.forName(cls,false,StockProof.class.getClassLoader());
                resolved.getDeclaredMethods();
                resolved.getDeclaredFields();
                String constants=new String(Files.readAllBytes(file),java.nio.charset.StandardCharsets.ISO_8859_1);
                for(String forbidden:java.util.List.of("local_progression_arm","eter_loading_label","LocalProgressionUI","LocalSlayerServices","LocalTownUI","LocalPremiumSkins"))
                    if(constants.contains(forbidden))throw new AssertionError(cls+" references "+forbidden);
                var entry=jar.getEntry(relative);
                if(entry==null)continue;
                try(var input=jar.getInputStream(entry)){
                    if(!java.util.Arrays.equals(input.readAllBytes(),Files.readAllBytes(file)))continue;
                }
                String name=relative.substring(0,relative.length()-6).replace('/','.');
                Class.forName(name,false,StockProof.class.getClassLoader()).getDeclaredMethods();
                count++;
            }
        }
        if(count<63)throw new AssertionError("Missing stock overrides");
        System.out.println(count+" jar-identical classes linked");
    }
}
