// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dew
extends cgf
implements cgj {
    public static final double vjz = 1.0;
    public static final int vka = 300;
    public static final boolean vkb = false;
    private static final boolean vkc = false;
    private double vkd = 0.0;
    private LinkedList vke = ner.rzo();
    private LinkedList vkf = ner.rzo();
    private int vkg = 0;
    private mhp vkh = null;
    private static final SFVector3 vki = new SFVector3(0.0, -1.0, 0.0);
    private static final float vkj = 2000.0f;
    private static final SFVector3 vkk = new SFVector3(-8765.266, 274.4287, -16253.518);
    private double rlf = 0.0;
    private final double vkl = 60.0;
    private int vkm = 0;
    private int vkn = 0;

    @Override
    public void initialize() {
        super.initialize();
        this.vkd = this.MessageDelegator.fcs().TotalTime;
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object2;
        if (this.MessageDelegator.kbw().kbk() != SFObject$States.RUNNING) {
            return;
        }
        while (!this.vkf.isEmpty() && !this.vke.isEmpty()) {
            object2 = (gop)this.vkf.pollFirst();
            nhv.aav(4, "SFTreasureMapManager", String.format("Processing stored request for GUID %s", ((SFMessageBase)object2).aej()));
            object = (SFVector3)this.vke.pollFirst();
            --this.vkg;
            this.aaa((gop)object2, (SFVector3)object);
        }
        if (sFGameTime.TotalTime - this.rlf > 60.0) {
            object2 = String.format("[PositionQueue size: %d; PositionQueueLength: %d][PendingRequests size: %d]", this.vke.size(), this.vkg, this.vkf.size());
            object = String.format("[Successful probings: %d/%d (%f%%)]", this.vkn, this.vkm, Float.valueOf(this.vkm > 0 ? 1.0f * (float)this.vkn / (float)this.vkm * 100.0f : -1.0f));
            String string = String.format("[Pending(probe)Request null: %s][LastProbeTime: %f; Delta: %f]", this.vkh == null ? "YES" : "NO", this.vkd, sFGameTime.TotalTime - this.vkd);
            nhv.aav(4, "SFTreasureMapManager", (String)object2);
            nhv.aav(4, "SFTreasureMapManager", (String)object);
            nhv.aav(4, "SFTreasureMapManager", string);
            this.rlf = this.MessageDelegator.fcs().TotalTime;
        }
        if (this.vkg < 300 && sFGameTime.TotalTime - this.vkd >= 1.0 && this.vkh == null) {
            this.igy();
        }
    }

    private SFVector3 gjx() {
        float f = SFDarkfallConfig.bpkk.x;
        float f2 = SFDarkfallConfig.bpkk.z;
        float f3 = nhd.lerp(-f, f, (float)Math.random());
        float f4 = nhd.lerp(-f2, f2, (float)Math.random());
        return new SFVector3(f3, 1000.0f, f4);
    }

    private void igy() {
        assert (this.vkh == null);
        ++this.vkm;
        this.vkd = this.MessageDelegator.fcs().TotalTime;
        SFVector3 sFVector3 = this.gjx();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(1);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(vki);
        mhp2.setLength(2000.0f);
        this.vkh = mhp2;
        this.MessageDelegator.aaa(mhp2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6165: {
                String string = String.format("Storing position request from GUID %s", sFMessageBase.aej());
                nhv.aav(4, "SFTreasureMapManager", string);
                this.vkf.add((gop)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        assert (this.vkh != null);
        this.vkh = null;
        if (mrn2.ResourceTypes == null || mrn2.ResourceTypes.length <= 0) {
            return;
        }
        if (mrn2.ResourceTypes.length != 1) {
            nhv.aav(5, "SFTreasureMapManager", "handleLineContainmentResponse(): Multiple hits, wtf?");
            return;
        }
        if (mrn2.ResourceTypes[0] == SFResourceConstants.ulk) {
            this.vke.add(mrn2.aghs[0]);
            ++this.vkg;
            ++this.vkn;
        }
    }

    private void aaa(gop gop2, SFVector3 sFVector3) {
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.getGUID(), gop2.aej());
        agj agj2 = new agj();
        agj2.aat(sFVector3);
        agj2.setType(10976);
        eof2.gqd = agj2;
        this.MessageDelegator.abc(eof2);
        String string = String.format("Sending position %s to map with GUID %s", sFVector3, gop2.aej());
        nhv.aav(4, "SFTreasureMapManager", string);
    }
}

