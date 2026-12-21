// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class cbd
extends KeyAdapter {
    final /* synthetic */ hhf dwa;

    private cbd(hhf hhf2) {
        this.dwa = hhf2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        System.out.println("SFLabelAndText: CHANGED!");
        hhf.a(this.dwa, true);
    }

    /* synthetic */ cbd(hhf hhf2, zt zt2) {
        this(hhf2);
    }
}

