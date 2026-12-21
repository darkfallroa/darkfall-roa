package dfhost.quests;

import java.util.Properties;


public final class ProgressionLedger {
    public final Properties values;
    public ProgressionLedger(Properties values){
        this.values=values;
        migrateSkill("s_Shrapnel","s_Impulse");
        migrateSkill("s_Shrapnel_1","s_Impulse_1");
        if(!values.containsKey("schools.version")){
            if("2".equals(values.getProperty("trainer.version"))){
                expand("Air Magic","Arcane Magic","Earth Magic","Fire Magic","Water Magic");
                expand("Lesser Magic","Greater Magic","Spell Chanting");
                expand("Witchcraft","Necromancy");
            }
            values.setProperty("schools.version","1");
        }
    }
    private void migrateSkill(String oldName,String currentName){
        String key="skill."+oldName;
        String oldRank=values.getProperty(key);
        if(oldRank==null)return;
        preserveSkillRank(currentName,Float.parseFloat(oldRank));
        values.remove(key);
    }
    private void expand(String source,String... targets){
        float rank=Float.parseFloat(values.getProperty("skill.s_"+source,"0"));
        for(String target:targets)preserveSkillRank("s_"+target,rank);
    }
    public long xp(){return Long.parseLong(values.getProperty("xp","0"));}
    public int level(){return CharacterProgression.level(xp());}
    public long availableXp(){return Math.max(0,xp()-Long.parseLong(values.getProperty("spent.xp","0")));}
    public int credits(){
        return Math.max(0,Math.toIntExact((long)CharacterProgression.skillCredits(level())+
            Integer.parseInt(values.getProperty("bonus.credits","0"))-Integer.parseInt(values.getProperty("spent.credits","0"))));
    }
    public void migrate(int ignoredSkills,int ignoredAttrs){

        if(!values.containsKey("migration"))values.setProperty("migration","1");
        values.setProperty("trainer.version","2");
    }
    public void train(String key,int cost){
        if(cost<1||cost>credits()||values.containsKey("skill."+key))
            throw new IllegalArgumentException("Not enough skill credits or ability is already trained");
        int spent=Math.addExact(Integer.parseInt(values.getProperty("spent.credits","0")),cost);
        values.setProperty("spent.credits",Integer.toString(spent));
        values.setProperty("skill."+key,"1.0");
    }
    public boolean preserveSkillRank(String key,float rank){
        if(!Float.isFinite(rank)||rank<0||rank>100)throw new IllegalArgumentException("Invalid merged skill rank");
        String property="skill."+key;
        if(rank<=Float.parseFloat(values.getProperty(property,"0")))return false;
        values.setProperty(property,Float.toString(rank));
        return true;
    }
    public void improve(boolean attr,String key,float before,float after){
        long cost=xpCost(before,after,attr);
        if(cost<1||cost>availableXp())throw new IllegalArgumentException("Not enough unassigned experience");
        long spent=Math.addExact(Long.parseLong(values.getProperty("spent.xp","0")),cost);
        values.setProperty("spent.xp",Long.toString(spent));
        values.setProperty((attr?"attribute.":"skill.")+key,Float.toString(after));
    }
    public void grantCredits(int amount){
        if(amount<1)throw new IllegalArgumentException("Skill credits must be positive");
        int bonus=Math.addExact(Integer.parseInt(values.getProperty("bonus.credits","0")),amount);
        Math.toIntExact((long)bonus+CharacterProgression.skillCredits(level()));
        values.setProperty("bonus.credits",Integer.toString(bonus));
    }
    public void rememberRacial(int slot,float rank){
        if(slot<0||slot>15||!Float.isFinite(rank)||rank<0||rank>100)
            throw new IllegalArgumentException("Invalid racial progress");
        values.setProperty("racial.rank."+slot,Float.toString(Math.max(racialRank(slot),rank)));
    }
    public float racialRank(int slot){return Float.parseFloat(values.getProperty("racial.rank."+slot,"1"));}
    public static long xpCost(float before,float after,boolean attr){
        if(!Float.isFinite(before)||!Float.isFinite(after)||before<0||after<=before||after>1000)
            throw new IllegalArgumentException("Invalid experience upgrade");

        double cost=0,cursor=before;
        while(cursor<after){
            double next=Math.min(after,Math.floor(cursor)+1),rank=Math.floor(cursor)+1;
            cost+=(next-cursor)*(attr?50:25)*rank*rank;cursor=next;
        }
        return Math.max(1,(long)Math.ceil(cost-.0001));
    }
    public static int price(float before,float after){
        return after>before?(int)Math.ceil(after-before-.0005f):0;
    }
}
