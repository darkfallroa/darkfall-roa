// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFDocumentOptionsMap$MarkerDisplayStyle
extends Enum
implements ndw {
    public static final /* enum */ SFDocumentOptionsMap$MarkerDisplayStyle None = new SFDocumentOptionsMap$MarkerDisplayStyle("None", 0, nfb.brrr);
    public static final /* enum */ SFDocumentOptionsMap$MarkerDisplayStyle IconOnly = new SFDocumentOptionsMap$MarkerDisplayStyle("IconOnly", 1, nfb.brrs);
    public static final /* enum */ SFDocumentOptionsMap$MarkerDisplayStyle IconAndLabel = new SFDocumentOptionsMap$MarkerDisplayStyle("IconAndLabel", 2, nfb.brrt);
    private nlg tud;
    private static final /* synthetic */ SFDocumentOptionsMap$MarkerDisplayStyle[] amij;

    public static SFDocumentOptionsMap$MarkerDisplayStyle[] values() {
        return (SFDocumentOptionsMap$MarkerDisplayStyle[])amij.clone();
    }

    public static SFDocumentOptionsMap$MarkerDisplayStyle valueOf(String string) {
        return Enum.valueOf(SFDocumentOptionsMap$MarkerDisplayStyle.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDocumentOptionsMap$MarkerDisplayStyle() {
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
        return SFDocumentOptionsMap$MarkerDisplayStyle.class;
    }

    private static /* synthetic */ SFDocumentOptionsMap$MarkerDisplayStyle[] mej() {
        return new SFDocumentOptionsMap$MarkerDisplayStyle[]{None, IconOnly, IconAndLabel};
    }

    static {
        amij = SFDocumentOptionsMap$MarkerDisplayStyle.mej();
    }
}

