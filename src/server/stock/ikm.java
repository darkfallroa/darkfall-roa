// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class ikm
extends KeyAdapter {
    final /* synthetic */ cow iUU;

    private ikm(cow cow2) {
        this.iUU = cow2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        cow.a(this.iUU, true);
    }

    /* synthetic */ ikm(cow cow2, xy xy2) {
        this(cow2);
    }
}

