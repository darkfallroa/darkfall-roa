// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kjm
extends esw
implements lct {
    private static final double kxm = 1.0;
    private final jnw qY;
    private Map kxn = kvs.cgz();
    private gt kxo = new gt(ilx.iVK);

    public kjm(jnw jnw2) {
        this.qY = jnw2;
    }

    public void lH(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.kxn.containsKey(sFGUID)) {
            return;
        }
        dzz dzz2 = new dzz(this, sFGUID);
        this.kxn.put(dzz2.mv, dzz2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.kxn.isEmpty()) {
            return;
        }
        for (dzz dzz2 : this.kxn.values()) {
            if (dzz2.eNO == null || dzz2.eNP + 1.0 >= sFGameTime.TotalTime) continue;
            this.kxo.b(dzz2.mv, dzz2.eNO.getPosition());
            dzz2.eNP = sFGameTime.TotalTime + 1.0;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11056: {
                this.a((cur)sFMessageBase);
                break;
            }
            case 13060: {
                this.a((glw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void lI(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        dzz dzz2 = (dzz)this.kxn.remove(sFGUID);
        if (dzz2 == null) {
            return;
        }
        if (dzz2.eNO != null) {
            this.kxo.remove(dzz2.mv);
        }
    }

    private void a(glw glw2) {
        if (glw2.kl == null) {
            return;
        }
        if (glw2.dxf == null) {
            return;
        }
        SFGUID sFGUID = glw2.dxf.IgnoreSubscriberGUID;
        SFVector3 sFVector3 = glw2.dxf.TargetPosition;
        ArrayList arrayList = kvs.cgy();
        this.kxo.a(sFVector3, arrayList);
        if (arrayList == null) {
            return;
        }
        int n2 = arrayList.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID2 = (SFGUID)arrayList.get(i2);
            dzz dzz2 = (dzz)this.kxn.get(sFGUID2);
            if (dzz2.eNO == null) {
                assert (false);
                continue;
            }
            if (sFGUID != null && sFGUID.equals(dzz2.mv)) continue;
            SFGUID sFGUID3 = bvd.f(bvd.cZb, dzz2.mv.getNodeID(), dzz2.eNO.getGUID().getObjectSpaceGUID());
            this.a(sFGUID3, glw2.kl, glw2.dxf);
        }
    }

    private void a(cur cur2) {
        cyl cyl2 = this.qY.ra.ep(cur2.cC().getOSGUID());
        if (cyl2 == null) {
            return;
        }
        if (!(cyl2 instanceof lek)) {
            return;
        }
        dzz dzz2 = (dzz)this.kxn.get(cyl2.GUID);
        if (dzz2 == null) {
            return;
        }
        if (cur2.eai) {
            assert (dzz2.eNO == null);
            dzz2.eNO = (biw)this.MessageDelegator.aKm().bkz().br(cur2.cC());
            this.kxo.a(dzz2.mv, dzz2.eNO.getPosition());
        } else {
            assert (dzz2.eNO != null);
            dzz2.eNO = null;
            this.kxo.remove(dzz2.mv);
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFSpecialEffectConfig sFSpecialEffectConfig) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFSpecialEffectConfig != null);
        ccc ccc2 = (ccc)this.MessageDelegator.a(13062, this.GUID, sFGUID);
        ccc2.kl = sFGUID2;
        ccc2.dxf = sFSpecialEffectConfig;
        this.MessageDelegator.w(ccc2);
    }
}

