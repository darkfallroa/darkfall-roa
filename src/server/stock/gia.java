// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gia
implements ActionListener {
    final /* synthetic */ led hpk;

    gia(led led2) {
        this.hpk = led2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        led.a(this.hpk, actionEvent);
    }
}

