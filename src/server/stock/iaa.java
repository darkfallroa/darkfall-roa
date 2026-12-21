// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iaa {
    private jfm iHJ = null;
    private float iHK = 0.0f;
    private static final float iHL = 100.0f;
    private static final float iHM = 0.1f;

    public iaa(jfm jfm2) {
        assert (jfm2 != null);
        this.iHJ = jfm2;
        this.iHK = (float)Math.random() * 100.0f;
        if (this.iHK >= 100.0f) {
            this.iHK = 99.0f;
        }
    }

    public void a(dex dex2) {
        if (dex2.epK > 0) {
            this.BA(dex2.epK);
        } else assert (false);
    }

    private void BA(int n2) {
        if (this.iHJ.bPv().aiv() == null || this.iHJ.getMessageDelegator() == null || this.iHJ.Jv() == null) {
            return;
        }
        this.iHK += 0.1f;
        if (this.iHK >= 100.0f) {
            eux eux2 = (eux)this.iHJ.getMessageDelegator().a(18731, this.iHJ.bPv().getGUID(), this.iHJ.bPv().aiv());
            eux2.kb = this.iHJ.bPv().getGUID();
            eux2.jW = (int)this.iHK;
            eux2.akl = this.iHJ.Jv().br();
            this.iHJ.getMessageDelegator().w(eux2);
            this.iHK = 0.0f;
        }
    }
}

