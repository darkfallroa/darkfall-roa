// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public abstract class ctn
extends css
implements bfx {
    protected bsj rgb = null;
    protected SFGUID rgc = null;
    private SFGUID rgd = null;
    private long chup = 0L;
    private SFGUID chuq = null;
    private float chus = 0.0f;
    private final Map cebb = ner.rzk();
    private double cebc = 0.0;
    public static final float cnwj = 2.0f;
    private static final long cnwk = 1500L;
    private final rlt cnwl = new rlt();
    private boolean cnwm = false;
    public static final float cnwn = 0.4f;
    public static final float cnwo = 1800.0f;
    public static final String cnwp = "Monster Ward";
    private static final long cnwq = 1500000L;
    public static final float cnwr = 0.1f;
    private SFGUID cnws = null;
    private long cnwt = 0L;
    private final Map cliv = new HashMap();

    public static boolean ezx(int n) {
        if (n <= 0 || SFSkillConstants.wdl <= 0) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        if (!sFListItemTree.adz(n, SFSkillConstants.wdl)) {
            return false;
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        return ngx2 instanceof njq && ((njq)ngx2).yrs();
    }

    public static boolean ezy(int n) {
        return SFSkillConstants.copv > 0 && n > 0 && SFGamelogicInfo.sbz().aak(n, SFSkillConstants.copv, true);
    }

    public final int xah() {
        djf djf2 = this.hbg();
        if (djf2 == null) {
            return 0;
        }
        for (dhf dhf2 : djf2.itf().values()) {
            SFActiveSkill sFActiveSkill;
            if (!(dhf2 instanceof SFActiveSkill) || !(sFActiveSkill = (SFActiveSkill)dhf2).xfu() || !ctn.ezx(sFActiveSkill.aod())) continue;
            int n = sFActiveSkill.ciu();
            if (sFActiveSkill instanceof djq) {
                ((djq)sFActiveSkill).aab(n, true, true);
            }
            sFActiveSkill.inc();
            ctn.aaa(djf2, sFActiveSkill);
            return sFActiveSkill.aod();
        }
        return 0;
    }

    public static boolean evy(int n) {
        return SFSkillConstants.copw > 0 && n > 0 && SFGamelogicInfo.sbz().aak(n, SFSkillConstants.copw, true);
    }

    public static boolean ezz(int n) {
        return SFResourceConstants.emt(n) && SFGamelogicInfo.sby().adz(n, SFResourceConstants.uck) && !SFResourceConstants.bsf(n) && !SFResourceConstants.bsw(n) && !SFResourceConstants.egh(n) && !qbt.ezq(n);
    }

    public final int xai() {
        djf djf2 = this.hbg();
        if (djf2 == null) {
            return 0;
        }
        int n = 0;
        for (dhf dhf2 : new ArrayList(djf2.itf().values())) {
            if (!(dhf2 instanceof SFActiveSkill) || !((SFActiveSkill)dhf2).xfu()) continue;
            SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
            if (sFActiveSkill instanceof djq) {
                ((djq)sFActiveSkill).aab(sFActiveSkill.ciu(), true, true);
            }
            sFActiveSkill.inc();
            ++n;
        }
        return n;
    }

    public final int xaj() {
        diz diz2 = this.had();
        if (diz2 == null) {
            return 0;
        }
        int n = 0;
        for (dhf dhf2 : new ArrayList(diz2.itf().values())) {
            if (!(dhf2 instanceof SFActiveSkill) || !((SFActiveSkill)dhf2).xfu()) continue;
            ((SFActiveSkill)dhf2).inc();
            ++n;
        }
        return n;
    }

    public final boolean xak() {
        diz diz2 = this.had();
        if (diz2 == null) {
            return false;
        }
        long l = System.currentTimeMillis();
        for (dhf dhf2 : diz2.itf().values()) {
            boolean bl;
            SFActiveSkill sFActiveSkill;
            if (!(dhf2 instanceof SFActiveSkill) || !ctn.ezx((sFActiveSkill = (SFActiveSkill)dhf2).aod())) continue;
            boolean bl2 = sFActiveSkill.xfu();
            boolean bl3 = bl = l - sFActiveSkill.xft() < 1500L;
            if (!bl2 && !bl) continue;
            if (bl2) {
                sFActiveSkill.inc();
            }
            ctn.aaa(diz2, sFActiveSkill);
            return true;
        }
        return false;
    }

    private static void aaa(diz diz2, SFActiveSkill sFActiveSkill) {
        int n = sFActiveSkill.aod();
        double d = Math.max(sFActiveSkill.xfv(), 2.0);
        if (!diz2.aes(n, n)) {
            diz2.aac(n, d, n);
        }
        for (dhf dhf2 : diz2.itf().values()) {
            int n2 = dhf2.aod();
            if (n2 == n || !(dhf2 instanceof SFActiveSkill) || !SFGamelogicInfo.sbz().adz(n2, SFSkillConstants.wdl) || diz2.aes(n2, n2)) continue;
            diz2.aac(n2, 2.0, n2);
        }
    }

    public ctn(boolean bl) {
        super(bl);
    }

    public final void bww(boolean bl) {
        this.cnwm = bl;
    }

    @Override
    public void aaa(azz azz2, float f) {
        float f2 = this.gvx().adf(352);
        boolean bl = this.cnwm || ctn.adq(azz2.cip(), azz2.ciq());
        this.cnwl.aaa(f, bl, f2);
        this.xan();
    }

    public final boolean aan(azz azz2) {
        return !this.cnwm && !ctn.adq(azz2.cip(), azz2.ciq());
    }

    public final float xal() {
        float f = this.gvx().adf(352);
        float f2 = this.gvx().adf(354);
        if (Float.isNaN(f) || Float.isNaN(f2) || f2 <= 0.0f) {
            return Float.MAX_VALUE;
        }
        float f3 = Math.max(0.0f, f2 * 0.4f - this.cnwl.bfl(f));
        if (this.xam() && f3 < f2 * 0.1f) {
            return 0.0f;
        }
        return f3;
    }

    private boolean xam() {
        if (this.cnws != null && System.currentTimeMillis() >= this.cnwt) {
            this.cnws = null;
            this.cnwt = 0L;
        }
        return this.cnws != null;
    }

    private void xan() {
        if (!this.xam() || this.xal() <= 0.0f) {
            return;
        }
        if (this.gvz() != null) {
            this.gvz().abh(this.cnws);
        }
        this.cnws = null;
        this.cnwt = 0L;
    }

    public final void xao() {
        int n;
        long l = System.currentTimeMillis();
        if (this.cnws != null && this.cnwt - l > 1500000L) {
            return;
        }
        int n2 = n = SFGamelogicInfo.sbv() == null ? 0 : SFGamelogicInfo.sbv().arm(cnwp);
        if (n <= 0 || this.gvz() == null || this.MessageDelegator == null) {
            return;
        }
        if (this.cnws != null) {
            this.gvz().abh(this.cnws);
        }
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(1800.0);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(this.GUID);
        azz2.aox(this.getResourceType());
        azz2.aoy(0);
        azz2.apa(1);
        this.gvz().aaa((azx)azz2);
        this.cnws = azz2.cik();
        this.cnwt = l + 1800000L;
    }

    public static boolean adq(SFGUID sFGUID, int n) {
        boolean bl;
        if (SFResourceConstants.buq(n) || SFResourceConstants.ems(n)) {
            return true;
        }
        boolean bl2 = bl = sFGUID != null && !sFGUID.equals(net.boys);
        if (!bl) {
            return false;
        }
        return SFResourceConstants.bus(n) || net.bmu(sFGUID);
    }

    public final boolean xap() {
        boolean bl = this.cnwl.xag();
        if (!bl) {
            // empty if block
        }
        return bl;
    }

    public final void aaa(long l, SFGUID sFGUID, float f) {
        this.chup = l;
        this.chuq = sFGUID;
        this.chus = f;
    }

    public final boolean viu() {
        if (this.chup == 0L) {
            return false;
        }
        if (System.currentTimeMillis() >= this.chup) {
            this.chup = 0L;
            this.chuq = null;
            this.chus = 0.0f;
            return false;
        }
        return true;
    }

    public final boolean bsr(SFGUID sFGUID) {
        return this.viu() && sFGUID != null && sFGUID.equals(this.chuq);
    }

    public final SFGUID viv() {
        return this.chuq;
    }

    public final void aah(azz azz2) {
        if (azz2 == null || azz2.cip() == null) {
            return;
        }
        if (azz2.cif() != 354 || azz2.cij() != 0.0f || azz2.cio() != 0) {
            return;
        }
        String string = azz2.cip().toString() + "/" + azz2.cit();
        SFGUID sFGUID = (SFGUID)this.cliv.get(string);
        if (sFGUID != null && this.gvz() != null) {
            this.gvz().abh(sFGUID);
        }
        this.cliv.put(string, azz2.cik());
        int n = SFGamelogicInfo.sbv().arm("Opening");
        if (n > 0 && azz2.cit() == n) {
            this.aaa(System.currentTimeMillis() + (long)(azz2.cil() * 1000.0), azz2.cip(), 0.0f);
        }
    }

    public final float vix() {
        return this.chus;
    }

    @Override
    public final bsh gwl() {
        return this.rgb;
    }

    public final void awt(SFGUID sFGUID) {
        this.rgc = sFGUID;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.cebc = sFGameTime.TotalTime;
        if (this.rgb != null) {
            this.rgb.abe(sFGameTime);
        }
    }

    public final ajt hce() {
        assert (this.qva);
        return (ajt)this.has();
    }

    public final float hcf() {
        assert (this.gvu());
        ajt ajt2 = (ajt)this.has();
        return ajt2.bem();
    }

    @Override
    public final void aab(cnw cnw2, boolean bl) {
        assert (cnw2 != null);
        super.aab(cnw2, bl);
        if (!this.qva && this.rgc != null) {
            this.aaa(this.rgc, cnw2.gnp());
        }
    }

    @Override
    public void initialize() {
        if (this.qva) {
            afs afs2 = new afs();
            afs2.setType(10352);
            afs2.acc(false);
            this.gvx().aab(afs2);
            afu afu2 = new afu();
            afu2.setType(10512);
            afu2.aak(this.hce().beo());
            this.gvx().aab(afu2);
            afu2 = new afu();
            afu2.setType(10528);
            afu2.aak(this.hce().bep());
            this.gvx().aab(afu2);
            afu afu3 = new afu();
            afu3.setType(12880);
            afu3.aak(0.0f);
            this.gvx().aab(afu3);
            afu afu4 = new afu();
            afu4.setType(12896);
            afu4.aak(0.0f);
            this.gvx().aab(afu4);
            afx afx2 = new afx();
            afx2.setType(12912);
            afx2.aet(0);
            this.gvx().aab(afx2);
        }
        super.initialize();
        if (this.qva) {
            this.rgb = new bsj(this);
            this.rgb.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rgb);
        }
    }

    @Override
    public final boolean dpd() {
        return true;
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.rgb != null) {
            this.MessageDelegator.aoi(this.rgb.getGUID());
        }
        if (!this.qva) {
            this.hch();
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        if (!this.qva) {
            this.hcg();
        }
    }

    @Override
    public void gwn() {
        super.gwn();
        if (!this.qva) {
            this.hch();
        }
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 4: {
                cnw cnw2 = ((aso)asq2).glr;
                if (this.hal()) {
                    this.hah().aab(cnw2);
                } else {
                    this.hah().gos().aac(cnw2);
                    this.aae(cnw2);
                }
                if (this.rgc != null) {
                    this.aaa(this.rgc, cnw2.gnp());
                }
                this.aaa(SFPhysicalObject$Aspects.ASPECT_OBJECT_STATE);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    private void hcg() {
        assert (!this.qva);
        Integer n = (Integer)SFGamelogicInfo.sef().get(this.getResourceType());
        if (n == null) {
            return;
        }
        this.rgd = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.rgd;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.gdz().gav();
        gsk2.ajtk = 0;
        this.MessageDelegator.abd(gsk2);
    }

    private void hch() {
        assert (!this.qva);
        if (this.rgd == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.rgd;
        this.MessageDelegator.abd(gsm2);
        this.rgd = null;
    }

    @Override
    public final boolean ass(int n) {
        assert (!this.gvu());
        return this.hbf().ass(n);
    }

    @Override
    public final boolean ast(int n) {
        assert (!this.gvu());
        return this.hbf().ast(n);
    }

    @Override
    public final boolean asu(int n) {
        assert (!this.gvu());
        return this.hbf().asu(n);
    }

    @Override
    public List dmh() {
        if (this.qva || this.gdz() == null) {
            return ner.dwb(0);
        }
        ArrayList arrayList = ner.dwb(5);
        List list = ((SFAnimatedMeshObjectClient)this.gdz()).gcj().sow();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            nnh nnh2 = (nnh)list.get(i);
            int n2 = nnh2.soi();
            int n3 = nnk.dzg(n2);
            if (n3 != 0x5000000) continue;
            arrayList.add(n2);
        }
        return arrayList;
    }

    @Override
    public boolean evz(int n) {
        if (this.qva || this.gdz() == null) {
            return false;
        }
        int n2 = nnk.dzj(n);
        List list = ((SFAnimatedMeshObjectClient)this.gdz()).gcj().sow();
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            if (((nnh)list.get(i)).soi() != n2) continue;
            return true;
        }
        return false;
    }

    @Override
    public final float dmi() {
        assert (!this.gvu());
        return this.hah().gow();
    }

    @Override
    public final boolean asv(int n) {
        assert (!this.gvu());
        return this.hbf().caa(n);
    }

    @Override
    public final boolean ehk(int n) {
        Double d = (Double)this.cebb.get(n);
        return d != null && this.cebc < d;
    }

    @Override
    public final void ehl(int n) {
        this.cebb.put(n, this.cebc + (double)SFAIConstants.cdym);
    }
}

