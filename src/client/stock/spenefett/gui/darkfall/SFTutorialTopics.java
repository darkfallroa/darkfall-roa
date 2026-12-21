// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFTutorialTopics
extends Enum {
    public static final /* enum */ SFTutorialTopics BANK = new SFTutorialTopics("BANK", 0, "bank", nfb.brcj, new nkh[]{new nkh(440, 620, "gui/tutorial/tut_bank_1.dds"), new nkh(440, 620, "gui/tutorial/tut_bank_2.dds"), new nkh(440, 620, "gui/tutorial/tut_bank_3.dds")});
    public static final /* enum */ SFTutorialTopics LOADOUT = new SFTutorialTopics("LOADOUT", 1, "loadout", nfb.bsou, new nkh[]{new nkh(440, 620, "gui/tutorial/tut_loadout_1.dds"), new nkh(440, 620, "gui/tutorial/tut_loadout_2.dds"), new nkh(440, 620, "gui/tutorial/tut_loadout_3.dds"), new nkh(440, 620, "gui/tutorial/tut_loadout_4.dds"), new nkh(440, 620, "gui/tutorial/tut_loadout_5.dds")});
    public static final /* enum */ SFTutorialTopics ENCHANT = new SFTutorialTopics("ENCHANT", 2, "enchant", nfb.bsov, new nkh[]{new nkh(440, 620, "gui/tutorial/tut_enchant_1.dds"), new nkh(440, 620, "gui/tutorial/tut_enchant_2.dds"), new nkh(440, 620, "gui/tutorial/tut_enchant_3.dds"), new nkh(440, 620, "gui/tutorial/tut_enchant_4.dds"), new nkh(440, 620, "gui/tutorial/tut_enchant_5.dds"), new nkh(440, 620, "gui/tutorial/tut_enchant_6.dds")});
    public final String Id;
    public final nlg DisplayName;
    private final nkh[] aops;
    private static final /* synthetic */ SFTutorialTopics[] aopt;

    public static SFTutorialTopics[] values() {
        return (SFTutorialTopics[])aopt.clone();
    }

    public static SFTutorialTopics valueOf(String string) {
        return Enum.valueOf(SFTutorialTopics.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTutorialTopics(nkh[] nkhArray) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.Id = nkhArray;
        this.DisplayName = var4_2;
        this.aops = var5_3;
    }

    public nkh[] getStepTextures() {
        return this.aops;
    }

    private static /* synthetic */ SFTutorialTopics[] mow() {
        return new SFTutorialTopics[]{BANK, LOADOUT, ENCHANT};
    }

    static {
        aopt = SFTutorialTopics.mow();
    }
}

