// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

class nvo
implements ActionListener {
    final /* synthetic */ nvl bvzv;

    nvo(nvl nvl2) {
        this.bvzv = nvl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        SFWorldbuilderPersistence.load((nvt)this.bvzv.bvzi.getParent().getParent().getParent().getParent().getParent().getParent());
    }
}

