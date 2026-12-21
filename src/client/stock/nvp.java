// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

class nvp
implements ActionListener {
    final /* synthetic */ nvl bvzw;

    nvp(nvl nvl2) {
        this.bvzw = nvl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        SFWorldbuilderPersistence.save((nvt)this.bvzw.bvzi.getParent().getParent().getParent().getParent().getParent().getParent());
    }
}

