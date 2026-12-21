// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.util.SFGUID;

public class ake
extends akh {
    private SFGUID dgi;
    final agm eil;

    ake(ako ako2, SFGUID sFGUID, SFGUID sFGUID2) {
        super(ako2, sFGUID, false, false);
        Map map2;
        this.act(sFGUID2);
        this.eil = new agm(this);
        this.eil.setGUID(this.ejb.getMessageDelegator().kbu());
        this.ejb.getMessageDelegator().aaa(this.eil);
        this.aaa(net.bovy, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.aaa(net.boxo, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.aaa(net.bovz, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.aaa(net.boye, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        if (this.ejb.bgo() != null && this.ejb.bgo().bil() != null && (map2 = this.ejb.bgo().bil().aeu(net.boye)) != null) {
            for (awk awk2 : map2.values()) {
                if (!akk.aan(awk2)) continue;
                this.ejb.ekx.aab((akh)this, awk2);
            }
        }
    }

    @Override
    void cleanUp() {
        this.afm(net.bovy);
        this.afm(net.boxo);
        this.afm(net.bovz);
        this.afm(net.boye);
        this.eil.acr(false);
        this.ejb.getMessageDelegator().aoi(this.eil.getGUID());
        this.ejb.getMessageDelegator().bel(this.eil.getGUID());
        super.cleanUp();
    }

    public agm bge() {
        return this.eil;
    }

    public SFGUID ask() {
        return this.dgi;
    }

    public void acu(SFGUID sFGUID) {
        this.dgi = sFGUID;
    }
}

