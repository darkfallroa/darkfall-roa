// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class akd
extends akh {
    final agm eik = new agm(this);

    akd(ako ako2, SFGUID sFGUID) {
        super(ako2, sFGUID, true, false);
        this.eik.setGUID(this.ejb.getMessageDelegator().kbu());
        this.ejb.getMessageDelegator().aaa(this.eik);
        this.aaa(net.boxo, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
    }

    @Override
    void cleanUp() {
        this.afm(net.boxo);
        this.eik.acr(false);
        this.ejb.getMessageDelegator().aoi(this.eik.getGUID());
        this.ejb.getMessageDelegator().bel(this.eik.getGUID());
        super.cleanUp();
    }
}

