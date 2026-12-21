// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class fze
extends InternalFrameAdapter {
    final /* synthetic */ bqa if;

    fze(bqa bqa2) {
        this.if = bqa2;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        bqa.a(this.if, false);
    }
}

