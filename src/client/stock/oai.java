// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import spenefett.util.SFGamelogicInfo;

class oai
implements ListSelectionListener {
    final /* synthetic */ oac bwmq;

    oai(oac oac2) {
        this.bwmq = oac2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.bwmq.bwlf.clear();
        int n = this.bwmq.bwld.getSelectedIndex();
        if (n != -1) {
            String string = (String)this.bwmq.bwlb.get(n);
            int n2 = string.indexOf(58);
            string = string.substring(0, string.indexOf(":"));
            int n3 = SFGamelogicInfo.sby().arm(string);
            if (n3 != -1) {
                deb deb2 = (deb)SFGamelogicInfo.sdk().get(n3);
                this.bwmq.aaa(deb2, new oaj(this));
            }
        }
        this.bwmq.bwle.updateUI();
    }
}

