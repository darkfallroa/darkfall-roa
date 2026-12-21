// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iez
extends jcn {
    private static final boolean Xi = false;
    private gxo iNE = null;
    private int iNF = 590184;
    private boolean iNG;
    private double iNH;

    public iez(gxo gxo2) {
        super(gxo2);
        this.iNE = gxo2;
        this.bOy();
    }

    @Override
    public bga qf() {
        return this.iNE;
    }

    public void bl(double d2) {
        assert (!this.iNE.isServerObject());
        assert (this.iNE instanceof jlz);
        if (!this.jvW) {
            return;
        }
        if (this.iNE.bls() == null || this.iNE.bls().bu() == null) {
            return;
        }
        if (this.iNG) {
            if (d2 < this.iNH) {
                return;
            }
            this.iNG = false;
        }
        this.jvW = false;
        keb keb2 = this.iNE.LI();
        if (!keb2.isAlive()) {
            return;
        }
        int n2 = 590184;
        jlz jlz2 = (jlz)this.iNE;
        if (jlz2.bSp() != null) {
            float f2;
            float f3;
            n2 = 590185;
            if (jlz2.bSq() != null && (f3 = jlz2.bSp().Position.y) <= (f2 = jlz2.bSq().Position.y) && Math.random() < Math.random()) {
                n2 = 590187;
            }
        }
        if (n2 <= 0) {
            dkh.c(5, "SFAnimationManagerAquaticMonster", "doTick() AnimationState is invalid.");
            return;
        }
        if (this.iNF != n2) {
            block0 : switch (this.iNF) {
                case 590184: {
                    switch (n2) {
                        case 590185: {
                            this.iNF = 590188;
                            this.jvW = true;
                            this.iNG = true;
                            this.iNH = d2 + 5.0;
                        }
                    }
                    break;
                }
                case 590188: {
                    this.iNF = 590185;
                    break;
                }
                case 590185: 
                case 590187: {
                    switch (n2) {
                        case 590184: {
                            this.iNF = 590189;
                            this.jvW = true;
                            this.iNG = true;
                            this.iNH = d2 + 5.0;
                            break block0;
                        }
                    }
                    this.iNF = n2;
                    break;
                }
                case 590189: {
                    this.iNF = 590184;
                }
            }
        }
        this.BJ(this.iNF);
        this.BR(this.iNF);
    }

    @Override
    protected final void c(int n2, String string, String string2) {
    }

    private void BR(int n2) {
        assert (n2 > 0);
        cdw cdw2 = (cdw)this.MessageDelegator.a(20481, this.GUID, this.iNE.bls().atH());
        cdw2.UL = n2;
        this.MessageDelegator.w(cdw2);
    }
}

