// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class amj
implements evu {
    public final String Title;
    public lyh aIM;
    frw aIN;
    dij[] aIO;
    final /* synthetic */ cud aIP;

    amj(cud cud2, String string) {
        this.aIP = cud2;
        this.Title = string;
    }

    @Override
    public String zL() {
        return this.Title;
    }

    @Override
    public eqi a(SFPoint sFPoint, SFSize sFSize) {
        this.aIM = new lyh(this.aIP.fvt, "", sFPoint, sFSize, this.aIP.aK.kEl);
        this.aIN = new frw(this.aIP.fvt, "Tab " + this.Title, SFPoint.ZERO, sFSize, this.aIP.aK.kEz);
        this.aIM.bPe().a(this.aIN);
        this.aIN.a(this.aIO);
        return this.aIM;
    }

    void a(dij[] dijArray) {
        this.aIO = dijArray;
        if (this.aIN != null) {
            this.aIN.a(this.aIO);
        }
    }
}

