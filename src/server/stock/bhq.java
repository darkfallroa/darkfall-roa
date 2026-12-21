// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class bhq
extends fsj {
    private static final DecimalFormatSymbols csI = new DecimalFormatSymbols();
    private static final DecimalFormat csJ = new DecimalFormat("+#0.00", csI);
    public final float UR;

    public bhq(String string, float f2) {
        super(string);
        assert (string != null);
        this.UR = f2;
    }

    @Override
    public String h() {
        return super.h() + " " + csJ.format(this.UR);
    }

    public final boolean a(bhq bhq2) {
        return super.a(bhq2) && koz.E(this.UR, bhq2.UR);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof bhq) {
            return this.a((bhq)object);
        }
        return super.equals(object);
    }

    public final int b(bhq bhq2) {
        int n2 = super.j(bhq2);
        if (n2 == 0) {
            n2 = (int)Math.signum(this.UR - bhq2.UR);
        }
        return n2;
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof bhq) {
            return this.b((bhq)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

