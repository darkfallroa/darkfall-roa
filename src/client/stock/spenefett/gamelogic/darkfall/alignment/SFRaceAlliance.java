// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.alignment;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class SFRaceAlliance
extends Enum {
    public static final /* enum */ SFRaceAlliance UNKNOWN = new SFRaceAlliance("UNKNOWN", 0, Arrays.asList(0));
    public static final /* enum */ SFRaceAlliance ALFAR = new SFRaceAlliance("ALFAR", 1, Arrays.asList(1));
    public static final /* enum */ SFRaceAlliance WOLF = new SFRaceAlliance("WOLF", 2, Arrays.asList(4, 6));
    public static final /* enum */ SFRaceAlliance HUMAN = new SFRaceAlliance("HUMAN", 3, Arrays.asList(2, 3, 5));
    private final Set anz;
    private static final /* synthetic */ SFRaceAlliance[] aoa;

    public static SFRaceAlliance[] values() {
        return (SFRaceAlliance[])aoa.clone();
    }

    public static SFRaceAlliance valueOf(String string) {
        return Enum.valueOf(SFRaceAlliance.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFRaceAlliance() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.anz = new HashSet(var3_1);
    }

    public Set getRaceTypes() {
        return this.anz;
    }

    public Set getEligibleRaceTypesForClan(boolean bl) {
        if (bl) {
            return this.getRaceTypes();
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(3);
        hashSet.add(6);
        hashSet.add(4);
        hashSet.add(5);
        return hashSet;
    }

    public boolean containsRaceType(int n) {
        return this.anz.contains(n);
    }

    public static SFRaceAlliance getRaceAllianceFromRaceType(int n) {
        for (SFRaceAlliance sFRaceAlliance : SFRaceAlliance.values()) {
            if (!sFRaceAlliance.containsRaceType(n)) continue;
            return sFRaceAlliance;
        }
        return UNKNOWN;
    }

    public static SFRaceAlliance getRaceAllianceFromOrdinal(int n) {
        if (n < 0 || n >= SFRaceAlliance.values().length) {
            return null;
        }
        return SFRaceAlliance.values()[n];
    }

    public static SFRaceAlliance getRaceAllianceFromName(String string) {
        for (SFRaceAlliance sFRaceAlliance : SFRaceAlliance.values()) {
            if (!sFRaceAlliance.name().equalsIgnoreCase(string)) continue;
            return sFRaceAlliance;
        }
        return null;
    }

    public static int validatePartyInvitation(SFRaceAlliance sFRaceAlliance, boolean bl, SFRaceAlliance sFRaceAlliance2, boolean bl2, boolean bl3) {
        if (bl3) {
            return SFRaceAlliance.aaa(sFRaceAlliance, bl, sFRaceAlliance2, bl2);
        }
        if (bl2 && !bl) {
            return 14;
        }
        if (!bl2 && bl) {
            return 15;
        }
        if (bl && !sFRaceAlliance.isAlliedToRaceAlliance(sFRaceAlliance2)) {
            return 16;
        }
        return 0;
    }

    private static int aaa(SFRaceAlliance sFRaceAlliance, boolean bl, SFRaceAlliance sFRaceAlliance2, boolean bl2) {
        if (bl != bl2) {
            return 17;
        }
        if (bl && !sFRaceAlliance.equals((Object)sFRaceAlliance2)) {
            return 17;
        }
        return 0;
    }

    public boolean isAlliedToRaceAlliance(SFRaceAlliance sFRaceAlliance) {
        if (this == UNKNOWN || sFRaceAlliance == UNKNOWN) {
            return false;
        }
        return this.equals((Object)sFRaceAlliance);
    }

    public boolean isPlayerAnAlly(dty dty2) {
        if (dty2.bbc() != this) {
            return false;
        }
        if (!dty2.isLawful()) {
            return false;
        }
        return !dty2.ayv();
    }

    public nmc getDisplayUtterance() {
        return new nmc("display_name_roa_faction_" + this.name());
    }

    public String dsz() {
        switch (this.ordinal()) {
            case 1: {
                return "Scourge of Nagast";
            }
            case 2: {
                return "Savage Raiders";
            }
            case 3: {
                return "Righteous Trinity";
            }
        }
        return "";
    }

    private static /* synthetic */ SFRaceAlliance[] aef() {
        return new SFRaceAlliance[]{UNKNOWN, ALFAR, WOLF, HUMAN};
    }

    static {
        aoa = SFRaceAlliance.aef();
    }
}

