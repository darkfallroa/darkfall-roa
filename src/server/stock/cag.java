// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class cag
extends att {
    public aur cDm;
    final /* synthetic */ aut duX;

    public cag(aut aut2, hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lzk lzk2) {
        this.duX = aut2;
        super(hnf2, string, sFPoint, sFSize, lzk2);
    }

    @Override
    protected void cK() {
        if (this.cDm != null) {
            LinkedList<az> linkedList = new LinkedList<az>();
            gms gms2 = null;
            this.duX.cM().a(null, this.cDm, linkedList);
            List list = aut.a(this.duX, this.cDm);
            list.add(new gms("", ""));
            gms2 = new gms("Requirements:", "");
            list.add(gms2);
            list.addAll(aut.b(this.duX, this.cDm));
            for (gms gms3 : list) {
                linkedList.add(new az(this.duX.cM().kEF, (String)gms3.fGI + "  " + (String)gms3.fGJ));
            }
            this.fvt.a(this.cDm.kS(), linkedList);
            return;
        }
        super.cK();
    }
}

