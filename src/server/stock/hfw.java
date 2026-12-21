// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

class hfw
implements ActionListener {
    final /* synthetic */ emz ddF;

    hfw(emz emz2) {
        this.ddF = emz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        SFWorldbuilderPersistence.load((frh)emz.a(this.ddF).getParent().getParent().getParent().getParent().getParent().getParent());
    }
}

