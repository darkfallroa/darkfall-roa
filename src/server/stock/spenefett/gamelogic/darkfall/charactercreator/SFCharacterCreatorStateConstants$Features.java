// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

public enum SFCharacterCreatorStateConstants$Features {
    FEATURE_BEARD("beard", "Beard", 1025),
    FEATURE_BEARD_BRAIDS("beard braids", "Beard Braids", 1026),
    FEATURE_BRAIDS("braids", "Braids ", 1027),
    FEATURE_EAR("ear accessory", "Earring", 1028),
    FEATURE_EXTRA("extra accessory", "Extra Accessory", 1029),
    FEATURE_FACE("face", "Face", 1030),
    FEATURE_FOREHEAD("forehead accessory", "Forehead", 1031),
    FEATURE_HAIR("hair", "Hair", 1032),
    FEATURE_MUSTACHE("mustache", "Mustache", 1033),
    FEATURE_NOSE("nose accessory", "Nose Accessory", 1034),
    FEATURE_SIDEBURNS("sideburns", "Sideburns", 1035),
    FEATURE_TUSKS("tusks", "Tusks", 1036);

    private String Name;
    private String eJs;
    private int eDf = 0;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterCreatorStateConstants$Features(int n2) {
        void var5_3;
        void var4_2;
        this.Name = (String)n2;
        this.eJs = var4_2;
        this.eDf = var5_3;
    }

    public String getName() {
        return this.Name;
    }

    public int getDataType() {
        return this.eDf;
    }

    public String getHumanReadableName() {
        return this.eJs;
    }
}

