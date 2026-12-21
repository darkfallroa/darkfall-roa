// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoResolutionOptions$DisplayModeEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoResolutionOptions$DisplayModeEnum Windowed = new SFVideoResolutionOptions$DisplayModeEnum("Windowed", 0, nfb.brxb);
    public static final /* enum */ SFVideoResolutionOptions$DisplayModeEnum Borderless = new SFVideoResolutionOptions$DisplayModeEnum("Borderless", 1, nfb.brxc);
    public static final /* enum */ SFVideoResolutionOptions$DisplayModeEnum Fullscreen = new SFVideoResolutionOptions$DisplayModeEnum("Fullscreen", 2, nfb.brxd);
    private nlg tud;
    private static final /* synthetic */ SFVideoResolutionOptions$DisplayModeEnum[] tue;

    public static SFVideoResolutionOptions$DisplayModeEnum[] values() {
        return (SFVideoResolutionOptions$DisplayModeEnum[])tue.clone();
    }

    public static SFVideoResolutionOptions$DisplayModeEnum valueOf(String string) {
        return Enum.valueOf(SFVideoResolutionOptions$DisplayModeEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoResolutionOptions$DisplayModeEnum() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.tud = var3_1;
    }

    @Override
    public String utterDisplayName() {
        return this.tud.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFVideoResolutionOptions$DisplayModeEnum.class;
    }

    private static /* synthetic */ SFVideoResolutionOptions$DisplayModeEnum[] ieb() {
        return new SFVideoResolutionOptions$DisplayModeEnum[]{Windowed, Borderless, Fullscreen};
    }

    static {
        tue = SFVideoResolutionOptions$DisplayModeEnum.ieb();
    }
}

