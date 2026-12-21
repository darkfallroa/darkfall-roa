// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

final class rmc
implements rmb {
    private final rly cobh;
    private final rlz cobi;
    private final rma cobj = new rma();
    private nnh cobk = null;
    private nmu cobl = null;
    private ekm cmoq = null;
    private SFGUID cobm = null;
    private nir Rotation = null;

    private rmc(rly rly2) {
        this.cobh = rly2;
        this.cobi = new rlz(rly2, rly2.cnzw);
    }

    static rmc cll(String string) {
        rly rly2 = rly.clj(string);
        return rly2 == null ? null : new rmc(rly2);
    }

    boolean aaa(SFGameTime sFGameTime, cyp cyp2, ekm ekm2, SFGUID sFGUID) {
        cjc cjc2 = cyp2.gdz();
        if (!(cjc2 instanceof SFAnimatedMeshObjectClient)) {
            return false;
        }
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)cjc2;
        SFVector3 sFVector3 = sFAnimatedMeshObjectClient.gaw();
        nir nir2 = sFAnimatedMeshObjectClient.gay();
        neg neg2 = sFAnimatedMeshObjectClient.gct();
        if (sFVector3 == null || nir2 == null || neg2 == null) {
            return true;
        }
        nnh nnh2 = neg2.booy;
        this.cobj.coay = sFGameTime.TotalTime;
        this.cobj.aisz = sFVector3.x;
        this.cobj.aita = sFVector3.y;
        this.cobj.Z = sFVector3.z;
        this.cobj.ckzz = rlz.acw(nir2);
        this.cobj.coao = nnh2;
        this.cobj.coap = neg2.bopa;
        if (nnh2 != null) {
            this.cobj.SetName = nnh2.getSetName();
            this.cobj.Looping = nnh2.isLooping();
            this.cobj.buhl = nnh2.sor();
            this.cobj.coaz = nnh2.sok();
            this.cobj.afra = neg2.blvq * nnh2.kps();
        } else {
            this.cobj.SetName = null;
            this.cobj.Looping = false;
            this.cobj.buhl = false;
            this.cobj.coaz = 0.0f;
            this.cobj.afra = 0.0f;
        }
        nmu nmu2 = this.aaa(sFAnimatedMeshObjectClient, nnh2);
        this.cobj.coba = nmu2 != null;
        this.cobj.cobb = nmu2 != null ? (float)nmu2.qzs() : 0.0f;
        this.cobj.cobc = nmu2 != null && nmu2.qzr() == 1;
        SFVector3 sFVector32 = chn.getCameraPosition();
        boolean bl = this.cobj.cobd = sFVector32 != null;
        if (sFVector32 != null) {
            this.cobj.cobe = sFVector32.x;
            this.cobj.cobf = sFVector32.y;
            this.cobj.cobg = sFVector32.z;
        }
        this.cmoq = ekm2;
        this.cobm = sFGUID;
        this.Rotation = nir2;
        this.cobi.aaa(this.cobj, this);
        return true;
    }

    private nmu aaa(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, nnh nnh2) {
        nmv nmv2 = sFAnimatedMeshObjectClient.gcq();
        if (nmv2 == null || nnh2 == null || !nmv2.snf()) {
            return null;
        }
        if (nnh2 != this.cobk) {
            this.cobk = nnh2;
            Map map2 = nmv2.sni();
            String string = nnh2.getSetName();
            this.cobl = map2 == null || string == null ? null : (nmu)map2.get(string.toLowerCase());
        }
        return this.cobl;
    }

    @Override
    public void abo(float f, float f2, float f3) {
        if (this.cmoq == null || net.bpfw == null) {
            return;
        }
        gsk gsk2 = (gsk)this.cmoq.aap(13057, this.cobm, net.bpfw);
        if (gsk2 == null) {
            return;
        }
        gsk2.avf(false);
        gsk2.SpecialEffectType = this.cobh.EffectType;
        gsk2.hjp = null;
        gsk2.TargetObjectGUID = this.cobh.cnzv ? null : net.bpgj;
        gsk2.TargetPosition = new SFVector3(f, f2, f3);
        gsk2.SourceObjectGUID = null;
        gsk2.SourcePosition = null;
        gsk2.SourceRotation = new nir(this.Rotation);
        gsk2.Duration = 0.0;
        gsk2.Power = 0.0f;
        gsk2.PowerRadius = 0.0f;
        gsk2.ajtk = 4 | (this.cobh.cnzv ? 0 : 32);
        gsk2.ajti = true;
        gsk2.StartTime = 0.0;
        gsk2.ajtj = false;
        this.cmoq.abd(gsk2);
    }
}

