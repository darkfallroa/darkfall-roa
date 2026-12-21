// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pbi
implements ChangeListener {
    final /* synthetic */ ozk bzjd;
    final /* synthetic */ pbf bzje;

    pbi(pbf pbf2, ozk ozk2) {
        this.bzje = pbf2;
        this.bzjd = ozk2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        Number number = null;
        Double d = this.bzje.bziv + (double)this.bzje.bwja.getValue() * this.bzje.bzix;
        if (this.bzje.bodp instanceof Integer) {
            number = d.intValue();
        } else if (this.bzje.bodp instanceof Float) {
            number = Float.valueOf(d.floatValue());
        } else if (this.bzje.bodp instanceof Double) {
            number = Float.valueOf(d.floatValue()).doubleValue();
        } else if (this.bzje.bodp instanceof Long) {
            number = d.longValue();
        } else {
            nhv.aav(5, this.getClass().getName(), "stateChanged() :edited value is not float, integer or double");
            return;
        }
        this.bzje.aae(number);
    }
}

