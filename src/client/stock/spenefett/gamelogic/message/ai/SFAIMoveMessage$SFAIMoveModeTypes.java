// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.ai;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAIMoveMessage$SFAIMoveModeTypes
extends Enum {
    public static final /* enum */ SFAIMoveMessage$SFAIMoveModeTypes WALK = new SFAIMoveMessage$SFAIMoveModeTypes("WALK", 0);
    public static final /* enum */ SFAIMoveMessage$SFAIMoveModeTypes RUN = new SFAIMoveMessage$SFAIMoveModeTypes("RUN", 1);
    public static final List Values;
    private static final /* synthetic */ SFAIMoveMessage$SFAIMoveModeTypes[] afne;

    public static SFAIMoveMessage$SFAIMoveModeTypes[] values() {
        return (SFAIMoveMessage$SFAIMoveModeTypes[])afne.clone();
    }

    public static SFAIMoveMessage$SFAIMoveModeTypes valueOf(String string) {
        return Enum.valueOf(SFAIMoveMessage$SFAIMoveModeTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMoveMessage$SFAIMoveModeTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIMoveMessage$SFAIMoveModeTypes[] koz() {
        return new SFAIMoveMessage$SFAIMoveModeTypes[]{WALK, RUN};
    }

    static {
        afne = SFAIMoveMessage$SFAIMoveModeTypes.koz();
        Values = Collections.unmodifiableList(Arrays.asList((SFAIMoveMessage$SFAIMoveModeTypes[])SFAIMoveMessage$SFAIMoveModeTypes.class.getEnumConstants()));
    }
}

