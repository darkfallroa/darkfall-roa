// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.chat;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFChatCommandParameter$TYPE {
    BOOLEAN,
    INTEGER,
    DOUBLE,
    FLOAT,
    STRING,
    SINGLE_STRING;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFChatCommandParameter$TYPE.class.getEnumConstants()));
    }
}

