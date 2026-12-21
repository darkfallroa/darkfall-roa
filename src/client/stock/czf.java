// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class czf
extends czd
implements cgj {
    private bpw svr = null;
    private bsn svs = null;
    private ajv svt = null;
    private czg svu = null;
    private SFGUID svv = null;
    private SFGUID rex = null;
    private nip rle;

    public czf() {
        super(true);
    }

    public void aaa(ajv ajv2) {
        this.svt = ajv2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        cjw cjw2;
        super.doTick(sFGameTime);
        this.svs.abe(sFGameTime);
        if (this.svt.bfn() && this.svu == null && this.gdz().isReadyToRun()) {
            this.svv = net.acu(this.GUID, this.svt.asi().getNodeID());
            this.svu = new czg(this);
            this.svu.setGUID(this.MessageDelegator.kbu());
            if (this.svt.bfo() > 0.0f) {
                this.svu.ajr(this.svt.bfo());
            }
            if (this.svt.bfp() > 0.0f) {
                this.svu.setRadius(this.svt.bfp());
            }
            this.MessageDelegator.aaa(this.svu);
        }
        if (this.rle != null && this.gdz() != null && this.gdz() instanceof cjw && (cjw2 = (cjw)this.gdz()).gdi() != null) {
            cjw2.gdi().aad(this.rle);
        }
        this.rle = null;
    }

    @Override
    public final bsh gwl() {
        return this.svs;
    }

    @Override
    public void aaf(afu afu2) {
        if (this.svt == null) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleFloatAttributeBelowMin() WildlifeObject " + String.valueOf(this.GUID) + " does not have a sessionobject.");
            return;
        }
        if (afu2.getType() == 352) {
            if (!this.gwi()) {
                return;
            }
            this.hvl();
        } else {
            super.aaf(afu2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.svs = new bsn(this);
        this.svs.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.svs);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 16640: {
                if (this.svr == null) {
                    nhv.aav(5, "SFWildlifeObjectServer", "receiveMessage() CommandManager is null.");
                    return;
                }
                this.svr.aaa((fei)sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
                break;
            }
            case 20483: {
                this.aaa((gck)sFMessageBase);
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
        if (this.svr != null) {
            this.MessageDelegator.aoi(this.svr.getGUID());
        }
        this.MessageDelegator.aoi(this.svs.getGUID());
        if (this.svu != null) {
            this.svu.fdg();
            this.svu = null;
        }
    }

    @Override
    protected void aaa(ekz ekz2) {
        if (this.haw != 1) {
            return;
        }
        if (ekz2.afms) {
            this.bmg(ekz2.glg);
        } else {
            this.hvi();
        }
    }

    private void aaa(elo elo2) {
        this.bhq(elo2.jbr);
    }

    @Override
    protected void aab(eli eli2) {
        if (eli2.kor() == 13334) {
            this.aaa((elo)eli2);
            return;
        }
        SFGUID sFGUID = net.acu(this.GUID, this.svt.asi().getNodeID());
        eli2.aal(this.GUID);
        eli2.bfa(sFGUID);
        this.MessageDelegator.abd(eli2);
    }

    private void aaa(gck gck2) {
        cjw cjw2;
        if (gck2.pql == null) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.gdz() == null) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleMovementObjectMessage() MeshObject is null.");
            return;
        }
        this.aaf(gck2.pql);
        SFVector3 sFVector3 = gck2.pql.shh();
        nir nir2 = gck2.pql.shj();
        if (this.rle != null) {
            this.rle = null;
        }
        if (this.gdz() instanceof cjw && (cjw2 = (cjw)this.gdz()).gdi() != null) {
            this.rle = gck2.pql;
        }
        this.gdz().adp(sFVector3);
        this.gdz().aah(nir2);
    }

    private void aaa(hbn hbn2) {
        assert (this.rex == null);
        if (hbn2.evk == null) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleTimerCreateResponse() TimerGUID is null. LifeModeTimer could not be created.");
            this.hvk();
            return;
        }
        this.rex = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        SFGUID sFGUID = hbt2.evk;
        if (sFGUID == null) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!sFGUID.equals(this.rex)) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleTimerTimeoutMessage() TimerGUID is not equal to LifeModeTimerGUID.");
            nhv.aav(5, "SFWildlifeObjectServer", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(sFGUID) + " LifeModeTimerGUID=" + String.valueOf(this.rex));
            return;
        }
        this.rex = null;
        this.hvk();
    }

    private void hvk() {
        assert (this.haw == 3);
        this.bmf(4);
        this.svt.bfq();
    }

    private void hvl() {
        assert (this.haw == 1);
        assert (this.rex == null);
        bse bse2 = this.svs.exz();
        if (bse2 == null) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleWildlifeObjectDying() LastEventOccured is null.");
            nhv.aav(5, "SFWildlifeObjectServer", "handleWildlifeObjectDying() Either a bug or someone changed the health through a chatcommand.");
        } else if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            this.svs.aaa(5, bsc2);
        } else {
            this.svs.aab(5, bse2.hjk, bse2.hjl);
        }
        this.bmf(3);
        float f = 3.5f;
        if (f == 0.0f) {
            nhv.aav(5, "SFWildlifeObjectServer", "handleWildlifeObjectDying() DeathAnimationTimerLength is invalid.");
            this.hvk();
            return;
        }
        this.ajj(f);
        this.svt.bfs();
    }

    private void ajj(float f) {
        assert (this.qva);
        assert (f > 0.0f);
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = f;
        this.MessageDelegator.abd(hbm2);
    }

    public void aah(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (this.svv != null);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        elm elm2 = (elm)this.MessageDelegator.aap(13333, this.GUID, this.svv);
        elm2.afng = true;
        elm2.dho = sFGUID;
        elm2.Position = sFVector3;
        this.MessageDelegator.abd(elm2);
    }

    public void azb(SFGUID sFGUID) {
        assert (this.svv != null);
        assert (sFGUID != null);
        elm elm2 = (elm)this.MessageDelegator.aap(13333, this.GUID, this.svv);
        elm2.afng = false;
        elm2.dho = sFGUID;
        this.MessageDelegator.abd(elm2);
    }
}

