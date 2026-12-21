// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class fi
extends cyl {
    final lfu iu = new lfu(this);

    fi(jnw jnw2, SFGUID sFGUID) {
        super(jnw2, sFGUID, true, false);
        this.iu.setGUID(this.qY.getMessageDelegator().DT());
        this.qY.getMessageDelegator().a(this.iu);
        this.a(bvd.cVv, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
    }

    @Override
    void cleanUp() {
        this.fe(bvd.cVv);
        this.iu.oG(false);
        this.qY.getMessageDelegator().bv(this.iu.getGUID());
        this.qY.getMessageDelegator().gA(this.iu.getGUID());
        super.cleanUp();
    }
}

