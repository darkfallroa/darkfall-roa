// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentListOfStringContained;
import spenefett.gui.framework.components.SFComponentListOfStringContained$TypeOfSelection;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class krl
extends SFComponentListOfStringContained {
    public final lgi azuf;

    public krl(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj krj2, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        this(kbr2, string, sFPoint, sFSize, kri2, krj2, new lgi(), sFComponentListOfStringContained$TypeOfSelection);
    }

    private krl(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj krj2, lgi lgi2, SFComponentListOfStringContained$TypeOfSelection sFComponentListOfStringContained$TypeOfSelection) {
        super(kbr2, string, sFPoint, sFSize, kri2, new krj[]{krj2}, new int[]{sFSize.W}, (lfz)lgi2, sFComponentListOfStringContained$TypeOfSelection);
        this.azuf = lgi2;
    }
}

