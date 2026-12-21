// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class djg {
    public static final xr bK = xr.Xf;
    private final hcz esH = new jfg(this);
    private final bcs Ud;
    private boolean bO;
    private final HashMap esI = new HashMap();
    private final Map esJ = Collections.emptyMap();

    public djg(bcs bcs2) {
        this.Ud = bcs2;
        this.bO = true;
        this.d(true);
        this.aqm();
    }

    public final void dispose() {
        assert (this.bO);
        this.j(this.esJ);
        this.d(false);
        this.bO = false;
    }

    private void aqm() {
        this.j(this.Ud.cN().aHT.aKa());
    }

    private lpx a(SFGUID sFGUID, hbe hbe2) {
        int n2 = -1;
        List list = this.Ud.IV();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            lpx lpx2 = (lpx)list.get(i2);
            if (lpx2.cpf() == null) {
                if (n2 != -1) continue;
                n2 = i2;
                continue;
            }
            if (this.esI.containsKey(lpx2.cpf().bkj)) {
                assert (this.esI.get(lpx2.cpf().bkj) == lpx2);
                continue;
            }
            if (lpx2.cpf().Fd().equals(sFGUID)) {
                return lpx2;
            }
            if (!lpx2.cpf().bkj.k(hbe2)) continue;
            return lpx2;
        }
        if (n2 == -1) {
            return null;
        }
        return (lpx)list.get(n2);
    }

    private void j(Map map2) {
        Object object;
        assert (map2.size() <= 10);
        for (hbe hbe2 : map2.keySet()) {
            if (this.esI.containsKey(hbe2)) continue;
            object = (avf)map2.get(hbe2);
            assert (((avf)object).bkj.k(hbe2));
            lpx lpx2 = this.a(((avf)object).Fd(), ((avf)object).bkj);
            lpx2.c((avf)object);
            this.esI.put(((avf)object).bkj, lpx2);
            lpx2.aGS();
        }
        Iterator iterator = this.esI.keySet().iterator();
        while (iterator.hasNext()) {
            hbe hbe2;
            hbe2 = (hbe)iterator.next();
            if (map2.containsKey(hbe2)) continue;
            object = (lpx)this.esI.get(hbe2);
            ((eqn)object).aGT();
            ((lpx)object).c(null);
            iterator.remove();
        }
    }

    private void d(boolean bl2) {
        this.Ud.cN().aHT.aJY().a(bl2, this.esH);
    }

    static /* synthetic */ boolean a(djg djg2) {
        return djg2.bO;
    }

    static /* synthetic */ void b(djg djg2) {
        djg2.aqm();
    }
}

