// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

public final class SFPaperdollConstants$ShaderParams
extends Enum {
    public static final /* enum */ SFPaperdollConstants$ShaderParams DURABILITY = new SFPaperdollConstants$ShaderParams("DURABILITY", 0);
    public static final /* enum */ SFPaperdollConstants$ShaderParams HAIR_COLOR = new SFPaperdollConstants$ShaderParams("HAIR_COLOR", 1);
    public static final /* enum */ SFPaperdollConstants$ShaderParams PAIN_SKIN = new SFPaperdollConstants$ShaderParams("PAIN_SKIN", 2);
    public static final /* enum */ SFPaperdollConstants$ShaderParams SKIN_COLOR = new SFPaperdollConstants$ShaderParams("SKIN_COLOR", 3);
    private static final /* synthetic */ SFPaperdollConstants$ShaderParams[] qps;

    public static SFPaperdollConstants$ShaderParams[] values() {
        return (SFPaperdollConstants$ShaderParams[])qps.clone();
    }

    public static SFPaperdollConstants$ShaderParams valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$ShaderParams.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$ShaderParams() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPaperdollConstants$ShaderParams[] gsd() {
        return new SFPaperdollConstants$ShaderParams[]{DURABILITY, HAIR_COLOR, PAIN_SKIN, SKIN_COLOR};
    }

    static {
        qps = SFPaperdollConstants$ShaderParams.gsd();
    }
}

