// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qiy
extends laz {
    public qiy(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2) {
        super(kbr2, string, sFPoint, sFSize, lbb2);
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        return sFDimension == SFDimension.VERTICAL ? 40 : super.aaa(sFDimension);
    }
}

