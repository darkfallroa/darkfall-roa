package dfhost.loot;

import java.io.*;
import java.util.*;


public final class LootCaseTable {
    public static final Set<String> SUPPORTED=Collections.unmodifiableSet(new HashSet<String>(Arrays.asList(
        "r_Gold","r_Selentine Ore","r_Veilron Ore","r_Neithal Ore","r_Leenspar Ore","r_Theyril Ore",
        "r_Selentine Ingot","r_Veilron Ingot","r_Neithal Ingot","r_Leenspar Ingot","r_Theyril Ingot","r_Sanguine Portal Gem")));
    public static final class Prize {
        public final String resource; public final int quantity,weight;
        Prize(String resource,int quantity,int weight){this.resource=resource;this.quantity=quantity;this.weight=weight;}
    }
    private final Prize[][] tiers;
    private LootCaseTable(Prize[][] tiers){this.tiers=tiers;}
    public static Prize[] rarity(LootBoxTable table){
        List<Prize> out=new ArrayList<Prize>();
        for(int i=0;i<4;i++){LootBoxTable.Tier t=table.at(i);if(t.weight>0)out.add(new Prize(t.resource(),1,t.weight));}
        if(out.isEmpty())throw new IllegalArgumentException("No enabled rarity outcomes");
        return out.toArray(new Prize[out.size()]);
    }
    public Prize[] prizes(int tier){return tiers[tier].clone();}
    public static LootCaseTable load(File file)throws IOException {
        if(!file.isFile() || file.length()>65536)throw new IOException("Missing/oversized prize configuration");
        Properties p=new Properties();InputStream in=new FileInputStream(file);
        try{p.load(in);}finally{in.close();}return parse(p);
    }
    public static LootCaseTable parse(Properties p){
        if(!"1".equals(p.getProperty("version")))throw new IllegalArgumentException("Unsupported case-table version");
        Prize[][] tiers=new Prize[4][];Set<String> allowed=new HashSet<String>();allowed.add("version");
        for(int tier=0;tier<4;tier++){
            String prefix=LootBoxTable.TIERS[tier]+".";allowed.add(prefix+"count");
            int count=Integer.parseInt(p.getProperty(prefix+"count","0"));
            if(count<2 || count>12)throw new IllegalArgumentException("Each case needs 2-12 disclosed entries");
            tiers[tier]=new Prize[count];int total=0;
            for(int i=0;i<count;i++){
                String key=prefix+i;allowed.add(key);String[] row=p.getProperty(key,"").split("\\|",-1);
                if(row.length!=3)throw new IllegalArgumentException("Expected weight|resource|quantity: "+key);
                int weight=Integer.parseInt(row[0]),quantity=Integer.parseInt(row[2]);String resource=row[1].trim();
                if(weight<1 || weight>10000 || quantity<1 || quantity>1000000 || !SUPPORTED.contains(resource)
                        || resource.equals("r_Sanguine Portal Gem") && quantity!=1)throw new IllegalArgumentException("Invalid prize: "+key);
                tiers[tier][i]=new Prize(resource,quantity,weight);total+=weight;
            }
            if(total!=10000)throw new IllegalArgumentException("Each prize table must total 10000 basis points");
        }
        for(Object key:p.keySet())if(!allowed.contains(key))throw new IllegalArgumentException("Unknown prize setting: "+key);
        return new LootCaseTable(tiers);
    }
    public static int choose(Prize[] prizes,int draw){
        if(draw<0 || draw>=10000)throw new IllegalArgumentException("Invalid draw");
        for(int i=0;i<prizes.length;i++){if(draw<prizes[i].weight)return i;draw-=prizes[i].weight;}
        throw new IllegalArgumentException("Incomplete prize weights");
    }
}
