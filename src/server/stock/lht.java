// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lht
extends kqe
implements lct {
    private int lf = 0;
    private boolean hsc = false;
    private SFGUID ljF = null;
    private SFGUID aI = null;
    private double ljG = 0.0;
    private SFMessageBase ljH;

    public int asv() {
        return this.lf;
    }

    public void ac(int n2) {
        this.lf = n2;
    }

    public boolean aOg() {
        return this.hsc;
    }

    public void mG(SFGUID sFGUID) {
        this.ljF = sFGUID;
        assert (this.ljF != null);
        this.clM();
    }

    public SFGUID clK() {
        return this.aI;
    }

    public void mH(SFGUID sFGUID) {
        this.aI = sFGUID;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.hsc) {
            this.cd(sFGameTime.TotalTime);
        }
    }

    public SFGUID mI(SFGUID sFGUID) {
        if (this.lf == 0) {
            dkh.c(5, "SFInteractionManagerClient", "getServerGUID() ServerNodeID is 0.");
            assert (false);
            return null;
        }
        return bvd.i(sFGUID, this.lf);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hsc = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                this.a((brv)sFMessageBase);
                break;
            }
            case 11779: {
                this.a((cfx)sFMessageBase);
                break;
            }
            case 4878: {
                this.c((ixw)sFMessageBase);
                break;
            }
            case 11804: {
                this.a((eqp)sFMessageBase);
                break;
            }
            case 2305: {
                sFMessageBase.hD(bvd.cXO);
                this.MessageDelegator.w(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.ljF != null) {
            this.clN();
            this.bfB();
        }
    }

    @Override
    protected void b(ffc ffc2) {
        switch (ffc2.aOe()) {
            case 1: {
                break;
            }
            case 2: {
                break;
            }
            case 4: {
                break;
            }
            case 8: {
                break;
            }
            case 16: {
                break;
            }
            case 32: {
                break;
            }
            case 64: {
                break;
            }
            case 128: {
                if (this.ljH == null) break;
                ffc2.receiveMessage(this.ljH);
                this.ljH = null;
                break;
            }
            default: {
                dkh.c(5, "SFInteractionManagerClient", "handleInteractionLogicAdded() InteractionLogic added has unknown type: " + ffc2.aOe());
                return;
            }
        }
    }

    public boolean clL() {
        lnx lnx2 = (lnx)this.HJ(128);
        return lnx2 == null || lnx2.cnN();
    }

    private void clM() {
        ffc ffc2;
        ebh ebh2 = (ebh)this.MessageDelegator.a(11778, this.GUID, bvd.cXH);
        if (this.kGz != null) {
            ebh2.aNO = this.kGz.getGUID();
        }
        if ((this.dTj & 1) > 0) {
            ffc2 = this.HJ(1);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionBuyFromPlayerLogic was not found.");
            } else if (this.aI == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() DynamicContainerGUID is null.");
            } else {
                ebh2.fdj = ffc2.getGUID();
                ebh2.aI = this.aI;
            }
        }
        if ((this.dTj & 4) > 0) {
            ffc2 = this.HJ(4);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionQuestLogic was not found.");
            } else {
                ebh2.eIY = ffc2.getGUID();
            }
        }
        if ((this.dTj & 2) > 0) {
            ffc2 = this.HJ(2);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionSellToPlayerLogic was not found.");
            } else {
                ebh2.fdk = ffc2.getGUID();
            }
        }
        if ((this.dTj & 8) > 0) {
            ffc2 = this.HJ(8);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionTrainingLogic was not found.");
            } else {
                ebh2.eIX = ffc2.getGUID();
            }
        }
        if ((this.dTj & 0x10) > 0) {
            ffc2 = this.HJ(16);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionChangeWeaponLogic was not found.");
            } else {
                ebh2.eIZ = ffc2.getGUID();
            }
        }
        if ((this.dTj & 0x20) > 0) {
            ffc2 = this.HJ(32);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionSkillExtensionLogic was not found.");
            } else {
                ebh2.eJa = ffc2.getGUID();
            }
        }
        if ((this.dTj & 0x40) > 0) {
            ffc2 = this.HJ(64);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionBarberLogic was not found.");
            } else {
                ebh2.eJb = ffc2.getGUID();
            }
        }
        if ((this.dTj & 0x80) > 0) {
            ffc2 = this.HJ(128);
            if (ffc2 == null) {
                dkh.c(5, "SFInteractionManagerClient", "activateGUI() InteractionOwnedVendorLogic was not found.");
            } else {
                ebh2.eJc = ffc2.getGUID();
                ebh2.fdl = ((lnx)ffc2).cnM();
            }
        }
        this.MessageDelegator.w(ebh2);
    }

    private void cd(double d2) {
        assert (!this.hsc);
        int n2 = this.clO();
        if (n2 <= 0) {
            dkh.c(5, "SFInteractionManagerClient", "checkSetupCompleted() NumberOfInteractionLogics = " + n2 + ". Must be more than Zero! IM SFFile = " + this.ObjectDescriptionFilename);
            return;
        }
        if (this.kGA.size() != n2) {
            if (this.ljG == 0.0) {
                this.ljG = d2 + 2.0;
            } else if (d2 >= this.ljG) {
                dkh.c(5, "SFInteractionManagerClient", "checkSetupCompleted() Missing some interactionlogics.");
                dkh.c(5, "SFInteractionManagerClient", "checkSetupCompleted() Expected " + n2 + " but have " + this.kGA.size() + " IM SFFile=" + this.ObjectDescriptionFilename);
                this.ljG = d2 + 2.0;
            }
            this.hsc = false;
            return;
        }
        ffc ffc2 = null;
        int n3 = this.kGA.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ffc2 = (ffc)this.kGA.get(i2);
            if (ffc2.aOg()) continue;
            this.hsc = false;
            return;
        }
        if (this.kGz == null) {
            this.hsc = false;
            return;
        }
        this.Active = false;
        this.hsc = true;
        this.cei();
    }

    private void clN() {
        kfg kfg2 = (kfg)this.MessageDelegator.a(11780, this.GUID, bvd.cXH);
        this.MessageDelegator.w(kfg2);
    }

    private int clO() {
        int n2 = 0;
        int n3 = 1;
        for (int i2 = 0; i2 < 31; ++i2) {
            if ((n3 & this.dTj) == n3) {
                ++n2;
            }
            n3 <<= 1;
        }
        return n2;
    }

    private void a(eqp eqp2) {
        ffc ffc2 = this.HJ(128);
        if (ffc2 != null) {
            ffc2.receiveMessage(eqp2);
        } else {
            this.ljH = eqp2;
        }
    }

    private void a(cfx cfx2) {
        if (this.ljF == null) {
            dkh.c(5, "SFInteractionManagerClient", "handleInteractionGuiDeactivateRequest() VendorSessionHandlerClientGUID is null.");
            return;
        }
        this.bfB();
    }

    private void c(ixw ixw2) {
        if (!ixw2.cC().equals(this.ljF)) {
            dkh.c(5, "SFInteractionManagerClient", "handlePlayerSessionEndMessage() Message is not from vendor sessionhandler.");
            return;
        }
        this.clN();
        this.Active = false;
        this.hsc = false;
        this.ljF = null;
    }

    private void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.qA(((kyx)enm2).Value);
                break;
            }
            case 2: {
                this.fE(((fmq)enm2).ake);
                break;
            }
            case 3: {
                this.ac(((kyx)enm2).Value);
                break;
            }
            default: {
                dkh.c(5, "SFInteractionManagerClient", "handlePropertyUpdate() Invalid propertyID provided: " + enm2.tj);
                return;
            }
        }
    }

    private void a(brv brv2) {
        enm[] enmArray = brv2.Li;
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (enmArray[i2] == null) {
                dkh.c(5, "SFInteractionManagerClient", "handleSubscriptionEventSystemMessage() PropertyUpdate " + i2 + " is null for object " + this.GUID);
                continue;
            }
            this.b(enmArray[i2]);
        }
    }

    private void bfB() {
        assert (this.ljF != null);
        ady ady2 = (ady)this.MessageDelegator.a(4879, this.GUID, this.ljF);
        this.MessageDelegator.w(ady2);
    }
}

