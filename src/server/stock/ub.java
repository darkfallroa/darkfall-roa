// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

class ub
implements ActionListener {
    final /* synthetic */ dl RG;

    ub(dl dl2) {
        this.RG = dl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT;
    }
}

