// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.framework.winmsg;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public final class SFKeyModifier
extends Enum {
    public static final /* enum */ SFKeyModifier Shift = new SFKeyModifier("Shift", 0);
    public static final /* enum */ SFKeyModifier Ctrl = new SFKeyModifier("Ctrl", 1);
    public static final /* enum */ SFKeyModifier Alt = new SFKeyModifier("Alt", 2);
    public static final /* enum */ SFKeyModifier Win = new SFKeyModifier("Win", 3);
    public static final /* enum */ SFKeyModifier LeftShift = new SFKeyModifier("LeftShift", 4);
    public static final /* enum */ SFKeyModifier LeftCtrl = new SFKeyModifier("LeftCtrl", 5);
    public static final /* enum */ SFKeyModifier LeftAlt = new SFKeyModifier("LeftAlt", 6);
    public static final /* enum */ SFKeyModifier LeftWin = new SFKeyModifier("LeftWin", 7);
    public static final /* enum */ SFKeyModifier RightShift = new SFKeyModifier("RightShift", 8);
    public static final /* enum */ SFKeyModifier RightCtrl = new SFKeyModifier("RightCtrl", 9);
    public static final /* enum */ SFKeyModifier RightAlt = new SFKeyModifier("RightAlt", 10);
    public static final /* enum */ SFKeyModifier RightWin = new SFKeyModifier("RightWin", 11);
    public static final Set SetOfNone;
    public static final Set SetOfShift;
    public static final Set SetOfCtrl;
    public static final Set SetOfAlt;
    public static final Set SetOfWin;
    public static final Set SetOfShiftCtrl;
    public static final Set SetOfShiftAlt;
    public static final Set SetOfCtrlAlt;
    public static final Set SetOfShiftCtrlAlt;
    public static final Set SetOfLeftAndRightOnes;
    public static final List ListOfValue;
    private static final /* synthetic */ SFKeyModifier[] bdlx;

    public static SFKeyModifier[] values() {
        return (SFKeyModifier[])bdlx.clone();
    }

    public static SFKeyModifier valueOf(String string) {
        return Enum.valueOf(SFKeyModifier.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFKeyModifier() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFKeyModifier[] qhn() {
        return new SFKeyModifier[]{Shift, Ctrl, Alt, Win, LeftShift, LeftCtrl, LeftAlt, LeftWin, RightShift, RightCtrl, RightAlt, RightWin};
    }

    static {
        bdlx = SFKeyModifier.qhn();
        SetOfNone = Collections.unmodifiableSet(EnumSet.noneOf(SFKeyModifier.class));
        SetOfShift = Collections.unmodifiableSet(EnumSet.of(Shift));
        SetOfCtrl = Collections.unmodifiableSet(EnumSet.of(Ctrl));
        SetOfAlt = Collections.unmodifiableSet(EnumSet.of(Alt));
        SetOfWin = Collections.unmodifiableSet(EnumSet.of(Win));
        SetOfShiftCtrl = Collections.unmodifiableSet(EnumSet.of(Shift, Ctrl));
        SetOfShiftAlt = Collections.unmodifiableSet(EnumSet.of(Shift, Alt));
        SetOfCtrlAlt = Collections.unmodifiableSet(EnumSet.of(Ctrl, Alt));
        SetOfShiftCtrlAlt = Collections.unmodifiableSet(EnumSet.of(Shift, Ctrl, Alt));
        SetOfLeftAndRightOnes = Collections.unmodifiableSet(EnumSet.of(LeftShift, new SFKeyModifier[]{RightShift, LeftCtrl, RightCtrl, LeftAlt, RightAlt}));
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFKeyModifier[])SFKeyModifier.class.getEnumConstants()));
    }
}

