// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class jfi
implements zs {
    final /* synthetic */ ecl jxP;

    jfi(ecl ecl2) {
        this.jxP = ecl2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        if (!(object instanceof fqn)) {
            dkh.c(5, this.getClass().getName(), "handleResponse() : data received is not SFWorldbuilderEngineRequestMessage");
            return;
        }
        fqn fqn2 = (fqn)object;
        fqn2.e(sFResponseBase);
        this.jxP.x(fqn2);
    }
}

