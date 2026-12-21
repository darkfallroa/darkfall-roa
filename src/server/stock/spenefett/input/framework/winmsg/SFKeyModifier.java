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

public enum SFKeyModifier {
    Shift,
    Ctrl,
    Alt,
    Win,
    LeftShift,
    LeftCtrl,
    LeftAlt,
    LeftWin,
    RightShift,
    RightCtrl,
    RightAlt,
    RightWin;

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

    static {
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
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFKeyModifier.class.getEnumConstants()));
    }
}

