// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cad
extends bzr
implements cgj {
    private int adp = 0;
    private boolean nwh = false;
    private SFGUID nwi = null;
    private SFGUID nwj = null;
    private double nwk = 0.0;
    private SFMessageBase nwl;

    public int fgo() {
        return this.adp;
    }

    public void amh(int n) {
        this.adp = n;
    }

    public boolean ffv() {
        return this.nwh;
    }

    public void aqj(SFGUID sFGUID) {
        this.nwi = sFGUID;
        assert (this.nwi != null);
        this.fgr();
    }

    public SFGUID fgp() {
        return this.nwj;
    }

    public void aqk(SFGUID sFGUID) {
        this.nwj = sFGUID;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.nwh) {
            this.adt(sFGameTime.TotalTime);
        }
    }

    public SFGUID aql(SFGUID sFGUID) {
        if (this.adp == 0) {
            nhv.aav(5, "SFInteractionManagerClient", "getServerGUID() ServerNodeID is 0.");
            assert (false);
            return null;
        }
        return net.acu(sFGUID, this.adp);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.nwh = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                this.aab((gze)sFMessageBase);
                break;
            }
            case 11779: {
                this.aaa((ftq)sFMessageBase);
                break;
            }
            case 4878: {
                this.aaa((gko)sFMessageBase);
                break;
            }
            case 11804: {
                this.aaa((ftw)sFMessageBase);
                break;
            }
            case 2305: {
                sFMessageBase.bfa(net.bpdb);
                this.MessageDelegator.abd(sFMessageBase);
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
        if (this.nwi != null) {
            this.fgs();
            this.fgu();
        }
    }

    @Override
    protected void aad(bzj bzj2) {
        switch (bzj2.fft()) {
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
            case 256: {
                break;
            }
            case 128: {
                if (this.nwl == null) break;
                bzj2.receiveMessage(this.nwl);
                this.nwl = null;
                break;
            }
            default: {
                nhv.aav(5, "SFInteractionManagerClient", "handleInteractionLogicAdded() InteractionLogic added has unknown type: " + bzj2.fft());
                return;
            }
        }
    }

    public boolean fgq() {
        bzx bzx2 = (bzx)this.azo(128);
        return bzx2 == null || bzx2.fgn();
    }

    private void fgr() {
        bzj bzj2;
        ftl ftl2 = (ftl)this.MessageDelegator.aap(11778, this.GUID, net.bpct);
        ftl2.cquj = null;
        if (this.nvc != null) {
            ftl2.odg = this.nvc.getGUID();
        }
        if ((this.grt & 1) > 0) {
            bzj2 = this.azo(1);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionBuyFromPlayerLogic was not found.");
            } else if (this.nwj == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() DynamicContainerGUID is null.");
            } else {
                ftl2.aieq = bzj2.getGUID();
                ftl2.nwj = this.nwj;
            }
        }
        if ((this.grt & 4) > 0) {
            bzj2 = this.azo(4);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionQuestLogic was not found.");
            } else {
                ftl2.aies = bzj2.getGUID();
            }
        }
        if ((this.grt & 2) > 0) {
            bzj2 = this.azo(2);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionSellToPlayerLogic was not found.");
            } else {
                ftl2.aier = bzj2.getGUID();
            }
        }
        if ((this.grt & 8) > 0) {
            bzj2 = this.azo(8);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionTrainingLogic was not found.");
            } else {
                ftl2.aiet = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x10) > 0) {
            bzj2 = this.azo(16);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionChangeWeaponLogic was not found.");
            } else {
                ftl2.aieu = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x20) > 0) {
            bzj2 = this.azo(32);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionSkillExtensionLogic was not found.");
            } else {
                ftl2.aiev = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x40) > 0) {
            bzj2 = this.azo(64);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionBarberLogic was not found.");
            } else {
                ftl2.aiew = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x100) > 0) {
            bzj2 = this.azo(256);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionRepairLogic was not found.");
            } else {
                ftl2.cjrt = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x200) > 0) {
            bzj2 = this.azo(512);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionSlayerBoardLogic was not found.");
            } else {
                ftl2.cqui = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x400) > 0) {
            bzj2 = this.azo(1024);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionMasteryTrialsLogic was not found - Aero's Trials tab will not show.");
            } else {
                ftl2.cquj = bzj2.getGUID();
            }
        }
        if ((this.grt & 0x80) > 0) {
            bzj2 = this.azo(128);
            if (bzj2 == null) {
                nhv.aav(5, "SFInteractionManagerClient", "activateGUI() InteractionOwnedVendorLogic was not found.");
            } else {
                ftl2.aiex = bzj2.getGUID();
                ftl2.aiey = ((bzx)bzj2).fgm();
            }
        }
        this.MessageDelegator.abd(ftl2);
    }

    private void adt(double d) {
        assert (!this.nwh);
        int n = this.fgt();
        if (n <= 0) {
            nhv.aav(5, "SFInteractionManagerClient", "checkSetupCompleted() NumberOfInteractionLogics = " + n + ". Must be more than Zero! IM SFFile = " + this.ObjectDescriptionFilename);
            return;
        }
        if (this.nvd.size() != n) {
            if (this.nwk == 0.0) {
                this.nwk = d + 2.0;
            } else if (d >= this.nwk) {
                nhv.aav(5, "SFInteractionManagerClient", "checkSetupCompleted() Missing some interactionlogics.");
                nhv.aav(5, "SFInteractionManagerClient", "checkSetupCompleted() Expected " + n + " but have " + this.nvd.size() + " IM SFFile=" + this.ObjectDescriptionFilename);
                this.nwk = d + 2.0;
            }
            this.nwh = false;
            return;
        }
        bzj bzj2 = null;
        int n2 = this.nvd.size();
        for (int i = 0; i < n2; ++i) {
            bzj2 = (bzj)this.nvd.get(i);
            if (bzj2.ffv()) continue;
            this.nwh = false;
            return;
        }
        if (this.nvc == null) {
            this.nwh = false;
            return;
        }
        this.Active = false;
        this.nwh = true;
        this.fgi();
    }

    private void fgs() {
        ftp ftp2 = (ftp)this.MessageDelegator.aap(11780, this.GUID, net.bpct);
        this.MessageDelegator.abd(ftp2);
    }

    private int fgt() {
        int n = 0;
        int n2 = 1;
        int n3 = this.grt;
        for (int i = 0; i < 31; ++i) {
            if ((n2 & n3) == n2) {
                ++n;
            }
            n2 <<= 1;
        }
        return n;
    }

    private void aaa(ftw ftw2) {
        bzj bzj2 = this.azo(128);
        if (bzj2 != null) {
            bzj2.receiveMessage(ftw2);
        } else {
            this.nwl = ftw2;
        }
    }

    private void aaa(ftq ftq2) {
        if (this.nwi == null) {
            nhv.aav(5, "SFInteractionManagerClient", "handleInteractionGuiDeactivateRequest() VendorSessionHandlerClientGUID is null.");
            return;
        }
        this.fgu();
    }

    private void aaa(gko gko2) {
        if (!gko2.aej().equals(this.nwi)) {
            nhv.aav(5, "SFInteractionManagerClient", "handlePlayerSessionEndMessage() Message is not from vendor sessionhandler.");
            return;
        }
        this.fgs();
        this.Active = false;
        this.nwh = false;
        this.nwi = null;
    }

    private void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.azn(((asn)asq2).Value);
                break;
            }
            case 2: {
                this.agz(((ask)asq2).cxp);
                break;
            }
            case 3: {
                this.amh(((asn)asq2).Value);
                break;
            }
            default: {
                nhv.aav(5, "SFInteractionManagerClient", "handlePropertyUpdate() Invalid propertyID provided: " + asq2.dhv);
                return;
            }
        }
    }

    private void aab(gze gze2) {
        asq[] asqArray = gze2.ajzz;
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] == null) {
                nhv.aav(5, "SFInteractionManagerClient", "handleSubscriptionEventSystemMessage() PropertyUpdate " + i + " is null for object " + String.valueOf(this.GUID));
                continue;
            }
            this.aaa(asqArray[i]);
        }
    }

    private void fgu() {
        assert (this.nwi != null);
        gkp gkp2 = (gkp)this.MessageDelegator.aap(4879, this.GUID, this.nwi);
        this.MessageDelegator.abd(gkp2);
    }
}

