// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class paa
implements ActionListener {
    final /* synthetic */ ozk bzha;

    paa(ozk ozk2) {
        this.bzha = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzha.acji = SFWorldbuilderGlobals.syg();
    }
}

