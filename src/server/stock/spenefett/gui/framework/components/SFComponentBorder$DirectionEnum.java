// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFComponentBorder$DirectionEnum {
    SW(12),
    SE(6),
    NW(9),
    NE(3),
    N(1),
    S(4),
    W(8),
    E(2);

    public static final List ListOfValue;
    private int kyP;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentBorder$DirectionEnum() {
        void var3_1;
        this.kyP = var3_1;
    }

    public boolean contains(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        return (this.kyP & sFComponentBorder$DirectionEnum.kyP) != 0;
    }

    public static SFComponentBorder$DirectionEnum remove(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum, SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum2) {
        if (sFComponentBorder$DirectionEnum == null) {
            return null;
        }
        if (sFComponentBorder$DirectionEnum2 == null) {
            return sFComponentBorder$DirectionEnum;
        }
        int n2 = sFComponentBorder$DirectionEnum.kyP & sFComponentBorder$DirectionEnum2.kyP;
        if (n2 == sFComponentBorder$DirectionEnum.kyP) {
            return sFComponentBorder$DirectionEnum;
        }
        for (SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum3 : ListOfValue) {
            if (sFComponentBorder$DirectionEnum3.kyP != n2) continue;
            return sFComponentBorder$DirectionEnum3;
        }
        return null;
    }

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFComponentBorder$DirectionEnum.class.getEnumConstants()));
    }
}

