// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal.harvester;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFPlayerJournalDestructionHarvester;
import spenefett.util.SFGamelogicInfo;

public final class SFPlayerJournalDestructionHarvester$StructureTypes
extends Enum {
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes City_Buildings;
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes Cannons;
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes War_Hulks;
    public static final /* enum */ SFPlayerJournalDestructionHarvester$StructureTypes Ships;
    private static final /* synthetic */ SFPlayerJournalDestructionHarvester$StructureTypes[] acfy;
    static final /* synthetic */ boolean acfz;

    public static SFPlayerJournalDestructionHarvester$StructureTypes[] values() {
        return (SFPlayerJournalDestructionHarvester$StructureTypes[])acfy.clone();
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
            return "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.uxx) + "'";
        }
        if (string.equals(Cannons.getFakeIDName())) {
            return "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.uti) + "'";
        }
        if (string.equals(War_Hulks.getFakeIDName())) {
            return "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.utq) + "'";
        }
        if (string.equals(Ships.getFakeIDName())) {
            return "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.uub) + "'";
        }
        return null;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 1: {
                return "Cannons";
            }
            case 0: {
                return "City Elements";
            }
            case 2: {
                return "War Hulks";
            }
            case 3: {
                return "Ships";
            }
        }
        return "";
    }

    public String getFakeIDName() {
        switch (this.ordinal()) {
            case 1: {
                return "cannons";
            }
            case 0: {
                return "city_elements";
            }
            case 2: {
                return "warhulks";
            }
            case 3: {
                return "ships";
            }
        }
        return "";
    }

    public static boolean isValidOrdinal(int n) {
        return n >= City_Buildings.ordinal() && n <= Ships.ordinal();
    }

    public static SFPlayerJournalDestructionHarvester$StructureTypes getValueByOrdinal(int n) {
        if (SFPlayerJournalDestructionHarvester$StructureTypes.isValidOrdinal(n)) {
            return SFPlayerJournalDestructionHarvester$StructureTypes.values()[n];
        }
        if (!acfz) {
            throw new AssertionError();
        }
        return null;
    }

    private static /* synthetic */ SFPlayerJournalDestructionHarvester$StructureTypes[] koe() {
        return new SFPlayerJournalDestructionHarvester$StructureTypes[]{City_Buildings, Cannons, War_Hulks, Ships};
    }

    static {
        acfz = !SFPlayerJournalDestructionHarvester.class.desiredAssertionStatus();
        City_Buildings = new SFPlayerJournalDestructionHarvester$StructureTypes("City_Buildings", 0);
        Cannons = new SFPlayerJournalDestructionHarvester$StructureTypes("Cannons", 1);
        War_Hulks = new SFPlayerJournalDestructionHarvester$StructureTypes("War_Hulks", 2);
        Ships = new SFPlayerJournalDestructionHarvester$StructureTypes("Ships", 3);
        acfy = SFPlayerJournalDestructionHarvester$StructureTypes.koe();
    }
}

