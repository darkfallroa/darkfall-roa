// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.clan;

public final class SFClanClearanceLevel
extends Enum {
    public static final /* enum */ SFClanClearanceLevel UNRESTRICTED = new SFClanClearanceLevel("UNRESTRICTED", 0);
    public static final /* enum */ SFClanClearanceLevel Restricted = new SFClanClearanceLevel("Restricted", 1);
    public static final /* enum */ SFClanClearanceLevel Confidential = new SFClanClearanceLevel("Confidential", 2);
    public static final /* enum */ SFClanClearanceLevel Secret = new SFClanClearanceLevel("Secret", 3);
    public static final /* enum */ SFClanClearanceLevel TopSecret = new SFClanClearanceLevel("TopSecret", 4);
    private static final /* synthetic */ SFClanClearanceLevel[] abnh;

    public static SFClanClearanceLevel[] values() {
        return (SFClanClearanceLevel[])abnh.clone();
    }

    public static SFClanClearanceLevel valueOf(String string) {
        return Enum.valueOf(SFClanClearanceLevel.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanClearanceLevel() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanClearanceLevel[] klr() {
        return new SFClanClearanceLevel[]{UNRESTRICTED, Restricted, Confidential, Secret, TopSecret};
    }

    static {
        abnh = SFClanClearanceLevel.klr();
    }
}

