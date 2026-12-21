// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.LayoutManager;
import javax.swing.JPanel;
import spenefett.gamelogic.framework.object.SFObject;

class pls
extends JPanel
implements pwb {
    final /* synthetic */ plq caou;

    public pls(plq plq2, LayoutManager layoutManager) {
        this.caou = plq2;
        super(layoutManager);
    }

    @Override
    public void aaa(SFObject[] sFObjectArray, double d, double d2) {
        this.caou.caos.aaa(sFObjectArray, d, d2);
    }
}

