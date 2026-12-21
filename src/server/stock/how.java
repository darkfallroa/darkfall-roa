// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class how {
    public static final xr bK = xr.Xf;
    private static final int itG = 10;
    public final SFGUID abu;
    public final aup cvr;
    public final dsu JP;
    public final kki itH;
    public final String itI;
    private final Map itJ = new HashMap();
    private final List itK = new LinkedList();
    private final Map itL = new HashMap();
    private final List itM = new LinkedList();
    private final eys itN = new eys();
    private final aps itO = new law(this);
    private boolean bO;
    private boolean itP;

    public how(SFGUID sFGUID, aup aup2, dsu dsu2, kki kki2, String string) {
        this.abu = sFGUID;
        this.cvr = aup2;
        this.JP = dsu2;
        this.itI = string;
        this.itH = kki2;
        this.itP = false;
        this.bO = true;
        this.d(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.d(false);
        this.bO = false;
    }

    public final void UQ() {
        Object object;
        while (this.itM.size() > 0) {
            object = (keu)this.itM.get(0);
            if (((keu)object).knK > this.JP.aum()) break;
            this.itM.remove(0);
            cld cld2 = (cld)this.itL.remove(((keu)object).knL.getGUID());
        }
        this.itN.aKM();
        while (!this.itK.isEmpty()) {
            object = (ieo)this.itK.remove(0);
            assert (!this.itK.contains(object));
            ((ieo)object).bCg();
        }
    }

    public final gve btM() {
        return this.itN;
    }

    protected void a(boolean bl2, ieo ieo2) {
        assert (this.bO);
        assert (this.itJ.containsKey(ieo2.getGUID()) == !bl2);
        assert (this.itJ.containsValue(ieo2) == !bl2);
        if (bl2) {
            this.itJ.put(ieo2.getGUID(), ieo2);
        } else {
            this.itJ.remove(ieo2.getGUID());
        }
    }

    public final void a(boolean bl2, ieo ieo2, boolean bl3) {
        assert (this.bO);
        assert (bl3 || this.itK.contains(ieo2) == !bl2);
        if (bl2) {
            this.itK.add(ieo2);
        } else {
            this.itK.remove(ieo2);
        }
    }

    public final void lv(boolean bl2) {
        this.itP = bl2;
    }

    public final void check() {
    }

    protected final cld m(int n2, SFGUID sFGUID) {
        assert (this.bO);
        assert (this.itJ.containsKey(sFGUID));
        cld cld2 = (cld)this.itH.kyT.bR(n2);
        cld2.c(sFGUID);
        cld2.i(sFGUID);
        cld2.mP(true);
        return cld2;
    }

    protected final void a(String string, cld cld2) {
        assert (this.bO);
        assert ((cld2.getRequestType() & 0xFFF00) == 256) : cld2.getRequestType();
        assert (cld2.getGUID() != null);
        this.itL.put(cld2.getGUID(), cld2);
        this.itM.add(new keu(this.JP.aum() + 10, cld2));
        this.itH.kyU.l(cld2);
    }

    public final void e(String string, SFGUID sFGUID) {
        aba aba2 = (aba)this.m(260, sFGUID);
        aba2.cQ(1);
        aba2.ey(true);
        this.a(string, aba2);
    }

    private void d(boolean bl2) {
        this.itH.dIH.a(bl2, ny.class, this.itO);
    }

    static /* synthetic */ Map a(how how2) {
        return how2.itL;
    }

    static /* synthetic */ Map b(how how2) {
        return how2.itJ;
    }
}

