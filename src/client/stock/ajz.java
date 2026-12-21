// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class ajz {
    private static final Map eht = ner.rzk();

    public static String adl(String string) {
        if (eht.isEmpty()) {
            ajz.bfv();
        }
        return (String)eht.get(string);
    }

    private static void bfv() {
        eht.put("T19", "Monkfield");
        eht.put("V19", "Heart of Eanna");
        eht.put("U20", "Sandbrook");
        eht.put("U13", "Chopping Necks");
        eht.put("V14", "Metal Heart");
        eht.put("W13", "New Flayed Elf");
        eht.put("O09", "Eirhjelm");
        eht.put("P08", "Hammerdelve");
        eht.put("Q10", "Valfather's Edge");
        eht.put("I12", "Silverspear");
        eht.put("J11", "Leenglow");
        eht.put("K12", "Hunter's moon");
        eht.put("M23", "Onghral");
        eht.put("N22", "Deep Yishku");
        eht.put("O23", "Akathos");
        eht.put("G18", "Leafhelm");
        eht.put("H19", "King's Holdfast");
        eht.put("I18", "Beladin's Rest");
    }
}

