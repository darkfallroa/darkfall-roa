// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import spenefett.util.SFColorRGBA;

class jpq
implements ndf {
    final /* synthetic */ jpo avjo;

    jpq(jpo jpo2) {
        this.avjo = jpo2;
    }

    public void aaa(ggr ggr2) {
        Iterator iterator;
        int n;
        if (this.avjo.avjk == null) {
            this.avjo.bkr(ggr2.aej());
        }
        if (!this.avjo.avjk.equals(ggr2.aej())) {
            return;
        }
        int n2 = ggr2.ajcl.length;
        if (n2 >= 15) {
            n2 = 15;
        }
        HashMap<nlg, cqk> hashMap = new HashMap<nlg, cqk>();
        for (n = 0; n < n2; ++n) {
            iterator = ggr2.ajcl[n].qsb;
            hashMap.put((nlg)((Object)iterator), ggr2.ajcl[n]);
        }
        n = 0;
        if (!nle.aaj(this.avjo.ckpp, ggr2.ckpp)) {
            this.avjo.ckpp = ggr2.ckpp;
            n = 1;
        }
        for (nlg nlg2 : hashMap.keySet()) {
            hue hue2;
            SFColorRGBA sFColorRGBA;
            cqk cqk2 = (cqk)hashMap.get(nlg2);
            SFColorRGBA sFColorRGBA2 = sFColorRGBA = this.avjo.aaa(cqk2) ? jpo.chcn : null;
            if (this.avjo.avjl.containsKey(nlg2)) {
                hue2 = (hue)this.avjo.avjl.get(nlg2);
                hue2.aaa(cqk2.eiy, cqk2.qsb, cqk2.qsv, cqk2.qsu, cqk2.qsw, sFColorRGBA, cqk2.dak, cqk2.jhb, cqk2.MaxHealth, cqk2.jia, cqk2.bjdg, cqk2.jhk, cqk2.cezg);
                hue2.buw(this.avjo.aab(cqk2));
                if (hue2.flw(cqk2.cnrg)) {
                    n = 1;
                }
                if (!hue2.flx(cqk2.cnre)) continue;
                n = 1;
                continue;
            }
            hue2 = new hue(nlg2);
            this.avjo.avjl.put(nlg2, hue2);
            hue2.aaa(cqk2.eiy, cqk2.qsb, cqk2.qsv, cqk2.qsu, cqk2.qsw, sFColorRGBA, cqk2.dak, cqk2.jhb, cqk2.MaxHealth, cqk2.jia, cqk2.bjdg, cqk2.jhk, cqk2.cezg);
            hue2.buw(this.avjo.aab(cqk2));
            if (hue2.flw(cqk2.cnrg)) {
                n = 1;
            }
            if (hue2.flx(cqk2.cnre)) {
                n = 1;
            }
            n = 1;
        }
        iterator = this.avjo.avjl.keySet().iterator();
        while (iterator.hasNext()) {
            nlg nlg2;
            nlg2 = (nlg)iterator.next();
            if (hashMap.containsKey(nlg2)) continue;
            n = 1;
            iterator.remove();
        }
        if (!nle.aaj(this.avjo.fxu, ggr2.fxu)) {
            this.avjo.fxu = ggr2.fxu;
            n = 1;
        }
        if (ggr2.apeg != null && !this.avjo.chcd.equals(ggr2.apeg)) {
            this.avjo.chcd.clear();
            this.avjo.chcd.putAll(ggr2.apeg);
            n = 1;
        }
        if (n != 0) {
            this.avjo.ymq();
            this.avjo.avjg.say();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((ggr)object);
    }
}

