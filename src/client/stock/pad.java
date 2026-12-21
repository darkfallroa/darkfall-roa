// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class pad
implements ActionListener {
    final /* synthetic */ ozk bzhd;

    pad(ozk ozk2) {
        this.bzhd = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhd.bzfm = SFWorldbuilderGlobals.syg();
    }
}

