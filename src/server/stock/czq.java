// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class czq
implements ActionListener {
    final /* synthetic */ jnt eiM;

    czq(jnt jnt2) {
        this.eiM = jnt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jnt.b(this.eiM, actionEvent);
    }
}

