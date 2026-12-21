// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker;

class oke
extends KeyAdapter {
    final /* synthetic */ oka bxlb;

    oke(oka oka2) {
        this.bxlb = oka2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        int n = 20;
        try {
            n = Integer.parseInt(this.bxlb.bxke.getText());
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(0, this.getClass().getSimpleName(), "keyReleased() Bad Number = " + this.bxlb.bxke.getText());
            return;
        }
        SFScatterToolWorker sFScatterToolWorker = this.bxlb.bxkw.alj();
        if (sFScatterToolWorker != null) {
            sFScatterToolWorker.ack(n);
        }
    }
}

