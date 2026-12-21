// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class jsx
extends gcu
implements czu,
lct {
    public jsx(boolean bl2) {
        super(bl2);
        this.setObjectType(40);
    }

    public abstract exn eR();

    public abstract void a(exn var1);

    @Override
    public final void addRelation(abg abg2) {
        switch (abg2.getRelationType()) {
            case 1032: {
                kof kof2 = this.MessageDelegator.br(abg2.rH());
                if (kof2 == null) {
                    return;
                }
                if (!(kof2 instanceof exn)) {
                    return;
                }
                if (this.eR() == null) {
                    this.a((exn)kof2);
                    this.eR().a(this);
                    break;
                }
                if (this.eR().getGUID().equals(kof2.getGUID())) break;
                this.a((exn)kof2);
                this.eR().a(this);
                break;
            }
            default: {
                super.addRelation(abg2);
            }
        }
    }

    @Override
    public final void removeRelation(abg abg2) {
        switch (abg2.getRelationType()) {
            case 1032: {
                if (this.eR() == null) {
                    return;
                }
                if (!this.eR().getGUID().equals(abg2.rH())) {
                    return;
                }
                this.eR().a((czu)null);
                this.a((exn)null);
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    protected final SFGUID j(SFGUID sFGUID, int n2, int n3) {
        if (n3 != 0) {
            return bvd.f(sFGUID, n2, n3);
        }
        return bvd.i(sFGUID, n2);
    }
}

