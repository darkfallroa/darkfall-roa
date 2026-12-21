// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class SFWebGateRequestOwner
extends Enum {
    public static final /* enum */ SFWebGateRequestOwner EXTERNAL_BROWSER = new SFWebGateRequestOwner("EXTERNAL_BROWSER", 0, "EXTBRM");
    public static final /* enum */ SFWebGateRequestOwner CLAN = new SFWebGateRequestOwner("CLAN", 1, "QETUO");
    public static final /* enum */ SFWebGateRequestOwner JOURNAL = new SFWebGateRequestOwner("JOURNAL", 2, "WRYIP");
    public String Value;
    private static final /* synthetic */ SFWebGateRequestOwner[] ablg;

    public static SFWebGateRequestOwner[] values() {
        return (SFWebGateRequestOwner[])ablg.clone();
    }

    public static SFWebGateRequestOwner valueOf(String string) {
        return Enum.valueOf(SFWebGateRequestOwner.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWebGateRequestOwner() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.Value = var3_1;
    }

    public static final SFWebGateRequestOwner getValueByName(String string) {
        if (string == null) {
            return null;
        }
        if (string.equals(SFWebGateRequestOwner.JOURNAL.Value)) {
            return JOURNAL;
        }
        if (string.equals(SFWebGateRequestOwner.CLAN.Value)) {
            return CLAN;
        }
        if (string.equals(SFWebGateRequestOwner.EXTERNAL_BROWSER.Value)) {
            return EXTERNAL_BROWSER;
        }
        return null;
    }

    private static /* synthetic */ SFWebGateRequestOwner[] kke() {
        return new SFWebGateRequestOwner[]{EXTERNAL_BROWSER, CLAN, JOURNAL};
    }

    static {
        ablg = SFWebGateRequestOwner.kke();
    }
}

