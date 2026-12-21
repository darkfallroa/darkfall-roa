// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.framework.action;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import spenefett.input.framework.winmsg.SFKeyModifier;

public final class SFModifierOfAction
extends Enum {
    public static final /* enum */ SFModifierOfAction LeftAlt = new SFModifierOfAction("LeftAlt", 0, "LEFT_ALT", SFKeyModifier.Alt, 164, 56);
    public static final /* enum */ SFModifierOfAction RightAlt = new SFModifierOfAction("RightAlt", 1, "RIGHT_ALT", SFKeyModifier.Alt, 165, 184);
    public static final /* enum */ SFModifierOfAction LeftCtrl = new SFModifierOfAction("LeftCtrl", 2, "LEFT_CTRL", SFKeyModifier.Ctrl, 162, 29);
    public static final /* enum */ SFModifierOfAction RightCtrl = new SFModifierOfAction("RightCtrl", 3, "RIGHT_CTRL", SFKeyModifier.Ctrl, 163, 157);
    public static final /* enum */ SFModifierOfAction LeftShift = new SFModifierOfAction("LeftShift", 4, "LEFT_SHIFT", SFKeyModifier.Shift, 160, 42);
    public static final /* enum */ SFModifierOfAction RightShift = new SFModifierOfAction("RightShift", 5, "RIGHT_SHIFT", SFKeyModifier.Shift, 161, 54);
    public static final /* enum */ SFModifierOfAction LeftWin = new SFModifierOfAction("LeftWin", 6, "LEFT_WIN", SFKeyModifier.Win, 91, 219);
    public static final /* enum */ SFModifierOfAction RightWin = new SFModifierOfAction("RightWin", 7, "RIGHT_WIN", SFKeyModifier.Win, 92, 220);
    public static final Set SetOfNone;
    public static final List ListOfValue;
    public final String Name;
    public final SFKeyModifier KeyModifier;
    public final int VirtualKey;
    public final int ScanCode;
    protected static final llk bdli;
    private static final /* synthetic */ SFModifierOfAction[] bdlj;

    public static SFModifierOfAction[] values() {
        return (SFModifierOfAction[])bdlj.clone();
    }

    public static SFModifierOfAction valueOf(String string) {
        return Enum.valueOf(SFModifierOfAction.class, string);
    }

    public static SFModifierOfAction fromVirtualKey(int n) {
        assert (n != 16);
        assert (n != 17);
        assert (n != 18);
        for (SFModifierOfAction sFModifierOfAction : ListOfValue) {
            if (sFModifierOfAction.VirtualKey != n) continue;
            return sFModifierOfAction;
        }
        return null;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFModifierOfAction(int n, int n2) {
        void var6_4;
        void var5_3;
        void var2_-1;
        void var1_-1;
        this.Name = (String)n;
        this.KeyModifier = (SFKeyModifier)n2;
        this.VirtualKey = var5_3;
        this.ScanCode = var6_4;
    }

    public String toString() {
        return null;
    }

    private static /* synthetic */ SFModifierOfAction[] qhf() {
        return new SFModifierOfAction[]{LeftAlt, RightAlt, LeftCtrl, RightCtrl, LeftShift, RightShift, LeftWin, RightWin};
    }

    static {
        bdlj = SFModifierOfAction.qhf();
        SetOfNone = Collections.unmodifiableSet(EnumSet.noneOf(SFModifierOfAction.class));
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFModifierOfAction[])SFModifierOfAction.class.getEnumConstants()));
        bdli = llk.bdbh;
    }
}

