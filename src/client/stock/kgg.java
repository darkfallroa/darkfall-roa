// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kgg
extends cgf
implements cgj {
    private static final double cfws = 30.0;
    private final Map cfwu = ner.rzk();
    private double cfwx = 0.0;

    private double pni() {
        return this.MessageDelegator.fcs().TotalTime;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        double d = this.pni();
        if (d < this.cfwx) {
            return;
        }
        this.cfwx = d + 30.0;
        Iterator iterator = this.cfwu.values().iterator();
        while (iterator.hasNext()) {
            rlg rlg2 = (rlg)iterator.next();
            if (!rle.aaa(rlg2, d)) continue;
            iterator.remove();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17975: {
                this.aaa((rsp)sFMessageBase);
                break;
            }
            case 17976: {
                this.aaa((rsq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(rsp rsp2) {
        if (rsp2.jik == null) {
            return;
        }
        if (rsp2.ajyf == 2) {
            this.cfwu.remove(rsp2.jik);
            return;
        }
        rlg rlg2 = (rlg)this.cfwu.get(rsp2.jik);
        if (rlg2 == null) {
            rlg2 = new rlg();
            rlg2.jik = rsp2.jik;
            rlg2.cnrd = this.pni();
            this.cfwu.put(rsp2.jik, rlg2);
        }
        rlg2.cezd = rsp2.cezd == null ? "" : rsp2.cezd;
        rlg2.cgwf = rsp2.cgwf;
        rlg2.cnqz = rsp2.cnqz;
        rlg2.cnra = rsp2.cnra & rle.cnqt;
        rlg2.cnrb = rsp2.cnrb & 0xFF;
        rlg2.Description = rle.cku(rsp2.Description);
        rlg2.qtn = rsp2.qtn;
        rlg2.fxx = rsp2.fxx;
        rlg2.cnrc = this.pni();
    }

    private void aaa(rsq rsq2) {
        SFGUID sFGUID;
        SFGUID sFGUID2 = sFGUID = rsq2.cqww != null ? rsq2.cqww : rsq2.aej();
        if (sFGUID == null) {
            return;
        }
        double d = this.pni();
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(rsq2.cqwt);
        ArrayList<rlg> arrayList = new ArrayList<rlg>();
        for (rlg rlg2 : this.cfwu.values()) {
            if (rle.aaa(rlg2, d) || !rle.aaa(rlg2, rsq2.bntp, rsq2.cnra, rsq2.cnrb) || !kgg.aaa(rlg2, sFRaceAlliance, rsq2.cqwu)) continue;
            arrayList.add(rlg2);
        }
        int n = rle.ezh(rsq2.cqws);
        int n2 = rle.anm(arrayList.size(), n);
        int n3 = Math.max(1, Math.min(rsq2.atqs, n2));
        List list = rle.aah(arrayList, n3, n);
        rsr rsr2 = (rsr)this.MessageDelegator.aap(17977, this.getGUID(), sFGUID);
        int n4 = list.size();
        rsr2.cqwx = new SFGUID[n4];
        rsr2.cgww = new String[n4];
        rsr2.cgwx = new int[n4];
        rsr2.cqwy = new int[n4];
        rsr2.cqwz = new int[n4];
        rsr2.cqxa = new String[n4];
        for (int i = 0; i < n4; ++i) {
            rlg rlg3 = (rlg)list.get(i);
            rsr2.cqwx[i] = rlg3.jik;
            rsr2.cgww[i] = rlg3.cezd;
            rsr2.cgwx[i] = rlg3.cgwf;
            rsr2.cqwy[i] = rlg3.cnra;
            rsr2.cqwz[i] = rlg3.cnrb;
            rsr2.cqxa[i] = rlg3.Description;
            rsr2.cnqz = Math.max(rsr2.cnqz, rlg3.cnqz);
        }
        rsr2.agbm = arrayList.size();
        rsr2.atqs = n3;
        rsr2.cenu = n2;
        rsr2.cqwv = rsq2.cqwv;
        this.MessageDelegator.abc(rsr2);
    }

    private static boolean aaa(rlg rlg2, SFRaceAlliance sFRaceAlliance, boolean bl) {
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromOrdinal(rlg2.qtn);
        if (sFRaceAlliance2 == null || sFRaceAlliance == null) {
            return false;
        }
        return !gfs.cra(SFRaceAlliance.validatePartyInvitation(sFRaceAlliance2, rlg2.fxx, sFRaceAlliance, bl, false));
    }
}

