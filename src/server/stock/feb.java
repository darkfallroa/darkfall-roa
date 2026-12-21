// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

class feb
extends ComponentAdapter {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jzu dNI;

    feb(jzu jzu2) {
        this.dNI = jzu2;
    }

    @Override
    public void componentHidden(ComponentEvent componentEvent) {
        if (jzu.a(this.dNI) != null) {
            jzu.a((jzu)this.dNI).dNH = false;
            jzu.a(this.dNI, null);
        }
    }

    @Override
    public void componentShown(ComponentEvent componentEvent) {
        if (jzu.b(this.dNI)) {
            if (!s && jzu.a(this.dNI) != null) {
                throw new AssertionError();
            }
            jzu.a(this.dNI, false);
            this.dNI.bWb();
        }
    }

    static {
        s = !jzu.class.desiredAssertionStatus();
    }
}

