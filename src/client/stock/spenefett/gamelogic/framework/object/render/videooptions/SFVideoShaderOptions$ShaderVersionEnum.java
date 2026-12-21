// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

public final class SFVideoShaderOptions$ShaderVersionEnum
extends Enum
implements ndw {
    public static final /* enum */ SFVideoShaderOptions$ShaderVersionEnum DEVICE_DEFAULT = new SFVideoShaderOptions$ShaderVersionEnum("DEVICE_DEFAULT", 0, nfb.brxj);
    public static final /* enum */ SFVideoShaderOptions$ShaderVersionEnum PS3_0 = new SFVideoShaderOptions$ShaderVersionEnum("PS3_0", 1, nfb.brxk);
    private nlg tud;
    private static final /* synthetic */ SFVideoShaderOptions$ShaderVersionEnum[] tuh;

    public static SFVideoShaderOptions$ShaderVersionEnum[] values() {
        return (SFVideoShaderOptions$ShaderVersionEnum[])tuh.clone();
    }

    public static SFVideoShaderOptions$ShaderVersionEnum valueOf(String string) {
        return Enum.valueOf(SFVideoShaderOptions$ShaderVersionEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVideoShaderOptions$ShaderVersionEnum() {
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
        return SFVideoShaderOptions$ShaderVersionEnum.class;
    }

    private static /* synthetic */ SFVideoShaderOptions$ShaderVersionEnum[] iee() {
        return new SFVideoShaderOptions$ShaderVersionEnum[]{DEVICE_DEFAULT, PS3_0};
    }

    static {
        tuh = SFVideoShaderOptions$ShaderVersionEnum.iee();
    }
}

