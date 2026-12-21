// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class jdm
implements ItemListener {
    final /* synthetic */ bdl cpN;

    jdm(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        String string = (String)bdl.s(this.cpN).getSelectedItem();
        if (string == null || string.trim().equals("")) {
            return;
        }
        int n2 = huz.mK(string);
        if (n2 <= 0) {
            return;
        }
        bdl.a(this.cpN, n2);
    }
}

