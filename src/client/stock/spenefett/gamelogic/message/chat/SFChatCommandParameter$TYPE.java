// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.chat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFChatCommandParameter$TYPE
extends Enum {
    public static final /* enum */ SFChatCommandParameter$TYPE BOOLEAN = new SFChatCommandParameter$TYPE("BOOLEAN", 0);
    public static final /* enum */ SFChatCommandParameter$TYPE INTEGER = new SFChatCommandParameter$TYPE("INTEGER", 1);
    public static final /* enum */ SFChatCommandParameter$TYPE DOUBLE = new SFChatCommandParameter$TYPE("DOUBLE", 2);
    public static final /* enum */ SFChatCommandParameter$TYPE FLOAT = new SFChatCommandParameter$TYPE("FLOAT", 3);
    public static final /* enum */ SFChatCommandParameter$TYPE STRING = new SFChatCommandParameter$TYPE("STRING", 4);
    public static final /* enum */ SFChatCommandParameter$TYPE SINGLE_STRING = new SFChatCommandParameter$TYPE("SINGLE_STRING", 5);
    public static final List ListOfValue;
    private static final /* synthetic */ SFChatCommandParameter$TYPE[] agav;

    public static SFChatCommandParameter$TYPE[] values() {
        return (SFChatCommandParameter$TYPE[])agav.clone();
    }

    public static SFChatCommandParameter$TYPE valueOf(String string) {
        return Enum.valueOf(SFChatCommandParameter$TYPE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatCommandParameter$TYPE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatCommandParameter$TYPE[] ksk() {
        return new SFChatCommandParameter$TYPE[]{BOOLEAN, INTEGER, DOUBLE, FLOAT, STRING, SINGLE_STRING};
    }

    static {
        agav = SFChatCommandParameter$TYPE.ksk();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFChatCommandParameter$TYPE[])SFChatCommandParameter$TYPE.class.getEnumConstants()));
    }
}

