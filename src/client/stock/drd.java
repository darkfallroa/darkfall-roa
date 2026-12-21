// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class drd
extends dqy
implements cgi {
    private drc ywt;
    private dra ywu;
    private dre ywv;
    private static final int yww = 1;
    private static final int ywx = 2;
    private static final int ywy = 3;
    private static final int ywz = 4;
    private static final int yxa = 5;
    private SFVector3 yxb = new SFVector3();
    private SFVector3 yxc = new SFVector3();
    private nir yxd = new nir();
    private nir yxe = new nir();
    cvk yxf = null;
    cvk yxg = null;
    cvk yxh = null;
    cvk yxi = null;
    cvk yxj = null;
    private double yxk = 0.0;
    private double yxl = 0.0;
    private double yxm = 0.0;
    private int yxn = 0;

    @Override
    public void initialize() {
        super.initialize();
    }

    public boolean bii() {
        return this.yxl > 0.0;
    }

    public boolean jls() {
        return this.yxn + this.ywv.jmj() <= this.ywv.jmi();
    }

    public boolean cdj(int n) {
        if (this.yxn + n > this.ywv.jmi()) {
            return false;
        }
        this.yxn += n;
        return true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.ywu == null) {
            return;
        }
        if (this.yxm > 0.0) {
            this.yxm -= sFGameTime.FrameTime;
            if (this.yxm <= 0.0) {
                this.jlu();
            }
        } else {
            assert (this.yxl > 0.0);
            this.yxl -= sFGameTime.FrameTime;
            if (this.yxl <= 0.0) {
                this.jlv();
            }
        }
    }

    public void jlt() {
        if (this.yxj == null) {
            return;
        }
        assert (this.yxj.gdz() != null);
        if (this.yxj.gdz() == null) {
            return;
        }
        if (this.bii()) {
            this.yxj.gdz().ado(this.yxb);
            this.yxj.gdz().aag(this.yxd);
            this.yxj.gdz().gbk();
        } else {
            this.yxj.gdz().ado(this.yxc);
            this.yxj.gdz().aag(this.yxe);
            this.yxj.gdz().gbk();
        }
    }

    private void jlu() {
        this.yxm = 0.0;
        this.yxn = 0;
        this.yxl = this.ywv.jmn();
        if (SFDarkfallConfig.cxif) {
            this.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_OPENED_GLOBAL, this.ywv.jme());
        }
        this.jlt();
    }

    private void jlv() {
        this.yxl = 0.0;
        this.yxm = this.ywv.jmo();
        this.aen(this.yxm);
        if (SFDarkfallConfig.cxif) {
            this.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_CLOSED_TIMER_GLOBAL, this.ywv.jme());
        }
        this.jlt();
    }

    private void jlw() {
        this.yxl = 0.0;
        this.yxm = this.ywv.jmo();
        this.aen(this.yxm);
        if (SFDarkfallConfig.cxif) {
            this.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_CLOSED_EMPTY_GLOBAL, this.ywv.jme());
        }
        this.jlt();
    }

    private void aen(double d) {
        assert (this.yxf != null);
        if (this.yxf == null) {
            return;
        }
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = this.yxf.gdz().gav();
        gwk2.Duration = d;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 0;
        gwk2.pjv = this.getGUID();
        gwk2.DisplayName = this.ywu.jlr();
        gwk2.ResourceType = SFResourceConstants.upx;
        this.MessageDelegator.abd(gwk2);
    }

    public double jlx() {
        if (this.yxm > 0.0) {
            return this.yxm;
        }
        return 0.0;
    }

    public void aaa(dra dra2) {
        this.ywu = dra2;
        assert (dra2.jlm());
        assert (dra2.jlk());
        this.ywv = (dre)SFGamelogicInfo.ser().get(dra2.jlr());
        assert (this.ywv != null);
        this.ywv.jmc();
        this.yxm = nhd.aah(this.ywv.jmp(), this.ywv.jmo(), Math.random());
        if (this.yxm < this.ywv.jmp()) {
            this.yxm = this.ywv.jmp();
        }
        this.yxl = 0.0;
        dqz dqz2 = this.ywu.jlh();
        assert (dqz2 != null);
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.Position = dqz2.jlf();
        fpa2.Rotation = dqz2.jlg();
        fpa2.ResourceType = dqz2.jle();
        fpa2.afsg = true;
        fpa2.bhj(this.getGUID());
        fpa2.blt(1);
        this.MessageDelegator.abd(fpa2);
        dqz2 = this.ywu.jlj();
        assert (dqz2 != null);
        fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.Position = dqz2.jlf();
        fpa2.Rotation = dqz2.jlg();
        fpa2.ResourceType = dqz2.jle();
        fpa2.afsg = true;
        fpa2.bhj(this.getGUID());
        fpa2.blt(2);
        this.MessageDelegator.abd(fpa2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aaa((fpb)sFMessageBase);
                break;
            }
            case 25607: {
                this.aaa((hcc)sFMessageBase);
                break;
            }
            case 25609: {
                this.aaa((hcg)sFMessageBase);
                break;
            }
            case 25612: {
                this.aab((hcl)sFMessageBase);
                break;
            }
            case 25610: {
                this.aaa((hcj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fpb fpb2) {
        assert (fpb2.ahxc != null);
        assert (fpb2.ahxd != null);
        cvk cvk2 = fpb2.ahxd;
        this.MessageDelegator.aaa(cvk2);
        cvk2.aab(this);
        switch (fpb2.hqo()) {
            case 1: {
                this.yxf = cvk2;
                this.aen(this.yxm);
                this.aaa(cvk2, 3);
                this.aad(cvk2);
                break;
            }
            case 2: {
                this.yxg = cvk2;
                this.aaa(cvk2, 4);
                break;
            }
            case 3: {
                this.yxh = cvk2;
                break;
            }
            case 4: {
                this.yxi = cvk2;
                break;
            }
            case 5: {
                this.yxj = cvk2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void jly() {
    }

    private void jlz() {
    }

    private void jma() {
    }

    private void aaa(hcg hcg2) {
        this.jlz();
    }

    private void aaa(hcc hcc2) {
        hcd hcd2 = (hcd)this.MessageDelegator.aap(25608, this.getGUID(), hcc2.aej());
        this.MessageDelegator.aab(hcc2, hcd2);
        if (!this.bii()) {
            hcd2.agn = 1;
            this.MessageDelegator.abd(hcd2);
            return;
        }
        if (!this.jls()) {
            hcd2.agn = 2;
            this.MessageDelegator.abd(hcd2);
            return;
        }
        if (hcc2.ajtc < this.ywv.jmj()) {
            hcd2.agn = 1;
            this.MessageDelegator.abd(hcd2);
            return;
        }
        if (!this.cdj(hcc2.ajtc)) {
            hcd2.agn = 2;
            this.MessageDelegator.abd(hcd2);
            this.jlw();
            return;
        }
        this.jly();
        hcd2.gjm = hcc2.ajtc;
        hcd2.agn = 3;
        hcd2.oal = SFDarkfallConfig.ajk(this.yxi.gdz().gaw());
        hcd2.TargetPosition = this.yxi.gdz().gav();
        this.MessageDelegator.abd(hcd2);
    }

    private void aaa(hcl hcl2) {
        hcd hcd2 = (hcd)this.MessageDelegator.aap(25608, this.getGUID(), hcl2.aej());
        hcd2.gjm = 0;
        hcd2.agn = 4;
        hcd2.oal = SFDarkfallConfig.ajk(this.yxi.gdz().gaw());
        hcd2.TargetPosition = this.yxi.gdz().gav();
        hcd2.gjl = this.getGUID();
        this.MessageDelegator.abd(hcd2);
    }

    private void aaa(hcj hcj2) {
        Object object3;
        Object object22;
        hck hck2 = (hck)this.MessageDelegator.aap(25611, this.getGUID(), hcj2.aej());
        this.MessageDelegator.aab(hcj2, hck2);
        if (hcj2.gjv + this.ywv.jmq() > this.MessageDelegator.fcs().TotalTime) {
            hck2.agn = 2;
            this.MessageDelegator.abd(hck2);
            return;
        }
        if (hcj2.gjv + this.ywv.jmr() < this.MessageDelegator.fcs().TotalTime) {
            hck2.agn = 3;
            this.MessageDelegator.abd(hck2);
            return;
        }
        this.jma();
        hck2.agn = 5;
        double d = this.MessageDelegator.fcs().TotalTime - hcj2.gjv;
        assert (d > 0.0);
        if (d <= 0.0) {
            d = this.ywv.jmt() + 1.0;
        }
        List list = this.ywv.aaa(d, hcj2.gjm / this.ywv.jmj(), hcj2.tbf);
        int[] nArray = new int[list.size()];
        int[] nArray2 = new int[list.size()];
        int n = 0;
        for (Object object22 : list) {
            nArray[n] = (Integer)((nhz)object22).bszv;
            nArray2[n] = (Integer)((nhz)object22).bszw;
            ++n;
        }
        hck2.ResourceTypes = nArray;
        hck2.ahtg = nArray2;
        hck2.akgx = this.ywv.afo(d);
        this.MessageDelegator.abd(hck2);
        StringBuilder stringBuilder = new StringBuilder();
        for (Object object3 : list) {
            int n2 = (Integer)((nhz)object3).bszv;
            int n3 = (Integer)((nhz)object3).bszw;
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n2).append(":").append(n3);
                continue;
            }
            stringBuilder.append(",").append(n2).append(":").append(n3);
        }
        object22 = "INSERT INTO traderoute_completion_rewards_log (`CharacterID`,`Traderoute`, `ElapsedTime`, `Rewards`) Values(" + hcj2.mvx.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(this.ywv.jml()) + "," + d + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + ")";
        object3 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        ((mam)object3).blg("Darkfall");
        ((mam)object3).blh((String)object22);
        this.MessageDelegator.aab((SFMiddlewareMessage)object3);
    }

    private void aaa(cvk cvk2, int n) {
        assert (cvk2 != null);
        String string = cvk2.gwa() + " Vendor";
        int n2 = SFGamelogicInfo.sby().arm(string);
        assert (n2 > 0);
        Map map2 = afl.acb(cvk2.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Vendor 01");
        SFVector3 sFVector3 = new SFVector3();
        nir nir2 = new nir();
        if (afk2 == null) {
            assert (false);
        } else {
            afk2.aaa(cvk2.gdz().gaw(), cvk2.gdz().gay(), sFVector3, nir2);
        }
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.Position = sFVector3;
        fpa2.Rotation = nir2;
        fpa2.ResourceType = n2;
        fpa2.afsg = true;
        fpa2.bhj(this.getGUID());
        fpa2.blt(n);
        this.MessageDelegator.abd(fpa2);
    }

    private void aad(cvk cvk2) {
        nir nir2;
        SFVector3 sFVector3;
        assert (cvk2 != null);
        String string = cvk2.gwa();
        string = string.replace(" Start", " Window");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        Map map2 = afl.acb(cvk2.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint TradeRoute Window Open");
        afk afk3 = (afk)map2.get("AttachPoint TradeRoute Window Closed");
        if (afk2 == null) {
            assert (false);
        } else {
            afk2.aaa(cvk2.gdz().gaw(), cvk2.gdz().gay(), this.yxb, this.yxd);
        }
        if (afk3 == null) {
            assert (false);
        } else {
            afk3.aaa(cvk2.gdz().gaw(), cvk2.gdz().gay(), this.yxc, this.yxe);
        }
        if (this.bii()) {
            sFVector3 = this.yxb;
            nir2 = this.yxd;
        } else {
            sFVector3 = this.yxc;
            nir2 = this.yxe;
        }
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.Position = sFVector3;
        fpa2.Rotation = nir2;
        fpa2.ResourceType = n;
        fpa2.afsg = true;
        fpa2.bhj(this.getGUID());
        fpa2.blt(5);
        this.MessageDelegator.abd(fpa2);
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        if (cgf2 == this.yxh) {
            switch (sFMessageBase.kor()) {
                case 25604: {
                    this.aaa((hce)sFMessageBase);
                    return true;
                }
                case 25612: {
                    this.aab((hcl)sFMessageBase);
                    return true;
                }
            }
            return false;
        }
        if (cgf2 == this.yxi) {
            switch (sFMessageBase.kor()) {
                case 25612: {
                    this.aab((hcl)sFMessageBase);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private void aab(hcl hcl2) {
        hcm hcm2 = (hcm)this.MessageDelegator.aap(25613, this.getGUID(), hcl2.aej());
        hcm2.ywm = this.getGUID();
        this.MessageDelegator.abd(hcm2);
    }

    private void aaa(hce hce2) {
        assert (hce2.mvx != null);
        hcf hcf2 = (hcf)this.MessageDelegator.aap(25605, this.getGUID(), hce2.aej());
        this.MessageDelegator.aab(hce2, hcf2);
        hcf2.gjt = this.ywv.jmd();
        hcf2.akgq = this.jlx();
        hcf2.gjo = this.ywv.jmg();
        hcf2.gjp = this.ywv.jmu();
        hcf2.gjq = this.ywv.jmh();
        hcf2.gjr = this.ywv.jmv();
        hcf2.yxu = this.ywv.jmf();
        hcf2.gjl = this.getGUID();
        hcf2.gjw = this.yxf.getResourceType();
        hcf2.yxt = this.ywv.jmj();
        if (!this.bii() || hce2.mvx == null) {
            hcf2.agn = 1;
            this.MessageDelegator.abd(hcf2);
            return;
        }
        if (!this.jls()) {
            hcf2.agn = 3;
            this.MessageDelegator.abd(hcf2);
            return;
        }
        hcf2.agn = 2;
        this.MessageDelegator.abd(hcf2);
    }

    public void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }
}

