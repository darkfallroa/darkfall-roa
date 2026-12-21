// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.attribute;

public final class SFRuneBookPositions$RuneBookMessage
extends Enum {
    public static final /* enum */ SFRuneBookPositions$RuneBookMessage locationAlreadyMarked = new SFRuneBookPositions$RuneBookMessage("locationAlreadyMarked", 0);
    public static final /* enum */ SFRuneBookPositions$RuneBookMessage outOfIndex = new SFRuneBookPositions$RuneBookMessage("outOfIndex", 1);
    public static final /* enum */ SFRuneBookPositions$RuneBookMessage bookIsFull = new SFRuneBookPositions$RuneBookMessage("bookIsFull", 2);
    public static final /* enum */ SFRuneBookPositions$RuneBookMessage success = new SFRuneBookPositions$RuneBookMessage("success", 3);
    public static final /* enum */ SFRuneBookPositions$RuneBookMessage fail = new SFRuneBookPositions$RuneBookMessage("fail", 4);
    private static final /* synthetic */ SFRuneBookPositions$RuneBookMessage[] czg;

    public static SFRuneBookPositions$RuneBookMessage[] values() {
        return (SFRuneBookPositions$RuneBookMessage[])czg.clone();
    }

    public static SFRuneBookPositions$RuneBookMessage valueOf(String string) {
        return Enum.valueOf(SFRuneBookPositions$RuneBookMessage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFRuneBookPositions$RuneBookMessage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFRuneBookPositions$RuneBookMessage[] aqb() {
        return new SFRuneBookPositions$RuneBookMessage[]{locationAlreadyMarked, outOfIndex, bookIsFull, success, fail};
    }

    static {
        czg = SFRuneBookPositions$RuneBookMessage.aqb();
    }
}

