// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.ai;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAIMoveMessage$SFAIMoveDirectionTypes
extends Enum {
    public static final /* enum */ SFAIMoveMessage$SFAIMoveDirectionTypes FORWARD = new SFAIMoveMessage$SFAIMoveDirectionTypes("FORWARD", 0);
    public static final /* enum */ SFAIMoveMessage$SFAIMoveDirectionTypes BACKWARD = new SFAIMoveMessage$SFAIMoveDirectionTypes("BACKWARD", 1);
    public static final /* enum */ SFAIMoveMessage$SFAIMoveDirectionTypes RIGHT = new SFAIMoveMessage$SFAIMoveDirectionTypes("RIGHT", 2);
    public static final /* enum */ SFAIMoveMessage$SFAIMoveDirectionTypes LEFT = new SFAIMoveMessage$SFAIMoveDirectionTypes("LEFT", 3);
    public static final List Values;
    private static final /* synthetic */ SFAIMoveMessage$SFAIMoveDirectionTypes[] afnd;

    public static SFAIMoveMessage$SFAIMoveDirectionTypes[] values() {
        return (SFAIMoveMessage$SFAIMoveDirectionTypes[])afnd.clone();
    }

    public static SFAIMoveMessage$SFAIMoveDirectionTypes valueOf(String string) {
        return Enum.valueOf(SFAIMoveMessage$SFAIMoveDirectionTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMoveMessage$SFAIMoveDirectionTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIMoveMessage$SFAIMoveDirectionTypes[] koy() {
        return new SFAIMoveMessage$SFAIMoveDirectionTypes[]{FORWARD, BACKWARD, RIGHT, LEFT};
    }

    static {
        afnd = SFAIMoveMessage$SFAIMoveDirectionTypes.koy();
        Values = Collections.unmodifiableList(Arrays.asList((SFAIMoveMessage$SFAIMoveDirectionTypes[])SFAIMoveMessage$SFAIMoveDirectionTypes.class.getEnumConstants()));
    }
}

