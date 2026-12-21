// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFPersistence;

public class fic
implements djv,
fak {
    private static final xr bK = xr.Xf;
    private final lxf gcQ;
    public final int gcR;
    public final int gcS;
    private inm gcT;
    private final ArrayList gcU = new ArrayList();
    private final List dJj = Collections.unmodifiableList(this.gcU);
    private lqj fgo;

    public fic(lxf lxf2, int n2, int n3) {
        this.gcQ = lxf2;
        this.gcR = n2;
        this.gcS = n3;
    }

    public final void dispose() {
    }

    public final boolean aOV() {
        if (this.gcT == null) {
            return false;
        }
        this.gcT = null;
        this.fgo = null;
        this.gcU.clear();
        return true;
    }

    public final boolean a(fic fic2) {
        assert (this.gcQ == fic2.gcQ);
        inm inm2 = this.gcT;
        this.gcT = fic2.gcT;
        fic2.gcT = inm2;
        ArrayList arrayList = new ArrayList(this.gcU);
        this.gcU.clear();
        this.gcU.addAll(fic2.gcU);
        fic2.gcU.clear();
        fic2.gcU.addAll(arrayList);
        lqj lqj2 = this.fgo;
        this.fgo = fic2.fgo;
        fic2.fgo = lqj2;
        return true;
    }

    public final lqj aOW() {
        return this.fgo;
    }

    public final boolean h(lqj lqj2) {
        if (lqj2 == this.fgo) {
            return false;
        }
        this.fgo = lqj2;
        if (this.fgo != null) {
            this.gcT = this.fgo.hWb;
            this.gcU.clear();
            for (dsy dsy2 : this.fgo.getAttributes()) {
                int n2 = dsy2.getDataType();
                if (n2 != 0 && n2 != 2 && n2 != 3) continue;
                this.gcU.add(dsy2);
            }
        }
        return true;
    }

    public final inm aOX() {
        return this.gcT;
    }

    public final List getAttributes() {
        return this.dJj;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        assert (kax.bz(cef2));
        if (bl2) {
            this.gcQ.cv(this.gcS, this.gcR);
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl2 = false;
        inm inm2 = (inm)sFPersistence.persist("Class", this.gcT, inm.Persistor);
        if (!eoq.f(inm2, this.gcT)) {
            assert (sFPersistence.isReading());
            this.gcT = inm2;
            bl2 = true;
        }
        int n2 = this.gcU.size();
        n2 = sFPersistence.persist("AttributeCount", n2);
        if (sFPersistence.isReading()) {
            this.gcU.clear();
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            dsy dsy2 = sFPersistence.isReading() ? null : (dsy)this.gcU.get(i2);
            dsy2 = this.a(sFPersistence.newScope("Attribute" + (i2 + 1)), dsy2);
            if (!sFPersistence.isReading()) continue;
            this.gcU.add(dsy2);
        }
        return bl2;
    }

    private dsy a(SFPersistence sFPersistence, dsy dsy2) {
        int n2 = dsy2 == null ? 0 : dsy2.getType();
        n2 = sFPersistence.persist("type", n2);
        if (sFPersistence.isReading()) {
            int n3 = nc.bf(n2);
            switch (n3) {
                case 0: {
                    dsy2 = new exf();
                    break;
                }
                case 2: {
                    dsy2 = new efr();
                    break;
                }
                case 3: {
                    dsy2 = new biu();
                    break;
                }
                default: {
                    dsy2 = new efr();
                    assert (false);
                    break;
                }
            }
            dsy2.setType(n2);
        } else assert (dsy2 != null);
        Object object = dsy2.getValue();
        object = sFPersistence.persistObject("value", object);
        dsy2.setValue(object);
        return dsy2;
    }
}

