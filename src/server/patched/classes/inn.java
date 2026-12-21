// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class inn
extends kqe
implements luj {
    private String[] iZf = null;
    private String[] iZg = null;
    private String[] iZh = null;
    private String iZi = null;
    private String ird;
    private SFVector3 iZj;
    private jei iZk;
    private String iZl;
    private int iZm;
    private int Nn;
    private String eyJ = "no name";
    private boolean iZn = true;
    private List iZo = kvs.cgy();
    private iop fUe = null;

    public String[] bHl() {
        return this.iZg;
    }

    public void v(String[] stringArray) {
        this.iZg = stringArray;
    }

    public String btD() {
        return this.ird;
    }

    public void ma(String string) {
        this.ird = string;
    }

    public String[] bHm() {
        return this.iZf;
    }

    public void w(String[] stringArray) {
        this.iZf = stringArray;
    }

    public final String[] bHn() {
        return this.iZh;
    }

    public final void x(String[] stringArray) {
        this.iZh = stringArray;
    }

    public String bHo() {
        return this.iZi;
    }

    public void oa(String string) {
        this.iZi = string;
    }

    public final SFVector3 bHp() {
        return this.iZj;
    }

    public final void ct(SFVector3 sFVector3) {
        this.iZj = sFVector3;
    }

    public final jei bHq() {
        return this.iZk;
    }

    public final void N(jei jei2) {
        this.iZk = jei2;
    }

    public final String bHr() {
        return this.iZl;
    }

    public final void ob(String string) {
        this.iZl = string;
    }

    public final int bHs() {
        return this.iZm;
    }

    public final void Dx(int n) {
        this.iZm = n;
    }

    public int mM() {
        return this.Nn;
    }

    public void tY(int n) {
        this.Nn = n;
    }

    public String aOf() {
        return this.eyJ;
    }

    public void nm(String string) {
        this.eyJ = string;
    }

    public boolean bHt() {
        return this.iZn;
    }

    public void mk(boolean bl) {
        this.iZn = bl;
    }

    public cis Dy(int n) {
        return this.DA(n);
    }

    public int br() {
        return hsj.bvJ().getType(this.iZi);
    }

    public final iop aLP() {
        return this.fUe;
    }

    public void cleanUp() {
        if (this.iZn) {
            this.DB(2);
        }
    }

    public void initialize() {
        super.initialize();
        if (this.kGz != null) {
            this.bHu();
        }
        if (this.iZn) {
            this.DB(1);
        }
        this.fUe = new iop((luj)this);
        this.fUe.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.fUe);
        DfSlayerLogic.attach(this);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11777: {
                this.a((jeq)sFMessageBase);
                break;
            }
            case 11790: {
                this.b((kmd)sFMessageBase);
                break;
            }
            case 4878: {
                this.c((ixw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.iZn) {
            this.DB(2);
        }
    }

    protected void b(ffc ffc2) {
        this.DC(this.dTj);
    }

    protected final void bHu() {
        if (this.kGz != null) {
            this.kGz.hG(this.kGy);
        }
    }

    protected final void bHv() {
    }

    private SFGUID g(SFGUID sFGUID, int n, int n2) {
        return bvd.f((SFGUID)sFGUID, (int)n, (int)n2);
    }

    private SFGUID bH(int n, int n2) {
        return this.g(bvd.cUM, n, n2);
    }

    public void n(Collection collection) {
        collection.addAll(this.iZo);
    }

    public void Dz(int n) {
        cis cis2 = this.DA(n);
        if (cis2 == null) {
            dkh.c((int)5, (String)"SFInteractionManagerServer", (String)("forceDisconnect(): Could not find InteractingClient for nodeid " + n));
            return;
        }
        ady ady2 = (ady)this.MessageDelegator.a(4879, this.GUID, cis2.cQe);
        this.MessageDelegator.w((SFMessageBase)ady2);
    }

    private cis DA(int n) {
        cis cis2 = null;
        int n2 = this.iZo.size();
        for (int i = 0; i < n2; ++i) {
            cis2 = (cis)this.iZo.get(i);
            if (cis2.ano != n) continue;
            return cis2;
        }
        return null;
    }

    private cis ke(SFGUID sFGUID) {
        cis cis2 = null;
        int n = this.iZo.size();
        for (int i = 0; i < n; ++i) {
            cis2 = (cis)this.iZo.get(i);
            if (!cis2.cQe.equals((Object)sFGUID)) continue;
            return cis2;
        }
        return null;
    }

    private void a(jeq jeq2) {
        if (jeq2.ano <= 0) {
            dkh.c((int)5, (String)"SFInteractionManagerServer", (String)"handleInteractionActivateMessage() ClientNodeID is invalid.");
            return;
        }
        cis cis2 = new cis();
        cis2.cQe = jeq2.cC();
        cis2.dGk = this.g(this.GUID, jeq2.ano, cis2.cQe.getObjectSpaceGUID());
        cis2.ano = jeq2.ano;
        this.iZo.add(cis2);
        for (ffc ffc2 : this.kGA) {
            ffc2.b(cis2);
        }
        SFGUID sFGUID = this.bH(jeq2.ano, cis2.cQe.getObjectSpaceGUID());
        this.a(sFGUID, new SFGUID[]{this.GUID}, this.GUID);
    }

    private void b(kmd kmd2) {
        if (!kmd2.ccH()) {
            return;
        }
        String string = kmd2.aOf();
        if (!string.equalsIgnoreCase(this.eyJ)) {
            return;
        }
        iaf iaf2 = (iaf)this.MessageDelegator.a(11791, this.GUID, kmd2.cC());
        iaf2.nm(kmd2.aOf());
        ffc ffc2 = this.HJ(4);
        if (ffc2 != null) {
            iaf2.jz(ffc2.getGUID());
        } else {
            dkh.c((int)5, (String)"SFInteractionManagerServer", (String)("handleInteractionGlobalGUIDRequestMessage() This interaction does not have a quests. Name: " + this.eyJ));
            iaf2.jz(bvd.cVR);
        }
        iaf2.jA(this.DI());
        this.MessageDelegator.w((SFMessageBase)iaf2);
    }

    private void c(ixw ixw2) {
        cis cis2 = this.ke(ixw2.cC());
        if (cis2 == null) {
            dkh.c((int)5, (String)"SFInteractionManagerServer", (String)("handlePlayerSessionEndMessage() Could not find interactingclient for sessionhandler " + ixw2.cC()));
            return;
        }
        for (ffc ffc2 : this.kGA) {
            ffc2.a(cis2);
        }
        this.iZo.remove(cis2);
        SFGUID sFGUID = bvd.f((SFGUID)bvd.cUM, (int)cis2.ano, (int)cis2.cQe.getObjectSpaceGUID());
        this.b(sFGUID, new SFGUID[]{this.GUID}, this.GUID);
    }

    private void DB(int n) {
        String string = kqo.qR((String)this.ph);
        if (this.DI() == null) {
            dkh.c((int)5, (String)"SFInteractionManagerServer", (String)"sendInteractionGlobalRegisterRequestMessage() PhysicalObjectGUID is null.");
        }
        dpg dpg2 = (dpg)this.MessageDelegator.a(11789, this.GUID, bvd.cZn);
        dpg2.eyJ = string;
        dpg2.eyK = n;
        dpg2.aau = this.DI();
        this.MessageDelegator.w((SFMessageBase)dpg2);
    }

    private void a(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (sFGUID2 != null);
        cko cko2 = (cko)this.MessageDelegator.a(21762, this.GUID, bvd.cVZ);
        cko2.mv = sFGUID;
        cko2.cKp = sFGUIDArray;
        cko2.dHH = sFGUID2;
        cko2.dHI = false;
        this.MessageDelegator.w((SFMessageBase)cko2);
    }

    private void b(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (sFGUID2 != null);
        gno gno2 = (gno)this.MessageDelegator.a(21764, this.GUID, bvd.cVZ);
        gno2.mv = sFGUID;
        gno2.cKp = sFGUIDArray;
        gno2.hvi = sFGUID2;
        gno2.dHI = false;
        this.MessageDelegator.w((SFMessageBase)gno2);
    }

    private void DC(int n) {
        cqf cqf2 = (cqf)this.MessageDelegator.a(12039, this.GUID, bvd.cVY);
        cqf2.dTj = n;
        this.MessageDelegator.w((SFMessageBase)cqf2);
    }
}

