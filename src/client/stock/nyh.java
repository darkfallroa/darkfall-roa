// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nyh
extends KeyAdapter {
    final /* synthetic */ nyg bwfw;

    nyh(nyg nyg2) {
        this.bwfw = nyg2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        System.out.println("SFLabelAndText: CHANGED!");
        this.bwfw.bwbu = true;
    }
}

