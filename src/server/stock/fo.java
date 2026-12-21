// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentListOfStringContained$TypeOfSelection;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fo
extends blz {
    public final lrb jB;

    public fo(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, fvi fvi2, dfv[] dfvArray, int[] nArray, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        this(hnf2, string, sFPoint, sFSize, fvi2, dfvArray, nArray, new lrb(dfvArray.length), sFComponentListOfStringContained$TypeOfSelection);
    }

    private fo(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, fvi fvi2, dfv[] dfvArray, int[] nArray, lrb lrb2, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        super(hnf2, string, sFPoint, sFSize, fvi2, dfvArray, nArray, (gyr)lrb2, sFComponentListOfStringContained$TypeOfSelection);
        this.jB = lrb2;
    }
}

