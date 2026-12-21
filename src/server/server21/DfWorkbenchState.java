import java.io.*;
import java.nio.file.*;
import java.util.Properties;


final class DfWorkbenchState {
    static final long LIFETIME=60000L, COOLDOWN=60000L;
    static final int CHARGES=10;
    private final Path file;
    private Properties values;
    DfWorkbenchState(Path file){this.file=file;}
    private Properties load()throws IOException{
        if(values==null){
            Properties p=new Properties();
            if(Files.exists(file)){
                if(Files.size(file)>16*1024*1024)throw new IOException("Workbench journal is too large");
                try(InputStream in=Files.newInputStream(file)){p.load(in);}
            }
            for(String key:p.stringPropertyNames()){
                long value;
                try{value=Long.parseLong(p.getProperty(key));}catch(NumberFormatException e){throw new IOException("Invalid workbench journal",e);}
                if(key.equals("policy.cooldown")){if(value<=0)throw new IOException("Invalid cooldown policy");continue;}
                if(!key.matches("(item|player)\\.[0-9]+")||value<0||key.startsWith("item.")&&value>CHARGES)
                    throw new IOException("Invalid workbench journal entry");
            }
            long old=Long.parseLong(p.getProperty("policy.cooldown","1200000"));
            if(old!=COOLDOWN){
                for(String key:p.stringPropertyNames())if(key.startsWith("player.")){
                    long end=Long.parseLong(p.getProperty(key));
                    p.setProperty(key,Long.toString(end==0?0:Math.max(0,end-old+COOLDOWN)));
                }
            }
            p.setProperty("policy.cooldown",Long.toString(COOLDOWN));
            values=p;
        }
        return values;
    }
    int used(long item)throws IOException{return Integer.parseInt(load().getProperty("item."+item,"0"));}
    long ready(int player)throws IOException{return Long.parseLong(load().getProperty("player."+player,"0"));}
    static boolean inRange(float ax,float ay,float az,float bx,float by,float bz){
        double x=(double)ax-bx,y=(double)ay-by,z=(double)az-bz;
        return x*x+y*y+z*z<=100;
    }
    void commit(int player,long item,long now)throws IOException{
        if(now<ready(player))throw new IllegalArgumentException("Your workbench is still on cooldown.");
        if(used(item)>=CHARGES)throw new IllegalArgumentException("This workbench has no summons remaining.");
        Properties next=new Properties();next.putAll(load());
        next.setProperty("item."+item,Integer.toString(used(item)+1));
        next.setProperty("player."+player,Long.toString(Math.addExact(now,COOLDOWN)));
        store(next);
    }
    private void store(Properties next)throws IOException{
        Files.createDirectories(file.getParent());Path temp=Files.createTempFile(file.getParent(),"workbench-",".pending");
        try{
            try(FileOutputStream out=new FileOutputStream(temp.toFile())){next.store(out,"Portable workbench wear and cooldowns");out.getFD().sync();}
            Files.move(temp,file,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);
            values=next;
        }finally{Files.deleteIfExists(temp);}
    }
}
