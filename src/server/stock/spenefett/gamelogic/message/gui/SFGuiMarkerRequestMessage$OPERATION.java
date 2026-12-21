// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.gui;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFGuiMarkerRequestMessage$OPERATION {
    CREATE,
    MODIFY,
    DELETE;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFGuiMarkerRequestMessage$OPERATION.class.getEnumConstants()));
    }
}

