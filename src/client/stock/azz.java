// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class azz
extends azx {
    public azk afom;
    private float hix = 0.0f;
    private float hiy = 0.0f;
    private float hiz = 0.0f;

    public float cih() {
        return this.hix;
    }

    public void ack(float f) {
        this.hix = f;
    }

    public float cii() {
        return this.hiy;
    }

    public void acl(float f) {
        this.hiy = f;
    }

    public float cij() {
        return this.hiz;
    }

    public void acm(float f) {
        this.hiz = f;
    }

    public void bgf() {
        if (this.cjf()) {
            assert (this.cio() > 0);
            this.hix += this.hiy;
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' = ");
        stringBuilder.append(this.hix);
        return stringBuilder.toString();
    }

    @Override
    protected void aag(baa baa2) {
        super.aag(baa2);
        azz azz2 = (azz)baa2;
        azz2.ack(this.hix);
        azz2.acl(this.hiy);
        azz2.acm(this.hiz);
        azz2.afom = this.afom;
    }
}

