// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oum
implements ActionListener {
    final /* synthetic */ ouh bytq;

    oum(ouh ouh2) {
        this.bytq = ouh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (osn.bypo == null) {
            return;
        }
        if (!osn.bypo.isVisible()) {
            return;
        }
        dwt dwt2 = osn.bypo.trh();
        mog mog2 = (mog)this.bytq.bwdk.atj(4105);
        mog2.bmpb = dwt2.jzb();
        mog2.bmpc = true;
        oun oun2 = new oun(this);
        this.bytq.bwdk.aaa(mog2, oun2, null);
    }
}

