// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class hmj
implements ListSelectionListener {
    final /* synthetic */ jyb ejd;

    hmj(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.ejd.jUI.clear();
        int n2 = this.ejd.jUG.getSelectedIndex();
        if (n2 != -1) {
            String string = (String)this.ejd.jUE.get(n2);
            int n3 = string.indexOf(58);
            string = string.substring(0, string.indexOf(":"));
            int n4 = hsj.bvJ().getType(string);
            if (n4 != -1) {
                csg csg2 = (csg)hsj.bwv().get(n4);
                jyb.a(this.ejd, csg2, new hfe(this));
            }
        }
        this.ejd.jUH.updateUI();
    }
}

