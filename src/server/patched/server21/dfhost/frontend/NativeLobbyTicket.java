package dfhost.frontend;

import java.io.InputStream;
import java.nio.file.*;
import java.util.Properties;


final class NativeLobbyTicket {
    final String account;
    final int character;
    private NativeLobbyTicket(String name,int id){account=name;character=id;}
    static void result(Path server,String token,String value)throws java.io.IOException{
        if(!token.matches("[a-f0-9]{32}"))throw new IllegalArgumentException("Invalid lobby grant");
        Path path=server.resolve("state/native-lobby/"+token+".result");
        Files.write(path,value.getBytes(java.nio.charset.StandardCharsets.US_ASCII),StandardOpenOption.CREATE_NEW);
    }
    static NativeLobbyTicket claim(Path server,String token,int node,long now)throws Exception{
        if(!token.matches("[a-f0-9]{32}"))throw new IllegalArgumentException("Invalid lobby grant");
        Path original=server.resolve("state/native-lobby/"+token+".properties");
        Path claimed=original.resolveSibling(token+".claimed");
        Files.move(original,claimed);
        try{
            if(Files.size(claimed)>2048)throw new IllegalArgumentException("Invalid lobby grant");
            Properties p=new Properties();try(InputStream in=Files.newInputStream(claimed)){p.load(in);}
            long expiry=Long.parseLong(p.getProperty("expires","0"));
            if(expiry<now||expiry>now+30000||Integer.parseInt(p.getProperty("node","0"))!=node)
                throw new IllegalArgumentException("Lobby grant expired or belongs to another connection");
            String name=p.getProperty("account","");int id=Integer.parseInt(p.getProperty("character","0"));
            if(!name.matches("[a-zA-Z0-9_]{1,63}")||(id!=0&&(id<50000||id>0xfffff)))throw new IllegalArgumentException("Invalid lobby grant");
            return new NativeLobbyTicket(name,id);
        }finally{Files.deleteIfExists(claimed);}
    }
}
