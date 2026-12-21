// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cdq {
    private boolean Initialized = false;
    private izh dzH = null;
    private List dzI = null;
    private List dzJ = null;
    private List dzK = null;

    public cdq(izh izh2) {
        this.dzH = izh2;
    }

    public void cleanUp() {
        this.Initialized = false;
        this.dzI = null;
        this.dzJ = null;
        this.dzK = null;
    }

    public void initialize() {
        assert (!this.Initialized);
        if (!hip.bqD() || hip.bqy() || !this.dzH.isServerObject()) {
            // empty if block
        }
        if (!this.dzH.isServerObject()) {
            Object object;
            int n2;
            int n3;
            if (this.dzK != null) {
                n3 = this.dzK.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    object = (hij)this.dzK.get(n2);
                    this.dzH.G(((hij)object).wc(), ((hij)object).bv());
                }
            }
            if (this.dzI != null) {
                n3 = this.dzI.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    object = (cyw)this.dzI.get(n2);
                    dzu dzu2 = ((cyw)object).amf();
                    this.dzH.c(dzu2.wc(), dzu2.aQ(), ((cyw)object).aR()[0]);
                }
            }
            if (this.dzJ != null) {
                n3 = this.dzJ.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    object = (bqx)this.dzJ.get(n2);
                    this.dzH.a(((bqx)object).wc(), ((bqx)object).kG(), ((bqx)object).Vj(), ((bqx)object).aQ());
                    if (((bqx)object).nb() == null) continue;
                    this.dzH.a(((bqx)object).wc(), ((bqx)object).aQ(), ((bqx)object).nb());
                }
            }
        }
        this.Initialized = true;
    }

    public void a(cyw cyw2) {
        if (cyw2 == null) {
            return;
        }
        if (this.dzI == null) {
            this.dzI = kvs.Il(2);
        }
        dzu dzu2 = cyw2.amf();
        int n2 = this.a(dzu2);
        cyw cyw3 = null;
        if (n2 >= 0) {
            cyw3 = (cyw)this.dzI.remove(n2);
        }
        this.dzI.add(cyw2);
        if (this.dzH.isServerObject()) {
            if (cyw3 == null) {
                // empty if block
            }
        } else {
            if (!this.Initialized) {
                return;
            }
            this.dzH.c(dzu2.wc(), dzu2.aQ(), cyw2.aR()[0]);
        }
    }

    public void a(bqx bqx2) {
        if (bqx2 == null) {
            return;
        }
        assert (bqx2.wc() >= 0);
        assert (bqx2.aQ() >= 0);
        if (this.dzJ == null) {
            this.dzJ = kvs.Il(2);
        }
        int n2 = this.Z(bqx2.wc(), bqx2.aQ());
        bqx bqx3 = null;
        if (n2 >= 0) {
            bqx3 = (bqx)this.dzJ.remove(n2);
        }
        this.dzJ.add(bqx2);
        if (this.dzH.isServerObject()) {
            if (bqx3 == null) {
                // empty if block
            }
        } else {
            if (!this.Initialized) {
                return;
            }
            this.dzH.a(bqx2.wc(), bqx2.kG(), bqx2.Vj(), bqx2.aQ());
            if (bqx2.nb() != null) {
                this.dzH.a(bqx2.wc(), bqx2.aQ(), bqx2.nb());
            }
        }
    }

    public void a(hij hij2) {
        if (hij2 == null) {
            return;
        }
        if (this.dzK == null) {
            this.dzK = kvs.Il(4);
        }
        int n2 = this.kZ(hij2.wc());
        hij hij3 = null;
        if (n2 >= 0) {
            hij3 = (hij)this.dzK.remove(n2);
        }
        this.dzK.add(hij2);
        if (this.dzH.isServerObject()) {
            if (hij3 == null) {
                // empty if block
            }
        } else {
            if (!this.Initialized) {
                return;
            }
            this.dzH.G(hij2.wc(), hij2.bv());
        }
    }

    public void b(bqx bqx2) {
        if (bqx2 == null) {
            return;
        }
        assert (bqx2.wc() >= 0);
        assert (bqx2.aQ() >= 0);
        int n2 = this.Z(bqx2.wc(), bqx2.aQ());
        if (n2 < 0) {
            return;
        }
        bqx bqx3 = (bqx)this.dzJ.remove(n2);
        if (!this.dzH.isServerObject()) {
            // empty if block
        }
    }

    public void b(int n2, int n3, aca aca2) {
        if (n2 < 0) {
            return;
        }
        if (n3 < 0) {
            return;
        }
        if (aca2 == null) {
            return;
        }
        int n4 = this.Z(n2, n3);
        if (n4 < 0) {
            return;
        }
        bqx bqx2 = (bqx)this.dzJ.get(n4);
        if (bqx2.nb() == null) {
            bqx2.a(aca2);
        } else {
            if ((aca2.rY() & 1) > 0) {
                bqx2.nb().a(aca2.hI());
            }
            if ((aca2.rY() & 2) > 0) {
                bqx2.nb().b(aca2.hJ());
            }
            if ((aca2.rY() & 4) > 0) {
                bqx2.nb().setPower(aca2.getPower());
            }
        }
        if (!this.dzH.isServerObject()) {
            this.dzH.a(bqx2.wc(), bqx2.aQ(), bqx2.nb());
        }
    }

    private int a(dzu dzu2) {
        assert (this.dzI != null);
        assert (dzu2 != null);
        int n2 = this.dzI.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cyw cyw2 = (cyw)this.dzI.get(i2);
            if (!cyw2.amf().equals(dzu2)) continue;
            return i2;
        }
        return -1;
    }

    private int Z(int n2, int n3) {
        assert (this.dzJ != null);
        assert (n2 >= 0);
        assert (n3 >= 0);
        int n4 = this.dzJ.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            bqx bqx2 = (bqx)this.dzJ.get(i2);
            if (bqx2.wc() != n2) continue;
            if (bqx2.Vj()) {
                return i2;
            }
            if (bqx2.aQ() != n3) continue;
            return i2;
        }
        return -1;
    }

    private int kZ(int n2) {
        assert (this.dzK != null);
        assert (n2 >= 0);
        int n3 = this.dzK.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            hij hij2 = (hij)this.dzK.get(i2);
            if (hij2.wc() != n2) continue;
            return i2;
        }
        return -1;
    }
}

