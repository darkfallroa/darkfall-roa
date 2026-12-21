// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class gpb
extends gcu
implements lct {
    private int Nn = 0;
    protected kqe fZT = null;

    public gpb(boolean bl2) {
        super(bl2);
        this.setObjectType(96);
    }

    public final int mM() {
        return this.Nn;
    }

    public final void tY(int n2) {
        this.Nn = n2;
    }

    public final kqe bhC() {
        return this.fZT;
    }

    public final void a(kqe kqe2) {
        this.fZT = kqe2;
    }

    @Override
    public final void addRelation(abg abg2) {
        switch (abg2.getRelationType()) {
            case 1033: {
                kof kof2 = this.MessageDelegator.br(abg2.rH());
                if (kof2 == null) {
                    return;
                }
                if (!(kof2 instanceof kqe)) {
                    return;
                }
                if (this.fZT == null) {
                    this.fZT = (kqe)kof2;
                    break;
                }
                if (this.fZT.getGUID().equals(kof2.getGUID())) break;
                this.fZT = (kqe)kof2;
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
            case 1033: {
                if (this.fZT == null) {
                    return;
                }
                if (!this.fZT.getGUID().equals(abg2.rH())) {
                    return;
                }
                this.fZT = null;
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }
}

