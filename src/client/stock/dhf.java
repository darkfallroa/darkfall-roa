// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class dhf
extends cgf
implements cfk,
Comparable {
    public static final float vwj = 100.0f;
    public static final float vwk = 1.0f;
    public static final float vwl = 99.9f;
    protected diz rcs = null;
    protected int SkillType = 0;
    protected boolean vwm = false;
    private boolean vwn = false;
    private float SkillLevel = 0.0f;
    private float cklu = 100.0f;
    protected float AdvancementRate = 0.0f;
    protected boolean vwo = true;
    private float vwp = 0.0f;
    private dol[] vwq = null;
    private String vwr = null;
    private double vws = 0.0;
    private int vwt = 0;
    private SFVector3 vwu = null;
    protected static SFListItemTree nht = SFGamelogicInfo.sbw();
    protected static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    protected static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dhf() {
        this.ObjectType = 56;
    }

    public final diz ioi() {
        return this.rcs;
    }

    public void aaa(diz diz2, boolean bl) {
        this.rcs = diz2;
        this.vwn = bl;
    }

    public final boolean ioj() {
        return this.vwn;
    }

    public final int aod() {
        return this.SkillType;
    }

    public final void bwh(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillBase", "setSkillType() SkillType is invalid.");
            assert (false);
            return;
        }
        this.SkillType = n;
    }

    public final String getSkillName() {
        if (this.SkillType <= 0) {
            nhv.aav(5, "SFSkillBase", "getSkillName() SkillType has not been set.");
            assert (false);
            return "Undefined Skill";
        }
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public final boolean iok() {
        return this.vwm;
    }

    public final void aqz(boolean bl) {
        this.vwm = bl;
    }

    @Override
    public final float cce() {
        return this.SkillLevel;
    }

    public final void aku(float f) {
        if (f > 100.0f) {
            f = 100.0f;
        } else if (f < 1.0f) {
            f = 1.0f;
        }
        this.SkillLevel = f;
    }

    public void bft(float f) {
        this.aku(f);
    }

    @Override
    public final float getAdvancementRate() {
        return this.AdvancementRate;
    }

    public final void akv(float f) {
        this.AdvancementRate = f;
    }

    public final boolean iol() {
        return this.vwo;
    }

    public final void ara(boolean bl) {
        this.vwo = bl;
    }

    @Override
    public final float ftn() {
        return this.vwp;
    }

    public final void akw(float f) {
        this.vwp = f;
    }

    public final dol[] iom() {
        return this.vwq;
    }

    public final void aaa(dol[] dolArray) {
        this.vwq = dolArray;
    }

    public final int aaf(dhf dhf2) {
        if (this.GUID.getGUID() > dhf2.getGUID().getGUID()) {
            return 1;
        }
        if (this.GUID.getGUID() < dhf2.getGUID().getGUID()) {
            return -1;
        }
        return 0;
    }

    public final float bwi(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillBase", "computeGeneralSkillFunction(1) SkillFunctionType is invalid.");
            return 0.0f;
        }
        return dhk.aad(this, n);
    }

    public final float aae(int n, int n2, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillBase", "computeGeneralSkillFunction(2) SkillType is invalid.");
            return 0.0f;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillBase", "computeGeneralSkillFunction(2) SkillFunctionType is invalid.");
            return 0.0f;
        }
        dhf dhf2 = this.rcs.bzj(n);
        if (bl) {
            dhf2 = this.rcs.xdi;
        }
        if (dhf2 == null) {
            nhv.aav(5, "SFSkillBase", "computeGeneralSkillFunction(2) Skill '" + kps.dww(n) + "' was not found.");
            return 0.0f;
        }
        return dhk.aad(dhf2, n2);
    }

    public final float bwj(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillBase", "computeSkillFunction() SkillFunctionType is invalid.");
            return 0.0f;
        }
        return dhk.aac(this, n);
    }

    public boolean bav(SFGUID sFGUID) {
        return this.GUID.equals(sFGUID);
    }

    public final dhf ion() {
        dhf dhf2;
        block2: {
            dhf2 = null;
            try {
                Class<?> clazz = this.getClass();
                dhf2 = (dhf)clazz.newInstance();
                this.aae(dhf2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFSkillBase", "createCopy() Unable to create copy of skill.");
                nhv.aad("SFSkillBase", exception);
                if (vwv) break block2;
                throw new AssertionError();
            }
        }
        return dhf2;
    }

    @Override
    public final boolean equals(Object object) {
        if (object instanceof dhf) {
            dhf dhf2 = (dhf)object;
            return this.GUID.equals(dhf2.getGUID());
        }
        return false;
    }

    public final float ioo() {
        return this.SkillLevel;
    }

    public final float iop() {
        return this.cklu;
    }

    public final void bep(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (f > 100.0f) {
            f = 100.0f;
        }
        this.cklu = f;
    }

    public final String ioq() {
        return this.getSkillName();
    }

    public final float ior() {
        return this.SkillLevel * 0.01f;
    }

    public final String ios() {
        if (this.SkillType <= 0) {
            nhv.aav(5, "SFSkillBase", "getPrettySkillName() SkillType has not been set.");
            assert (false);
            return "Undefined Skill";
        }
        if (this.vwr != null) {
            return this.vwr;
        }
        String string = this.getSkillName();
        if (!string.toLowerCase().startsWith("s_")) {
            nhv.aav(5, "SFSkillBase", "getPrettySkillName() Skill does NOT start with s_ : " + string);
            this.vwr = string;
            return this.vwr;
        }
        this.vwr = string.substring(2);
        return this.vwr;
    }

    public float bwk(int n) {
        nhv.aav(5, "SFSkillBase", "getPropertyValue() PropertyType '" + SFSkillConstants.bxi(n) + "' with Type=" + n + " is invalid for skill '" + this.ioq() + "'");
        return 0.0f;
    }

    public final SFSkillConstants$MagicSkillCategoryTypes iot() {
        njq njq2 = (njq)this.ioz();
        return njq2.sjw();
    }

    public String iou() {
        nhv.aav(5, "SFSkillBase", "getSkillClassName() SkillClass '" + this.getClass().getName() + "' needs to override this method.");
        return null;
    }

    public final dnh iov() {
        return new dnh(this.SkillType, this.SkillLevel);
    }

    public final SFSkillConstants$MagicSkillModeTypes iow() {
        njq njq2 = (njq)this.ioz();
        return njq2.sjx();
    }

    public final boolean iox() {
        float f;
        float f2 = this.ioo();
        if (f2 > (f = this.iop())) {
            nhv.aav(5, "SFSkillBase", "hasMaximumSkillLevel() EffectiveSkillLevel > MaximumSkillLevel for skill '" + this.ioq() + "'");
            assert (false);
            return true;
        }
        return f2 == f;
    }

    public boolean isEnabled() {
        return false;
    }

    public final boolean ioy() {
        if (this.rcs == null || this.rcs.isy() == null) {
            return true;
        }
        return this.rcs.isy().gvu();
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + ": Type=" + Integer.toHexString(this.SkillType) + " Name='" + this.ioq() + "' SkillLevel=" + this.SkillLevel + " GUID=" + String.valueOf(this.GUID);
    }

    public String fdv() {
        if (this.ioy()) {
            return "ServerSkill: Name='" + this.ioq() + "' GUID=" + String.valueOf(this.GUID);
        }
        return "ClientSkill: Name='" + this.ioq() + "' GUID=" + String.valueOf(this.GUID);
    }

    public void aae(dhf dhf2) {
        dhf2.bwh(this.SkillType);
        dhf2.aku(this.SkillLevel);
        dhf2.bep(this.cklu);
        dhf2.akv(this.AdvancementRate);
        dhf2.ara(this.vwo);
        dhf2.akw(this.vwp);
        if (this.vwq != null) {
            dol[] dolArray = new dol[this.vwq.length];
            for (int i = 0; i < this.vwq.length; ++i) {
                dolArray[i] = this.vwq[i].jcd();
            }
            dhf2.aaa(dolArray);
        }
    }

    protected final boolean akx(float f) {
        return niu.six().agu(f);
    }

    public final void aai(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (this.rcs.isy().dpd()) {
            return;
        }
        SFGUID sFGUID = net.bpdb;
        if (this.ioy()) {
            sFGUID = net.aal(sFGUID, ((djf)this.rcs).axt(), this.GUID.getObjectSpaceGUID());
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }

    public final void aav(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (this.rcs.isy().dpd()) {
            return;
        }
        SFGUID sFGUID = net.bpdb;
        if (this.ioy()) {
            sFGUID = net.aal(sFGUID, ((djf)this.rcs).axt(), this.GUID.getObjectSpaceGUID());
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    @Override
    public cfh fsj() {
        return this.ion();
    }

    @Override
    public float cbu() {
        return 0.0f;
    }

    @Override
    public String fsk() {
        return this.ioz().getName();
    }

    @Override
    public final nlg fsl() {
        return this.ioz().getNameUtterance();
    }

    public float fsm() {
        return 0.0f;
    }

    public final cfn ioz() {
        assert (this.SkillType != -1) : "SkillType has not been set!";
        cfn cfn2 = SFGamelogicInfo.dxc(this.SkillType);
        assert (cfn2 != null);
        return cfn2;
    }

    public SFVector3 ipa() {
        return this.vwu;
    }

    public void afh(SFVector3 sFVector3) {
        this.vwu = sFVector3;
    }

    public int ipb() {
        return this.vwt;
    }

    public void bwl(int n) {
        this.vwt = n;
    }

    public double ipc() {
        return this.vws;
    }

    public void afe(double d) {
        this.vws = d;
    }

    @Override
    public cfi fso() {
        return this.ioz();
    }

    @Override
    public boolean fsn() {
        return this.isEnabled();
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaf((dhf)object);
    }
}

