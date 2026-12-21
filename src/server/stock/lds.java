// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lds
implements ActionListener {
    final /* synthetic */ jnj gVq;

    lds(jnj jnj2) {
        this.gVq = jnj2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jnj.c(this.gVq, actionEvent);
    }
}

