// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dom
extends dzl {
    public int adV;
    public int adW;
    public int adX;
    public int adY;
    public int adZ;
    public int aea;
    public aog exQ = new aog();

    @Override
    public Object clone() {
        dom dom2 = (dom)super.clone();
        dom2.exQ = (aog)this.exQ.clone();
        return dom2;
    }

    public void a(abp abp2) {
        this.op(abp2.adV);
        this.oq(abp2.adW);
        this.or(abp2.adX);
        this.os(abp2.adY);
        this.ot(abp2.adZ);
        this.ou(abp2.aea);
    }

    public void op(int n2) {
        this.adV = n2;
        if (this.adV > this.exQ.aLX) {
            this.exQ.aLX = this.adV;
        }
    }

    public void oq(int n2) {
        this.adW = n2;
        if (this.adW > this.exQ.aLY) {
            this.exQ.aLY = this.adW;
        }
    }

    public void or(int n2) {
        this.adX = n2;
        if (this.adX > this.exQ.aLZ) {
            this.exQ.aLZ = this.adX;
        }
    }

    public void os(int n2) {
        this.adY = n2;
        if (this.adY > this.exQ.aMa) {
            this.exQ.aMa = this.adY;
        }
    }

    public void ot(int n2) {
        this.adZ = n2;
        if (this.adZ > this.exQ.aMb) {
            this.exQ.aMb = this.adZ;
        }
    }

    public void ou(int n2) {
        this.aea = n2;
        if (this.aea > this.exQ.aMc) {
            this.exQ.aMc = this.aea;
        }
    }
}

