// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class lva
implements ItemListener {
    final /* synthetic */ ijg lzb;

    lva(ijg ijg2) {
        this.lzb = ijg2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        String string = (String)itemEvent.getItem();
        int n2 = nc.ai(string);
        if (!nc.bl(n2)) {
            ijg.a(this.lzb).setSelectedIndex(0);
        }
    }
}

