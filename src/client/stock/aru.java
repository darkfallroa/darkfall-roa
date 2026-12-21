// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aru
extends cgf
implements arr {
    private static final String ggt = "SFPersonalObeliskManager";
    private final aiq ggu;
    private final art ggv;
    private ars ggw;

    public aru(aiq aiq2) {
        this.ggu = aiq2;
        this.ggv = new art(this);
    }

    public void bxs() {
        nhv.acv(ggt, "Player died (ganked/decapitated). Dropping obelisks!");
        this.bxv();
    }

    public void bxt() {
        nhv.acv(ggt, "Player logging out. Dropping obelisks!");
        this.bxv();
    }

    public void bxu() {
        nhv.acv(ggt, "Player in gank mode (incapacitated). Dropping obelisks!");
        this.bxv();
    }

    private void bxv() {
        nhv.acv(ggt, "Checking if player is carrying obelisks to remove them");
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        if (sFSessionObjectPlayer == null) {
            return;
        }
        if (!this.bxw()) {
            return;
        }
        nhv.acv(ggt, "Checked that player is carrying obelisks. Removing them");
        sFSessionObjectPlayer.bew();
        this.akp(-1);
    }

    public boolean bxw() {
        int n = this.bxx();
        return n != -1;
    }

    private int bxx() {
        cux cux2 = this.axi();
        if (cux2 == null) {
            return -1;
        }
        afx afx2 = cux2.gvz().adi(4064);
        if (afx2 == null) {
            nhv.acy(ggt, "isCarryingObelisk: null attribute!");
            return -1;
        }
        int n = afx2.aop();
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfy)) {
            return -1;
        }
        return n;
    }

    public void aac(cej cej2) {
        nhv.acv(ggt, "Obelisk added to inventory");
        if (this.bxy() > 1) {
            nhv.acx(ggt, "Player has multiple obelisks in inventory!");
            SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
            if (sFSessionObjectPlayer == null) {
                return;
            }
            sFSessionObjectPlayer.bew();
        } else {
            this.akp(cej2.ResourceType);
            arq arq2 = new arq(this);
            arq2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(arq2);
            arq2.ahy(cej2.GUID);
        }
    }

    public void aad(cej cej2) {
        nhv.acv(ggt, "Obelisk removed from inventory");
        if (this.bxy() == 0) {
            this.akp(-1);
            this.bya();
        }
    }

    private int bxy() {
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        if (sFSessionObjectPlayer == null) {
            return 0;
        }
        return sFSessionObjectPlayer.bex();
    }

    private SFSessionObjectPlayer bxz() {
        cux cux2 = this.axi();
        if (cux2 == null) {
            return null;
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = cux2.hgs();
        if (sFSessionObjectPlayer == null) {
            nhv.acy(ggt, "getSOP: SOP is null");
        }
        return sFSessionObjectPlayer;
    }

    private cux axi() {
        cux cux2 = this.ggu.axi();
        return cux2;
    }

    private void akp(int n) {
        afx afx2 = this.ggu.axi().gvz().adi(4064);
        if (afx2 == null) {
            nhv.acy(ggt, "setCarryingObeliskAttribute() Player is missing the attribute!");
        } else if (afx2.aop() != n) {
            afx2.aet(n);
        }
    }

    private void bya() {
        if (this.ggw == null) {
            return;
        }
        this.MessageDelegator.aoi(this.ggw.getGUID());
        this.ggw = null;
    }

    public void byb() {
        if (this.bxy() == 0) {
            return;
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        if (sFSessionObjectPlayer == null) {
            return;
        }
        List list = sFSessionObjectPlayer.bey();
        for (cdi cdi2 : list) {
            this.ggu.receiveMessage(this.akq(cdi2.getResourceType()));
        }
    }

    public cdi byc() {
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        if (sFSessionObjectPlayer == null) {
            return null;
        }
        List list = sFSessionObjectPlayer.bey();
        if (list.size() == 0) {
            return null;
        }
        if (list.size() > 1) {
            nhv.acz(ggt, "getObeliskItem: Found more than one obelisk in inventory!");
            return null;
        }
        return (cdi)list.get(0);
    }

    private fwz akq(int n) {
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.ggu.getGUID());
        fwz2.ResourceType = n;
        fwz2.gjm = 1;
        this.MessageDelegator.abd(fwz2);
        return fwz2;
    }

    public void aah(SFVector3 sFVector3, nir nir2) {
        this.ggv.aag(sFVector3, nir2);
    }

    public aiq ael() {
        return this.ggu;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            return;
        }
        super.initialize();
        this.ggv.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ggv);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.ggv != null && this.ggv.getGUID() != null) {
            this.MessageDelegator.aoi(this.ggv.getGUID());
        }
    }

    @Override
    public void ahz(SFGUID sFGUID) {
        if (this.ggu == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        int n = this.bxx();
        if (n == -1) {
            return;
        }
        this.ggw = new ars(this.ggu, n, sFGUID);
        this.ggw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ggw);
    }

    @Override
    public void bxp() {
        nhv.acz(ggt, "Failed to fetch obelisk GUID!");
    }
}

