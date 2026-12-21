// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class lek
extends cyl {
    private SFGUID acH;
    final lfu iu;

    lek(jnw jnw2, SFGUID sFGUID, SFGUID sFGUID2) {
        super(jnw2, sFGUID, false, false);
        this.aD(sFGUID2);
        this.iu = new lfu(this);
        this.iu.setGUID(this.qY.getMessageDelegator().DT());
        this.qY.getMessageDelegator().a(this.iu);
        this.a(bvd.cUH, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.a(bvd.cVv, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.a(bvd.cUI, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
    }

    @Override
    void cleanUp() {
        this.fe(bvd.cUH);
        this.fe(bvd.cVv);
        this.fe(bvd.cUI);
        this.iu.oG(false);
        this.qY.getMessageDelegator().bv(this.iu.getGUID());
        this.qY.getMessageDelegator().gA(this.iu.getGUID());
        super.cleanUp();
    }

    public lfu ckF() {
        return this.iu;
    }

    public SFGUID rz() {
        return this.acH;
    }

    public void aE(SFGUID sFGUID) {
        this.acH = sFGUID;
    }
}

