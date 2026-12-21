// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qne
implements ndq {
    final /* synthetic */ SFComponentClanRoster cgfs;

    public qne(SFComponentClanRoster sFComponentClanRoster) {
        this.cgfs = sFComponentClanRoster;
    }

    public void aaf(fbe fbe2) {
        if (fbe2.agpl == null || fbe2.agpo == null) {
            return;
        }
        ArrayList<jjm> arrayList = new ArrayList<jjm>();
        for (int i = 0; i < fbe2.agpl.length; ++i) {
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
        this.cgfs.cgeo = false;
        this.cgfs.cgeh = arrayList;
        this.cgfs.mxp();
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaf((fbe)object);
    }
}

