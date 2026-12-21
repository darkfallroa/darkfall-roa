// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ivc
implements ActionListener {
    final /* synthetic */ crk jiA;

    ivc(crk crk2) {
        this.jiA = crk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        crk.a(this.jiA, actionEvent);
    }
}

