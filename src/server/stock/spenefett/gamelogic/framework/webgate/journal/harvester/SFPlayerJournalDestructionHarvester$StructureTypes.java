// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal.harvester;

public final class SFPlayerJournalDestructionHarvester$StructureTypes
extends Enum {
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes City_Buildings;
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes Cannons;
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes War_Hulks;
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes Ships;
    private static final /* synthetic */ SFPlayerJournalDestructionHarvester$StructureTypes[] ljb;
    static final /* synthetic */ boolean s;

    public static SFPlayerJournalDestructionHarvester$StructureTypes[] values() {
        return (SFPlayerJournalDestructionHarvester$StructureTypes[])ljb.clone();
    }

    public static SFPlayerJournalDestructionHarvester$StructureTypes valueOf(String string) {
        return Enum.valueOf(SFPlayerJournalDestructionHarvester$StructureTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPlayerJournalDestructionHarvester$StructureTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static String getRealName(String string) {
        if (string == null) {
            return null;
        }
        if (string.equals(City_Buildings.getFakeIDName())) {
            return "'" + hsj.bvJ().getName(lft.leB) + "'";
        }
        if (string.equals(Cannons.getFakeIDName())) {
            return "'" + hsj.bvJ().getName(lft.lcS) + "'";
        }
        if (string.equals(War_Hulks.getFakeIDName())) {
            return "'" + hsj.bvJ().getName(lft.lcY) + "'";
        }
        if (string.equals(Ships.getFakeIDName())) {
            return "'" + hsj.bvJ().getName(lft.ldi) + "'";
        }
        return null;
    }

    public String getName() {
        switch (this) {
            case Cannons: {
                return "Cannons";
            }
            case City_Buildings: {
                return "City Elements";
            }
            case War_Hulks: {
                return "War Hulks";
            }
            case Ships: {
                return "Ships";
            }
        }
        return "";
    }

    public String getFakeIDName() {
        switch (this) {
            case Cannons: {
                return "cannons";
            }
            case City_Buildings: {
                return "city_elements";
            }
            case War_Hulks: {
                return "warhulks";
            }
            case Ships: {
                return "ships";
            }
        }
        return "";
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= City_Buildings.ordinal() && n2 <= Ships.ordinal();
    }

    public static SFPlayerJournalDestructionHarvester$StructureTypes getValueByOrdinal(int n2) {
        if (SFPlayerJournalDestructionHarvester$StructureTypes.isValidOrdinal(n2)) {
            return SFPlayerJournalDestructionHarvester$StructureTypes.values()[n2];
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    static {
        s = !jjg.class.desiredAssertionStatus();
        City_Buildings = new SFPlayerJournalDestructionHarvester$StructureTypes("City_Buildings", 0);
        Cannons = new SFPlayerJournalDestructionHarvester$StructureTypes("Cannons", 1);
        War_Hulks = new SFPlayerJournalDestructionHarvester$StructureTypes("War_Hulks", 2);
        Ships = new SFPlayerJournalDestructionHarvester$StructureTypes("Ships", 3);
        ljb = new SFPlayerJournalDestructionHarvester$StructureTypes[]{City_Buildings, Cannons, War_Hulks, Ships};
    }
}

