// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class clh
extends cgf
implements cgj,
cjv,
djc {
    public static final double pyu = 1.0;
    public static final float pyv = 10.0f;
    private double pyw = 0.0;
    private int pyx = 0;
    private int pyy = 0;
    private LinkedList pyz = ner.rzo();
    private LinkedList pza = ner.rzo();
    private mhp pzb = null;
    private mhp pzc = null;
    private int pxo = -1;
    private int pxn = -1;
    private List pzd = null;
    public final aiq pze;
    private final Map pzf = ner.rzk();

    public clh(aiq aiq2) {
        this.pze = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.pyw + 1.0 > sFGameTime.TotalTime) {
            return;
        }
        this.pyw += 1.0;
        if (this.pyw + 1.0 < sFGameTime.TotalTime) {
            this.pyw = sFGameTime.TotalTime;
        }
        this.gix();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.giv();
        this.pyw = this.MessageDelegator.fcs().TotalTime - 1.0;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.aad((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.aae((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.Initialized) {
            if (this.pzd == null) {
                this.pzd = ner.rzo();
            }
            this.pzd.add(sFMessageBase);
            return;
        }
        switch (sFMessageBase.kor()) {
            case 26625: {
                this.aab((gbn)sFMessageBase);
                break;
            }
            case 26627: {
                this.aaa((gbp)sFMessageBase);
                break;
            }
            case 26629: {
                this.aaa((gbv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void giv() {
        if (!this.Initialized) {
            assert (false);
            return;
        }
        if (this.pzd != null) {
            for (SFMessageBase sFMessageBase : this.pzd) {
                this.receiveMessage(sFMessageBase);
            }
            this.pzd = null;
        }
    }

    private final void aab(gbn gbn2) {
        gbo gbo2 = (gbo)this.MessageDelegator.aap(26626, this.getGUID(), gbn2.pzh);
        gbo2.airs = gbn2.fnr;
        gbo2.nhn = gbn2.nhn;
        gbo2.dqb = gbn2.dqb;
        if (this.pzf.containsKey(gbn2.pzh)) {
            gbo2.aifg = 1;
            this.MessageDelegator.abc(gbo2);
            return;
        }
        int n = this.abp(gbn2.pzh, gbn2.fnr);
        if (n == 0) {
            gbo2.aifg = 3;
            this.MessageDelegator.abc(gbo2);
            return;
        }
        cli cli2 = new cli(this, gbn2.pzh, gbn2.aej());
        cli2.pzj = n;
        this.pzf.put(cli2.pzh, cli2);
        gbo2.aoo = this.pze.azv();
        gbo2.airt = n;
        gbo2.dqb = this.pze.awb();
        gbo2.pyf = this.pze.axw();
        gbo2.pye = this.pze.axu();
        gbo2.pyg = this.pze.axi() != null ? this.pze.axi().getResourceType() : this.pze.axs();
        this.giw();
        this.MessageDelegator.abc(gbo2);
        if (this.pzf.size() == 1) {
            this.pyy = 0;
        }
    }

    private final void aaa(gbp gbp2) {
        gbq gbq2 = (gbq)this.MessageDelegator.aap(26628, this.getGUID(), gbp2.aej());
        gbq2.nhn = gbp2.nhn;
        cli cli2 = (cli)this.pzf.remove(gbp2.aej());
        if (cli2 == null) {
            gbq2.aifg = 2;
        } else {
            this.giw();
        }
        this.MessageDelegator.abc(gbq2);
    }

    private final void aad(lzy lzy2) {
        cli cli2 = (cli)this.pzf.remove(lzy2.acon);
        if (cli2 == null) {
            return;
        }
        this.giw();
    }

    private final void aaa(gbv gbv2) {
        gbw gbw2 = (gbw)this.MessageDelegator.aap(26630, this.getGUID(), gbv2.aej());
        gbw2.airs = gbv2.fnr;
        cli cli2 = (cli)this.pzf.get(gbv2.aej());
        if (cli2 == null) {
            gbw2.aifg = 2;
            this.MessageDelegator.abc(gbw2);
            return;
        }
        int n = this.abp(cli2.pzi, gbv2.fnr);
        if (n == 0) {
            gbw2.aifg = 3;
            this.MessageDelegator.abc(gbw2);
            return;
        }
        gbw2.pzj = n;
        cli2.pzj = n;
        this.MessageDelegator.abc(gbw2);
        this.giw();
    }

    private final int abp(SFGUID sFGUID, int n) {
        return n & 0x1F;
    }

    private final void giw() {
        int n;
        int n2 = 0;
        for (cli cli2 : this.pzf.values()) {
            n2 |= cli2.pzj;
        }
        if (n2 == this.pyx) {
            return;
        }
        for (int i = 0; i < 32 && ((n = 1 << i) & 0x1F) != 0; ++i) {
            boolean bl;
            boolean bl2 = (this.pyx & n) != 0;
            boolean bl3 = bl = (n2 & n) != 0;
            if (bl2 == bl) continue;
            this.pyx = bl ? (this.pyx |= n) : (this.pyx &= ~n);
            this.aak(n, bl);
        }
        assert (n2 == this.pyx);
    }

    private final void aak(int n, boolean bl) {
        switch (n) {
            case 4: {
                cux cux2 = this.pze.axi();
                if (cux2 != null && cux2.gdz() != null && cux2.gdz() instanceof cjt) {
                    ((cjt)cux2.gdz()).aaa(bl ? this : null);
                }
                this.pyz.clear();
                break;
            }
            case 8: {
                cux cux3 = this.pze.axi();
                if (cux3 != null && cux3.had() != null) {
                    cux3.had().aaa(this);
                }
                this.pza.clear();
                break;
            }
        }
    }

    private final float aaa(afo afo2, int n) {
        afm afm2 = afo2.acx(n);
        if (afm2 instanceof afu) {
            return ((afu)afm2).aom();
        }
        return 0.0f;
    }

    private final void gix() {
        Object object;
        Object object22;
        Object object3;
        Object object4;
        ++this.pyy;
        if (this.pzf.isEmpty()) {
            return;
        }
        cux cux2 = this.pze.axi();
        gca gca2 = (gca)this.MessageDelegator.aap(26631, this.getGUID(), this.getGUID());
        gca2.pwy = this.MessageDelegator.fcs().TotalTime;
        if ((this.pyx & 1) != 0 && cux2 != null && cux2.gdz() != null && cux2.gdz().gaw() != null) {
            gca2.aisn |= 1;
            gca2.Position = cux2.gdz().gav();
        }
        if ((this.pyx & 2) != 0 && cux2 != null && cux2.hah() != null && cux2.hah().goy() != null && cux2.had() != null && cux2.gvz() != null) {
            object4 = cux2.hah().goy();
            gca2.aisn |= 2;
            gca2.pxb = ((cnw)object4).gni();
            gca2.pxc = ((cnw)object4).gnj();
            gca2.haw = ((cnw)object4).gnk();
            gca2.pxd = ((cnw)object4).gnl();
            gca2.pxe = ((cnw)object4).gnm();
            gca2.pxf = ((cnw)object4).gnn();
            gca2.pxg = ((cnw)object4).gno();
            gca2.pxh = cux2.hab();
            object3 = cux2.had().bzj(SFSkillConstants.wgd);
            if (object3 != null) {
                gca2.pxi = cuq.aaa((cuu)cux2, 1.0f);
            }
            gca2.jtn = this.pze.ava();
            gca2.fjk = this.pze.awc();
            gca2.jhb = this.aaa(cux2.gvz(), 352);
            gca2.jhc = this.aaa(cux2.gvz(), 354);
            gca2.jia = this.aaa(cux2.gvz(), 400);
            gca2.jib = this.aaa(cux2.gvz(), 402);
            gca2.jhk = this.aaa(cux2.gvz(), 384);
            gca2.jhl = this.aaa(cux2.gvz(), 386);
            boolean bl = gca2.pxj = this.pze.bak() > 1.0;
            if (gca2.pxj) {
                gca2.pxk = this.MessageDelegator.fcs().TotalTime - this.pze.bak();
            }
        }
        if ((this.pyx & 4) != 0 && cux2 != null && cux2.gdz() != null && cux2.gdz() instanceof cjt) {
            gca2.aisn |= 4;
            ((cjt)cux2.gdz()).aaa(this);
            gca2.aiso = this.pyz.toArray(new cla[this.pyz.size()]);
            this.pyz.clear();
        }
        if ((this.pyx & 8) != 0 && cux2 != null && cux2.had() != null) {
            gca2.aisn |= 8;
            cux2.had().aaa(this);
            gca2.aisp = this.pza.toArray(new clj[this.pza.size()]);
            this.pza.clear();
        }
        if ((this.pyx & 0x10) != 0) {
            if (cux2 != null && cux2.gdz() != null) {
                this.giy();
            } else {
                this.pxo = -1;
                this.pxn = -1;
            }
            if (this.pxo >= 0) {
                gca2.aisn |= 0x10;
                gca2.pxo = this.pxo;
                gca2.pxn = this.pxn;
            }
        }
        object4 = ner.rzu();
        for (Object object22 : this.pzf.keySet()) {
            gca gca3 = gca2.lgp();
            gca3.bfa((SFGUID)object22);
            this.MessageDelegator.abc(gca3);
            object4.add(((cli)this.pzf.get((Object)object22)).pzi.getObjectSpaceGUID());
        }
        if (SFDarkfallConfig.sah()) {
            return;
        }
        object3 = ner.rzt();
        object3.put("TS", "NOW()");
        object3.put("Sequence", "" + this.pyy);
        object3.put("GameID", "" + SFDarkfallConfig.abkw);
        object3.put("WorldID", "" + SFDarkfallConfig.abkx);
        object3.put("CharacterID", "" + this.pze.getGUID().getObjectSpaceGUID());
        object3.put("GameTime", "" + gca2.pwy);
        object3.put("Elements", "" + gca2.aisn);
        object3.put("PositionX", gca2.Position == null ? "null" : "" + gca2.Position.x);
        object3.put("PositionY", gca2.Position == null ? "null" : "" + gca2.Position.y);
        object3.put("PositionZ", gca2.Position == null ? "null" : "" + gca2.Position.z);
        object3.put("FlyingMode", "" + gca2.pxb);
        object3.put("LeaningMode", "" + gca2.pxc);
        object3.put("LifeMode", "" + gca2.haw);
        object3.put("MovementMode", "" + gca2.pxd);
        object3.put("PostureMode", "" + gca2.pxe);
        object3.put("WaterContactMode", "" + gca2.pxf);
        object3.put("WeaponMode", "" + gca2.pxg);
        object3.put("Encumbered", gca2.pxh ? "1" : "0");
        object3.put("RunSpeedFactor", "" + gca2.pxi);
        object3.put("ClanAccessLevel", "" + gca2.jtn);
        object3.put("Health", "" + gca2.jhb);
        object3.put("HealthMax", "" + gca2.jhc);
        object3.put("Stamina", "" + gca2.jia);
        object3.put("StaminaMax", "" + gca2.jib);
        object3.put("Mana", "" + gca2.jhk);
        object3.put("ManaMax", "" + gca2.jhl);
        object3.put("LoggedIn", gca2.pxj ? "1" : "0");
        object3.put("OnlineTime", "" + gca2.pxk);
        object3.put("ResourceTypeAbove", "" + gca2.pxo);
        object3.put("ResourceTypeBelow", "" + gca2.pxn);
        if (gca2.fjk == null) {
            object3.put("ClanName", "null");
        } else {
            object3.put("ClanName", "\"" + dzm.atb(gca2.fjk) + "\"");
        }
        if (gca2.aiso == null || gca2.aiso.length == 0) {
            object3.put("AnimationStates", "\"\"");
        } else {
            object22 = new StringBuilder();
            for (int i = 0; i < gca2.aiso.length; ++i) {
                object = gca2.aiso[i];
                if (i != 0) {
                    ((StringBuilder)object22).append(",");
                }
                ((StringBuilder)object22).append(((cla)object).pwy);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((cla)object).pwx);
            }
            object3.put("AnimationStates", "\"" + ((StringBuilder)object22).toString() + "\"");
        }
        if (gca2.aisp == null || gca2.aisp.length == 0) {
            object3.put("SkillHistory", "\"\"");
        } else {
            object22 = new StringBuilder();
            for (int i = 0; i < gca2.aisp.length; ++i) {
                object = gca2.aisp[i];
                if (i != 0) {
                    ((StringBuilder)object22).append(",");
                }
                ((StringBuilder)object22).append(((clj)object).pzn);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((clj)object).pzl);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((clj)object).pzm);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((clj)object).pzk ? 1 : 0);
            }
            object3.put("SkillHistory", "\"" + ((StringBuilder)object22).toString() + "\"");
        }
        if (object4.isEmpty()) {
            object3.put("ConnectedGMs", "");
        } else {
            object22 = new StringBuilder();
            int n = 0;
            object = object4.iterator();
            while (object.hasNext()) {
                Object object5 = (Integer)object.next();
                if (n != 0) {
                    ((StringBuilder)object22).append(",");
                }
                ((StringBuilder)object22).append((Integer)object5);
                ++n;
            }
            object3.put("ConnectedGMs", "\"" + ((StringBuilder)object22).toString() + "\"");
        }
        object22 = "INSERT INTO monitor(";
        int n = 0;
        for (Object object5 : object3.keySet()) {
            object22 = n > 0 ? (String)object22 + "," + (String)object5 : (String)object22 + (String)object5;
            ++n;
        }
        object22 = (String)object22 + ") VALUES (";
        n = 0;
        for (Object object5 : object3.values()) {
            object22 = n > 0 ? (String)object22 + "," + (String)object5 : (String)object22 + (String)object5;
            ++n;
        }
        object22 = (String)object22 + ")";
        object = (mam)this.MessageDelegator.aaq(259, SFGUID.RESERVED_GUID, net.bovo);
        ((mam)object).blg("Darkfall");
        ((mam)object).dmf(0);
        ((mam)object).blh((String)object22);
        this.MessageDelegator.aab((SFMiddlewareMessage)object);
    }

    private final void giy() {
        SFVector3 sFVector3;
        cjc cjc2;
        if (this.pzb == null) {
            this.pzb = (mhp)this.MessageDelegator.aae(2818);
            this.pzb.GUID = this.MessageDelegator.kbu();
            this.pzb.bme(true);
            this.pzb.bmf(true);
            this.pzb.afs = this.GUID;
            this.pzb.bkqx = 0;
            this.pzb.dpn(2);
            this.pzb.dpo(2);
            cjc2 = this.pze.axi().gdz();
            sFVector3 = cjc2.gav();
            sFVector3.y += 1.0f;
            this.pzb.afs(sFVector3);
            this.pzb.agl(new SFVector3(0.0f, 1.0f, 0.0f));
            this.pzb.setLength(10.0f);
            this.MessageDelegator.aaa(this.pzb);
        }
        if (this.pzc == null) {
            this.pzc = (mhp)this.MessageDelegator.aae(2818);
            this.pzc.GUID = this.MessageDelegator.kbu();
            this.pzc.bme(true);
            this.pzc.bmf(true);
            this.pzc.afs = this.GUID;
            this.pzc.bkqx = 0;
            this.pzc.dpn(2);
            this.pzc.dpo(2);
            cjc2 = this.pze.axi().gdz();
            sFVector3 = cjc2.gav();
            sFVector3.y += 1.0f;
            this.pzc.afs(sFVector3);
            this.pzc.agl(new SFVector3(0.0f, -1.0f, 0.0f));
            this.pzc.setLength(10.0f);
            this.MessageDelegator.aaa(this.pzc);
        }
    }

    private final void aae(mrn mrn2) {
        int n;
        SFVector3 sFVector3;
        float f;
        if (this.pzb == null && this.pzc == null) {
            return;
        }
        if (this.pze.axi() == null || this.pze.axi().gdz() == null) {
            if (this.pzb != null && mrn2.agm.equals(this.pzb.GUID)) {
                this.MessageDelegator.bel(this.pzb.GUID);
                this.pzb = null;
            }
            if (this.pzc != null && mrn2.agm.equals(this.pzc.GUID)) {
                this.MessageDelegator.bel(this.pzc.GUID);
                this.pzc = null;
            }
            return;
        }
        cjc cjc2 = this.pze.axi().gdz();
        if (this.pzb != null && mrn2.agm.equals(this.pzb.GUID)) {
            this.pxo = 0;
            f = 30.0f;
            sFVector3 = this.pzb.jhn();
            if (mrn2.aghs != null) {
                for (n = 0; n < mrn2.aghs.length; ++n) {
                    if (mrn2.ajev[n].equals(cjc2.gau()) || SFDarkfallConfig.sah() && mrn2.ajev[n].getNodeID() >= 1024 || this.pxo > 0 && !(Math.abs(mrn2.bldl[n]) < f)) continue;
                    this.pxo = mrn2.ResourceTypes[n];
                    f = Math.abs(mrn2.bldl[n]);
                }
            }
            this.MessageDelegator.bel(this.pzb.GUID);
            this.pzb = null;
        }
        if (this.pzc != null && mrn2.agm.equals(this.pzc.GUID)) {
            this.pxn = 0;
            f = 30.0f;
            sFVector3 = this.pzc.jhn();
            if (mrn2.aghs != null) {
                for (n = 0; n < mrn2.aghs.length; ++n) {
                    if (mrn2.ajev[n].equals(cjc2.gau()) || SFDarkfallConfig.sah() && mrn2.ajev[n].getNodeID() >= 1024 || this.pxn > 0 && !(Math.abs(mrn2.bldl[n]) < f)) continue;
                    this.pxn = mrn2.ResourceTypes[n];
                    f = Math.abs(mrn2.bldl[n]);
                }
            }
            this.MessageDelegator.bel(this.pzc.GUID);
            this.pzc = null;
        }
    }

    @Override
    public void beg(int n) {
        if ((this.pyx & 4) != 0) {
            this.pyz.add(new cla(n, this.MessageDelegator.fcs().TotalTime));
        } else if (!this.pyz.isEmpty()) {
            this.pyz.clear();
        }
    }

    @Override
    public void aaf(SFActiveSkill sFActiveSkill) {
        if ((this.pyx & 8) != 0) {
            dnf[] dnfArray = sFActiveSkill.ioi().bzt(sFActiveSkill.aod());
            this.pza.add(new clj(true, sFActiveSkill, dnfArray, this.MessageDelegator.fcs().TotalTime));
        } else if (!this.pza.isEmpty()) {
            this.pza.clear();
        }
    }

    @Override
    public void aag(SFActiveSkill sFActiveSkill) {
        if ((this.pyx & 8) != 0) {
            dnf[] dnfArray = sFActiveSkill.ioi().bzt(sFActiveSkill.aod());
            this.pza.add(new clj(false, sFActiveSkill, dnfArray, this.MessageDelegator.fcs().TotalTime));
        } else if (!this.pza.isEmpty()) {
            this.pza.clear();
        }
    }
}

