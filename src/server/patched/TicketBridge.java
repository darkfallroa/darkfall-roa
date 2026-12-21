package dfhost.frontend;

import java.io.RandomAccessFile;
import java.util.Collections;
import java.util.List;
import dfhost.net.Handshake;

public final class TicketBridge {
    private static final java.util.Map<String,Integer> levels=new java.util.concurrent.ConcurrentHashMap<String,Integer>();
    static int level(String account) {
        Integer gm=levels.remove(account.toLowerCase(java.util.Locale.ROOT));
        return gm==null ? 0 : gm;
    }
    static String ask(String query) throws java.io.IOException {
        String pipe=System.getProperty("roa.pipe","");
        if(!pipe.matches("[a-f0-9]{32}") || !query.matches("[+?A-Za-z0-9_:]{1,48}"))throw new java.io.IOException();
        for(int i=0;;i++){
            try(RandomAccessFile channel=new RandomAccessFile("\\\\.\\pipe\\roa-"+pipe,"rw")){
                channel.writeBytes(query+"\n");
                String reply=channel.readLine();
                if(reply==null || reply.isEmpty())throw new java.io.IOException();
                return reply;
            }catch(java.io.FileNotFoundException busy){
                if(i>=20)throw busy;
                try{Thread.sleep(10);}catch(InterruptedException e){throw new java.io.IOException(e);}
            }
        }
    }
    static List<String> secrets(String account) {
        if (account == null || !account.matches("[A-Za-z0-9_]{3,24}")) return Collections.emptyList();
        try {
            String ticket=ask(account);
            if (ticket != null && ticket.matches("[0-9A-F]{48}:([0-9]|1[0-6])")) {
                levels.put(account.toLowerCase(java.util.Locale.ROOT),Integer.valueOf(ticket.substring(49)));
                return Collections.singletonList(Handshake.secretFromPassword(ticket.substring(0,48)));
            }
        } catch (java.io.IOException unavailable) {
            // Fail closed if the local account service stopped.
        }
        return Collections.emptyList();
    }
    public static void main(String[] args) {
        if (secrets("Sample").size()!=1 || !secrets("Sample").isEmpty()) System.exit(1);
        try{if(!ask("?Sample").startsWith("1,"))System.exit(2);}catch(Exception e){System.exit(3);}
    }
}
