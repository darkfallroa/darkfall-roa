// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qmq
implements ndk {
    final /* synthetic */ kdw[] cfyf;
    final /* synthetic */ String cfyg;
    final /* synthetic */ String cfyh;
    final /* synthetic */ klo cfyi;

    qmq(klo klo2, kdw[] kdwArray, String string, String string2) {
        this.cfyi = klo2;
        this.cfyf = kdwArray;
        this.cfyg = string;
        this.cfyh = string2;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.cfyf[0].pcu();
        if (kup2.poq() != klo.cfxk) {
            return;
        }
        this.cfyi.azap.abl(this.cfyg, this.cfyh);
        this.cfyi.cfxp.setText("");
        this.cfyi.cfxq.setText("");
    }
}

