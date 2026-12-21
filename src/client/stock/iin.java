// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class iin
implements ndk {
    final /* synthetic */ iim aqlq;

    iin(iim iim2) {
        this.aqlq = iim2;
    }

    @Override
    public void observeEvent() {
        jjw jjw2 = this.aqlq.nam().aogr.oaa();
        this.aqlq.aqkt.bew(!jjw2.afzj);
        this.aqlq.aqkt.bdy(jjw2.afzk);
        if (jjw2.afzi) {
            this.aqlq.aqkx.bew(!jjw2.afzj);
            String string = jjw2.afzl;
            this.aqlq.aqkx.bdy(string);
            this.aqlq.aqkv.bew(!jjw2.afzj);
            this.aqlq.aqky.bew(!jjw2.afzj);
            SFRectangle sFRectangle = this.aqlq.ovw();
            int n = -sFRectangle.H / 2;
            if (string.contains("Final")) {
                this.aqlq.aqky.bdy("");
                this.aqlq.aqkx.abk(sFRectangle.getPointToCenter(this.aqlq.pxr.annr.amsv).newTranslated(new SFSize(0, n + 150)));
            } else {
                this.aqlq.aqkx.abk(sFRectangle.getPointToCenter(this.aqlq.pxr.annr.amsv).newTranslated(new SFSize(-60, n + 150)));
                this.aqlq.aqky.bdy(jjw2.itd + "/" + jjw2.itv);
            }
            this.aqlq.aqkz.bew(!jjw2.afzj);
            this.aqlq.aqlo = jjw2.ity;
            if (jjw2.ity > this.aqlq.nal().axkj.ryj()) {
                this.aqlq.nal().axkj.rym().aaa(!jjw2.afzj, this.aqlq.aqlg);
            }
            this.aqlq.aqkv.aab(jjw2.StartTime, jjw2.StartTime, jjw2.ity);
            this.aqlq.aqku.bew(true);
            this.aqlq.aqkw.bew(true);
            this.aqlq.nal().axkj.rym().aaa(false, this.aqlq.aqlh);
        } else {
            this.aqlq.aqkz.bew(true);
            this.aqlq.aqkv.bew(true);
            this.aqlq.aqkx.bew(true);
            this.aqlq.aqky.bew(true);
            this.aqlq.nal().axkj.rym().aaa(false, this.aqlq.aqlg);
            if (System.currentTimeMillis() < jjw2.afzn) {
                this.aqlq.aqkw.bew(!jjw2.afzj);
                this.aqlq.afzn = jjw2.afzn;
                this.aqlq.nal().axkj.rym().aaa(jjw2.afzj, this.aqlq.aqlh);
                if (jjw2.afzj) {
                    this.aqlq.nas();
                }
            } else {
                this.aqlq.aqku.bew(!jjw2.afzj);
                this.aqlq.nal().axkj.rym().aaa(false, this.aqlq.aqlh);
            }
        }
    }
}

