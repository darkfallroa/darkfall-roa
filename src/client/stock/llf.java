// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;

public class llf
implements ndu {
    protected static final llk bdaw = llk.bdbh;
    private final nde bdax;
    private final njj bday;
    private final ndk bdaz = new llg(this);

    public llf(nde nde2, njj njj2, lmc lmc2) {
        assert (nde2 != null);
        assert (njj2 != null);
        assert (lmc2 != null);
        this.bdax = nde2;
        this.bday = njj2;
        this.bdax.rym().aaa(true, this.bdaz);
        List list = lll.qfw();
        HashMap<String, lmi> hashMap = new HashMap<String, lmi>();
        for (lmi lmi2 : list) {
            assert (!hashMap.containsKey(lmi2.bdjx));
            hashMap.put(lmi2.bdjx, lmi2);
        }
        this.aaa(null, lmc2, hashMap);
    }

    public void dispose() {
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        lob.beak = sFPersistence.persist("CameraSpeedFast", lob.beak);
        lob.beaj = sFPersistence.persist("CameraSpeedNormal", lob.beaj);
        lob.beai = sFPersistence.persist("CameraSpeedSlow", lob.beai);
        return sFPersistence.isReading();
    }

    void aaa(lml lml2, boolean bl, int n) {
        assert (nfe.ahn(lml2));
        fsk fsk2 = (fsk)this.chs(2818);
        fsk2.agur = n;
        fsk2.aicl = bl;
        this.aaa(fsk2, net.bpbg);
    }

    void abg(int n, float f) {
        fsj fsj2 = (fsj)this.chs(2817);
        fsj2.agur = n;
        fsj2.aick = f;
        this.aaa(fsj2, net.bpbg);
    }

    void qfv() {
        fsm fsm2 = (fsm)this.chs(2820);
        this.aaa(fsm2, net.bpbg);
    }

    private SFMessageBase chs(int n) {
        return (SFMessageBase)this.bday.btqa.atl(n);
    }

    private void aaa(SFMessageBase sFMessageBase, SFGUID sFGUID) {
        sFMessageBase.bfa(sFGUID);
        this.bday.btqb.aah(sFMessageBase);
    }

    private void aaa(ngx ngx2, lmc lmc2, Map map2) {
        ngx ngx3 = SFGamelogicInfo.sbu().aag(ngx2);
        while (ngx3 != null) {
            lmi lmi2 = (lmi)map2.get(ngx3.getName());
            if (lmi2 != null) {
                int n = ngx3.getType();
                if (lmi2 instanceof lml) {
                    var7_7 = new llj(this, n);
                    lmc2.aaa(true, (lml)lmi2, (lmh)((Object)var7_7));
                } else if (lmi2 instanceof lmk) {
                    var7_7 = new lli(this, n);
                    lmc2.aaa(true, (lmk)lmi2, (lmg)((Object)var7_7));
                } else assert (false);
            }
            this.aaa(ngx3, lmc2, map2);
            ngx3 = SFGamelogicInfo.sbu().aah(ngx3);
        }
    }
}

