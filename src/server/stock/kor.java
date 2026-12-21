// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.util.SFGUID;

public class kor
extends esw
implements iur,
Comparable {
    public static final float kFz = 100.0f;
    public static final float kFA = 1.0f;
    public static final float kFB = 99.9f;
    protected kcf HM = null;
    protected int SkillType = 0;
    protected boolean iGL = false;
    private float SkillLevel = 0.0f;
    protected float AdvancementRate = 0.0f;
    private float hiY = 0.0f;
    private ild[] kFC = null;
    private String kFD = null;
    protected static dux Oz = hsj.bvH();
    protected static dux ResourceTree = hsj.bvJ();
    protected static dux Xl = hsj.bvK();

    public kor() {
        this.ObjectType = 56;
    }

    public final kcf aty() {
        return this.HM;
    }

    public void a(kcf kcf2, boolean bl2) {
        this.HM = kcf2;
    }

    public final int gQ() {
        return this.SkillType;
    }

    public final void au(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillBase", "setSkillType() SkillType is invalid.");
            assert (false);
            return;
        }
        this.SkillType = n2;
    }

    public final String getSkillName() {
        if (this.SkillType <= 0) {
            dkh.c(5, "SFSkillBase", "getSkillName() SkillType has not been set.");
            assert (false);
            return "Undefined Skill";
        }
        return hsj.bvK().getName(this.SkillType);
    }

    public final boolean bzF() {
        return this.iGL;
    }

    public final void lJ(boolean bl2) {
        this.iGL = bl2;
    }

    @Override
    public final float NM() {
        return this.SkillLevel;
    }

    public final void cq(float f2) {
        assert (f2 <= 100.0f);
        if (this.Initialized) assert (f2 >= 1.0f);
        this.SkillLevel = f2;
    }

    @Override
    public final float getAdvancementRate() {
        return this.AdvancementRate;
    }

    public final void setAdvancementRate(float f2) {
        this.AdvancementRate = f2;
    }

    @Override
    public final float bpO() {
        return this.hiY;
    }

    public final void jx(float f2) {
        this.hiY = f2;
    }

    public final ild[] cdu() {
        return this.kFC;
    }

    public final void a(ild[] ildArray) {
        this.kFC = ildArray;
    }

    public final int bq(kor kor2) {
        if (this.GUID.getGUID() > kor2.getGUID().getGUID()) {
            return 1;
        }
        if (this.GUID.getGUID() < kor2.getGUID().getGUID()) {
            return -1;
        }
        return 0;
    }

    public final float HG(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillBase", "computeGeneralSkillFunction(1) SkillFunctionType is invalid.");
            return 0.0f;
        }
        return djw.c(this, n2);
    }

    public final float bW(int n2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillBase", "computeGeneralSkillFunction(2) SkillType is invalid.");
            return 0.0f;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillBase", "computeGeneralSkillFunction(2) SkillFunctionType is invalid.");
            return 0.0f;
        }
        kor kor2 = this.HM.jm(n2);
        if (kor2 == null) {
            dkh.c(5, "SFSkillBase", "computeGeneralSkillFunction(2) Skill '" + Xl.getName(n2) + "' was not found.");
            return 0.0f;
        }
        return djw.c(kor2, n3);
    }

    public final float nu(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillBase", "computeSkillFunction() SkillFunctionType is invalid.");
            return 0.0f;
        }
        return djw.b(this, n2);
    }

    public boolean cU(SFGUID sFGUID) {
        return this.GUID.equals(sFGUID);
    }

    public final kor cdv() {
        kor kor2;
        block2: {
            kor2 = null;
            try {
                Class<?> clazz = this.getClass();
                kor2 = (kor)clazz.newInstance();
                this.a(kor2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFSkillBase", "createCopy() Unable to create copy of skill.");
                dkh.log("SFSkillBase", exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return kor2;
    }

    @Override
    public final boolean equals(Object object) {
        if (object instanceof kor) {
            kor kor2 = (kor)object;
            return this.GUID.equals(kor2.getGUID());
        }
        return false;
    }

    public final float cdw() {
        return this.SkillLevel;
    }

    public final float cdx() {
        return 100.0f;
    }

    public final String getName() {
        return this.getSkillName();
    }

    public final float cdy() {
        return this.SkillLevel * 0.01f;
    }

    public final String cdz() {
        if (this.SkillType <= 0) {
            dkh.c(5, "SFSkillBase", "getPrettySkillName() SkillType has not been set.");
            assert (false);
            return "Undefined Skill";
        }
        if (this.kFD != null) {
            return this.kFD;
        }
        String string = this.getSkillName();
        if (!string.toLowerCase().startsWith("s_")) {
            dkh.c(5, "SFSkillBase", "getPrettySkillName() Skill does NOT start with s_ : " + string);
            this.kFD = string;
            return this.kFD;
        }
        this.kFD = string.substring(2);
        return this.kFD;
    }

    public float D(int n2) {
        dkh.c(5, "SFSkillBase", "getPropertyValue() PropertyType '" + arc.fn(n2) + "' with Type=" + n2 + " is invalid for skill '" + this.getName() + "'");
        return 0.0f;
    }

    public final SFSkillConstants$MagicSkillCategoryTypes cdA() {
        big big2 = (big)this.bpN();
        return big2.Nr();
    }

    public String aYo() {
        dkh.c(5, "SFSkillBase", "getSkillClassName() SkillClass '" + this.getClass().getName() + "' needs to override this method.");
        return null;
    }

    public final jol cdB() {
        return new jol(this.SkillType, this.SkillLevel);
    }

    public final SFSkillConstants$MagicSkillModeTypes cdC() {
        big big2 = (big)this.bpN();
        return big2.Ns();
    }

    public final boolean cdD() {
        float f2;
        float f3 = this.cdw();
        if (f3 > (f2 = this.cdx())) {
            dkh.c(5, "SFSkillBase", "hasMaximumSkillLevel() EffectiveSkillLevel > MaximumSkillLevel for skill '" + this.getName() + "'");
            assert (false);
            return true;
        }
        return f3 == f2;
    }

    public boolean isEnabled() {
        return false;
    }

    public final boolean cdE() {
        if (this.HM == null || this.HM.bWI() == null) {
            return true;
        }
        return this.HM.bWI().isServerObject();
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + ": Type=" + Integer.toHexString(this.SkillType) + " Name='" + this.getName() + "' SkillLevel=" + this.SkillLevel + " GUID=" + this.GUID;
    }

    public String jK() {
        if (this.cdE()) {
            return "ServerSkill: Name='" + this.getName() + "' GUID=" + this.GUID;
        }
        return "ClientSkill: Name='" + this.getName() + "' GUID=" + this.GUID;
    }

    protected void a(kor kor2) {
        kor2.au(this.SkillType);
        kor2.cq(this.SkillLevel);
        kor2.setAdvancementRate(this.AdvancementRate);
        kor2.jx(this.hiY);
        if (this.kFC != null) {
            ild[] ildArray = new ild[this.kFC.length];
            for (int i2 = 0; i2 < this.kFC.length; ++i2) {
                ildArray[i2] = this.kFC[i2].akU();
            }
            kor2.a(ildArray);
        }
    }

    protected final boolean bw(float f2) {
        return lbh.ckg().bw(f2);
    }

    protected final void e(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (this.HM.bWI().KL()) {
            return;
        }
        SFGUID sFGUID = bvd.cXO;
        if (this.cdE()) {
            sFGUID = bvd.f(sFGUID, ((hdb)this.HM).uD(), this.GUID.getObjectSpaceGUID());
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = null;
        this.MessageDelegator.w(heu2);
    }

    protected final void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        if (this.HM.bWI().KL()) {
            return;
        }
        SFGUID sFGUID = bvd.cXO;
        if (this.cdE()) {
            sFGUID = bvd.f(sFGUID, ((hdb)this.HM).uD(), this.GUID.getObjectSpaceGUID());
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    @Override
    public fbg aLR() {
        return this.cdv();
    }

    @Override
    public float mV() {
        return 0.0f;
    }

    @Override
    public String aLS() {
        return this.bpN().getName();
    }

    @Override
    public final hbe aLT() {
        return this.bpN().KQ();
    }

    public float brU() {
        return 0.0f;
    }

    public final gau bpN() {
        assert (this.SkillType != -1) : "SkillType has not been set!";
        gau gau2 = hsj.AN(this.SkillType);
        assert (gau2 != null);
        return gau2;
    }

    @Override
    public ffv aLV() {
        return this.bpN();
    }

    @Override
    public boolean aLU() {
        return this.isEnabled();
    }
}

