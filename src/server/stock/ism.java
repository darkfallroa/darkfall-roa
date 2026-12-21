// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ism
implements ChangeListener {
    final /* synthetic */ jah frd;
    final /* synthetic */ brj jfz;

    ism(brj brj2, jah jah2) {
        this.jfz = brj2;
        this.frd = jah2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        Number number = null;
        Double d2 = brj.b(this.jfz) + (double)brj.c(this.jfz).getValue() * brj.d(this.jfz);
        if (brj.e(this.jfz) instanceof Integer) {
            number = d2.intValue();
        } else if (brj.e(this.jfz) instanceof Float) {
            number = Float.valueOf(d2.floatValue());
        } else if (brj.e(this.jfz) instanceof Double) {
            number = Float.valueOf(d2.floatValue()).doubleValue();
        } else if (brj.e(this.jfz) instanceof Long) {
            number = d2.longValue();
        } else {
            dkh.c(5, this.getClass().getName(), "stateChanged() :edited value is not float, integer or double");
            return;
        }
        brj.a(this.jfz, number);
    }
}

