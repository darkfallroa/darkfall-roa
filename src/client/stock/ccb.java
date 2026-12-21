// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ccb
extends bzr
implements dri {
    private String[] oev = null;
    private String[] oew = null;
    private String[] oex = null;
    private String oey = null;
    private String oez;
    private SFVector3 ofa;
    private nir ofb;
    private String ofc;
    private int ofd;
    private int hat;
    private String ofe = "no name";
    private boolean off = true;
    private List ofg = ner.rzj();
    private drk ofh = null;

    public String[] fjw() {
        return this.oew;
    }

    public void aal(String[] stringArray) {
        this.oew = stringArray;
    }

    public String fjx() {
        return this.oez;
    }

    public void aln(String string) {
        this.oez = string;
    }

    public String[] fjy() {
        return this.oev;
    }

    public void aam(String[] stringArray) {
        this.oev = stringArray;
    }

    public final String[] fjz() {
        return this.oex;
    }

    public final void aan(String[] stringArray) {
        this.oex = stringArray;
    }

    public String fka() {
        return this.oey;
    }

    public void alo(String string) {
        this.oey = string;
    }

    public final SFVector3 fkb() {
        return this.ofa;
    }

    public final void adg(SFVector3 sFVector3) {
        this.ofa = sFVector3;
    }

    public final nir fkc() {
        return this.ofb;
    }

    public final void aae(nir nir2) {
        this.ofb = nir2;
    }

    public final String fkd() {
        return this.ofc;
    }

    public final void alp(String string) {
        this.ofc = string;
    }

    public final int fke() {
        return this.ofd;
    }

    public final void baz(int n) {
        this.ofd = n;
    }

    public int fkf() {
        return this.hat;
    }

    public void anf(int n) {
        this.hat = n;
    }

    public String ffu() {
        return this.ofe;
    }

    public void alq(String string) {
        this.ofe = string;
    }

    public boolean fkg() {
        return this.off;
    }

    public void aki(boolean bl) {
        this.off = bl;
    }

    public cbm bba(int n) {
        return this.bbc(n);
    }

    @Override
    public int getResourceType() {
        return SFGamelogicInfo.sby().arm(this.oey);
    }

    public final drk fkh() {
        return this.ofh;
    }

    @Override
    public void cleanUp() {
        if (this.off) {
            this.bbd(2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.nvc != null) {
            this.fgg();
        }
        if (this.off) {
            this.bbd(1);
        }
        this.ofh = new drk(this);
        this.ofh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ofh);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11777: {
                this.aaa((ftk)sFMessageBase);
                break;
            }
            case 11790: {
                this.aab((ftm)sFMessageBase);
                break;
            }
            case 4878: {
                this.aaa((gko)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.off) {
            this.bbd(2);
        }
    }

    @Override
    protected void aad(bzj bzj2) {
        this.bbe(this.grt);
    }

    @Override
    protected final void fgg() {
        if (this.nvc != null) {
            this.nvc.ahm(this.nvb);
        }
    }

    @Override
    protected final void fgh() {
    }

    private SFGUID aad(SFGUID sFGUID, int n, int n2) {
        return net.aal(sFGUID, n, n2);
    }

    private SFGUID act(int n, int n2) {
        return this.aad(net.bowd, n, n2);
    }

    public void aaq(Collection collection) {
        collection.addAll(this.ofg);
    }

    public void bbb(int n) {
        cbm cbm2 = this.bbc(n);
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionManagerServer", "forceDisconnect(): Could not find InteractingClient for nodeid " + n);
            return;
        }
        gkp gkp2 = (gkp)this.MessageDelegator.aap(4879, this.GUID, cbm2.och);
        this.MessageDelegator.abd(gkp2);
    }

    private cbm bbc(int n) {
        cbm cbm2 = null;
        int n2 = this.ofg.size();
        for (int i = 0; i < n2; ++i) {
            cbm2 = (cbm)this.ofg.get(i);
            if (cbm2.dcl != n) continue;
            return cbm2;
        }
        return null;
    }

    private cbm art(SFGUID sFGUID) {
        cbm cbm2 = null;
        int n = this.ofg.size();
        for (int i = 0; i < n; ++i) {
            cbm2 = (cbm)this.ofg.get(i);
            if (!cbm2.och.equals(sFGUID)) continue;
            return cbm2;
        }
        return null;
    }

    private void aaa(ftk ftk2) {
        if (ftk2.dcl <= 0) {
            nhv.aav(5, "SFInteractionManagerServer", "handleInteractionActivateMessage() ClientNodeID is invalid.");
            return;
        }
        cbm cbm2 = new cbm();
        cbm2.och = ftk2.aej();
        cbm2.oci = this.aad(this.GUID, ftk2.dcl, cbm2.och.getObjectSpaceGUID());
        cbm2.dcl = ftk2.dcl;
        this.ofg.add(cbm2);
        for (bzj bzj2 : this.nvd) {
            bzj2.aaa(cbm2);
        }
        SFGUID sFGUID = this.act(ftk2.dcl, cbm2.och.getObjectSpaceGUID());
        this.aaa(sFGUID, new SFGUID[]{this.GUID}, this.GUID);
    }

    private void aab(ftm ftm2) {
        if (!ftm2.leg()) {
            return;
        }
        String string = ftm2.lef();
        if (!string.equalsIgnoreCase(this.ofe)) {
            return;
        }
        ftn ftn2 = (ftn)this.MessageDelegator.aap(11791, this.GUID, ftm2.aej());
        ftn2.avl(ftm2.lef());
        bzj bzj2 = this.azo(4);
        if (bzj2 != null) {
            ftn2.bht(bzj2.getGUID());
        } else {
            nhv.aav(5, "SFInteractionManagerServer", "handleInteractionGlobalGUIDRequestMessage() This interaction does not have a quests. Name: " + this.ofe);
            ftn2.bht(net.boys);
        }
        ftn2.arq(this.fgd());
        this.MessageDelegator.abd(ftn2);
    }

    private void aaa(gko gko2) {
        cbm cbm2 = this.art(gko2.aej());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionManagerServer", "handlePlayerSessionEndMessage() Could not find interactingclient for sessionhandler " + String.valueOf(gko2.aej()));
            return;
        }
        for (bzj bzj2 : this.nvd) {
            bzj2.aab(cbm2);
        }
        this.ofg.remove(cbm2);
        SFGUID sFGUID = net.aal(net.bowd, cbm2.dcl, cbm2.och.getObjectSpaceGUID());
        this.aab(sFGUID, new SFGUID[]{this.GUID}, this.GUID);
    }

    private void bbd(int n) {
        String string = lqq.bfj(this.gct);
        if (this.fgd() == null) {
            nhv.aav(5, "SFInteractionManagerServer", "sendInteractionGlobalRegisterRequestMessage() PhysicalObjectGUID is null.");
        }
        fto fto2 = (fto)this.MessageDelegator.aap(11789, this.GUID, net.bpgl);
        fto2.ofe = string;
        fto2.aifc = n;
        fto2.nla = this.fgd();
        this.MessageDelegator.abd(fto2);
    }

    public void akv(int n, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFInteractionManagerServer", "refreshInteractionSubscriptionForClient() ClientNodeID is invalid: " + n);
            return;
        }
        SFGUID sFGUID = this.act(n, n2);
        this.aaa(sFGUID, new SFGUID[]{this.GUID}, this.GUID);
    }

    private void aaa(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (sFGUID2 != null);
        guw guw2 = (guw)this.MessageDelegator.aap(21762, this.GUID, net.boyz);
        guw2.eeq = sFGUID;
        guw2.ajev = sFGUIDArray;
        guw2.ees = sFGUID2;
        guw2.eex = false;
        this.MessageDelegator.abd(guw2);
    }

    private void aab(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (sFGUID2 != null);
        gvd gvd2 = (gvd)this.MessageDelegator.aap(21764, this.GUID, net.boyz);
        gvd2.eeq = sFGUID;
        gvd2.ajev = sFGUIDArray;
        gvd2.ajxu = sFGUID2;
        gvd2.eex = false;
        this.MessageDelegator.abd(gvd2);
    }

    private void bbe(int n) {
        hdy hdy2 = (hdy)this.MessageDelegator.aap(12039, this.GUID, net.boyy);
        hdy2.grt = n;
        this.MessageDelegator.abd(hdy2);
    }
}

