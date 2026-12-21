// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;

class hau
implements aps {
    final /* synthetic */ kwk hQY;

    hau(kwk kwk2) {
        this.hQY = kwk2;
    }

    public void b(ksz ksz2) {
        if (ksz2.kJR == 1) {
            if (kwk.a(this.hQY) == null) {
                kwk.a(this.hQY, kvs.cgz());
            } else {
                kwk.a(this.hQY).clear();
            }
            if (ksz2.kJS != null) {
                for (efc efc2 : ksz2.kJS) {
                    kwk.a(this.hQY).put(efc2.SkillType, efc2);
                }
            }
            kwk.b(this.hQY).aKM();
        } else if (ksz2.kJR == 2) {
            ArrayList<gft> arrayList = new ArrayList<gft>();
            for (kor kor2 : ksz2.fUl) {
                gft gft2 = kwk.c((kwk)this.hQY).hLI.fA(kor2.getGUID());
                if (gft2 == null) {
                    bie bie2 = bie.hP(kor2.gQ());
                    gft2 = new gft(kwk.c((kwk)this.hQY).hLI, kor2.getGUID(), bie2);
                }
                gft2.c(kor2);
                arrayList.add(gft2);
            }
            Collection collection = this.hQY.kNU.arS();
            Collection collection2 = eoq.b(collection, gft.class);
            ArrayList<gft> arrayList2 = new ArrayList<gft>(collection2);
            arrayList2.addAll(arrayList);
            this.hQY.kNU.h(arrayList2);
        }
    }
}

