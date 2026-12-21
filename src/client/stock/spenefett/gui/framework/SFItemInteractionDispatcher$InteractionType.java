// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFItemInteractionDispatcher$InteractionType
extends Enum {
    public static final /* enum */ SFItemInteractionDispatcher$InteractionType CLICK = new SFItemInteractionDispatcher$InteractionType("CLICK", 0, false, true);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionType OPEN_WINDOW = new SFItemInteractionDispatcher$InteractionType("OPEN_WINDOW", 1, true, false);
    public final boolean AllowsConcurrent;
    public final boolean IsAwaitingEvents;
    public static final List ListOfValue;
    private static final /* synthetic */ SFItemInteractionDispatcher$InteractionType[] axmx;

    public static SFItemInteractionDispatcher$InteractionType[] values() {
        return (SFItemInteractionDispatcher$InteractionType[])axmx.clone();
    }

    public static SFItemInteractionDispatcher$InteractionType valueOf(String string) {
        return Enum.valueOf(SFItemInteractionDispatcher$InteractionType.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFItemInteractionDispatcher$InteractionType() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.AllowsConcurrent = var3_1;
        this.IsAwaitingEvents = var4_2;
    }

    private static /* synthetic */ SFItemInteractionDispatcher$InteractionType[] pbe() {
        return new SFItemInteractionDispatcher$InteractionType[]{CLICK, OPEN_WINDOW};
    }

    static {
        axmx = SFItemInteractionDispatcher$InteractionType.pbe();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFItemInteractionDispatcher$InteractionType[])SFItemInteractionDispatcher$InteractionType.class.getEnumConstants()));
    }
}

