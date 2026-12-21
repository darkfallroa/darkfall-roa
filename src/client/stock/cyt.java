// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cyt
extends cgf {
    private static final SFListItemTree sto = SFGamelogicInfo.sby();
    private static final double stp = 4.0;
    private static final float stq = 40.0f;
    private static final float str = 40.0f;
    private static final float sts = 7.0f;
    private final cyg stt;
    private final List stu;
    private SFGUID rej = null;
    private SFGUID stv = null;
    private boolean stw = false;
    private List stx = ner.rzj();
    private Map sty = ner.rzk();
    private double stz = 0.0;

    public cyt(cyg cyg2) {
        this.stt = cyg2;
        this.stu = this.stt.hrh();
    }

    public void ace(SFGUID sFGUID, SFGUID sFGUID2) {
        this.stv = sFGUID;
        this.rej = sFGUID2;
        if (this.stu == null || this.stu.isEmpty()) {
            this.stt.aaa(false, this.rej, 0);
            this.reset();
            assert (false);
            return;
        }
        if (this.stt.gdz() == null) {
            this.stt.aaa(false, this.rej, 0);
            this.reset();
            return;
        }
        if (this.stt.gdz().gav() == null) {
            this.stt.aaa(false, this.rej, 0);
            this.reset();
            return;
        }
        if (this.stv == null) {
            this.stt.aaa(false, this.rej, 0);
            this.reset();
            return;
        }
        if (this.stt.htl() == null) {
            this.stt.aaa(false, this.rej, 0);
            this.reset();
            return;
        }
        SFGUID sFGUID3 = net.bmt(this.stt.htl());
        if (!this.stv.equals(sFGUID3)) {
            this.stt.aaa(false, this.rej, 0);
            this.reset();
            return;
        }
        if (this.stw) {
            this.stt.aaa(false, this.rej, 3);
            this.reset();
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (d < this.stz + 4.0) {
            this.stt.aaa(false, this.rej, 2);
            return;
        }
        this.stw = true;
        this.stz = d;
        int n = this.stt.hpn().cpv();
        this.stt.bhr(n);
        for (afk afk2 : this.stu) {
            SFVector3 sFVector3 = new SFVector3();
            nir nir2 = new nir();
            afk2.aaa(this.stt.gdz().gav(), this.stt.gdz().gax(), sFVector3, nir2);
            mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
            mhu2.afs = this.GUID;
            mhu2.bkqx = 0;
            mhu2.agbk = sFVector3;
            mhu2.SphereRadius = 40.0f;
            mhu2.nkn = true;
            mhu2.bkta = 10;
            mhu2.bktb = false;
            mhu2.ObjectType = 0;
            mhu2.bksb = true;
            this.MessageDelegator.aaa(mhu2);
            this.sty.put(mhu2.GUID, sFVector3);
        }
    }

    private void aaa(mrr mrr2) {
        SFVector3 sFVector3 = (SFVector3)this.sty.remove(mrr2.agm);
        if (sFVector3 == null) {
            assert (false) : "RequestGUID :" + String.valueOf(mrr2.agm);
            return;
        }
        SFGUID[] sFGUIDArray = mrr2.ajev;
        SFGUID[] sFGUIDArray2 = mrr2.bncs;
        int[] nArray = mrr2.ResourceTypes;
        SFVector3[] sFVector3Array = mrr2.aghs;
        if (sFGUIDArray != null && sFGUIDArray2 != null && nArray != null && sFVector3Array != null && sFGUIDArray.length == sFGUIDArray2.length && sFGUIDArray.length == nArray.length && sFGUIDArray.length == sFVector3Array.length && sFGUIDArray.length > 0) {
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                this.aaa(sFGUIDArray[i], sFGUIDArray2[i], sFVector3Array[i], nArray[i], sFVector3);
            }
        }
        if (this.sty.isEmpty()) {
            this.stt.aaa(true, this.rej, -1);
            this.reset();
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n, SFVector3 sFVector32) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        if (this.abz(sFGUID2, n)) {
            return;
        }
        if (this.stx.contains(sFGUID2)) {
            return;
        }
        this.stx.add(sFGUID2);
        this.aaa(sFGUID, sFGUID2, sFVector3, n, SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT, sFVector32);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, SFVector3 sFVector32) {
        assert (sFGUID2 != null);
        assert (sFSkillConstants$HitLocationTypes != null);
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = SFFunctionConstants.nia;
        fnp2.SourceObjectGUID = net.boys;
        fnp2.TargetObjectGUID = sFGUID2;
        fnp2.hjk = this.stt.htl();
        fnp2.hjl = SFResourceConstants.ucs;
        fnp2.hjm = SFSkillConstants.wgu;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = 40.0f;
        fnp2.Duration = 0.0;
        fnp2.ahui = 0.0f;
        fnp2.hjo = -1;
        fnp2.EffectType = bsb.mqd;
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = sFVector32 != null ? sFVector32 : sFVector3;
        fnp2.TargetResourceType = n;
        fnp2.aaa(sFSkillConstants$HitLocationTypes);
        this.MessageDelegator.abd(fnp2);
        if (sFVector32 != null && sFVector3 != null && SFResourceConstants.bqz(n)) {
            gqt gqt2 = (gqt)this.MessageDelegator.aap(4621, this.GUID, net.bpck);
            gqt2.aom = sFGUID2;
            gqt2.ajra = sFVector3;
            gqt2.Center = sFVector32;
            gqt2.xtt = 7.0f;
            gqt2.Radius = 40.0f;
            gqt2.hjk = this.stt.htl();
            this.MessageDelegator.abd(gqt2);
        }
    }

    private boolean abz(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        if (n <= 0) {
            nhv.aav(5, "SFTargetHarvesterBoat", "skipObject() Skipping object with invalid resourcetype.");
            return true;
        }
        if (!sto.adz(n, SFResourceConstants.ucs) && !sto.adz(n, SFResourceConstants.uco)) {
            return true;
        }
        if (sFGUID.equals(net.boys)) {
            return false;
        }
        return SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(sFGUID.getNodeID());
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        int n = sFResponseBase.roa();
        switch (n) {
            case 4867: {
                this.aaa((mrr)sFResponseBase);
                break;
            }
        }
    }

    @Override
    public void reset() {
        this.stv = null;
        this.rej = null;
        this.stw = false;
        this.stx.clear();
        this.sty.clear();
    }

    public final boolean huz() {
        return this.stw;
    }
}

