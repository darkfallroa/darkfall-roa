// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class czs
implements ActionListener {
    final /* synthetic */ jnt eiM;

    czs(jnt jnt2) {
        this.eiM = jnt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jnt.a(this.eiM, actionEvent);
    }
}

