












import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dcg
extends epa {
    private jrk enX = null;
    private SFVector3 HL = null;
    private SFGUID acH = null;
    private SFGUID mu = null;

    public dcg() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.CREATURE_SPAWNER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9237) {
            this.aAC();
            return;
        }
        this.enX = (jrk)ayz2;
        if (this.enX.ResourceType <= 0) {
            this.aAC();
            return;
        }
        if (!ResourceTree.isDescendant(this.enX.ResourceType, lft.kYb)) {
            this.aAC();
            return;
        }

        String refused = DfGmSpawn.requesterProblem(ayz2);
        if (refused != null) {
            dkh.c(4, "SFCreatureSpawner", "[GM-SPAWN] REFUSED '" + this.enX.DisplayName + "': " + refused);
            try { dfhost.HostBridge.hostLog("gm-spawn: REFUSED '" + this.enX.DisplayName + "': " + refused); } catch (Throwable t) { }
            this.aAC();
            return;
        }
        this.HL = this.enX.HL == null ? this.fh(ayz2.SourceObjectGUID) : this.enX.HL;

        int aiNode = gmSpawnNode();
        if (aiNode > 0) {
            if (this.HL == null) {
                dkh.c(5, "SFCreatureSpawner", "[GM-SPAWN] no position for " + this.enX.DisplayName + " (source " + ayz2.SourceObjectGUID + " unknown here); not forwarded");
                this.aAC();
                return;
            }
            this.forwardToAiNode(aiNode);
            this.aAC();
            return;
        }
        this.aor();
    }


    private static int gmSpawnNode() {
        try {
            if (!hip.bqB()) {
                return Integer.getInteger("dfhost.gmSpawnNode", 0).intValue();
            }
            return Integer.getInteger("dfhost.gmSpawnNode", 400).intValue();
        }
        catch (Throwable throwable) {
            return 0;
        }
    }







    private void forwardToAiNode(int aiNode) {
        SFGUID sFGUID = bvd.f(bvd.cUM, aiNode, bvd.cUM.getObjectSpaceGUID());
        cvq cvq2 = (cvq)this.MessageDelegator.a(11015, this.GUID, sFGUID);
        cvq2.ecV = false;
        cvq2.dD = this.GUID;
        cvq2.ecW = this.enX.ResourceType;
        cvq2.rH = this.enX.DisplayName;
        cvq2.ecX = this.HL.createCopy();
        cvq2.ecY = new jei();
        DfGmSpawn.stamp(cvq2);
        this.MessageDelegator.w(cvq2);
        dkh.c(4, "SFCreatureSpawner", "[GM-SPAWN] forwarded '" + this.enX.DisplayName + "' (type " + this.enX.ResourceType + ") at " + this.HL + " to AI node " + sFGUID + " (requested by " + this.enX.SourceObjectGUID + ")");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13315: {
                this.a((cvy)sFMessageBase);
                break;
            }
            case 2305: {
                this.a((heu)sFMessageBase);
                break;
            }
            case 11017: {
                this.a((fwh)sFMessageBase);
                break;
            }
            case 11019: {
                this.a((bth)sFMessageBase);
                break;
            }
            case 11027: {
                this.a((dfu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFVector3 fh(SFGUID sFGUID) {
        assert (sFGUID != null);
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(sFGUID);
        if (kof2 == null) {
            return null;
        }
        return ((drx)kof2).bu().getPosition();
    }

    private void a(cvy cvy2) {
        this.aAC();
    }

    private void a(heu heu2) {
    }

    private void a(fwh fwh2) {
        if (!fwh2.aEY) {
            this.aAC();
            return;
        }
        this.acH = fwh2.acH;
        this.gr(this.enX.DisplayName);
    }

    private void a(dfu dfu2) {
        assert (this.acH.equals(dfu2.cC()));
        this.mu = dfu2.epV;
        this.aoq();
    }

    private void a(bth bth2) {
        if (!bth2.cPP) {
            this.aAC();
            return;
        }
        this.aop();
    }

    private void gr(String string) {
        assert (this.HL != null);
        assert (this.acH != null);
        cvq cvq2 = (cvq)this.MessageDelegator.a(11015, this.GUID, this.acH);
        cvq2.ecV = false;
        cvq2.dD = this.GUID;
        cvq2.ecW = this.enX.ResourceType;
        cvq2.rH = string;
        cvq2.ecX = this.HL;
        cvq2.ecY = new jei();
        this.MessageDelegator.w(cvq2);
    }

    private void aop() {
        assert (this.acH == null);
        hkb hkb2 = (hkb)this.MessageDelegator.a(11016, this.GUID, bvd.cVX);
        hkb2.inn = 1;
        hkb2.ino = this.GUID;
        hkb2.dD = this.GUID;
        this.MessageDelegator.w(hkb2);
    }

    private void aoq() {
        assert (this.acH != null);
        ffx ffx2 = (ffx)this.MessageDelegator.a(11028, this.GUID, this.acH);
        this.MessageDelegator.w(ffx2);
    }

    private void aor() {
        sp sp2 = (sp)this.MessageDelegator.a(11018, this.GUID, bvd.cWm);
        sp2.mv = this.GUID;
        sp2.Ob = true;
        this.MessageDelegator.d(sp2);
    }

    private void v(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        ine ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, bvd.cWm);
        ine2.RV = 4;
        ine2.mv = sFGUID;
        ine2.cKV = sFGUID2;
        this.MessageDelegator.w(ine2);
    }
}
