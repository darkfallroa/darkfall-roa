// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum SFWebGateRequestOwner {
    EXTERNAL_BROWSER("EXTBRM"),
    CLAN("QETUO"),
    JOURNAL("WRYIP");

    public String Value;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWebGateRequestOwner() {
        void var3_1;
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
}

