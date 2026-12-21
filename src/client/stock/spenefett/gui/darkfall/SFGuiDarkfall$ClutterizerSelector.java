// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFGuiDarkfall$ClutterizerSelector
extends Enum
implements ndw {
    public static final /* enum */ SFGuiDarkfall$ClutterizerSelector ANIMATING = new SFGuiDarkfall$ClutterizerSelector("ANIMATING", 0, nfb.brxq);
    public static final /* enum */ SFGuiDarkfall$ClutterizerSelector FADING = new SFGuiDarkfall$ClutterizerSelector("FADING", 1, nfb.brxr);
    public static final List ListOfValue;
    private nlg tud;
    private static final /* synthetic */ SFGuiDarkfall$ClutterizerSelector[] anyh;

    public static SFGuiDarkfall$ClutterizerSelector[] values() {
        return (SFGuiDarkfall$ClutterizerSelector[])anyh.clone();
    }

    public static SFGuiDarkfall$ClutterizerSelector valueOf(String string) {
        return Enum.valueOf(SFGuiDarkfall$ClutterizerSelector.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGuiDarkfall$ClutterizerSelector() {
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
        return SFGuiDarkfall$ClutterizerSelector.class;
    }

    private static /* synthetic */ SFGuiDarkfall$ClutterizerSelector[] mgx() {
        return new SFGuiDarkfall$ClutterizerSelector[]{ANIMATING, FADING};
    }

    static {
        anyh = SFGuiDarkfall$ClutterizerSelector.mgx();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFGuiDarkfall$ClutterizerSelector[])SFGuiDarkfall$ClutterizerSelector.class.getEnumConstants()));
    }
}

