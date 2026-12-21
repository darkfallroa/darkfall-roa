// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;

public class bld
implements djv {
    protected static final hlf gJ = hlf.ioy;
    private final dsu JP;
    private final kki bao;
    private final hcz hz = new oj(this);

    public bld(dsu dsu2, kki kki2, esj esj2) {
        assert (dsu2 != null);
        assert (kki2 != null);
        assert (esj2 != null);
        this.JP = dsu2;
        this.bao = kki2;
        this.JP.aun().a(true, this.hz);
        List list = fti.aWv();
        HashMap<String, bet> hashMap = new HashMap<String, bet>();
        for (bet bet2 : list) {
            assert (!hashMap.containsKey(bet2.Name));
            hashMap.put(bet2.Name, bet2);
        }
        this.a(null, esj2, hashMap);
    }

    public void dispose() {
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        ajr.aDv = sFPersistence.persist("CameraSpeedFast", ajr.aDv);
        ajr.aDu = sFPersistence.persist("CameraSpeedNormal", ajr.aDu);
        ajr.aDt = sFPersistence.persist("CameraSpeedSlow", ajr.aDt);
        return sFPersistence.isReading();
    }

    private void a(cef cef2, boolean bl2, int n2) {
        assert (kax.bz(cef2));
        lae lae2 = (lae)this.bV(2818);
        lae2.mL = n2;
        lae2.kSO = bl2;
        this.a(lae2, bvd.cWW);
    }

    private void e(int n2, float f2) {
        pw pw2 = (pw)this.bV(2817);
        pw2.mL = n2;
        pw2.KQ = f2;
        this.a(pw2, bvd.cWW);
    }

    private void Rt() {
        lha lha2 = (lha)this.bV(2820);
        this.a(lha2, bvd.cWW);
    }

    private SFMessageBase bV(int n2) {
        return (SFMessageBase)this.bao.kyT.bR(n2);
    }

    private void a(SFMessageBase sFMessageBase, SFGUID sFGUID) {
        sFMessageBase.hD(sFGUID);
        this.bao.kyU.l(sFMessageBase);
    }

    private void a(fcv fcv2, esj esj2, Map map2) {
        fcv fcv3 = hsj.bvF().d(fcv2);
        while (fcv3 != null) {
            bet bet2 = (bet)map2.get(fcv3.getName());
            if (bet2 != null) {
                bgq bgq2;
                int n2 = fcv3.getType();
                if (bet2 instanceof cef) {
                    bgq2 = new itg(this, n2);
                    esj2.a(true, (cef)bet2, (fak)((Object)bgq2));
                } else if (bet2 instanceof kdn) {
                    bgq2 = new chq(this, n2);
                    esj2.a(true, (kdn)bet2, (aum)((Object)bgq2));
                } else assert (false);
            }
            this.a(fcv3, esj2, map2);
            fcv3 = hsj.bvF().e(fcv3);
        }
    }

    static /* synthetic */ void a(bld bld2, cef cef2, boolean bl2, int n2) {
        bld2.a(cef2, bl2, n2);
    }

    static /* synthetic */ void a(bld bld2, int n2, float f2) {
        bld2.e(n2, f2);
    }

    static /* synthetic */ void a(bld bld2) {
        bld2.Rt();
    }
}

