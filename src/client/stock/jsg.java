// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsg {
    public final String avtj;
    public final String avtk;
    public final SFPoint avtl;
    public final SFSize avtm;
    public final nlg avtn;
    public final String avto;
    public final lml avtp;
    static final /* synthetic */ boolean avtq;

    public jsg(String string, String string2, SFPoint sFPoint, SFSize sFSize, nlg nlg2, String string3, lml lml2) {
        if (!avtq && string2 == null) {
            throw new AssertionError();
        }
        if (!avtq && sFPoint == null) {
            throw new AssertionError();
        }
        this.avtj = string;
        this.avtk = string2;
        this.avtl = sFPoint;
        this.avtm = sFSize;
        this.avtn = nlg2;
        this.avto = string3;
        this.avtp = lml2;
    }

    static {
        avtq = !jsd.class.desiredAssertionStatus();
    }
}

