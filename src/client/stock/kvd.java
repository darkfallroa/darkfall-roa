// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.clan.SFClanRole;

class kvd
implements ndq {
    final /* synthetic */ kvc baja;

    kvd(kvc kvc2) {
        this.baja = kvc2;
    }

    public void aaf(fbe fbe2) {
        if (fbe2.agpo == null || fbe2.agpl == null) {
            return;
        }
        ArrayList<jjm> arrayList = new ArrayList<jjm>();
        for (int i = 0; i < fbe2.agpo.length; ++i) {
            jjm jjm2 = new jjm();
            jjm2.agnr = fbe2.agpl[i];
            jjm2.auhf = jjm2.auhg = fbe2.agpm[i];
            jjm2.fyj = SFClanRole.decode(fbe2.agpn[i], SFClanRole.class);
            jjm2.auhj = fbe2.agpo[i];
            jjm2.auhk = fbe2.agpp[i];
            jjm2.afsj = fbe2.agpq[i];
            jjm2.mjb = fbe2.agpr[i];
            jjm2.auhl = fbe2.agps[i];
            jjm2.auhm = fbe2.agpt[i];
            jjm2.auhn = fbe2.agpu[i];
            arrayList.add(jjm2);
        }
        this.baja.ahy(arrayList);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaf((fbe)object);
    }
}

