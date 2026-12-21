// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class kvh
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    kvh(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = jsg.e(this.bjX).aXi();
        jsg.m(this.bjX).setText(string);
    }
}

