// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

class aae
implements MouseListener {
    static final /* synthetic */ boolean acj;
    final /* synthetic */ aad ack;

    aae(aad aad2) {
        this.ack = aad2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (!acj && !nfe.ahn(mouseEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        this.ack.aaa(mouseEvent, true);
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        this.ack.aaa(mouseEvent, false);
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        if (!acj && !nfe.ahn(mouseEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (!acj && !nfe.ahn(mouseEvent)) {
            throw new AssertionError();
        }
    }

    static {
        acj = !aad.class.desiredAssertionStatus();
    }
}

