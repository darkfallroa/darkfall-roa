// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class gjx
implements ActionListener {
    final /* synthetic */ bkz abr;

    gjx(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (bkz.j(this.abr) != null) {
            return;
        }
        float f2 = Float.valueOf(bkz.k(this.abr).getText()).floatValue();
        if ((double)f2 == 0.0) {
            return;
        }
        int n2 = bkz.c(this.abr).br();
        bkz.a(this.abr, bkz.c(this.abr).getPosition().createCopy());
        bkz.a(this.abr, new jei());
        bkz.d(this.abr).O(bkz.c(this.abr).getRotation());
        jdj jdj2 = (jdj)bkz.h(this.abr).uk(2308);
        jdj2.i(bkz.c(this.abr).getGUID());
        jdj2.b(true);
        jdj2.ey(true);
        jdj2.nE(true);
        jdj2.setPosition(bkz.b(this.abr));
        jdj2.setRotation(bkz.d(this.abr));
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        jdj2.setStartDirection(sFVector3);
        jdj2.p(1000.0f);
        jdj2.q(60.0f);
        jdj2.iE(-f2);
        jdj2.r((float)bkz.h((bkz)this.abr).yx().TotalTime);
        jdj2.f(false);
        jdj2.i(false);
        jdj2.a(new SFGUID[0]);
        jdj2.g(true);
        jdj2.c(bkz.c(this.abr).getGUID());
        jdj2.cy(bkz.c(this.abr).getGUID());
        bkz.a(this.abr, null);
        fux fux2 = new fux(this);
        bkz.h(this.abr).a(jdj2, fux2, null);
    }
}

