// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

public final class SFCharacterCreatorStateConstants$Features
extends Enum {
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_BEARD = new SFCharacterCreatorStateConstants$Features("FEATURE_BEARD", 0, "beard", nfb.bryg.fjh(), 1025);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_BEARD_BRAIDS = new SFCharacterCreatorStateConstants$Features("FEATURE_BEARD_BRAIDS", 1, "beard braids", nfb.bryh.fjh(), 1026);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_BRAIDS = new SFCharacterCreatorStateConstants$Features("FEATURE_BRAIDS", 2, "braids", nfb.bryi.fjh(), 1027);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_EAR = new SFCharacterCreatorStateConstants$Features("FEATURE_EAR", 3, "ear accessory", nfb.bryj.fjh(), 1028);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_EXTRA = new SFCharacterCreatorStateConstants$Features("FEATURE_EXTRA", 4, "extra accessory", nfb.bryk.fjh(), 1029);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_FACE = new SFCharacterCreatorStateConstants$Features("FEATURE_FACE", 5, "face", nfb.bryl.fjh(), 1030);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_FOREHEAD = new SFCharacterCreatorStateConstants$Features("FEATURE_FOREHEAD", 6, "forehead accessory", nfb.brym.fjh(), 1031);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_HAIR = new SFCharacterCreatorStateConstants$Features("FEATURE_HAIR", 7, "hair", nfb.bryn.fjh(), 1032);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_MUSTACHE = new SFCharacterCreatorStateConstants$Features("FEATURE_MUSTACHE", 8, "mustache", nfb.bryo.fjh(), 1033);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_NOSE = new SFCharacterCreatorStateConstants$Features("FEATURE_NOSE", 9, "nose accessory", nfb.bryp.fjh(), 1034);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_SIDEBURNS = new SFCharacterCreatorStateConstants$Features("FEATURE_SIDEBURNS", 10, "sideburns", nfb.bryq.fjh(), 1035);
    public static final /* enum */ SFCharacterCreatorStateConstants$Features FEATURE_TUSKS = new SFCharacterCreatorStateConstants$Features("FEATURE_TUSKS", 11, "tusks", nfb.bryr.fjh(), 1036);
    private String Name;
    private String atx;
    private int aty = 0;
    private static final /* synthetic */ SFCharacterCreatorStateConstants$Features[] atz;

    public static SFCharacterCreatorStateConstants$Features[] values() {
        return (SFCharacterCreatorStateConstants$Features[])atz.clone();
    }

    public static SFCharacterCreatorStateConstants$Features valueOf(String string) {
        return Enum.valueOf(SFCharacterCreatorStateConstants$Features.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterCreatorStateConstants$Features(int n) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.Name = (String)n;
        this.atx = var4_2;
        this.aty = var5_3;
    }

    public String getName() {
        return this.Name;
    }

    public int getDataType() {
        return this.aty;
    }

    public String getHumanReadableName() {
        return this.atx;
    }

    private static /* synthetic */ SFCharacterCreatorStateConstants$Features[] ahg() {
        return new SFCharacterCreatorStateConstants$Features[]{FEATURE_BEARD, FEATURE_BEARD_BRAIDS, FEATURE_BRAIDS, FEATURE_EAR, FEATURE_EXTRA, FEATURE_FACE, FEATURE_FOREHEAD, FEATURE_HAIR, FEATURE_MUSTACHE, FEATURE_NOSE, FEATURE_SIDEBURNS, FEATURE_TUSKS};
    }

    static {
        atz = SFCharacterCreatorStateConstants$Features.ahg();
    }
}

