// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentListOfStringContained$TypeOfSelection;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentListOfStringContained
extends krg {
    public SFComponentListOfStringContained(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj[] krjArray, int[] nArray, lfz lfz2, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        this(kbr2, string, sFPoint, sFSize, kri2, krjArray, nArray, lfz2, SFComponentListOfStringContained.aaa(sFComponentListOfStringContained$TypeOfSelection, lfz2.aas(SFDimension.VERTICAL)));
    }

    private SFComponentListOfStringContained(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj[] krjArray, int[] nArray, lfz lfz2, kco kco2) {
        super(kbr2, string, sFPoint, sFSize, kri2, krjArray, nArray, lfz2, kco2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bat(true);
    }

    @Override
    public void cne() {
        this.bat(false);
        super.cne();
    }

    private static kco aaa(SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection, lgs lgs2) {
        switch (sFComponentListOfStringContained$TypeOfSelection.ordinal()) {
            case 0: {
                return new kcw(lgs2);
            }
            case 1: {
                return new kcy(lgs2);
            }
            case 2: {
                return new kcx(lgs2);
            }
            case 3: {
                return new kcv(lgs2);
            }
        }
        assert (false);
        return null;
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

