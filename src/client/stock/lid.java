// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class lid {
    public static final hhq bcco = hhq.akxy;
    private static final int bccp = 10;
    public final SFGUID bccq;
    public final nda bccr;
    public final nde bccs;
    public final njj bcct;
    public final String bccu;
    final Map bccv = new HashMap();
    private final List bccw = new LinkedList();
    final Map bccx = new HashMap();
    private final List bccy = new LinkedList();
    private final nfo bccz = new nfo();
    private final ndf bcda = new lie(this);
    private boolean amkw;
    private boolean bcdb;

    public lid(SFGUID sFGUID, nda nda2, nde nde2, njj njj2, String string) {
        this.bccq = sFGUID;
        this.bccr = nda2;
        this.bccs = nde2;
        this.bccu = string;
        this.bcct = njj2;
        this.bcdb = false;
        this.amkw = true;
        this.bal(true);
    }

    public final void pyf() {
        assert (this.amkw);
        this.bal(false);
        this.amkw = false;
    }

    public final void pyg() {
        Object object;
        while (this.bccy.size() > 0) {
            object = (lif)this.bccy.get(0);
            if (((lif)object).bcdf > this.bccs.ryl()) break;
            this.bccy.remove(0);
            mlr mlr2 = (mlr)this.bccx.remove(((lif)object).bcdg.getGUID());
        }
        this.bccz.say();
        while (!this.bccw.isEmpty()) {
            object = (lhl)this.bccw.remove(0);
            assert (!this.bccw.contains(object));
            ((lhl)object).pxk();
        }
    }

    public final ndi pyh() {
        return this.bccz;
    }

    protected void aaa(boolean bl, lhl lhl2) {
        assert (this.amkw);
        assert (this.bccv.containsKey(lhl2.pxn()) == !bl);
        assert (this.bccv.containsValue(lhl2) == !bl);
        if (bl) {
            this.bccv.put(lhl2.pxn(), lhl2);
        } else {
            this.bccv.remove(lhl2.pxn());
        }
    }

    public final void aaa(boolean bl, lhl lhl2, boolean bl2) {
        assert (this.amkw);
        assert (bl2 || this.bccw.contains(lhl2) == !bl);
        if (bl) {
            this.bccw.add(lhl2);
        } else {
            this.bccw.remove(lhl2);
        }
    }

    public final void bhn(boolean bl) {
        this.bcdb = bl;
    }

    public final void pyi() {
    }

    protected final mlr abc(int n, SFGUID sFGUID) {
        assert (this.amkw);
        assert (this.bccv.containsKey(sFGUID));
        mlr mlr2 = (mlr)this.bcct.btqa.atl(n);
        mlr2.ahm(sFGUID);
        mlr2.blu(sFGUID);
        mlr2.avf(true);
        return mlr2;
    }

    protected final void aaa(String string, mlr mlr2) {
        assert (this.amkw);
        assert ((mlr2.getRequestType() & 0xFFF00) == 256) : mlr2.getRequestType();
        assert (mlr2.getGUID() != null);
        if (mlr2.qvt() == null) {
            return;
        }
        this.bccx.put(mlr2.getGUID(), mlr2);
        this.bccy.add(new lif(this.bccs.ryl() + 10, mlr2));
        this.bcct.btqb.aah(mlr2);
    }

    public final void aaf(String string, SFGUID sFGUID) {
        mlp mlp2 = (mlp)this.abc(260, sFGUID);
        mlp2.drz(1);
        mlp2.bjk(true);
        this.aaa(string, mlp2);
    }

    private void bal(boolean bl) {
        this.bcct.btpz.aab(bl, mqs.class, this.bcda);
    }
}

