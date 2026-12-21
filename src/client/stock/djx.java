// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class djx
extends djz {
    private static final float xgl = 0.1f;
    private int gsl = 0;
    private SFVector3 SourcePosition = null;
    private float xgm = Float.NaN;
    private int xgn = 0;
    private final rcp clkg = new rcp();

    public int ghu() {
        return this.gsl;
    }

    public void amn(int n) {
        this.gsl = n;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 14081: {
                gbc gbc2 = (gbc)sFMessageBase;
                try {
                    this.aaa(gbc2);
                    break;
                }
                finally {
                    this.clkg.ess(gbc2.hjo);
                }
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aac(dnq dnq2) {
        assert (this.SourcePosition != null);
        super.aac(dnq2);
        dnq2.SourcePosition = this.SourcePosition;
        dnq2.cljz = this.clkg.esr(dnq2.hjo);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        djx djx2 = (djx)dhf2;
        djx2.amn(this.gsl);
    }

    @Override
    protected void ivg() {
        if (this.ivh()) {
            nhv.aav(2, "SFContainerMissileSpell", "findTargetObjects() Caster descended during cast while in water; fizzling missile spawn for skill '" + this.ioq() + "'");
            this.vuo = true;
            this.rcs.aeu(this.SkillType, this.SkillType);
            this.can(this.hjo);
            return;
        }
        if (this.vul.xoo) {
            assert (this.vul.nev != null);
            assert (this.vul.nex != null);
            this.aav(this.vul.nev, this.vul.nex);
        } else {
            this.aav(this.rcs.bzy(this.SkillType), this.rcs.isy().gdz().gax());
        }
    }

    @Override
    public void imm() {
        super.imm();
        this.SourcePosition = null;
        this.xgm = Float.NaN;
        this.xgn = 0;
    }

    @Override
    public void aad(grh grh2) {
        super.aad(grh2);
        if (this.rcs == null || this.rcs.isy() == null) {
            return;
        }
        if (this.rcs.isy().gdz() == null) {
            return;
        }
        if (this.rcs.isy().hah() == null) {
            return;
        }
        if (this.rcs.isy().hah().goy() == null) {
            return;
        }
        SFVector3 sFVector3 = this.rcs.bzy(this.SkillType);
        if (sFVector3 != null) {
            this.xgm = sFVector3.y;
        }
        this.xgn = this.rcs.isy().hah().goy().gnn();
    }

    private boolean ivh() {
        float f;
        boolean bl;
        if (Float.isNaN(this.xgm)) {
            return false;
        }
        if (this.rcs == null || this.rcs.isy() == null) {
            return false;
        }
        if (this.rcs.isy().haf() != null && this.rcs.isy().haf().aad(SFSkillExtension$ExtensionType.ALLOW_FIRING_UNDER_WATER)) {
            return false;
        }
        boolean bl2 = bl = this.xgn == 3 || this.xgn == 4;
        if (!bl) {
            return false;
        }
        if (this.vul.xoo && this.vul.nev != null) {
            f = this.vul.nev.y;
        } else {
            SFVector3 sFVector3 = this.rcs.bzy(this.SkillType);
            if (sFVector3 == null) {
                return false;
            }
            f = sFVector3.y;
        }
        return this.xgm - f > 0.1f;
    }

    private void aav(SFVector3 sFVector3, nir nir2) {
        this.clkg.aaj(this.hjo, this.wfw());
        assert (this.xgr != null);
        assert (this.xgr instanceof dob);
        dob dob2 = (dob)this.xgr;
        if (ddt.txx) {
            SFVector3 sFVector32 = this.rcs.isy().gdz().gav();
            gbc gbc2 = (gbc)this.MessageDelegator.aap(14081, this.GUID, this.GUID);
            gbc2.agbd = 2;
            gbc2.gsl = this.gsl;
            gbc2.SourcePosition = sFVector32;
            gbc2.nla = this.rcs.isy().getGUID();
            gbc2.dho = this.rcs.isy().gdz().getGUID();
            gbc2.ResourceType = this.rcs.isy().getResourceType();
            gbc2.TargetPosition = sFVector32;
            gbc2.hjo = this.hjo;
            gbc2.SkillLevel = this.ioo();
            gbc2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
            this.MessageDelegator.abc(gbc2);
            return;
        }
        cky cky2 = new cky();
        cky2.setGUID(this.MessageDelegator.azx(net.boxo));
        cky2.avl(this.GUID);
        cky2.amm(this.iun());
        cky2.apa(this.hjo);
        cky2.abx(this.ioo());
        cky2.bev(this.gsl);
        cky2.adw(this.wfw());
        cky2.aec(sFVector3);
        cky2.aaq(nir2);
        cky2.aei(this.MessageDelegator.fcs().TotalTime);
        cky2.aed(dob2.StartDirection);
        cky2.air(this.ioo() / 100.0f);
        cky2.aaj(this.ivn());
        if (this.rcs.aae(this.SkillType, SFSkillExtension$ExtensionType.FASTER_MISSILE)) {
            cky2.ais(1.4f);
        }
        if (this.rcs.aae(this.SkillType, SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL)) {
            cky2.aiq(2.0f);
        }
        cky2.bwr(qsz.anw(this.rcs.isy().getResourceType(), this.SkillType));
        cky2.bws(qsz.aam(this.rcs.isy().getResourceType(), this.SkillType, true));
        this.MessageDelegator.aaa(cky2);
    }

    private void aaa(gbc gbc2) {
        if (gbc2.hjo <= 0) {
            nhv.aav(5, "SFContainerMissileSpell", "handleMissileNotificationMessage() SessionID is invalid.");
            return;
        }
        switch (gbc2.agbd) {
            case 1: {
                this.can(gbc2.hjo);
                break;
            }
            case 2: {
                if (gbc2.gsl <= 0) {
                    nhv.aav(5, "SFContainerMissileSpell", "handleMissileNotificationMessage() MissileInfoType is invalid.");
                    return;
                }
                if (gbc2.SkillLevel < 1.0f) {
                    nhv.aav(5, "SFContainerMissileSpell", "handleMissileNotificationMessage() SkillLevel is invalid.");
                    return;
                }
                this.SourcePosition = gbc2.SourcePosition;
                dog dog2 = new dog();
                dog2.nla = gbc2.nla;
                dog2.dho = gbc2.dho;
                dog2.ResourceType = gbc2.ResourceType;
                dog2.nev = gbc2.TargetPosition;
                dog2.njz = gbc2.lbs();
                dog2.hjo = gbc2.hjo;
                dog2.gsl = gbc2.gsl;
                dog2.SkillLevel = gbc2.SkillLevel;
                this.aaa(new dog[]{dog2});
                break;
            }
            case 3: {
                this.can(gbc2.hjo);
                break;
            }
            default: {
                nhv.aav(5, "SFContainerMissileSpell", "handleMissileNotificationMessage() Invalid NotificationType provided: " + gbc2.agbd);
                return;
            }
        }
    }
}

