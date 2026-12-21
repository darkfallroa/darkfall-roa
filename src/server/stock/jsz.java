// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class jsz
extends esw
implements lct {
    private Map jPS = kvs.cgz();
    private Set jPT = kvs.cgA();
    private Set jPU = kvs.cgA();
    private Set jPV = kvs.cgA();
    private Map jPW = kvs.cgz();
    private gay jPX = null;
    private dll iL = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        eme eme2;
        dsy dsy2;
        String string;
        czk czk2;
        Iterator iterator;
        if (!hip.icS) {
            return;
        }
        if (!this.jPT.isEmpty()) {
            iterator = this.jPT.iterator();
            while (iterator.hasNext()) {
                czk2 = (dru)iterator.next();
                if (czk2 == null || czk2.bu() == null || czk2.bu().Js() == null) continue;
                iterator.remove();
                string = "";
                dsy2 = czk2.baY().js(1328);
                if (dsy2 != null && dsy2 instanceof eme) {
                    eme2 = (eme)dsy2;
                    string = eme2.getStringValue();
                }
                this.a(czk2.getGUID(), czk2.bu().getPosition(), lft.lbZ, string);
            }
        }
        if (!this.jPU.isEmpty()) {
            iterator = this.jPU.iterator();
            while (iterator.hasNext()) {
                czk2 = (ae)iterator.next();
                if (czk2 == null || czk2.bu() == null || czk2.bu().Js() == null) continue;
                iterator.remove();
                string = "";
                dsy2 = czk2.baY().js(1328);
                if (dsy2 != null && dsy2 instanceof eme) {
                    eme2 = (eme)dsy2;
                    string = eme2.getStringValue();
                }
                this.a(czk2.getGUID(), czk2.bu().getPosition(), lft.lbY, string);
            }
        }
    }

    public void a(gay gay2) {
        this.jPX = gay2;
    }

    public dll dy() {
        return this.iL;
    }

    public void a(dll dll2) {
        this.iL = dll2;
        this.jPX.a(this.iL);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.jPX = new gay();
            this.jPX.setGUID(bvd.cXl);
            this.MessageDelegator.a(this.jPX);
            this.Initialized = true;
        }
    }

    public void a(czk czk2) {
        assert (czk2 != null);
        switch (czk2.getObjectType()) {
            case 101: {
                this.a((dru)czk2);
                break;
            }
            case 100: {
                this.jPX.a((kyt)czk2);
                break;
            }
            case 102: {
                this.a((ae)czk2);
                break;
            }
            case 139: {
                break;
            }
            default: {
                dkh.c(5, "SFBindStoneManagement", "notifyBindStoneCreated() Invalid bindstone provided: '" + kiv.hC(czk2.getObjectType()) + "'");
                return;
            }
        }
    }

    public void b(czk czk2) {
        this.r(czk2.getObjectType(), czk2.getGUID());
    }

    public void r(int n2, SFGUID sFGUID) {
        assert (sFGUID != null);
        switch (n2) {
            case 101: {
                this.lq(sFGUID);
                break;
            }
            case 100: {
                this.jPX.hE(sFGUID);
                break;
            }
            case 102: {
                this.lr(sFGUID);
                break;
            }
            case 139: {
                break;
            }
            default: {
                dkh.c(5, "SFBindStoneManagement", "notifyBindStoneRemoved() Invalid bindstone provided: '" + kiv.hC(n2) + "'");
                return;
            }
        }
    }

    private void a(dru dru2) {
        assert (dru2 != null);
        lgi lgi2 = (lgi)this.jPS.get(dru2.getGUID());
        if (lgi2 != null) {
            dkh.c(5, "SFBindStoneManagement", "handleChaosStoneCreated() ChaosStoneInfo for chaosstone " + dru2.getGUID() + " already exists.");
            return;
        }
        lgi2 = new lgi();
        lgi2.lio = dru2;
        this.jPS.put(lgi2.lio.getGUID(), lgi2);
        this.jPT.add(dru2);
    }

    private void a(ae ae2) {
        assert (ae2 != null);
        lwy lwy2 = (lwy)this.jPW.get(ae2.getGUID());
        if (lwy2 != null) {
            dkh.c(5, "SFBindStoneManagement", "handleGreaterStoneCreated() GreaterStoneInfo for greaterstone " + ae2.getGUID() + " already exists.");
            return;
        }
        lwy2 = new lwy();
        lwy2.lAb = ae2;
        this.jPW.put(lwy2.lAb.getGUID(), lwy2);
        this.jPU.add(ae2);
    }

    private void lq(SFGUID sFGUID) {
        assert (sFGUID != null);
        lgi lgi2 = (lgi)this.jPS.remove(sFGUID);
        if (lgi2 == null) {
            dkh.c(5, "SFBindStoneManagement", "handleChaosStoneRemoved() Could not find chaosstoneinfo for chaosstone " + sFGUID);
            return;
        }
        this.jPT.remove(lgi2.lio);
        if (lgi2.lio != null && this.jPV.contains(lgi2.lio.getGUID())) {
            this.cj(lgi2.lio.getGUID());
        }
    }

    private void lr(SFGUID sFGUID) {
        assert (sFGUID != null);
        lwy lwy2 = (lwy)this.jPW.remove(sFGUID);
        if (lwy2 == null) {
            dkh.c(5, "SFBindStoneManagement", "handleGreaterStoneRemoved() Could not find greaterstoneinfo for greaterstone " + sFGUID);
            return;
        }
        this.jPU.remove(lwy2.lAb);
        if (lwy2.lAb != null && this.jPV.contains(lwy2.lAb.getGUID())) {
            this.cj(lwy2.lAb.getGUID());
        }
        dkh.c(0, "SFBindStoneManagement", "handleGreaterStoneRemoved() Removed " + lwy2);
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, int n2, String string) {
        if (this.jPV.contains(sFGUID)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID;
        jly2.Ou = new lns(string);
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = n2;
        jly2.egB = sFVector3;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
        this.jPV.add(sFGUID);
    }

    private void cj(SFGUID sFGUID) {
        if (!this.jPV.contains(sFGUID)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID;
        this.MessageDelegator.w(jly2);
        this.jPV.remove(sFGUID);
    }
}

