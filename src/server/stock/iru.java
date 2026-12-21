// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class iru
implements ActionListener {
    final /* synthetic */ fox jeZ;

    iru(fox fox2) {
        this.jeZ = fox2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        fox.a(this.jeZ, actionEvent);
    }
}

