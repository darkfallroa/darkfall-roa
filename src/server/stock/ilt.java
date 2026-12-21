// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ilt {
    private static final boolean bX = false;

    public void a(fvx fvx2, dt dt2, int n2, int n3) {
        int n4 = n2 * 60;
        int n5 = n3 * 60;
        assert (n5 >= 0 && n5 < 86400) : "InterpolationLength is invalid: " + n5;
        if (dt2 instanceof kbh) {
            this.a(fvx2, (kbh)dt2, n4, n5);
            return;
        }
        if (dt2 instanceof izm) {
            this.a(fvx2, (izm)dt2, n4, n5);
            return;
        }
        if (dt2 instanceof gbc) {
            this.a(fvx2, (gbc)dt2, n4, n5);
            return;
        }
    }

    private void a(fvx fvx2, kbh kbh2, int n2, int n3) {
        cdh cdh2 = null;
        cdh2 = new cdh();
        cdh2.eR(n2);
        cdh2.tg(n3);
        cdh2.a(kbh2.ch());
        cdh2.th(3);
        cdh2.h(kbh2.Bl());
        fvx2.a(cdh2);
        cdh2 = new cdh();
        cdh2.eR(n2);
        cdh2.tg(n3);
        cdh2.a(kbh2.ch());
        cdh2.th(4);
        cdh2.h(kbh2.aiO());
        fvx2.a(cdh2);
    }

    private void a(fvx fvx2, izm izm2, int n2, int n3) {
        fio fio2 = null;
        fio2 = new cdh();
        fio2.eR(n2);
        fio2.tg(n3);
        fio2.a(izm2.ch());
        fio2.th(1);
        ((cdh)fio2).h(izm2.YM());
        fvx2.a(fio2);
        fio2 = new bnu();
        fio2.eR(n2);
        fio2.tg(n3);
        fio2.a(izm2.ch());
        fio2.th(3);
        ((bnu)fio2).setValue(izm2.Bh());
        fvx2.a(fio2);
        fio2 = new bnu();
        fio2.eR(n2);
        fio2.tg(n3);
        fio2.a(izm2.ch());
        fio2.th(2);
        ((bnu)fio2).setValue(izm2.Bg());
        fvx2.a(fio2);
        assert (izm2.Bg() < izm2.Bh()) : "FogStart > FogEnd";
    }

    private void a(fvx fvx2, gbc gbc2, int n2, int n3) {
        fio fio2 = null;
        fio2 = new cdh();
        fio2.eR(n2);
        fio2.tg(n3);
        fio2.a(gbc2.ch());
        fio2.th(6);
        ((cdh)fio2).h(gbc2.Ca());
        fvx2.a(fio2);
        if (fvx2.aWW()) {
            fio2 = new fcc();
            fio2.eR(n2);
            fio2.tg(n3);
            fio2.a(gbc2.ch());
            fio2.th(4);
            ((fcc)fio2).ap(gbc2.BW());
            fvx2.a(fio2);
        }
    }
}

