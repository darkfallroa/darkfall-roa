// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jpb
implements ActionListener {
    final /* synthetic */ jma jNd;

    jpb(jma jma2) {
        this.jNd = jma2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jma.b(this.jNd, actionEvent);
    }
}

