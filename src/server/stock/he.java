// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class he
implements ItemListener {
    final /* synthetic */ hua lC;

    he(hua hua2) {
        this.lC = hua2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (itemEvent.getStateChange() == 1) {
            hua.f(this.lC).aXl();
        }
    }
}

