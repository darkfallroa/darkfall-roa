// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$1;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$10;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$11;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$12;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$13;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$14;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$15;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$16;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$2;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$3;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$4;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$5;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$6;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$7;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$8;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection$9;
import spenefett.util.SFRectangle;

public abstract sealed class SFComponentBorder$SelectorOfSection
extends Enum
permits SFComponentBorder$SelectorOfSection$1, SFComponentBorder$SelectorOfSection$2, SFComponentBorder$SelectorOfSection$3, SFComponentBorder$SelectorOfSection$4, SFComponentBorder$SelectorOfSection$5, SFComponentBorder$SelectorOfSection$6, SFComponentBorder$SelectorOfSection$7, SFComponentBorder$SelectorOfSection$8, SFComponentBorder$SelectorOfSection$9, SFComponentBorder$SelectorOfSection$10, SFComponentBorder$SelectorOfSection$11, SFComponentBorder$SelectorOfSection$12, SFComponentBorder$SelectorOfSection$13, SFComponentBorder$SelectorOfSection$14, SFComponentBorder$SelectorOfSection$15, SFComponentBorder$SelectorOfSection$16 {
    public static final /* enum */ SFComponentBorder$SelectorOfSection CORNER_TOP_LEFT = new SFComponentBorder$SelectorOfSection$1();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_TOP_LEFT = new SFComponentBorder$SelectorOfSection$2();
    public static final /* enum */ SFComponentBorder$SelectorOfSection EDGE_TOP = new SFComponentBorder$SelectorOfSection$3();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_TOP_RIGHT = new SFComponentBorder$SelectorOfSection$4();
    public static final /* enum */ SFComponentBorder$SelectorOfSection CORNER_TOP_RIGHT = new SFComponentBorder$SelectorOfSection$5();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_RIGHT_UPPER = new SFComponentBorder$SelectorOfSection$6();
    public static final /* enum */ SFComponentBorder$SelectorOfSection EDGE_RIGHT = new SFComponentBorder$SelectorOfSection$7();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_RIGHT_LOWER = new SFComponentBorder$SelectorOfSection$8();
    public static final /* enum */ SFComponentBorder$SelectorOfSection CORNER_BOTTOM_RIGHT = new SFComponentBorder$SelectorOfSection$9();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_BOTTOM_RIGHT = new SFComponentBorder$SelectorOfSection$10();
    public static final /* enum */ SFComponentBorder$SelectorOfSection EDGE_BOTTOM = new SFComponentBorder$SelectorOfSection$11();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_BOTTOM_LEFT = new SFComponentBorder$SelectorOfSection$12();
    public static final /* enum */ SFComponentBorder$SelectorOfSection CORNER_BOTTOM_LEFT = new SFComponentBorder$SelectorOfSection$13();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_LEFT_LOWER = new SFComponentBorder$SelectorOfSection$14();
    public static final /* enum */ SFComponentBorder$SelectorOfSection EDGE_LEFT = new SFComponentBorder$SelectorOfSection$15();
    public static final /* enum */ SFComponentBorder$SelectorOfSection SHOULDER_LEFT_UPPER = new SFComponentBorder$SelectorOfSection$16();
    public static final List ListOfValue;
    private static final /* synthetic */ SFComponentBorder$SelectorOfSection[] ayyp;

    public static SFComponentBorder$SelectorOfSection[] values() {
        return (SFComponentBorder$SelectorOfSection[])ayyp.clone();
    }

    public static SFComponentBorder$SelectorOfSection valueOf(String string) {
        return Enum.valueOf(SFComponentBorder$SelectorOfSection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    SFComponentBorder$SelectorOfSection() {
        void var2_-1;
        void var1_-1;
    }

    public abstract SFComponentBorder$DirectionEnum getDirection();

    public abstract SFRectangle calculateRectangle(kkv var1, int var2, int var3);

    private static /* synthetic */ SFComponentBorder$SelectorOfSection[] piy() {
        return new SFComponentBorder$SelectorOfSection[]{CORNER_TOP_LEFT, SHOULDER_TOP_LEFT, EDGE_TOP, SHOULDER_TOP_RIGHT, CORNER_TOP_RIGHT, SHOULDER_RIGHT_UPPER, EDGE_RIGHT, SHOULDER_RIGHT_LOWER, CORNER_BOTTOM_RIGHT, SHOULDER_BOTTOM_RIGHT, EDGE_BOTTOM, SHOULDER_BOTTOM_LEFT, CORNER_BOTTOM_LEFT, SHOULDER_LEFT_LOWER, EDGE_LEFT, SHOULDER_LEFT_UPPER};
    }

    static {
        ayyp = SFComponentBorder$SelectorOfSection.piy();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFComponentBorder$SelectorOfSection[])SFComponentBorder$SelectorOfSection.class.getEnumConstants()));
    }
}

