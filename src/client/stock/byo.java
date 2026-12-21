// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class byo
extends bvy {
    private foq nsw = null;
    private cux nsx = null;
    private SFGUID nsy = null;
    private SFGUID TargetObjectGUID = null;
    private SFGUID evk = null;

    public byo() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SUMMON_PLAYER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        this.nsw = (foq)foo2;
        this.nsx = (cux)this.apq(foo2.SourceObjectGUID);
        if (this.nsx == null) {
            nhv.aav(5, "SFSummonPlayerFO", "doFunction() SourceObject " + String.valueOf(foo2.SourceObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        if (SFDarkfallConfig.sah()) {
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, this.GUID);
            gdz2.dbz = this.nsx.bes().getGUID();
            this.MessageDelegator.abd(gdz2);
            return;
        }
        gdz gdz3 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz3.aai = this.nsw.ahwr;
        this.MessageDelegator.abd(gdz3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
                break;
            }
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(ffd ffd2) {
        if (this.evk == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleConfirmationResponse() TimerGUID is null.");
            return;
        }
        if (ffd2.ahcs == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleConfirmationResponse() ConfirmationRespose is null.");
            this.fdb();
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getRecallButtonType(n);
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    this.ffk();
                    break;
                }
                case Decline: {
                    break;
                }
                default: {
                    nhv.aav(5, "SFSummonPlayerFO", "handleConfirmationResponse() Invalid buttontype provided: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                    break;
                }
            }
        } else if (!(bpz2 instanceof bqb)) {
            nhv.aav(5, "SFSummonPlayerFO", "handleConfirmationResponse() Invalid response received: " + String.valueOf(bpz2));
        }
        this.fdb();
    }

    private void aab(gdw gdw2) {
        if (gdw2.nla == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleObjectInfoGUIDResponseMessage() PhysicalObjectGUID is null.");
            this.fdb();
            return;
        }
        if (gdw2.aiws == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleObjectInfoGUIDResponseMessage() ClientPhysicalObjectGUID is null.");
            this.fdb();
            return;
        }
        this.TargetObjectGUID = net.acu(gdw2.nla, this.nsx.hbg().axt());
        int n = gdw2.aiws.getNodeID();
        double d = this.MessageDelegator.fcs().TotalTime + 15.0;
        String string = "Would you like to be summoned by " + this.nsx.bes().awb();
        String[] stringArray = SFConfirmationDialogConstants.meh;
        bpy bpy2 = new bpy(this.GUID, d, string, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, n, this.nsy.getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(15.0);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.dbz == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleObjectInfoNameLookupMessage() PSOGUID is null.");
            this.fdb();
            return;
        }
        this.nsy = gdz2.dbz;
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, gdz2.dbz);
        gdv2.aiwq = 65;
        this.MessageDelegator.abd(gdv2);
    }

    private void aaa(hbn hbn2) {
        assert (this.evk == null);
        if (hbn2.evk == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            this.fdb();
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        assert (this.evk != null);
        if (hbt2.evk == null) {
            nhv.aav(5, "SFSummonPlayerFO", "handleTimerTimeoutMessage() TimerGUID is null.");
            this.fdb();
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            nhv.aav(5, "SFSummonPlayerFO", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            nhv.aav(5, "SFSummonPlayerFO", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(this.evk) + " Message.TimerGUID=" + String.valueOf(hbt2.evk));
            this.fdb();
            return;
        }
        this.evk = null;
        this.fdb();
    }

    private void ffk() {
        SFGUID sFGUID = this.nsx.hbg().ity();
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, sFGUID);
        grh2.SkillType = SFSkillConstants.vyb;
        grh2.ConfigType = 4;
        grh2.TargetObjectGUID = this.TargetObjectGUID;
        this.MessageDelegator.abd(grh2);
    }

    private void aao(double d) {
        assert (d > 0.0);
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void ags(SFGUID sFGUID) {
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }
}

