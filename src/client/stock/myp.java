// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

class myp
implements ItemListener {
    final /* synthetic */ myo bocq;

    myp(myo myo2) {
        this.bocq = myo2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        String string = (String)itemEvent.getItem();
        int n = SFAttributeTypes.ace(string);
        if (!SFAttributeTypes.aec(n)) {
            this.bocq.bocl.setSelectedIndex(0);
        }
    }
}

