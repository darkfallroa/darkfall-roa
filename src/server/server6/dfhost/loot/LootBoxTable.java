package dfhost.loot;

import java.io.*;
import java.util.*;


public final class LootBoxTable {
    public static final String BASE = "r_Loot Box";
    public static final String[] TIERS = {"common", "rare", "epic", "legendary"};
    public static final String[] LABELS = {"Common", "Rare", "Epic", "Legendary"};
    private static final Set<String> ORES = new HashSet<String>(Arrays.asList(
        "r_Selentine Ore", "r_Veilron Ore", "r_Neithal Ore", "r_Leenspar Ore", "r_Theyril Ore"));
    public static final class Tier {
        public final String name;
        public final int weight, goldMin, goldMax, oreMin, oreMax;
        private final String[] ores;
        Tier(String name, int weight, int g0, int g1, int o0, int o1, String[] ores) {
            this.name=name; this.weight=weight; goldMin=g0; goldMax=g1; oreMin=o0; oreMax=o1; this.ores=ores.clone();
        }
        public String resource() { return "r_"+name+" Loot Box"; }
        public Reward[] rewards(Random rng) {
            return new Reward[] {new Reward("r_Gold", between(rng,goldMin,goldMax)),
                new Reward(ores[rng.nextInt(ores.length)], between(rng,oreMin,oreMax))};
        }
    }
    public static final class Reward {
        public final String resource;
        public final int quantity;
        public Reward(String resource, int quantity) { this.resource=resource; this.quantity=quantity; }
    }
    private final Tier[] tiers;
    private LootBoxTable(Tier[] tiers) { this.tiers=tiers; }
    public Tier at(int index) { return tiers[index]; }
    public Tier roll(Random rng) { return roll(rng.nextInt(10000)); }
    public Tier roll(int draw) {
        if(draw<0 || draw>=10000) throw new IllegalArgumentException("Draw outside 0..9999");
        for(Tier tier:tiers) { if(draw<tier.weight)return tier; draw-=tier.weight; }
        throw new IllegalStateException("Incomplete loot weights");
    }
    public static int tierIndex(String resource) {
        for(int i=0;i<LABELS.length;i++)if(("r_"+LABELS[i]+" Loot Box").equals(resource))return i;
        return -1;
    }
    public static LootBoxTable load(File file) throws IOException {
        if(!file.isFile() || file.length()>65536)throw new IOException("Missing or oversized loot-box configuration: "+file);
        Properties p=new Properties(); InputStream in=new FileInputStream(file);
        try { p.load(in); } finally { in.close(); }
        return parse(p);
    }
    public static LootBoxTable parse(Properties p) {
        if(!"1".equals(p.getProperty("version")))throw new IllegalArgumentException("Unsupported loot-box version");
        Set<String> allowed=new HashSet<String>(); allowed.add("version");
        Tier[] tiers=new Tier[4]; int total=0;
        for(int i=0;i<4;i++) {
            String key=TIERS[i]+".";
            for(String suffix:new String[]{"weight","gold.min","gold.max","ore.min","ore.max","ores"})allowed.add(key+suffix);
            int weight=number(p,key+"weight",0,10000), g0=number(p,key+"gold.min",1,1000000),
                g1=number(p,key+"gold.max",g0,1000000), o0=number(p,key+"ore.min",1,1000),
                o1=number(p,key+"ore.max",o0,1000);
            String pool=p.getProperty(key+"ores", ""); String[] ores=pool.split(",",-1);
            for(int j=0;j<ores.length;j++) { ores[j]=ores[j].trim(); if(!ORES.contains(ores[j]))throw new IllegalArgumentException("Unsupported ore: "+ores[j]); }
            tiers[i]=new Tier(LABELS[i],weight,g0,g1,o0,o1,ores); total+=weight;
        }
        for(Object key:p.keySet())if(!allowed.contains(key))throw new IllegalArgumentException("Unknown loot setting: "+key);
        if(total!=10000)throw new IllegalArgumentException("Loot weights must total 10000 (100%)");
        return new LootBoxTable(tiers);
    }
    private static int number(Properties p,String key,int min,int max) {
        int value=Integer.parseInt(p.getProperty(key,""));
        if(value<min || value>max)throw new IllegalArgumentException("Invalid "+key+": "+value);
        return value;
    }
    private static int between(Random rng,int min,int max) { return min+rng.nextInt(max-min+1); }
}
