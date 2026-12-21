// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class djf
extends diz {
    private static final float xdw = 110.0f;
    private SFGUID xdx = null;
    private dit xdy = null;
    private djk xdz = null;
    private dlo xea = null;
    private float xeb = 0.0f;
    private dhr dzx = new dhr();
    private Map xec = ner.rzk();
    private ayx xed = null;
    private String[] xee = new String[]{"s_rage", "s_archmage"};
    private boolean cklz = false;
    private static final long corg = 60000L;
    private long corh = 0L;
    private static final dhj xef = new dhj(true);
    private float chlp = 1.0f;
    private static final float chlq = 1.0f;
    private static final float cori = 0.1f;
    private static final float chlr = 0.01f;

    public final void waa() {
        this.cklz = false;
    }

    public final float aad(dhf dhf2, float f) {
        int n = nju.cyka;
        if (n <= 0 || !nju.cjmg || !this.isy().dph()) {
            return f;
        }
        if (SFSkillConstants.bwx(dhf2.aod())) {
            return f;
        }
        if (dhf2.iox()) {
            return f;
        }
        float f2 = (float)n - dhf2.cce();
        if (f2 > 0.0f) {
            return Math.min(f, f2);
        }
        long l = System.currentTimeMillis();
        if (l >= this.corh) {
            this.corh = l + 60000L;
            this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_INSTANCE_SKILL_CAP_REACHED, new nly(dhf2.ios()), new nly(String.valueOf(n)));
        }
        return 0.0f;
    }

    public djf(css css2) {
        super(css2);
    }

    public SFGUID ity() {
        return this.xdx;
    }

    public void bbe(SFGUID sFGUID) {
        this.xdx = sFGUID;
    }

    public int axt() {
        return this.xdx.getNodeID();
    }

    @Override
    public boolean ano() {
        return true;
    }

    public final boolean aab(SFGUID sFGUID, djq djq2) {
        assert (sFGUID != null);
        assert (djq2 != null);
        if (this.xct.dpd()) {
            return false;
        }
        cdx cdx2 = (cdx)this.xct.hag().fgb();
        return cdx2.aaa(sFGUID, djq2);
    }

    public final boolean aac(djq djq2) {
        assert (djq2 != null);
        if (this.xct.haf().ili == null) {
            nhv.aav(5, "SFSkillManagerServer", "consumeWeaponItemDurability() No itemGUID is set in weaponinfo.");
            return false;
        }
        return this.aab(this.xct.haf().ili, djq2);
    }

    public final boolean aaa(djq djq2, int n) {
        assert (djq2 != null);
        assert (n > 0);
        doj doj2 = this.xct.bit(n);
        if (doj2 == null) {
            nhv.aav(5, "SFSkillManagerServer", "consumeWeaponItemDurability() No weaponinfocache mapped to sessionID " + n + " for skill '" + djq2.ioq() + "'");
            return true;
        }
        return this.aab(doj2.ili, djq2);
    }

    public nir aau(int n, boolean bl) {
        if (bl) {
            assert (this.iub() != null);
            nir nir2 = this.iub().bzz(n);
            return nir2;
        }
        return this.bzz(n);
    }

    @Override
    public final void aaa(gqm gqm2) {
        if (gqm2.ConfigType <= 0) {
            nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage() ConfigType is invalid.");
            return;
        }
        switch (gqm2.ConfigType) {
            case 1: {
                SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(gqm2.afvc);
                if (sFSkillExtension$ExtensionType == null) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(ADD_SKILL_EXTENSION) ExtensionTypeOrdinal is invalid.");
                    return;
                }
                SFSkillExtension sFSkillExtension = dho.aad(gqm2.SkillType, sFSkillExtension$ExtensionType);
                if (sFSkillExtension == null) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(ADD_SKILL_EXTENSION) No extension found for skill '" + kps.dww(gqm2.SkillType) + "'");
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(ADD_SKILL_EXTENSION) No extension found with extensiontype " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                    return;
                }
                if (this.aae(sFSkillExtension.xqv, sFSkillExtension$ExtensionType)) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(ADD_SKILL_EXTENSION) Creature already has extension for skill '" + sFSkillExtension.getSkillName() + "'");
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(ADD_SKILL_EXTENSION) ExtensionType=" + String.valueOf((Object)sFSkillExtension$ExtensionType));
                    return;
                }
                this.aad(new SFSkillExtension(sFSkillExtension.xqv, sFSkillExtension$ExtensionType));
                break;
            }
            case 3: {
                dho.iqo();
                break;
            }
            case 5: {
                SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(gqm2.afvc);
                if (sFSkillExtension$ExtensionType == null) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) ExtensionTypeOrdinal is invalid.");
                    return;
                }
                SFSkillExtension sFSkillExtension = dho.aad(gqm2.SkillType, sFSkillExtension$ExtensionType);
                if (sFSkillExtension == null) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) No extension found for skill '" + kps.dww(gqm2.SkillType) + "'");
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) No extension found with extensiontype " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                    return;
                }
                if (!this.aae(sFSkillExtension.xqv, sFSkillExtension$ExtensionType)) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) Creature doesn't have extension for skill '" + sFSkillExtension.getSkillName() + "'");
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) ExtensionType=" + String.valueOf((Object)sFSkillExtension$ExtensionType));
                    return;
                }
                this.aaa(sFSkillExtension.xqv, new SFSkillExtension$ExtensionType[]{sFSkillExtension$ExtensionType});
                break;
            }
            case 6: {
                if (gqm2.SkillType < 0) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(SET_ALWAYS_FAIL) SkillType is invalid.");
                    return;
                }
                dnc dnc2 = dho.byj(gqm2.SkillType);
                if (dnc2 == null) {
                    dnc2 = new dnc();
                    dnc2.SkillType = gqm2.SkillType;
                    dnc2.xqd = true;
                    dho.aaa(dnc2);
                    break;
                }
                dnc2.xqd = true;
                break;
            }
            case 7: {
                if (gqm2.SkillType < 0) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(SET_ALWAYS_SUCCEED) SkillType is invalid.");
                    return;
                }
                dnc dnc3 = dho.byj(gqm2.SkillType);
                if (dnc3 == null) {
                    dnc3 = new dnc();
                    dnc3.SkillType = gqm2.SkillType;
                    dnc3.xqd = false;
                    dho.aaa(dnc3);
                    break;
                }
                dnc3.xqd = false;
                break;
            }
            case 8: {
                if (gqm2.SkillType < 0) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(SET_LEVEL) SkillType is invalid.");
                    return;
                }
                if (gqm2.SkillLevel < 1.0f || gqm2.SkillLevel > 100.0f) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(SET_LEVEL) SkillLevel is invalid.");
                    return;
                }
                dhf dhf2 = (dhf)this.itf().get(gqm2.SkillType);
                if (dhf2 == null) break;
                if (dhf2 instanceof dhe) {
                    ((dhe)dhf2).aah(gqm2.SkillLevel, true);
                } else {
                    ((djq)dhf2).aai(gqm2.SkillLevel, true);
                }
                if (this.xct.bes() == null) break;
                this.xct.bes().vzr();
                break;
            }
            case 9: {
                if (gqm2.SkillLevel < 1.0f || gqm2.SkillLevel > 100.0f) {
                    nhv.aav(5, "SFSkillManagerServer", "handleSkillConfigMessage(SET_LEVEL_FOR_ALL) SkillLevel is invalid.");
                    return;
                }
                ArrayList arrayList = new ArrayList(this.itf().values());
                for (dhf dhf3 : arrayList) {
                    if (dhf3.getAdvancementRate() <= 0.0f) continue;
                    if (dhf3 instanceof dhe) {
                        ((dhe)dhf3).aah(gqm2.SkillLevel, true);
                        continue;
                    }
                    ((djq)dhf3).aai(gqm2.SkillLevel, true);
                }
                if (this.xct.bes() == null) break;
                this.xct.bes().vzr();
                break;
            }
            default: {
                super.aaa(gqm2);
            }
        }
    }

    public final void aaa(grk grk2) {
        if (grk2.SkillType <= 0) {
            return;
        }
        if (grk2.hjo <= 0) {
            return;
        }
        djq djq2 = (djq)this.bzj(grk2.SkillType);
        if (djq2 == null) {
            return;
        }
        if (!djq2.iml()) {
            return;
        }
        if (djq2.ciu() != grk2.hjo) {
            return;
        }
        djq2.are(grk2.ajsa);
    }

    @Override
    protected final SFGUID itm() {
        return net.acu(net.bpdb, this.axt());
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.xdy != null) {
            this.xct.getMessageDelegator().aoi(this.xdy.getGUID());
        }
        if (this.xdz != null) {
            this.xct.getMessageDelegator().aoi(this.xdz.getGUID());
        }
        if (this.xea != null) {
            this.xct.getMessageDelegator().aoi(this.xea.getGUID());
        }
    }

    public dit itz() {
        if (this.xdy == null) {
            this.xdy = new dit(this);
            this.xdy.setGUID(this.xct.getMessageDelegator().kbu());
            this.xct.getMessageDelegator().aaa(this.xdy);
        }
        return this.xdy;
    }

    public djk iua() {
        if (this.xdz == null) {
            this.xdz = new djk(this);
            this.xdz.setGUID(this.xct.getMessageDelegator().kbu());
            this.xct.getMessageDelegator().aaa(this.xdz);
        }
        return this.xdz;
    }

    public dlo iub() {
        if (this.xea == null) {
            this.xea = new dlo(this);
            this.xea.setGUID(this.xct.getMessageDelegator().kbu());
            this.xct.getMessageDelegator().aaa(this.xea);
        }
        return this.xea;
    }

    public final float aav(int n, boolean bl) {
        if (!this.xct.dph()) {
            return 0.0f;
        }
        if (this.xct.bes() != null && this.xct.bes().axi() != null && this.xct.bes().axi().hgt()) {
            return 0.0f;
        }
        float f = 1.0f;
        dhf dhf2 = this.bzj(n);
        if (dhf2 != null) {
            f = SFSkillConstants.wnn;
        }
        if (SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wdc)) {
            return this.aaa(n, SFSkillConstants.wnp * f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, bl);
        }
        return this.aaa(n, SFSkillConstants.wno * f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, bl);
    }

    public final float aaa(int n, float f, boolean bl) {
        return this.aaa(n, f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, bl);
    }

    public final float aaa(int n, float f, boolean bl, SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes, boolean bl2) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPGain(4) SkillType is invalid.");
            return 0.0f;
        }
        dhf dhf2 = this.bzj(n);
        if (dhf2 == null) {
            return 0.0f;
        }
        return this.aaa(dhf2, f, bl, sFSkillConstants$XPGainParamTypes, bl2, true);
    }

    public final float aaa(dhf dhf2, float f) {
        float f2 = 1.0f;
        if (dhf2 != null && dhf2.cce() < 99.0f) {
            f2 = SFSkillConstants.wnn;
        }
        float f3 = f / 15.0f;
        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdc)) {
            return this.aaa(dhf2.aod(), SFSkillConstants.wnp * f2 * f3 * SFSkillConstants.wnx, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, false);
        }
        return this.aaa(dhf2, SFSkillConstants.wno * f2, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, false, true);
    }

    public final float afa(dhf dhf2) {
        if (!this.xct.dph()) {
            return 0.0f;
        }
        if (this.xct.bes() != null && this.xct.bes().axi() != null && this.xct.bes().axi().hgt()) {
            return 0.0f;
        }
        float f = 1.0f;
        if (dhf2 != null && dhf2.cce() < 99.0f) {
            f = SFSkillConstants.wnn;
        }
        if (SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdc)) {
            return this.aaa(dhf2.aod(), SFSkillConstants.wnp * f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, false);
        }
        return this.aaa(dhf2, SFSkillConstants.wno * f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, false, true);
    }

    public final float aab(dhf dhf2, float f) {
        return this.aaa(dhf2, f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, false, true);
    }

    public final void aac(dhf dhf2, float f) {
        assert (dhf2 != null);
        assert (dhf2.getAdvancementRate() >= 0.0f);
        if (dhf2.iom() == null) {
            return;
        }
        if (dhf2.getAdvancementRate() == 0.0f) {
            return;
        }
        this.iuc();
        int n = dhf2.iom().length;
        for (int i = 0; i < n; ++i) {
            dol dol2 = dhf2.iom()[i];
            if (dol2 instanceof dom) {
                this.aab((dom)dol2, this.xeb, f);
                continue;
            }
            if (dol2 instanceof don) {
                this.aaa((don)dol2, this.xeb, f, false);
                continue;
            }
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() XPHeir for skill '" + dhf2.ioq() + "' has unknown type: ");
            assert (false);
        }
    }

    public final float aaa(dhf dhf2, float f, boolean bl, SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes, boolean bl2, boolean bl3) {
        SFVector3 sFVector3;
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating;
        Object object;
        assert (dhf2 != null);
        assert (dhf2.getAdvancementRate() >= 0.0f);
        if (SFSkillConstants.eqv(dhf2.aod())) {
            if (!this.cklz) {
                this.cklz = true;
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_RESEARCH_ONLY, new nly(dhf2.ios()));
            }
            return 0.0f;
        }
        if (dhf2.getAdvancementRate() == 0.0f) {
            return 0.0f;
        }
        if (!(dhf2 instanceof dhe) && !(dhf2 instanceof djq)) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPGain() Skill '" + dhf2.ioq() + "' is not a passiveskill or a serverskill.");
            assert (false);
            return 0.0f;
        }
        this.iuc();
        boolean bl4 = SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdc);
        float f2 = 0.0f;
        if (SFSkillConstants.bwx(dhf2.aod())) {
            f2 = 100.0f;
        } else {
            object = this.isz().bes();
            assert (object != null);
            if (dhf2 != null && object != null && this.dzx != null) {
                f2 = this.dzx.aaa(dhf2.cce(), dhf2.getAdvancementRate(), this.xeb, bl4, SFSkillConstants.bwy(dhf2.aod()), ((aiq)object).bas());
            }
        }
        if (f2 <= 0.0f) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPGain() XP gained for skill '" + dhf2.ioq() + "' is invalid: " + f2);
            return 0.0f;
        }
        if (f > 0.0f) {
            float f3 = (float)niu.six().ajx(5, 10) / 10.0f;
            if (bl4) {
                f2 *= f3;
            }
            f2 *= f;
            f = 0.0f;
            float f4 = 1.0f;
            if (dhf2 != null && dhf2.cce() < 99.0f) {
                f4 = SFSkillConstants.wnn;
            }
            if (bl) {
                switch (sFSkillConstants$XPGainParamTypes) {
                    case XP_GAIN_AFTER_MONSTER_ATTACK: {
                        f = SFSkillConstants.wns * f4;
                        break;
                    }
                    case XP_GAIN_AFTER_SPELL_ATTACK: {
                        f = SFSkillConstants.wnw * f4;
                        break;
                    }
                    case XP_GAIN_AFTER_SPELL_MONSTER_ATTACK: {
                        f = SFSkillConstants.wnw * SFSkillConstants.wns * f4;
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFSkillManagerServer", "calculateXPGain() Invalid paramtype provided: " + String.valueOf((Object)sFSkillConstants$XPGainParamTypes));
                        assert (false);
                        f = 0.0f;
                    }
                }
            }
        }
        if (this.isy().dph() && (!dhf2.iol() || dhf2.aod() == SFSkillConstants.vyz || dhf2.aod() == SFSkillConstants.vzb || dhf2.aod() == SFSkillConstants.vza) && (object = this.isz().bes()) != null && (sFGamelogicInfo$TileRating = ((aiq)object).ayx().adf()) != null && (sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.CAPITAL_NPC) || sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.LAWFUL_NPC) || sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.LAWFUL_PLAYER_CITY) || sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.LAWLESS_PLAYER_CITY))) {
            return 0.0f;
        }
        if (!bl4 && dhf2.cce() >= 99.9f) {
            f2 = 0.01f;
        }
        object = new SFVector3();
        ((SFVector3)object).setZero();
        if (dhf2.ipa() != null) {
            object = dhf2.ipa();
        }
        if (this.isy().gdz() != null && this.isy().gdz().gav() != null) {
            object = this.isy().gdz().gav();
        }
        if (!dhf2.iol()) {
            float f5 = 60.0f;
            if (dhf2 instanceof djz) {
                f5 = ((djz)dhf2).ivt();
            }
            double d = dhf2.ipc();
            double d2 = this.isy().getMessageDelegator().fcs().TotalTime;
            int n = dhf2.ipb();
            dhf2.bwl(n + 1);
            if (d > 0.0 && d + (double)f5 > d2) {
                if (n > 1) {
                    return 0.0f;
                }
            } else {
                dhf2.afe(d2);
                dhf2.bwl(1);
            }
        }
        if (!(dhf2.iol() && dhf2.aod() != SFSkillConstants.vyz && dhf2.aod() != SFSkillConstants.vzb && dhf2.aod() != SFSkillConstants.vza || (sFVector3 = dhf2.ipa()) == null)) {
            float f6 = ((SFVector3)object).distanceLength(sFVector3);
            if (!dhf2.iol() ? f6 < 1.0f : f6 < 50.0f) {
                return 0.0f;
            }
        }
        dhf2.afh((SFVector3)object);
        return this.aaa(dhf2, f2, f, bl2, bl3, this.aac(sFSkillConstants$XPGainParamTypes));
    }

    public final boolean aaz(float f, float f2) {
        if (this.alw(f) != this.alw(f2)) {
            return true;
        }
        return this.alx(f) < this.alx(f2);
    }

    public void cad(int n) {
        if (n > 0 && n == SFGamelogicInfo.sbz().arm("s_Slayer")) {
            return;
        }
        List list = (List)dho.iqp().get(n);
        if (list == null) {
            return;
        }
        for (Integer n2 : list) {
            this.caf(n2);
        }
    }

    private static boolean aaa(String[] stringArray, String string) {
        for (String string2 : stringArray) {
            if (!string.equalsIgnoreCase(string2)) continue;
            return true;
        }
        return false;
    }

    public void cae(int n) {
        List list = (List)dho.iqp().get(n + 10000);
        if (list == null) {
            return;
        }
        for (Integer n2 : list) {
            if (!djf.aaa(this.xee, SFGamelogicInfo.sbz().dww(n2).toLowerCase())) continue;
            this.caf(n2);
        }
    }

    public void emw(int n) {
        this.abq(n, 1.0f);
    }

    public void abq(int n, float f) {
        dhf dhf2 = (dhf)this.itf().get(n);
        if (dhf2 != null) {
            if (dhf2.cce() != f) {
                dhf2.aku(f);
            }
            return;
        }
        dhf dhf3 = xef.bxw(n);
        if (dhf3 == null) {
            return;
        }
        dhf3.setGUID(this.xct.getMessageDelegator().kbu());
        dhf3.aku(f);
        this.xct.aab(dhf3);
        this.xct.hae().abw(dhf3.getGUID(), dhf3.aod());
    }

    public boolean xgn() {
        return this.fek(SFSkillConstants.copv);
    }

    public boolean fek(int n) {
        if (this.xct.dpd() || n <= 0) {
            return false;
        }
        if (this.itf().containsKey(n)) {
            this.abq(n, 100.0f);
            return false;
        }
        this.abq(n, 100.0f);
        if (!this.itf().containsKey(n)) {
            return false;
        }
        this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        return true;
    }

    public void xgo() {
        if (this.xct.dpd()) {
            return;
        }
        int[] nArray = new int[]{SFSkillConstants.whj, SFSkillConstants.whk, SFSkillConstants.whl, SFSkillConstants.whm, SFSkillConstants.whn, SFSkillConstants.cigp, SFSkillConstants.who, SFSkillConstants.whp, SFSkillConstants.whq, SFSkillConstants.whr, SFSkillConstants.whs};
        boolean bl = false;
        for (int n : nArray) {
            dhf dhf2;
            if (n <= 0 || this.itf().containsKey(n) || !dho.aaf(this.xct, n) || (dhf2 = xef.bxw(n)) == null) continue;
            dhf2.setGUID(this.xct.getMessageDelegator().kbu());
            this.xct.aab(dhf2);
            this.xct.hae().abw(dhf2.getGUID(), dhf2.aod());
            bl = true;
        }
        int[] nArray2 = rno.fed(SFSkillConstants.whj);
        if (nArray2 != null && !this.itf().containsKey(nArray2[0])) {
            for (int i = 1; i < nArray2.length; ++i) {
                if (!this.itf().containsKey(nArray2[i])) continue;
                this.fem(nArray2[i]);
                bl = true;
                break;
            }
        }
        if (bl) {
            this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        }
    }

    public void xgp() {
        if (this.xct.dpd()) {
            return;
        }
        boolean bl = false;
        for (Integer n : djf.aab(this.itf().keySet(), dho.iqp())) {
            dhf dhf2;
            if (qsz.fbf(n) != 0 || !dho.aaf(this.xct, n) || (dhf2 = xef.bxw(n)) == null) continue;
            dhf2.setGUID(this.xct.getMessageDelegator().kbu());
            this.xct.aab(dhf2);
            this.xct.hae().abw(dhf2.getGUID(), dhf2.aod());
            bl = true;
        }
        if (bl) {
            this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        }
    }

    public void xgq() {
        if (this.xct.dpd()) {
            return;
        }
        int n = SFGamelogicInfo.sbz().arm("s_Slayer");
        Map map2 = dho.iqp();
        boolean bl = false;
        for (Integer n2 : new ArrayList(this.itf().keySet())) {
            List list;
            if (n2 == null || n2 == n || (list = (List)map2.get(n2)) == null) continue;
            for (Integer n3 : list) {
                dhf dhf2;
                if (this.itf().containsKey(n3) || qsz.fbf(n3) != 0 || djf.fel(n3) || !dho.aaf(this.xct, n3) || (dhf2 = xef.bxw(n3)) == null) continue;
                dhf2.setGUID(this.xct.getMessageDelegator().kbu());
                this.xct.aab(dhf2);
                this.xct.hae().abw(dhf2.getGUID(), dhf2.aod());
                this.fem(n3);
                bl = true;
            }
        }
        if (bl) {
            this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        }
    }

    static boolean fel(int n) {
        SFTrainingRule sFTrainingRule = dho.byx(n);
        return sFTrainingRule != null && djf.aaa(sFTrainingRule.Requirements);
    }

    private static boolean aaa(del[] delArray) {
        if (delArray == null) {
            return false;
        }
        for (del del2 : delArray) {
            if (del2 instanceof SFRequirementForSkill && ((SFRequirementForSkill)del2).SkillLevel >= 100.0f) {
                return true;
            }
            if (!(del2 instanceof SFRequirementComposite) || !djf.aaa(((SFRequirementComposite)del2).Requirements)) continue;
            return true;
        }
        return false;
    }

    public static List aab(Collection collection, Map map2) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        if (collection == null || map2 == null) {
            return arrayList;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        for (Integer n : collection) {
            List list;
            if (!SFSkillConstants.bwy(n) || (list = (List)map2.get(n)) == null) continue;
            for (Integer n2 : list) {
                if (!sFListItemTree.adz(n2, SFSkillConstants.wdl) || collection.contains(n2) || arrayList.contains(n2)) continue;
                arrayList.add(n2);
            }
        }
        return arrayList;
    }

    public void fem(int n) {
        dhf dhf2;
        int[] nArray = rno.fed(n);
        if (nArray == null || !(this.xct instanceof cux)) {
            return;
        }
        float f = 1.0f;
        for (int n2 : nArray) {
            dhf2 = (dhf)this.itf().get(n2);
            if (dhf2 == null) continue;
            f = Math.max(f, dhf2.cce());
        }
        for (int n2 : nArray) {
            dhf2 = (dhf)this.itf().get(n2);
            if (dhf2 != null) {
                if (!(dhf2.cce() < f) || !(dhf2 instanceof djq)) continue;
                ((djq)dhf2).ama(f);
                continue;
            }
            dhf dhf3 = xef.bxw(n2);
            if (dhf3 == null) {
                nhv.aav(5, "SFSkillManagerServer", "learnWeaponAbilityFamily() '" + kps.dww(n2) + "' has no skill file - its family is taught without it.");
                continue;
            }
            dhf3.setGUID(this.xct.getMessageDelegator().kbu());
            dhf3.aku(f);
            this.xct.aab(dhf3);
            this.xct.hae().abw(dhf3.getGUID(), dhf3.aod());
        }
    }

    private void caf(int n) {
        if (this.itf().containsKey(n)) {
            return;
        }
        if (qsz.fbf(n) != 0) {
            return;
        }
        if (!this.xct.dpd() && !djf.fel(n) && dho.aaf(this.xct, n)) {
            njq njq2;
            dhf dhf2 = xef.bxw(n);
            if (dhf2 == null) {
                nhv.aav(5, "SFSkillManagerServer", "unlockNewSkill() Skill '" + kps.dww(n) + "' is learnable but has no skill file - it cannot be created, so it stays unlearned.");
                return;
            }
            dhf2.setGUID(this.xct.getMessageDelegator().kbu());
            this.xct.aab(dhf2);
            this.xct.hae().abw(dhf2.getGUID(), dhf2.aod());
            this.fem(n);
            if (SFSkillConstants.bwy(n)) {
                this.cad(n);
            }
            if ((njq2 = (njq)SFGamelogicInfo.sbz().dxj(n)).mjr()) {
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_ADDED, new nmc(dhf2.getSkillName()));
            }
            this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
            if (this.xct.bes() != null && this.xct.gdz() != null) {
                this.xct.bes().aaa(n, SFResourceConstants.ucs, this.xct.gdz().gav());
            }
            if (this.xct.bes() != null && this.xct.bes().uvx() != null && n == SFGamelogicInfo.sbz().arm("s_Slayer")) {
                this.xct.bes().uvx().xhy();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final float aaa(int n, float f, boolean bl, SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes, boolean bl2, float f2) {
        this.chlp = f2 > 1.0f ? f2 : 1.0f;
        try {
            float f3 = this.aaa(n, f, bl, sFSkillConstants$XPGainParamTypes, bl2);
            return f3;
        }
        finally {
            this.chlp = 1.0f;
        }
    }

    private float aac(SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes) {
        if (!rke.aaa(sFSkillConstants$XPGainParamTypes)) {
            return 1.0f;
        }
        if (!(this.xct instanceof cuu)) {
            return 1.0f;
        }
        aiq aiq2 = ((cuu)this.xct).bes();
        if (aiq2 == null || aiq2.uwa() == null) {
            return 1.0f;
        }
        float f = aiq2.uwa().lhz();
        return f > 1.0f ? f : 1.0f;
    }

    private void aaa(dhf dhf2, float f, float f2) {
        float f3;
        if (dhf2 == null) {
            return;
        }
        float f4 = f3 = SFGamelogicInfo.sbz().adz(dhf2.aod(), SFSkillConstants.wdc) ? 0.1f : 1.0f;
        if (!djf.abj(f, dhf2.cce(), f3)) {
            return;
        }
        this.aaa(f2 > 1.0f ? SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_SKILL_BOOSTED : SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_SKILL, dhf2.ioq(), dhf2.cce() - f, dhf2.cce(), f2);
    }

    private void aaa(aga aga2, float f, float f2) {
        if (aga2 == null) {
            return;
        }
        if (!djf.abj(f, aga2.aon(), 0.01f)) {
            return;
        }
        this.aaa(f2 > 1.0f ? SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_ATTRIBUTE_BOOSTED : SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_ATTRIBUTE, aga2.anh(), aga2.aon() - f, aga2.aon(), f2);
    }

    private static boolean abj(float f, float f2, float f3) {
        if (f2 <= f || f3 <= 0.0f) {
            return false;
        }
        return Math.floor(f2 / f3) > Math.floor(f / f3);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String string, float f, float f2, float f3) {
        try {
            if (!this.ano() || this.xct == null || this.xct.dpd()) {
                return;
            }
            SFGUID sFGUID = this.ity();
            if (sFGUID == null) {
                return;
            }
            SFGUID sFGUID2 = net.aal(net.bpdb, sFGUID.getNodeID(), this.xct.getGUID().getObjectSpaceGUID());
            euj euj2 = (euj)this.xct.getMessageDelegator().aap(2305, this.xct.getGUID(), sFGUID2);
            euj2.aaf(sFChatConstants$ChatNotificationType);
            DecimalFormat decimalFormat = new DecimalFormat("0.00##");
            boolean bl = sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_ATTRIBUTE || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_ATTRIBUTE_BOOSTED;
            DecimalFormat decimalFormat2 = new DecimalFormat(bl ? "0.00" : "0.#");
            decimalFormat2.setRoundingMode(RoundingMode.DOWN);
            boolean bl2 = sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_SKILL_BOOSTED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_XP_GAIN_ATTRIBUTE_BOOSTED;
            nlg[] nlgArray = new nlg[bl2 ? 4 : 3];
            nlgArray[0] = new nmc(string != null ? string : "Unknown");
            nlgArray[1] = new nmc(decimalFormat.format(f).replace(',', '.'));
            nlgArray[2] = new nmc(decimalFormat2.format(new BigDecimal(Float.toString(f2))).replace(',', '.'));
            if (bl2) {
                int n = Math.round((f3 - 1.0f) * 100.0f);
                nlgArray[3] = new nls(n);
            }
            euj2.agbe = nlgArray;
            this.xct.getMessageDelegator().abd(euj2);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFSkillManagerServer", "sendXPGainNotification() failed for " + String.valueOf((Object)sFChatConstants$ChatNotificationType) + ": " + String.valueOf(throwable));
        }
    }

    private void aaa(dom dom2, float f, float f2, float f3) {
        assert (dom2 != null);
        assert (f2 >= 0.0f);
        aiq aiq2 = this.isz().bes();
        assert (aiq2 != null);
        aga aga2 = (aga)this.xct.gvx().adb(dom2.cdo());
        if (aga2 == null) {
            return;
        }
        if (aga2.aon() > 110.0f) {
            return;
        }
        afu afu2 = this.xct.gvx().adb(dom2.jce());
        if (afu2 == null) {
            return;
        }
        float f4 = this.dzx.aaa(aga2.aon(), afu2.aom(), f, dom2.jcc(), false, false, aiq2.bas());
        if (f4 < 0.0f) {
            return;
        }
        if (f2 > 0.0f) {
            f4 *= f2;
        }
        float f5 = aga2.aon();
        aga2.aaj(f4 *= f3);
        this.aaa(aga2, f5, this.chlp * f3);
        this.cae(aga2.getType());
    }

    private void aaa(don don2, float f, float f2, boolean bl, dhf dhf2, float f3) {
        assert (don2 != null);
        assert (f2 >= 0.0f);
        aiq aiq2 = this.isz().bes();
        assert (aiq2 != null);
        dhf dhf3 = this.bzj(don2.aod());
        if (dhf3 == null) {
            return;
        }
        if (!(dhf3 instanceof dhe) && !(dhf3 instanceof djq)) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() Skill '" + dhf3.ioq() + "' is not a passiveskill or a serverskill.");
            assert (false);
            return;
        }
        boolean bl2 = SFGamelogicInfo.sbz().adz(dhf3.aod(), SFSkillConstants.wdc);
        float f4 = SFSkillConstants.bwx(dhf3.aod()) ? 100.0f : this.dzx.aaa(dhf3.cce(), dhf3.getAdvancementRate(), f, don2.jcc(), bl2, SFSkillConstants.bwy(dhf3.aod()), aiq2.bas());
        if (f4 < 0.0f) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() XP gained for skill '" + dhf3.ioq() + "' is invalid.");
            assert (false);
            return;
        }
        if (f2 > 0.0f) {
            f4 *= f2;
        }
        f4 *= f3;
        if (dhf3 instanceof dhe && dhf2 != null && SFSkillConstants.bwy(dhf2.aod()) && kps.adz(dhf3.aod(), dhf2.aod())) {
            f4 = Math.max(0.0f, dhf2.cce() - dhf3.cce());
        }
        if ((f4 = this.aad(dhf3, f4)) <= 0.0f) {
            return;
        }
        float f5 = dhf3.cce();
        if (dhf3 instanceof dhe) {
            ((dhe)dhf3).akt(f4);
        } else {
            ((djq)dhf3).amb(f4);
        }
        this.aaa(dhf3, f5, this.chlp * f3);
        if (bl) {
            return;
        }
        dol[] dolArray = dhf3.iom();
        if (dolArray == null || dolArray.length == 0) {
            return;
        }
        int n = dolArray.length;
        for (int i = 0; i < n; ++i) {
            if (dolArray[i] instanceof dom) {
                this.aaa((dom)dolArray[i], f, f2, f3);
                continue;
            }
            if (dolArray[i] instanceof don) {
                if (don2.aod() == SFSkillConstants.wgl && !dho.aaf(this.xct, don2.aod())) continue;
                this.aaa((don)dolArray[i], f, f2, true, dhf3, f3);
                continue;
            }
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() XPHeir " + i + " for skill '" + dhf3.ioq() + "' has unknown type: " + String.valueOf(dolArray[i]));
            assert (false);
            return;
        }
    }

    private void aab(dom dom2, float f, float f2) {
        assert (dom2 != null);
        assert (f2 >= 0.0f);
        aiq aiq2 = this.isz().bes();
        assert (aiq2 != null);
        aga aga2 = (aga)this.xct.gvx().adb(dom2.cdo());
        if (aga2 == null) {
            return;
        }
        if (aga2.aon() >= 110.0f) {
            return;
        }
        afu afu2 = this.xct.gvx().adb(dom2.jce());
        if (afu2 == null) {
            return;
        }
        float f3 = this.dzx.aaa(aga2.aon(), afu2.aom(), f2, aiq2.bas());
        if (f3 < 0.0f) {
            return;
        }
        float f4 = aga2.aon();
        aga2.aaj(f3);
        this.aaa(aga2, f4, this.chlp);
        this.cae(aga2.getType());
    }

    private void aaa(don don2, float f, float f2, boolean bl) {
        assert (don2 != null);
        assert (f2 >= 0.0f);
        aiq aiq2 = this.isz().bes();
        assert (aiq2 != null);
        dhf dhf2 = this.bzj(don2.aod());
        if (dhf2 == null) {
            return;
        }
        if (!(dhf2 instanceof dhe) && !(dhf2 instanceof djq)) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() Skill '" + dhf2.ioq() + "' is not a passiveskill or a serverskill.");
            assert (false);
            return;
        }
        float f3 = this.dzx.aaa(dhf2.cce(), dhf2.getAdvancementRate(), f2, aiq2.bas());
        if (f3 < 0.0f) {
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() XP gained for skill '" + dhf2.ioq() + "' is invalid.");
            assert (false);
            return;
        }
        if ((f3 = this.aad(dhf2, f3)) <= 0.0f) {
            return;
        }
        float f4 = dhf2.cce();
        if (dhf2 instanceof dhe) {
            ((dhe)dhf2).akt(f3);
        } else {
            ((djq)dhf2).amb(f3);
        }
        this.aaa(dhf2, f4, this.chlp);
        if (bl) {
            return;
        }
        dol[] dolArray = dhf2.iom();
        if (dolArray == null || dolArray.length == 0) {
            return;
        }
        int n = dolArray.length;
        for (int i = 0; i < n; ++i) {
            if (dolArray[i] instanceof dom) {
                this.aab((dom)dolArray[i], f, f2);
                continue;
            }
            if (dolArray[i] instanceof don) {
                this.aaa((don)dolArray[i], f, f2, true);
                continue;
            }
            nhv.aav(5, "SFSkillManagerServer", "calculateXPHeirSkillXPGain() XPHeir " + i + " for skill '" + dhf2.ioq() + "' has unknown type: " + String.valueOf(dolArray[i]));
            assert (false);
            return;
        }
    }

    private void iuc() {
        float f = 0.0f;
        for (dhf dhf2 : this.itf().values()) {
            if (dhf2.cce() < 0.0f) {
                nhv.aav(5, "SFSkillManagerServer", "computeCompetenceLevel() Skill '" + dhf2.ioq() + "' has invalid level.");
                assert (false);
                continue;
            }
            if (dhf2.ftn() < 0.0f) {
                nhv.aav(5, "SFSkillManagerServer", "computeCompetenceLevel() Skill '" + dhf2.ioq() + "' has invalid importance.");
                continue;
            }
            if (dhf2.ftn() == 0.0f) continue;
            f += dhf2.ftn();
        }
        this.xeb = f;
    }

    private float alv(float f) {
        return f - this.alw(f);
    }

    private float alw(float f) {
        return (float)Math.floor(f);
    }

    private float alx(float f) {
        float f2 = this.alv(f) * 10.0f;
        return this.alw(f2);
    }

    private final float aaa(dhf dhf2, float f, float f2, boolean bl, boolean bl2, float f3) {
        dol[] dolArray;
        assert (dhf2 != null);
        assert (dhf2.getAdvancementRate() > 0.0f);
        assert (f > 0.0f);
        assert (f2 >= 0.0f);
        if (this.xct.gvx().ada(1344)) {
            return 0.0f;
        }
        f *= f3;
        if ((f = this.aad(dhf2, f)) <= 0.0f) {
            return 0.0f;
        }
        if (dhf2.iox()) {
            if (SFSkillConstants.bxh(dhf2.aod())) {
                if (dhf2 instanceof dhe) {
                    ((dhe)dhf2).ioh();
                } else {
                    ((djq)dhf2).iuj();
                }
            }
        } else {
            float f4 = dhf2.cce();
            if (dhf2 instanceof dhe) {
                ((dhe)dhf2).akt(f);
            } else {
                ((djq)dhf2).amb(f);
            }
            this.aaa(dhf2, f4, this.chlp * f3);
        }
        if ((dolArray = dhf2.iom()) == null || dolArray.length == 0) {
            return f;
        }
        if (bl2) {
            int n = dolArray.length;
            for (int i = 0; i < n; ++i) {
                if (dolArray[i] instanceof dom) {
                    this.aaa((dom)dolArray[i], this.xeb, f2, f3);
                    continue;
                }
                if (dolArray[i] instanceof don) {
                    if (bl && !SFSkillConstants.bww(((don)dolArray[i]).aod())) continue;
                    this.aaa((don)dolArray[i], this.xeb, f2, false, null, f3);
                    continue;
                }
                nhv.aav(5, "SFSkillManagerServer", "giveXPToSkill() Xp heir " + i + " for skill '" + dhf2.ioq() + "' has unknown type: " + String.valueOf(dolArray[i]));
                assert (false);
            }
        }
        return f;
    }

    void aaa(dom dom2, float f) {
        aiq aiq2 = this.isz().bes();
        assert (aiq2 != null);
        aga aga2 = (aga)this.xct.gvx().adb(dom2.cdo());
        if (aga2 == null) {
            return;
        }
        if (aga2.aon() > 110.0f) {
            return;
        }
        afu afu2 = this.xct.gvx().adb(dom2.jce());
        if (afu2 == null) {
            return;
        }
        float f2 = this.dzx.aaa(aga2.aon(), afu2.aom(), this.xeb, dom2.jcc(), false, false, aiq2.bas());
        if (f2 < 0.0f) {
            return;
        }
        if (f > 0.0f) {
            f2 *= f;
        }
        float f3 = aga2.aon();
        aga2.aaj(f2);
        this.aaa(aga2, f3, this.chlp);
        this.cae(aga2.getType());
    }

    void aaa(don don2, float f, boolean bl, dhf dhf2) {
        aiq aiq2 = this.isz().bes();
        assert (aiq2 != null);
        dhf dhf3 = this.bzj(don2.aod());
        if (dhf3 == null) {
            return;
        }
        if (!(dhf3 instanceof dhe) && !(dhf3 instanceof djq)) {
            nhv.aav(5, "SFSkillManagerServer", "updateXPHeirSkillXPGainForResearch() Skill '" + dhf3.ioq() + "' is not a passiveskill or a serverskill.");
            assert (false);
            return;
        }
        boolean bl2 = SFGamelogicInfo.sbz().adz(dhf3.aod(), SFSkillConstants.wdc);
        float f2 = SFSkillConstants.bwx(dhf3.aod()) ? 100.0f : this.dzx.aaa(dhf3.cce(), dhf3.getAdvancementRate(), this.xeb, don2.jcc(), bl2, SFSkillConstants.bwy(dhf3.aod()), aiq2.bas());
        if (f2 < 0.0f) {
            nhv.aav(5, "SFSkillManagerServer", "updateXPHeirSkillXPGainForResearch() XP gained for skill '" + dhf3.ioq() + "' is invalid.");
            assert (false);
            return;
        }
        if (f > 0.0f) {
            f2 *= f;
        }
        if (dhf3 instanceof dhe) {
            if (dhf2 != null && SFGamelogicInfo.sbz().adz(dhf3.aod(), dhf2.aod())) {
                f2 = dhf2.cce() - dhf3.cce();
            }
            ((dhe)dhf3).akt(f2);
        } else {
            ((djq)dhf3).amb(f2);
        }
        if (bl) {
            return;
        }
        dol[] dolArray = dhf3.iom();
        if (dolArray == null || dolArray.length == 0) {
            return;
        }
        int n = dolArray.length;
        for (int i = 0; i < n; ++i) {
            if (dolArray[i] instanceof dom) {
                this.aaa((dom)dolArray[i], this.xeb, f, 1.0f);
                continue;
            }
            if (dolArray[i] instanceof don) {
                if (don2.aod() == SFSkillConstants.wgl && !dho.aaf(this.xct, don2.aod())) continue;
                this.aaa((don)dolArray[i], this.xeb, f, true, dhf3, 1.0f);
                continue;
            }
            nhv.aav(5, "SFSkillManagerServer", "updateXPHeirSkillXPGainForResearch() XPHeir " + i + " for skill '" + dhf3.ioq() + "' has unknown type: " + String.valueOf(dolArray[i]));
            assert (false);
            return;
        }
    }

    public final void aaa(bae bae2) {
        if (bae2 == null) {
            return;
        }
        if (this.xec.containsKey(bae2.cik())) {
            return;
        }
        this.xec.put(bae2.cik(), bae2);
        this.xct.aac(14, bae2.cip(), bae2.ciq());
    }

    public final float cag(int n) {
        if (n <= 0) {
            return 0.0f;
        }
        if (this.xec.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (bae bae2 : this.xec.values()) {
            bad bad2;
            if (bae2.cjr() != n || !(bae2 instanceof bad) || !((bad2 = (bad)bae2).cih() > f)) continue;
            f = bad2.cih();
        }
        return f;
    }

    public final void bbf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        bae bae2 = (bae)this.xec.remove(sFGUID);
        if (bae2 == null) {
            return;
        }
        this.xct.aac(15, bae2.cip(), bae2.ciq());
    }

    public final void aad(djq djq2) {
        if (this.xed != null) {
            this.xed.aab(djq2);
        }
    }

    public final void aaa(ayx ayx2) {
        this.xed = ayx2;
    }

    public final boolean aaa(int n, float f, int n2, int n3, float f2) {
        dhf dhf2 = this.bzj(n2);
        if (dhf2 == null) {
            nhv.aav(5, "SFSkillManagerServer", "registerResearchItem() player does not have this skill.");
            return false;
        }
        dhn dhn2 = new dhn();
        dhn2.aai(n);
        dhn2.ald(f);
        dhn2.aep(n2);
        dhn2.bya(n3);
        dhn2.alc(f2);
        dhn2.aex(dhf2);
        aiq aiq2 = this.xct.bes();
        if (aiq2 == null) {
            return false;
        }
        return aiq2.axm().aaa(dhn2);
    }

    @Override
    protected void aaa(dik dik2) {
        assert (dik2 != null);
        ekm ekm2 = this.xct.getMessageDelegator();
        hds hds2 = (hds)ekm2.aap(12038, this.xct.getGUID(), net.boyy);
        hds2.afnn = 4;
        hds2.goz = 1;
        hds2.akjb = dik2;
        ekm2.abd(hds2);
    }

    @Override
    protected void aab(dik dik2) {
        assert (dik2 != null);
        ekm ekm2 = this.xct.getMessageDelegator();
        hds hds2 = (hds)ekm2.aap(12038, this.xct.getGUID(), net.boyy);
        hds2.afnn = 4;
        hds2.goz = 2;
        hds2.akjb = dik2;
        ekm2.abd(hds2);
    }
}

