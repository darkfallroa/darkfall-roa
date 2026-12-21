// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.IdentityHashMap;
import java.util.Map;
import spenefett.util.SFDarkfallConfig;

public final class rvp {
    private static final String csdy = "gui/map/world/";
    private static final String csdz = "gui/map/world_tutorial/";
    private static rvp csea;
    private final hpj cseb;
    private final Map csec = new IdentityHashMap();
    private final Map csed = new IdentityHashMap();
    private final nkh csee;

    private rvp(hpj hpj2) {
        this.cseb = hpj2;
        this.aad(hpj2.anlb);
        this.aad(hpj2.anlc);
        this.aad(hpj2.anld);
        this.aad(hpj2.anle);
        this.aad(hpj2.anlf);
        this.aad(hpj2.anlg);
        ndc ndc2 = hpj2.anlg;
        for (int i = 0; i < ndc2.getRowCount(); ++i) {
            for (int j = 0; j < ndc2.pbg(); ++j) {
                this.csed.put((nkh)ndc2.ajm(i, j), SFDarkfallConfig.aag(new ngk(j, i)));
            }
        }
        this.csee = hpj2.amvq;
    }

    public static synchronized rvp aaa(hpj hpj2) {
        if (csea == null || rvp.csea.cseb != hpj2) {
            csea = new rvp(hpj2);
        }
        return csea;
    }

    public nkh aaq(nkh nkh2) {
        if (nkh2 == null) {
            return null;
        }
        if (rep.wmo()) {
            String string;
            nkh nkh3 = (nkh)this.csec.get(nkh2);
            if (nkh3 != null) {
                return nkh3;
            }
            if (rep.wmp() && (string = (String)this.csed.get(nkh2)) != null && !string.equalsIgnoreCase("ff32")) {
                return this.csee;
            }
        }
        return nkh2;
    }

    private void aad(ndc ndc2) {
        nkh nkh2 = (nkh)ndc2.ajm(ndc2.getRowCount() - 1, ndc2.pbg() - 1);
        if (nkh2 == null || nkh2.btxv == null || !nkh2.btxv.startsWith(csdy)) {
            return;
        }
        String string = csdz + nkh2.btxv.substring(csdy.length());
        this.csec.put(nkh2, new nkh(nkh2.btxw.X, nkh2.btxw.Y, nkh2.btxx.W, nkh2.btxx.H, string, nkh2.btxy, nkh2.btxz));
    }
}

