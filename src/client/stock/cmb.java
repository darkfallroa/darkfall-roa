// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cmb
extends clz {
    private static final boolean qdj = false;
    private cmk qdk = null;
    private int qdl = 590184;
    private boolean qdm;
    private double qdn;

    public cmb(cmk cmk2) {
        super(cmk2);
        this.qdk = cmk2;
        this.glb();
    }

    @Override
    public cnx gld() {
        return this.qdk;
    }

    public void aek(double d) {
        assert (!this.qdk.ano());
        assert (this.qdk instanceof cmm);
        if (!this.qdf) {
            return;
        }
        if (this.qdk.gmd() == null || this.qdk.gmd().gdz() == null) {
            return;
        }
        if (this.qdm) {
            if (d < this.qdn) {
                return;
            }
            this.qdm = false;
        }
        this.qdf = false;
        cnw cnw2 = this.qdk.goy();
        if (!cnw2.fnf()) {
            return;
        }
        int n = 590184;
        cmm cmm2 = (cmm)this.qdk;
        if (cmm2.gml() != null) {
            float f;
            float f2;
            n = 590185;
            if (cmm2.gmm() != null && (f2 = cmm2.gml().Position.y) <= (f = cmm2.gmm().Position.y) && Math.random() < Math.random()) {
                n = 590187;
            }
        }
        if (n <= 0) {
            nhv.aav(5, "SFAnimationManagerAquaticMonster", "doTick() AnimationState is invalid.");
            return;
        }
        if (this.qdl != n) {
            block0 : switch (this.qdl) {
                case 590184: {
                    switch (n) {
                        case 590185: {
                            this.qdl = 590188;
                            this.qdf = true;
                            this.qdm = true;
                            this.qdn = d + 5.0;
                        }
                    }
                    break;
                }
                case 590188: {
                    this.qdl = 590185;
                    break;
                }
                case 590185: 
                case 590187: {
                    switch (n) {
                        case 590184: {
                            this.qdl = 590189;
                            this.qdf = true;
                            this.qdm = true;
                            this.qdn = d + 5.0;
                            break block0;
                        }
                    }
                    this.qdl = n;
                    break;
                }
                case 590189: {
                    this.qdl = 590184;
                }
            }
        }
        this.bff(this.qdl);
        this.bfh(this.qdl);
    }

    @Override
    protected final void aah(int n, String string, String string2) {
    }

    private void bfh(int n) {
        assert (n > 0);
        gcf gcf2 = (gcf)this.MessageDelegator.aap(20481, this.GUID, this.qdk.gmd().fpd());
        gcf2.glg = n;
        this.MessageDelegator.abd(gcf2);
    }
}

