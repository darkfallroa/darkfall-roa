// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iio
implements ndk {
    final /* synthetic */ iim aqlr;

    iio(iim iim2) {
        this.aqlr = iim2;
    }

    @Override
    public final void observeEvent() {
        iup iup2;
        hjv hjv2 = this.aqlr.nam().aofr.oaf();
        this.aqlr.aaa(hjv2);
        iup iup3 = iup2 = hjv2.aljp ? this.aqlr.nat() : this.aqlr.aqkj;
        if (iup2 != null) {
            iup2.bew(!hjv2.aljo);
        }
        this.aqlr.aqkm.bew(!hjv2.aliw);
        this.aqlr.bza(hjv2.aliw);
        this.aqlr.chbg.bew(!hjv2.aliz);
        this.aqlr.chbh.bew(!hjv2.aljd);
        this.aqlr.aqkn.bew(!hjv2.aljt);
        this.aqlr.aqko.bew(!hjv2.aljw);
        this.aqlr.aqkp.bew(!hjv2.aljz);
        this.aqlr.aqkq.bew(!hjv2.alkc);
        if (hjv2.aliz) {
            this.aqlr.chbg.abh(hjv2.alja, hjv2.aljb);
            this.aqlr.chbg.ahn(hjv2.aljc);
        }
        if (hjv2.aljd) {
            this.aqlr.chbh.abh(hjv2.alje, hjv2.aljf);
            this.aqlr.chbh.ahn(hjv2.aljg);
        }
        if (hjv2.aliw) {
            this.aqlr.aqkm.aab(hjv2.alix, hjv2.cqzu, hjv2.aliy);
        }
        if (hjv2.aljo && iup2 != null) {
            iup2.aab(hjv2.aljq, hjv2.aljr, hjv2.aljs);
        }
        if (hjv2.aljt) {
            this.aqlr.aqkn.aab(hjv2.alju, hjv2.alju, hjv2.aljv);
        }
        if (hjv2.aljw) {
            this.aqlr.aqko.aab(hjv2.aljx, hjv2.aljx, hjv2.aljy);
        }
        if (hjv2.aljz) {
            this.aqlr.aqkp.aab(hjv2.alka, hjv2.alka, hjv2.alkb);
        }
        if (hjv2.alkc) {
            this.aqlr.aqkq.aab(hjv2.alkd, hjv2.alkd, hjv2.alke);
        }
    }
}

