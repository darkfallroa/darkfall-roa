// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentListOfStringContained;
import spenefett.gui.framework.components.SFComponentListOfStringContained$TypeOfSelection;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class krk
extends SFComponentListOfStringContained {
    public final lgh azue;

    public krk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj[] krjArray, int[] nArray, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        this(kbr2, string, sFPoint, sFSize, kri2, krjArray, nArray, new lgh(krjArray.length), sFComponentListOfStringContained$TypeOfSelection);
    }

    private krk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj[] krjArray, int[] nArray, lgh lgh2, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        super(kbr2, string, sFPoint, sFSize, kri2, krjArray, nArray, (lfz)lgh2, sFComponentListOfStringContained$TypeOfSelection);
        this.azue = lgh2;
    }
}

