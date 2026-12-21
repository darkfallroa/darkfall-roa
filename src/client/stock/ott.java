// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class ott
extends InternalFrameAdapter {
    final /* synthetic */ oto byrw;

    ott(oto oto2) {
        this.byrw = oto2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
        dwu.aaa(this.byrw.byrq);
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        this.byrw.tro();
    }
}

