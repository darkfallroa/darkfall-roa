// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cud
extends ffl {
    bcs aK;
    private Map dZZ = kvs.cgJ();

    public cud(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hay hay2) {
        super(bcs2, string, sFPoint, sFSize, hay2, false, false);
        this.aK = bcs2;
    }

    public void a(String string, dij[] dijArray) {
        if (dijArray == null) {
            amj amj2 = (amj)this.dZZ.remove(string);
            if (amj2 != null) {
                super.c(amj2);
            }
        } else {
            amj amj3 = (amj)this.dZZ.get(string);
            if (amj3 == null) {
                amj3 = new amj(this, string);
                this.dZZ.put(string, amj3);
                super.b(amj3);
                if (this.dZZ.size() == 1) {
                    this.hPn.a((evu)amj3, true);
                }
            }
            amj3.a(dijArray);
        }
    }
}

