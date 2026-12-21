// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JSlider;

class pgu
extends MouseAdapter {
    final /* synthetic */ JSlider cabs;
    final /* synthetic */ JLabel cabt;
    final /* synthetic */ String cabu;
    final /* synthetic */ pgr cabv;

    pgu(pgr pgr2, JSlider jSlider, JLabel jLabel, String string) {
        this.cabv = pgr2;
        this.cabs = jSlider;
        this.cabt = jLabel;
        this.cabu = string;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 1 && mouseEvent.getButton() == 1) {
            float f = this.cabs.getValue();
            this.cabt.setText(String.valueOf(f));
            dex dex2 = (dex)this.cabv.btct.get(this.cabu);
            dex2.vkr = f;
            this.cabv.aaa(this.cabs, f);
        }
    }
}

