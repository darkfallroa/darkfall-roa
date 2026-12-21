// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class naa
implements ItemListener {
    final /* synthetic */ mzp bohs;

    naa(mzp mzp2) {
        this.bohs = mzp2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        String string = (String)this.bohs.bogt.getSelectedItem();
        if (string == null || string.trim().equals("")) {
            return;
        }
        int n = azs.afg(string);
        if (n <= 0) {
            return;
        }
        this.bohs.dvu(n);
    }
}

