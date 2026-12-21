// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JComboBox;

class dlg
extends JComboBox {
    private gor cmc;
    final /* synthetic */ jah dB;

    public dlg(jah jah2, Object[] objectArray, gor gor2) {
        this.dB = jah2;
        super(objectArray);
        this.cmc = gor2;
    }

    public void a(gor gor2) {
        this.cmc = gor2;
    }

    public gor aqE() {
        return this.cmc;
    }
}

