import dfhost.quests.ProgressionLedger;
import java.util.*;
class SchoolsProof {
    static void check(boolean ok){if(!ok)throw new AssertionError();}
    public static void main(String[] args)throws Exception{
        Properties p=new Properties();
        p.setProperty("trainer.version","2");
        p.setProperty("skill.s_Air Magic","65");
        p.setProperty("skill.s_Water Magic","78");
        p.setProperty("skill.s_Lesser Magic","21");
        p.setProperty("skill.s_Witchcraft","54");
        p.setProperty("skill.s_Firebolt","31");
        new ProgressionLedger(p);
        check("65.0".equals(p.getProperty("skill.s_Fire Magic")));
        check("78".equals(p.getProperty("skill.s_Water Magic")));
        check("54.0".equals(p.getProperty("skill.s_Necromancy")));
        check("21.0".equals(p.getProperty("skill.s_Spell Chanting")));
        check("31".equals(p.getProperty("skill.s_Firebolt")));
        p.setProperty("skill.s_Shrapnel","72");
        p.setProperty("skill.s_Shrapnel_1","24");
        p.setProperty("skill.s_Impulse_1","50");
        new ProgressionLedger(p);
        check(!p.containsKey("skill.s_Shrapnel") && !p.containsKey("skill.s_Shrapnel_1"));
        check("72.0".equals(p.getProperty("skill.s_Impulse")));
        check("50".equals(p.getProperty("skill.s_Impulse_1")));
        p.setProperty("skill.s_Air Magic","95");
        new ProgressionLedger(p);
        check("65.0".equals(p.getProperty("skill.s_Fire Magic")));
        Properties fresh=new Properties();
        new ProgressionLedger(fresh);
        check(!fresh.containsKey("skill.s_Fire Magic"));
        Map<String,String[]> rows=new HashMap<>();
        for(String line:java.nio.file.Files.readAllLines(java.nio.file.Path.of(args[0],"progression.tsv"))){
            String[] fields=line.split("\t",-1);
            check(!fields[0].equals("alias") || (!fields[2].contains("Magic") && !fields[1].endsWith(" Magic")));
            if(fields[0].equals("magic"))rows.put(fields[1],fields);
        }
        check(!java.nio.file.Files.exists(java.nio.file.Path.of(args[0],"LocalProgressionUI.class")));
        for(String name:List.of("Air Magic","Arcane Magic","Earth Magic","Fire Magic","Greater Magic","Lesser Magic","Necromancy","Spell Chanting","Water Magic","Witchcraft")){
            String[] row=(String[])rows.get("s_"+name);
            check(row[0].equals("magic")&&row[2].equals(name));
        }
        System.out.println("School catalog and migration verified");
    }
}
