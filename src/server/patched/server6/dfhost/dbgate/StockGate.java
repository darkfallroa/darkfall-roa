package dfhost.dbgate;

import dfhost.frontend.Guid;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import java.io.*;
import java.lang.reflect.Array;
import java.security.MessageDigest;
import java.util.*;
import static dfhost.dbgate.InventoryWipeTool.get;
import static dfhost.dbgate.InventoryWipeTool.set;

/** Run before the database listener opens. Never rewrite a character that did not change. */
public final class StockGate {
    static String digest(String name) throws Exception {
        byte[] bytes=MessageDigest.getInstance("SHA-256").digest(name.toLowerCase(Locale.ROOT).getBytes("UTF-8"));
        StringBuilder result=new StringBuilder();
        for(byte b:bytes)result.append(Integer.toHexString(256+(b&255)).substring(1));
        return result.toString();
    }
    static int prune(Object root,Set<String> retired) throws Exception {
        if(root==null)return 0;
        Object children=get(root,"lAa");
        if(children==null)return 0;
        int removed=0;
        List<Object> kept=new ArrayList<Object>();
        for(int i=0;i<Array.getLength(children);i++){
            Object item=Array.get(children,i);
            if(item==null){kept.add(null);continue;}
            removed+=prune(item,retired);
            String name=(String)get(item,"lzY");
            if(name!=null && retired.contains(digest(name))){
                Object nested=get(item,"lAa");
                if(nested!=null)for(int j=0;j<Array.getLength(nested);j++)kept.add(Array.get(nested,j));
                removed++;
            }else kept.add(item);
        }
        if(removed>0){
            Object a=Array.newInstance(children.getClass().getComponentType(),kept.size());
            for(int i=0;i<kept.size();i++)Array.set(a,i,kept.get(i));
            set(root,"lAa",a);
        }
        return removed;
    }
    static void migrate(File dir,File dat) throws Exception {
        Set<String> retired=new HashSet<String>();
        BufferedReader reader=new BufferedReader(new FileReader(System.getProperty("dfhost.retired")));
        try{String line;while((line=reader.readLine())!=null)retired.add(line.trim());}finally{reader.close();}
        ProxyCodec codec=new ProxyCodec(ProxyTable.loadDefault());
        ObjectStore st=new ObjectStore(dat);
        int removed=0,checked=0,forts=0;
        try{
            for(Long id:st.range(Guid.make(63,0,0),Guid.make(63,-1,-1))){
                if(Guid.obj(id)!=0)continue;
                byte[] raw=st.get(id);
                String data=new String(raw,"ISO-8859-1").replace("\0","").toLowerCase(Locale.ROOT);
                if(!data.contains("ubelenfau_land_tower.xml") || data.contains("_sea_structure.xml"))continue;
                File definition=new File(System.getProperty("dfhost.dataRoot"),"xml-files/server/fortresssystem/ubelenfau_land_tower.xml");
                if(definition.exists())continue;
                backup(dir,id,raw);
                st.delete(id);
                st.flush();
                forts++;
            }
            for(Long id:st.range(Guid.make(54,0,0),Guid.make(54,-1,-1))){
                if(Guid.obj(id)!=0)continue;
                byte[] raw=st.get(id);
                Object ch=codec.decodeNested(raw);
                checked++;
                int count=prune(get(ch,"kA"),retired)+prune(get(ch,"kB"),retired);
                if(count==0)continue;
                byte[] updated=codec.encodeNested(ch);
                codec.decodeNested(updated);
                backup(dir,id,raw);
                st.put(id,updated);
                st.flush();
                removed+=count;
            }
        }finally{st.close();}
        FileWriter log=new FileWriter(new File(dir,"stock-migration.log"),true);
        try{log.write("Characters checked "+checked+", retired inventory and bank items removed "+removed+", retired fortresses removed "+forts+"\n");}finally{log.close();}
    }
    private static void backup(File dir,long id,byte[] raw)throws IOException{
                File backup=File.createTempFile("before-stock-", ".bin",dir);
                DataOutputStream out=new DataOutputStream(new FileOutputStream(backup));
                try{out.writeLong(id);out.write(raw);}finally{out.close();}
    }
    public static void main(String[] args)throws Exception{
        for(String arg:args)if(arg.startsWith("dir=")){
            File dir=new File(arg.substring(4)),dat=new File(dir,"storage/objects.dat");
            if(dat.isFile() && dat.length()>0)migrate(dir,dat);
        }
        DbGateHost.main(args);
    }
}
