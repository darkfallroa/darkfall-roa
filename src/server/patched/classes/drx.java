// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class drx
extends gcu
implements jdv,
lct {
    private static final int eCk = 0;
    private boolean bal = false;
    private boolean aLm = false;
    private int bnB = -1;
    private double eCl = 0.0;
    protected kcf HM;
    private cim eCm;
    protected imm eCn = new imm();
    private Map eCo = null;
    private hru eCp = null;
    private dsi eCq = null;
    private dsi eCr = null;
    private kbc eCs = null;
    private List aeB = null;
    private SFGUID eCt = null;
    private int eCu = 0;
    private int eCv = 0;

    public drx(boolean bl) {
        super(bl);
        if (bl) {
            this.HM = new hdb(this);
            this.eCn.iXq = kvs.Il((int)5);
        } else {
            this.HM = new lai(this);
        }
        this.eCp = new hru(this);
    }

    public final boolean atw() {
        return this.bal;
    }

    public final boolean atx() {
        return this.aLm;
    }

    public final kcf aty() {
        return this.HM;
    }

    public final cim atz() {
        return this.eCm;
    }

    public final imm atA() {
        return this.eCn;
    }

    public abstract exn eR();

    public abstract void a(exn var1);

    public abstract bga iH();

    public fwz Ky() {
        return null;
    }

    @Override
    public void addRelation(abg abg2) {
        if (abg2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"addRelation() Relation is null.");
            return;
        }
        if (abg2.rG().equals((Object)this.GUID) && abg2.rH().equals((Object)this.GUID)) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() Both relation startpoint and endpoint equals GUID " + this.GUID));
            return;
        }
        switch (abg2.getRelationType()) {
            case 1028: {
                kor kor2 = (kor)this.MessageDelegator.br(abg2.rH());
                if (kor2 == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() Skill " + abg2.rH() + " was not found."));
                    return;
                }
                if (this.HM.oG(kor2.gQ())) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() Object " + this.GUID + " already contains skill '" + kor2.getName() + "'"));
                    return;
                }
                if (this.HM.lu(kor2.getGUID())) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() Object " + this.GUID + " already contains skill " + kor2.getGUID()));
                    return;
                }
                this.HM.a(kor2, this.KL());
                break;
            }
            case 1032: {
                kof kof2 = this.MessageDelegator.br(abg2.rH());
                if (kof2 == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() EndPoint " + abg2.rH() + " of relation is null."));
                    return;
                }
                if (!(kof2 instanceof exn)) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() EndPoint " + abg2.rH() + " is not an inventorymanager but: " + kof2.getClass().getName()));
                    return;
                }
                if (this.eR() == null) {
                    this.a((exn)kof2);
                    this.eR().a((czu)this);
                    break;
                }
                if (this.eR().getGUID().equals((Object)kof2.getGUID())) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() Object already contains inventorymanager " + kof2.getGUID()));
                    break;
                }
                this.a((exn)kof2);
                this.eR().a((czu)this);
                break;
            }
            case 1036: {
                kof kof3 = this.MessageDelegator.br(abg2.rH());
                if (kof3 == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() EndPoint " + abg2.rH() + " of relation is null."));
                    return;
                }
                if (this.eCm != null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("addRelation() SkillRelationManager is already set for " + this.toString()));
                    assert (false);
                    return;
                }
                this.eCm = (cim)kof3;
                this.eCm.c(this);
                break;
            }
            default: {
                super.addRelation(abg2);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.HM.doTick(sFGameTime);
        if (this.eCl > 0.0 && sFGameTime.TotalTime >= this.eCl) {
            this.atK();
        }
    }

    public final bp atB() {
        assert (this.eR().rK() instanceof bp);
        return (bp)this.eR().rK();
    }

    @Override
    public void a(efr efr2, float f) {
        if (this.ServerObject) {
            if (efr2.getType() == 1520) {
                this.yf().du(efr2.OX());
            }
        } else {
            switch (efr2.getType()) {
                case 768: {
                    this.a(SFPhysicalObject.Aspects.ASPECT_CREATURE_STATS);
                    break;
                }
                default: {
                    if (!nc.bq(efr2.getType())) break;
                    this.a(SFPhysicalObject.Aspects.ASPECT_CREATURE_STATS);
                }
            }
        }
        super.a(efr2, f);
    }

    public final boolean atC() {
        int n = this.aup().jv(10400);
        return n >= 4;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.HM.bWO();
        if (this.ServerObject) {
            this.eCm = new cim(true);
            this.eCm.setGUID(this.MessageDelegator.DT());
            this.eCm.c(this);
            for (kor kor2 : this.HM.bWP().values()) {
                this.eCm.l(kor2.getGUID(), kor2.gQ());
            }
            this.MessageDelegator.a((kof)this.eCm);
            this.j(1036, this.GUID, this.eCm.getGUID());
            this.eCo = kvs.cgz();
        }
    }

    public boolean eS() {
        return false;
    }

    public final boolean atD() {
        return ResourceTree.isDescendant(this.br(), lft.kYX);
    }

    @Override
    public final boolean atE() {
        return this.iH().LI().isAlive();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 7936: {
                this.a((jnu)sFMessageBase);
                return;
            }
            case 4608: {
                this.a((aox)sFMessageBase);
                return;
            }
            case 12800: {
                this.a((fhc)sFMessageBase);
                break;
            }
            case 16640: {
                this.a((dfi)sFMessageBase);
                return;
            }
            case 23552: {
                this.a((ats)sFMessageBase);
                return;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 1042: {
                        this.a((byb)sFMessageBase);
                        break block0;
                    }
                    case 6403: {
                        this.a((kog)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void removeRelation(abg abg2) {
        if (abg2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"removeRelation() Relation is null.");
            return;
        }
        if (abg2.rG().equals((Object)this.GUID) && abg2.rH().equals((Object)this.GUID)) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("removeRelation() Both relation startpoint and endpoint equals GUID: " + this.GUID));
            return;
        }
        switch (abg2.getRelationType()) {
            case 1028: {
                kor kor2 = this.HM.ly(abg2.rH());
                if (kor2 == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("removeRelation() Skill " + abg2.rH() + " was not found."));
                    return;
                }
                this.HM.Gp(kor2.gQ());
                break;
            }
            case 1032: {
                if (this.eR() == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("removeRelation() InventoryManager is null for object " + this.GUID));
                    return;
                }
                if (!this.eR().getGUID().equals((Object)abg2.rH())) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("removeRelation() " + this.GUID + " is not connected to inventorymanager " + abg2.rH() + " but to " + this.eR().getGUID()));
                    return;
                }
                this.eR().a((czu)null);
                this.a((exn)null);
                break;
            }
            case 1036: {
                this.eCm.c(null);
                this.eCm = null;
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    public void xI() {
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.ServerObject) {
            this.HM.bsj();
            this.HM.cleanUp();
            Iterator iterator = this.HM.bWP().values().iterator();
            while (iterator.hasNext()) {
                kor kor2 = (kor)iterator.next();
                iterator.remove();
                this.MessageDelegator.bv(kor2.getGUID());
            }
            if (this.eCm != null) {
                this.MessageDelegator.bv(this.eCm.getGUID());
            }
        }
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        drx drx2 = (drx)gcu2;
        if (this.eR() != null) {
            drx2.eR().a(this.eR().rK().ccZ());
        }
        for (kor kor2 : this.HM.bWP().values()) {
            drx2.bi(kor2.cdv());
        }
    }

    protected void a(dfi dfi2) {
        switch (dfi2.caC()) {
            case 16643: {
                this.iH().pW().a((eyq)dfi2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCommandMessage() Unhandled commandmessage received: " + dfi2.getClass().getName()));
                return;
            }
        }
    }

    protected void a(fhc fhc2) {
        switch (fhc2.caC()) {
            case 12804: {
                keb keb2 = this.iH().LI().bXL();
                this.a(fhc2.cC(), keb2);
                break;
            }
            case 12822: {
                this.a((ase)fhc2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCharacterMessage() Unhandled charactermessage received: " + fhc2.getClass().getName()));
                return;
            }
        }
    }

    protected final void a(jnu jnu2) {
        if (this.eR() == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleInventoryMessage() InventoryManager is null.");
        }
        this.eR().receiveMessage((SFMessageBase)jnu2);
    }

    @Override
    protected void a(int n, boolean bl, apm apm2) {
        if ((n & 8) > 0 && this.eR() != null && this.eR().rK() != null) {
            apm2.aNO = this.eR().rK().getGUID();
        }
        if ((n & 0x10) > 0) {
            if (this.isServerObject()) {
                if (this.yg() != null) {
                    apm2.acH = this.yg().getGUID();
                }
            } else {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleObjectInfoGUIDResponse() Object " + this.GUID + " is not a serverobject."));
                apm2.acH = null;
            }
        }
        if ((n & 0x20) > 0) {
            if (this.isServerObject()) {
                if (this.Kw() != null) {
                    apm2.my = this.Kw().getGUID();
                }
            } else {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleObjectInfoGUIDResponse() Object " + this.GUID + " is not a serverobject."));
                apm2.my = null;
            }
        }
        if ((n & 0x40) > 0) {
            if (this.isServerObject()) {
                apm2.aNP = this.atU().boz();
            } else {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleObjectInfoGUIDResponse() Object " + this.GUID + " is not a serverobject."));
                apm2.aNP = null;
            }
        }
        if ((n & 0x400) > 0) {
            apm2.aNS = this.br();
        }
        super.a(n, bl, apm2);
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                if (this.KL()) {
                    return;
                }
                if (this.Initialized) {
                    return;
                }
                this.bal = ((hkz)enm2).dYy;
                break;
            }
            default: {
                if (enm2 instanceof ajf) {
                    ajf ajf2 = (ajf)enm2;
                    if ((ajf2.aGI & 1) > 0) {
                        this.HM.a(ajf2.SkillType, ajf2.anS, ajf2.mM, ajf2.aCF);
                    }
                    if ((ajf2.aGI & 2) > 0) {
                        this.HM.a(ajf2.SkillType, ajf2.anS, ajf2.mM, ajf2.aCF);
                    }
                    if ((ajf2.aGI & 4) <= 0) break;
                    this.HM.bQ(ajf2.SkillType, ajf2.aCF);
                    break;
                }
                if (enm2 instanceof ema) {
                    ema ema2 = (ema)enm2;
                    if ((ema2.aGI & 1) > 0) {
                        this.HM.b(ema2.SkillType, ema2.anS, ema2.mM, ema2.dyO);
                    }
                    if ((ema2.aGI & 2) > 0) {
                        this.HM.b(ema2.SkillType, ema2.anS, ema2.mM, ema2.dyO);
                    }
                    if ((ema2.aGI & 4) <= 0) break;
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handlePropertyUpdate() Should never happen.");
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("handlePropertyUpdate() Skill='" + Xl.getName(ema2.SkillType) + "' Timeout=" + ema2.mM));
                    assert (false);
                    break;
                }
                if (enm2 instanceof cgi) {
                    cgi cgi2 = (cgi)enm2;
                    if ((cgi2.aGI & 1) > 0) {
                        this.HM.e(cgi2.SkillType, cgi2.dCQ);
                    }
                    if ((cgi2.aGI & 2) > 0) {
                        this.HM.e(cgi2.SkillType, cgi2.dCQ);
                    }
                    if ((cgi2.aGI & 8) > 0) {
                        this.HM.g(cgi2.SkillType, cgi2.dCQ);
                    }
                    if ((cgi2.aGI & 4) <= 0) break;
                    this.HM.f(cgi2.SkillType, cgi2.dCQ);
                    break;
                }
                super.b(enm2);
            }
        }
    }

    protected final void cb(float f) {
        assert (this.ServerObject);
        assert (f > 0.0f);
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = f;
        this.MessageDelegator.w((SFMessageBase)bbw2);
    }

    protected final void cx(SFGUID sFGUID) {
        assert (this.ServerObject);
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w((SFMessageBase)cju2);
    }

    public cat yf() {
        assert (this.ServerObject);
        dkh.c((int)5, (String)"SFCreatureObject", (String)("getAttributeRegenerationManager() Method not overrided by subclass: " + ((Object)((Object)this)).getClass().getName()));
        assert (false);
        return null;
    }

    public abstract lmp eQ();

    public final igu atF() {
        assert (!this.ServerObject);
        return (igu)this.eQ();
    }

    public jis Kw() {
        return null;
    }

    public bxn aqJ() {
        return null;
    }

    public arw yg() {
        dkh.c((int)5, (String)"SFCreatureObject", (String)("getSessionObject() Method not overrided by subclass: " + ((Object)((Object)this)).getClass().getName()));
        assert (false);
        return null;
    }

    public void a(arw arw2) {
        dkh.c((int)5, (String)"SFCreatureObject", (String)("setSessionObject() Method not overrided by subclass: " + ((Object)((Object)this)).getClass().getName()));
        assert (false);
    }

    public final void atG() {
    }

    public final SFGUID atH() {
        assert (!this.ServerObject);
        return this.atT().cjD();
    }

    public final boolean atI() {
        return this.eCl > 0.0;
    }

    public final void atJ() {
        ((gfo)this.iH().pW()).kd(true);
        this.HM.a(arc.aQQ, (double)0.3f, SFSkillConstants.BlockingGroupTypes.BLOCK_SPECIAL_MOVEMENT, true);
        if (this.ServerObject) {
            return;
        }
        this.atF().atJ();
        axb axb2 = (axb)this.MessageDelegator.a(23562, this.GUID, this.atH());
        axb2.bnA = 1;
        this.MessageDelegator.w((SFMessageBase)axb2);
    }

    public final void oC(int n) {
        if (this.bnB >= 0) {
            return;
        }
        this.bnB = n;
        double d = 0.3f;
        this.eCl = this.MessageDelegator.yx().TotalTime + d;
        gfo gfo2 = (gfo)this.iH().pW();
        gfo2.bOy();
        gfo2.vW(n);
        this.HM.a(arc.aQZ, d, SFSkillConstants.BlockingGroupTypes.BLOCK_SPECIAL_MOVEMENT, true);
        if (this.ServerObject) {
            return;
        }
        this.atF().oC(n);
        axb axb2 = (axb)this.MessageDelegator.a(23562, this.GUID, this.atH());
        axb2.bnA = 2;
        axb2.bnB = this.bnB;
        this.MessageDelegator.w((SFMessageBase)axb2);
    }

    public final void atK() {
        if (this.bnB < 0) {
            return;
        }
        this.bnB = -1;
        this.eCl = 0.0;
        ((gfo)this.iH().pW()).vW(-1);
        this.HM.bR(arc.aQZ, arc.aSK);
    }

    @Override
    public void a(exf exf2, boolean bl) {
        biu biu2;
        if (this.ServerObject && exf2.getType() == 10448 && (biu2 = this.aup().ju(10912)) != null) {
            if (!exf2.getBooleanValue()) {
                biu2.hT(biu2.NS() | 4);
            } else {
                biu2.hT(biu2.NS() & 0xFFFFFFFB);
            }
        }
        super.a(exf2, bl);
    }

    public final void fc(float f) {
        boolean bl;
        assert (this.Initialized);
        assert (!this.ServerObject);
        boolean bl2 = bl = f > this.eR().rK().ccV();
        if (this.aLm == bl) {
            return;
        }
        this.aLm = bl;
        if (!(this.aty().Gq(arc.aQB) || this.aty().Gq(arc.aQE) || this.aty().Gq(arc.aSY))) {
            this.iH().pW().bOy();
        }
        if (this.bbg()) {
            ((dll)this).aqM().cx();
        }
        asm asm2 = (asm)this.MessageDelegator.a(23553, this.GUID, this.atH());
        asm2.bak = 2;
        asm2.aLm = this.aLm;
        asm2.bam = f;
        this.MessageDelegator.w((SFMessageBase)asm2);
    }

    public void d(loa loa2) {
        if (this.eR().aKh() != null) {
            this.eR().aKh().c(loa2);
        }
        if (loa2.gQ() == arc.aST && this.ServerObject && this.Kw() != null && this.bu() != null) {
            this.Kw().c(loa2.gQ(), lft.kYg, this.bu().getPosition());
        }
        if (!this.ServerObject && this.eCs != null) {
            this.eCs.d((evf)loa2);
        }
    }

    public final void c(bee bee2) {
        biu biu2;
        if (this.ServerObject && (biu2 = this.aup().ju(10912)) != null) {
            if (bee2.getEnchantmentInfo().Name.toLowerCase().startsWith("bloodcraft")) {
                biu2.hT(biu2.NS() | 1);
                ++this.eCu;
            } else if (bee2.getEnchantmentInfo().Name.toLowerCase().startsWith("shadecraft")) {
                ++this.eCv;
                biu2.hT(biu2.NS() | 2);
            }
        }
    }

    public final void d(bee bee2) {
        biu biu2;
        if (this.ServerObject && (biu2 = this.aup().ju(10912)) != null) {
            if (bee2.getEnchantmentInfo().Name.toLowerCase().startsWith("bloodcraft")) {
                --this.eCu;
                if (this.eCu <= 0) {
                    biu2.hT(biu2.NS() & 0xFFFFFFFE);
                    this.eCu = 0;
                }
            } else if (bee2.getEnchantmentInfo().Name.toLowerCase().startsWith("shadecraft")) {
                --this.eCv;
                if (this.eCv <= 0) {
                    biu2.hT(biu2.NS() & 0xFFFFFFFD);
                    this.eCv = 0;
                }
            }
        }
    }

    protected final void i(keb keb2) {
        if (this.aeB == null) {
            return;
        }
        int n = this.aeB.size();
        for (int i = 0; i < n; ++i) {
            ((epk)this.aeB.get(i)).w(keb2.bBF());
        }
    }

    private void a(ats ats2) {
        switch (ats2.caC()) {
            case 23553: {
                this.a((asm)ats2);
                break;
            }
            case 23555: {
                this.b((ijo)ats2);
                break;
            }
            case 23556: {
                this.b((hpk)ats2);
                break;
            }
            case 23558: {
                this.a((qf)ats2);
                break;
            }
            case 23559: {
                this.a((hcd)ats2);
                break;
            }
            case 23560: {
                this.aup().receiveMessage((SFMessageBase)ats2);
                break;
            }
            case 23562: {
                this.a((axb)ats2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCreatureMessage() Unhandled creaturemessage received: " + ats2.getClass().getName()));
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCreatureMessage() " + ats2));
                return;
            }
        }
    }

    private void a(asm asm2) {
        switch (asm2.bak) {
            case 1: {
                if (this.isServerObject()) {
                    this.bal = asm2.bal;
                    avi avi2 = (avi)this.MessageDelegator.a(12038, this.GUID, bvd.cVY);
                    avi2.RV = 1;
                    avi2.bal = this.bal;
                    this.MessageDelegator.w((SFMessageBase)avi2);
                    return;
                }
                this.bal = !this.bal;
                asm2.l(this.GUID);
                asm2.hD(this.atH());
                asm2.bal = this.bal;
                this.MessageDelegator.w((SFMessageBase)asm2);
                break;
            }
            case 2: {
                if (!this.isServerObject()) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleCreatureConfigureMessage() Message received by client object.");
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCreatureConfigureMessage() ResourceType='" + this.getResourceName() + "' GUID=" + this.GUID));
                    return;
                }
                this.aLm = asm2.aLm;
                this.eR().rK().ccW().i(1536, asm2.bam);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCreatureConfigureMessage() Invalid configuretype provided: " + asm2.bak));
                return;
            }
        }
    }

    private void b(ijo ijo2) {
        if (this.aeB == null) {
            this.aeB = kvs.Il((int)1);
        }
        epk epk2 = new epk(this, ijo2.cC());
        this.aeB.add(epk2);
    }

    private void b(hpk hpk2) {
        if (this.aeB == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleCreatureLifeModeListenerUnregisterMessage() No lifemode listener is registered.");
            dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCreatureLifeModeListenerUnregisterMessage() NotifyObjectGUID=" + hpk2.cC()));
            return;
        }
        Iterator iterator = this.aeB.iterator();
        while (iterator.hasNext()) {
            epk epk2 = (epk)iterator.next();
            if (!epk2.dD.equals((Object)hpk2.cC())) continue;
            iterator.remove();
        }
        if (this.aeB.isEmpty()) {
            this.aeB = null;
        }
    }

    private void a(qf qf2) {
        if (this.eCs != null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleCreatureListenerRegisterMessage() A creature listener is already registered.");
            return;
        }
        this.eCs = new kbc(this, qf2.cC());
    }

    private void a(hcd hcd2) {
        if (this.eCs == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleCreatureListenerUnregisterMessage() No creature listener is registered.");
            return;
        }
        this.eCs = null;
    }

    private void a(axb axb2) {
        assert (this.ServerObject);
        switch (axb2.bnA) {
            case 1: {
                this.atJ();
                break;
            }
            case 2: {
                if (axb2.bnB < 0) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleCreatureSpecialMoveMessage() SideStepDirectionType is invalid.");
                    return;
                }
                this.oC(axb2.bnB);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCreatureSpecialMoveMessage() Invalid movetype provided: " + axb2.bnA));
                return;
            }
        }
    }

    public final float atL() {
        if (this.aup() == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"computeTotalEncumbrance() AttributeManager is null.");
            return 0.0f;
        }
        if (this.eR() == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"computeTotalEncumbrance() InventoryManager is null.");
            return 0.0f;
        }
        if (this.eR().rK() == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"computeTotalEncumbrance() Inventory is null.");
            return 0.0f;
        }
        float f = this.aup().q(768);
        float f2 = this.eR().rK().ccW().aoY();
        return f + f2;
    }

    public final efr oD(int n) {
        assert (n > 0);
        float f = this.atL();
        float f2 = 0.0f;
        switch (n) {
            case 720: {
                f2 = gdt.a(6, this);
                break;
            }
            case 736: {
                f2 = gdt.a(7, this);
                break;
            }
            case 752: {
                f2 = gdt.a(8, this);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("getCreaturePenalty() Invalid attributetype provided: '" + nc.bg(n) + "'"));
                return null;
            }
        }
        efr efr2 = new efr();
        efr2.setType(n);
        efr2.setValue((Object)Float.valueOf(f2));
        if (f2 > 0.0f) {
            efr2.qi(2);
        } else {
            efr2.qi(1);
        }
        return efr2;
    }

    public final efr oE(int n) {
        assert (n > 0);
        int n2 = this.oF(n);
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"getCreatureProtection() EffectType is invalid.");
            return null;
        }
        float f = this.aup().py(n2);
        efr efr2 = new efr();
        efr2.setType(n);
        efr2.cL(f);
        return efr2;
    }

    private int oF(int n) {
        assert (n > 0);
        switch (n) {
            case 1680: {
                return 1664;
            }
            case 1744: {
                return 1728;
            }
            case 6416: {
                return 6400;
            }
            case 1936: {
                return 1920;
            }
            case 2096: {
                return 2080;
            }
            case 2704: {
                return 2688;
            }
            case 3248: {
                return 3232;
            }
            case 3280: {
                return 3264;
            }
            case 4464: {
                return 4448;
            }
            case 3536: {
                return 3520;
            }
            case 3568: {
                return 3552;
            }
            case 4016: {
                return 4000;
            }
            case 4496: {
                return 4480;
            }
            case 4912: {
                return 4896;
            }
            case 5536: {
                return 5520;
            }
        }
        dkh.c((int)5, (String)"SFCreatureObject", (String)("getEffectForProtection() Invalid attributetype provided: '" + nc.bg(n) + "'"));
        return -1;
    }

    private void a(ase ase2) {
        if (ase2.baa == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleCharacterStatsRequest() AttributeTypes array is null.");
            return;
        }
        efr[] efrArray = new efr[ase2.baa.length];
        int n = efrArray.length;
        block4: for (int i = 0; i < n; ++i) {
            int n2 = ase2.baa[i];
            if (n2 <= 0) {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCharacterStatsRequest() AttributeType " + i + " is invalid."));
                continue;
            }
            switch (n2) {
                case 768: {
                    efr efr2 = new efr();
                    efr2.setType(768);
                    efr2.cL(this.atL());
                    efrArray[i] = efr2;
                    continue block4;
                }
                case 720: 
                case 736: 
                case 752: {
                    efrArray[i] = this.oD(n2);
                    continue block4;
                }
                default: {
                    if (nc.bt((int)n2).fsN) {
                        efrArray[i] = this.oE(n2);
                        continue block4;
                    }
                    dkh.c((int)5, (String)"SFCreatureObject", (String)("handleCharacterStatsRequest() Invalid attributetype provided: '" + nc.bg(n2) + "'"));
                }
            }
        }
        ur ur2 = (ur)this.MessageDelegator.a(12823, this.GUID, ase2.cC());
        ur2.SX = efrArray;
        this.MessageDelegator.w((SFMessageBase)ur2);
    }

    public final lfl atM() {
        return (lfl)this.iC();
    }

    public final void b(int n, SFGUID sFGUID, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        this.atM().a(n, sFGUID, n2, false);
    }

    public final void o(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        this.atM().c(8, sFGUID, n);
    }

    public final void atN() {
        if (this.eCt != null) {
            this.MessageDelegator.gA(this.eCt);
            this.eCt = null;
        }
        this.eCu = 0;
        this.eCv = 0;
    }

    public final void fD(boolean bl) {
        this.HM.bsj();
        if (this.ServerObject) {
            this.aLm = false;
            this.xI();
        }
    }

    public final void atO() {
        this.HM.bsj();
    }

    public final void atP() {
        this.HM.bsj();
    }

    public final void atQ() {
        ((bka)this.aup().js(352)).ef(true);
    }

    public final void atR() {
    }

    public final void b(float f, float f2, int n) {
        assert (!this.ServerObject);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        if (n <= 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("handleObjectImpactInWater() Watercontactresourcetype less than 0: " + n));
            return;
        }
        byb byb2 = (byb)this.MessageDelegator.a(1042, this.GUID, this.atH());
        byb2.dfc = f;
        byb2.dfd = f2;
        byb2.brT = n;
        this.MessageDelegator.w((SFMessageBase)byb2);
        if (this.KL()) {
            return;
        }
        assert (this.eCp != null);
        this.eCp.a(f, f2, n);
    }

    public final void a(float f, float f2, int[] nArray) {
        assert (!this.ServerObject);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        assert (nArray != null);
        if (nArray.length == 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleObjectImpactOnLand() Contactresourcetypes contains no values!");
            return;
        }
        byb byb2 = (byb)this.MessageDelegator.a(1042, this.GUID, this.atH());
        byb2.dfc = f;
        byb2.dfd = f2;
        byb2.brU = nArray;
        this.MessageDelegator.w((SFMessageBase)byb2);
        if (this.KL()) {
            return;
        }
        this.eCp.a(f, f2, nArray);
    }

    public void b(keb keb2, boolean bl) {
        assert (keb2 != null);
        if (this.ServerObject) {
            avi avi2 = (avi)this.MessageDelegator.a(12038, this.GUID, bvd.cVY);
            avi2.RV = 2;
            avi2.wJ = keb2.bXL();
            this.MessageDelegator.w((SFMessageBase)avi2);
        } else {
            if (bl) {
                arj arj2 = (arj)this.MessageDelegator.a(11010, this.GUID, this.atH());
                arj2.aYI = keb2;
                arj2.aYJ = this.iH().LE();
                this.MessageDelegator.w((SFMessageBase)arj2);
            }
            if (this.eCs != null) {
                this.eCs.h(keb2);
            }
        }
        if (this.bbg() && this.eR() != null && this.eR().aKh() != null) {
            this.eR().aKh().h(keb2);
        }
    }

    private void a(byb byb2) {
        DfLandingAudit.record(this, byb2);
        assert (this.ServerObject);
        if (this.bu() == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleObjectImpactDataMessage() MeshObject is null. Not handling impact.");
            return;
        }
        if (byb2.dfc <= 0.0f) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleObjectImpactDataMessage() FallHeight is invalid.");
            return;
        }
        if (byb2.dfd <= 0.0f) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleObjectImpactDataMessage() SpeedOnImpact is invalid.");
            return;
        }
        float f = 0.0f;
        float f2 = this.aup().q(352);
        float f3 = this.aup().ps(352);
        if (byb2.brT > 0) {
            this.eCp.a(byb2.dfc, byb2.dfd, byb2.brT);
        } else {
            assert (byb2.brU != null);
            assert (byb2.brU.length > 0);
            this.eCp.a(byb2.dfc, byb2.dfd, byb2.brU);
            float f4 = this.eCp.a(byb2.dfc, byb2.dfd, byb2.brU, f2, f3);
            if (f4 > 0.0f) {
                f4 = -f4;
                int n = 352;
                int n2 = mk.uq;
                int n3 = arc.aQQ;
                this.a(n, n2, this.br(), n3, f4, null);
            }
        }
    }

    private void a(kog kog2) {
        assert (this.ServerObject);
        jtk jtk2 = (jtk)hsj.bwH().get(kog2.brT);
        if (jtk2 == null) {
            if (this.eCt != null) {
                this.baZ().gu(this.eCt);
                this.MessageDelegator.gA(this.eCt);
                this.eCt = null;
            }
        } else {
            if (!this.atE()) {
                return;
            }
            if (this.eCt != null) {
                this.baZ().gu(this.eCt);
                this.MessageDelegator.gA(this.eCt);
                this.eCt = null;
            }
            assert (this.eCt == null);
            dsr dsr2 = new dsr();
            dsr2.setGUID(this.MessageDelegator.DT());
            dsr2.bm(-2.0);
            dsr2.Cb(1);
            dsr2.kF(5);
            dsr2.Cc(1);
            dsr2.jU(bvd.cVR);
            dsr2.Cd(kog2.brT);
            dsr2.Ce(arc.aTX);
            dsr2.ab(jtk2.EffectType);
            dsr2.lR(1);
            dsr2.fU(352);
            dsr2.fe(jtk2.jQn);
            dsr2.fd(0.0f);
            dsr2.ff(0.0f);
            this.a(dsr2, this.bu().getPosition());
            this.eCt = dsr2.getGUID();
        }
    }

    public final void atS() {
        this.a(SFPhysicalObject.Aspects.ASPECT_CREATURE_STATS);
    }

    @Override
    protected void a(baj baj2) {
        SFPhysicalObject.Aspects aspects = SFPhysicalObject.Aspects.getAspect((int)baj2.bsq);
        if (aspects == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleAddObserverMessage() AspectID is invalid.");
            return;
        }
        switch (iwh.icJ[aspects.ordinal()]) {
            case 1: {
                if (baj2.iW <= 0) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleAddObserverMessage() Unable to add observer. EventID is invalid.");
                    return;
                }
                if (this.eCq != null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleAddObserverMessage() An observer has already been added for the creaturestats aspect.");
                    return;
                }
                this.eCq = new dsi();
                this.eCq.NP = baj2.cC();
                this.eCq.iW = baj2.iW;
                break;
            }
            case 2: {
                if (baj2.iW <= 0) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleAddObserverMessage() Unable to add observer. EventID is invalid.");
                    return;
                }
                if (this.eCr != null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleAddObserverMessage() An observer has already been added for the objectstate aspect.");
                    return;
                }
                this.eCr = new dsi();
                this.eCr.NP = baj2.cC();
                this.eCr.iW = baj2.iW;
                break;
            }
            case 3: 
            case 4: {
                this.HM.a(baj2);
                break;
            }
            default: {
                super.a(baj2);
            }
        }
    }

    @Override
    protected void a(csd csd2) {
        SFPhysicalObject.Aspects aspects = SFPhysicalObject.Aspects.getAspect((int)csd2.bsq);
        if (aspects == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleRemoveObserverMessage() AspectID is invalid.");
            return;
        }
        switch (iwh.icJ[aspects.ordinal()]) {
            case 1: {
                if (this.eCq == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleRemoveObserverMessage() Unable to remove the creaturestats observer. Eventsink is null.");
                    return;
                }
                this.eCq = null;
                break;
            }
            case 2: {
                if (this.eCr == null) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleRemoveObserverMessage() Unable to remove the objectstate observer. Eventsink is null.");
                    return;
                }
                this.eCr = null;
                break;
            }
            case 3: 
            case 4: {
                this.HM.a(csd2);
                break;
            }
            default: {
                super.a(csd2);
            }
        }
    }

    @Override
    protected void a(SFPhysicalObject.Aspects aspects) {
        switch (iwh.icJ[aspects.ordinal()]) {
            case 1: {
                if (this.eCq == null || this.eCq.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.a(this.eCq.NP, this.eCq.iW, aspects);
                this.eCq.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
            case 2: {
                if (this.eCr == null || this.eCr.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.a(this.eCr.NP, this.iH().LI().bXL());
                this.eCr.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
            default: {
                super.a(aspects);
            }
        }
    }

    protected final void a(SFGUID sFGUID, keb keb2) {
        liw liw2 = (liw)this.MessageDelegator.a(12805, this.GUID, sFGUID);
        liw2.aYI = keb2;
        this.MessageDelegator.w((SFMessageBase)liw2);
    }

    public final void bi(kor kor2) {
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"addSkill() Skill is null.");
            return;
        }
        this.HM.a(kor2, this.KL());
        if (this.Initialized) {
            this.MessageDelegator.a((kof)kor2);
        }
    }

    public final boolean oG(int n) {
        return this.HM.oG(n);
    }

    public final lai atT() {
        if (this.isServerObject()) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("getSkillManagerClient() Object " + this.GUID + " is a serverobject."));
            assert (false);
            return null;
        }
        return (lai)this.HM;
    }

    public final hdb atU() {
        if (!this.isServerObject()) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("getSkillManagerServer() Object " + this.GUID + " is not a serverobject."));
            assert (false);
            return null;
        }
        return (hdb)this.HM;
    }

    public final void oH(int n) {
        kor kor2 = this.HM.Gp(n);
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("removeSkill() Could not find skill '" + Xl.getName(n) + "'"));
            return;
        }
        if (this.Initialized) {
            this.MessageDelegator.bv(kor2.getGUID());
        }
    }

    protected final void a(aox aox2) {
        switch (aox2.caC()) {
            case 4611: {
                this.a((fbf)aox2);
                break;
            }
            case 4612: {
                this.a((hoc)aox2);
                break;
            }
            case 4613: {
                this.HM.b((lqp)aox2);
                break;
            }
            case 4615: {
                this.HM.a((djj)aox2);
                break;
            }
            case 4617: {
                this.HM.d((cgs)aox2);
                break;
            }
            case 4618: {
                this.HM.b((aow)aox2);
                break;
            }
            case 4619: {
                this.HM.b((kfh)aox2);
                break;
            }
            case 4620: {
                this.HM.a((es)aox2);
                break;
            }
            case 4624: {
                this.HM.a((hhh)aox2);
                break;
            }
            case 4625: {
                if (!this.ServerObject) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleSkillMessage() SkillStopPerformingMessage should only be sent between client and server.");
                    return;
                }
                this.atU().a((kas)aox2);
                break;
            }
            case 4626: {
                this.HM.a((dgb)aox2);
                break;
            }
            case 4627: {
                this.HM.a((aeh)aox2);
                break;
            }
            case 4628: {
                this.HM.a((ikw)aox2);
                break;
            }
            case 4629: {
                if (this.ServerObject) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleSkillMessage() SkillRestartMessage should only be sent between server and client.");
                    return;
                }
                this.atT().a((jaw)aox2);
                break;
            }
            case 4630: {
                if (!this.ServerObject) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleSkillMessage() SkillEffectPerformedMessage should only be handled on the server.");
                    return;
                }
                if (this.KL()) {
                    return;
                }
                if (!(this instanceof beo)) break;
                beo beo2 = (beo)((Object)this);
                beo2.Ku().a((fsp)aox2);
                break;
            }
            case 4631: {
                if (this.ServerObject) {
                    dkh.c((int)5, (String)"SFCreatureObject", (String)"handleSkillMessage() SkillSheatheAndStartMessage should only be handled on the client.");
                    return;
                }
                if (this.KL()) {
                    return;
                }
                this.atT().a((gml)aox2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleSkillMessage() Unhandled skillmessage received: " + aox2.getClass().getName()));
                dkh.c((int)5, (String)"SFCreatureObject", (String)("handleSkillMessage() " + aox2));
                return;
            }
        }
    }

    private void a(fbf fbf2) {
        kor[] korArray = fbf2.fUl;
        if (korArray == null || korArray.length == 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleSkillAddMessage() Skills array is null or empty.");
            return;
        }
        int n = korArray.length;
        for (int i = 0; i < n; ++i) {
            this.bi(korArray[i]);
        }
    }

    private void a(hoc hoc2) {
        int[] nArray = hoc2.aCq;
        if (nArray == null || nArray.length == 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"handleSkillRemoveMessage() SkillTypes array is null or empty.");
            return;
        }
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            this.oH(nArray[i]);
        }
    }

    public final void h(buk buk2) {
        assert (this.eCn != null);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"notifyToolSheathed() Item is null.");
            return;
        }
        if (!this.eCn.bGo()) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"notifyToolSheathed() No tool is sheathed.");
            return;
        }
        if (!this.ServerObject) {
            this.atT().IF(this.eCn.fmA);
        }
        this.eCn.reset();
        this.iH().a(SFObjectStateConstants.EventTypes.EVENT_TOOL_DETACHED);
        this.iH().a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
        if (!this.ServerObject) {
            this.aqP();
        }
    }

    public final void i(buk buk2) {
        assert (this.eCn != null);
        assert (!this.eCn.bGo());
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"notifyToolUnsheathed() Item is null.");
            return;
        }
        int n = lji.Ln((int)buk2.br());
        if (n <= 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("notifyToolUnsheathed() WeaponSkillType is invalid for WeaponResourceType='" + buk2.getResourceName() + "'"));
            return;
        }
        this.eCn.Mb = buk2.getGUID();
        this.eCn.ahJ = buk2.br();
        this.eCn.fmA = n;
        jla jla2 = lji.Lg((int)n);
        if (jla2 != null) {
            this.eCn.iXf = jla2.SkillType;
        }
        this.l(buk2);
        this.iH().a(SFObjectStateConstants.EventTypes.EVENT_TOOL_ATTACHED);
        if (!this.ServerObject) {
            this.aqP();
            this.atT().IG(n);
            loa loa2 = this.HM.Go(n);
            if (loa2 == null) {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("notifyToolUnsheathed() Could not find skill '" + Xl.getName(n) + "'"));
                return;
            }
        }
    }

    public final void atV() {
        if (this.ServerObject) {
            this.atX();
        }
    }

    public final void j(buk buk2) {
        assert (this.eCn != null);
        if (!this.eCn.bGo()) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"notifyWeaponSheathed() No weapon is unsheathed.");
            return;
        }
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"notifyWeaponSheathed() Item is null.");
            return;
        }
        if (this.ServerObject) {
            if (this.eCn.iXp != null && this.Ky() != null) {
                this.Ky().b(this.eCn.iXp);
            }
            this.xI();
        } else {
            this.atT().IF(this.eCn.fmA);
        }
        this.eCn.reset();
        int n = lji.Ln((int)buk2.br());
        if (Xl.isDescendant(n, arc.aRZ)) {
            this.iH().a(SFObjectStateConstants.EventTypes.EVENT_WEAPON_SHEATHED);
        } else if (Xl.isDescendant(n, arc.aSL)) {
            this.iH().a(SFObjectStateConstants.EventTypes.EVENT_MAGIC_STAFF_SHEATHED);
        }
        this.iH().a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
        if (!this.ServerObject) {
            this.aqP();
        }
    }

    public final void k(buk buk2) {
        fmy fmy2;
        assert (this.eCn != null);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"notifyWeaponUnsheathed() Item is null.");
            return;
        }
        if (this.eCn.bGo()) {
            if (!this.eCn.Mb.equals((Object)buk2.getGUID())) {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("notifyWeaponUnsheathed() " + this.eCn));
                dkh.c((int)5, (String)"SFCreatureObject", (String)("notifyWeaponUnsheathed() " + buk2));
                assert (false);
            }
            return;
        }
        SFGUID sFGUID = buk2.getGUID();
        int n = buk2.br();
        int n2 = lji.Ln((int)buk2.br());
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("notifyWeaponUnsheathed() WeaponSkillType is invalid for WeaponResourceType='" + ResourceTree.getName(n) + "'"));
            return;
        }
        this.eCn.Mb = buk2.getGUID();
        this.eCn.ahJ = buk2.br();
        this.eCn.fmA = n2;
        jla jla2 = lji.Lg((int)n2);
        if (jla2 != null) {
            this.eCn.iXf = jla2.SkillType;
        }
        if (this.ServerObject && lft.Ji(buk2.br())) {
            fmy2 = (fmy)hsj.bwd().get(buk2.getResourceName());
            if (fmy2 == null) {
                dkh.c((int)5, (String)"SFCreatureObject", (String)("notifyWeaponUnsheathed() Could not find weaponpropertyinfo for '" + buk2.getResourceName() + "'"));
                this.eCn.ghT = 0.0f;
                this.eCn.ghU = 0.0f;
                this.eCn.exq = 2.0f;
            } else {
                this.eCn.ghT = fmy2.ghT;
                this.eCn.ghU = fmy2.ghU;
                this.eCn.exq = fmy2.exq + 0.0f;
            }
            if (knm.kCi) {
                this.eCn.ghT = 45.0f;
                this.eCn.ghU = 0.0f;
                this.eCn.exq = 1.5f;
            }
        }
        this.eCn.iXp = this.HM.Gv(n2);
        if (this.eCn.iXp != null) {
            // empty if block
        }
        if (this.ServerObject) {
            fmy2 = this.eCn.bGe();
            this.eCo.put(0, fmy2);
        }
        this.l(buk2);
        if (Xl.isDescendant(n2, arc.aRZ)) {
            this.iH().a(SFObjectStateConstants.EventTypes.EVENT_WEAPON_UNSHEATHED);
        } else if (Xl.isDescendant(n2, arc.aSL)) {
            this.iH().a(SFObjectStateConstants.EventTypes.EVENT_MAGIC_STAFF_UNSHEATHED);
        }
        if (this.ServerObject) {
            if (this.eCn.iXp != null && this.Ky() != null) {
                this.Ky().a(this.eCn.iXp);
            }
            if (!this.eCn.EU()) {
                this.baZ().aIQ().xg(mk.uv);
            }
        } else {
            this.aqP();
            this.atT().IG(n2);
        }
    }

    public final void l(buk buk2) {
        assert (this.eCn != null);
        assert (this.eCn.bGo());
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"updateWeaponInfo() Item is null.");
            return;
        }
        if (!this.eCn.Mb.equals((Object)buk2.getGUID())) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("updateWeaponInfo() WeaponInfo.ItemGUID=" + this.eCn.Mb + " ItemGUID=" + buk2.getGUID()));
            return;
        }
        if (buk2.jr(624)) {
            this.eCn.iXg = buk2.q(624);
        }
        if (buk2.jr(640)) {
            this.eCn.iXh = buk2.q(640);
        }
        if (buk2.jr(656)) {
            this.eCn.iXi = buk2.q(656);
        }
        if (buk2.jr(688)) {
            this.eCn.iXj = buk2.q(688);
        }
        if (buk2.jr(1104)) {
            this.eCn.iXk = buk2.getWeight();
        }
        if (this.ServerObject) {
            jua jua2;
            buk buk3;
            SFInventoryConstants.WeaponTypes weaponTypes = this.eCn.bGh();
            if (SFInventoryConstants.WeaponTypes.isWeaponWithAmmunition((SFInventoryConstants.WeaponTypes)weaponTypes) && (buk3 = (jua2 = (jua)this.eR().rK()).c(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION)) != null) {
                this.eCn.iXl = buk3.q(5824);
            }
            this.atX();
        }
    }

    protected void aqP() {
    }

    public final void av(int n, int n2) {
        if (!arc.fc(n)) {
            return;
        }
        kpw kpw2 = (kpw)this.eCo.get(0);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"createWeaponInfoCache() No default weaponinfocache found.");
            assert (false);
            return;
        }
        this.eCo.put(n2, kpw2);
    }

    public final kpw atW() {
        return this.oI(0);
    }

    public final kpw oI(int n) {
        kpw kpw2 = (kpw)this.eCo.get(n);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("getWeaponInfoCache() No weaponinfocache mapped to sessionID " + n));
            return null;
        }
        return kpw2;
    }

    public final void oJ(int n) {
        kpw kpw2 = (kpw)this.eCo.remove(n);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)("removeWeaponInfoCache() No weaponinfocache mapped to sessionID " + n));
            return;
        }
    }

    private void atX() {
        if (this.eCn.bGn()) {
            return;
        }
        kpw kpw2 = (kpw)this.eCo.get(0);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFCreatureObject", (String)"updateDefaultWeaponInfoCache() No default weaponinfocache found.");
            assert (false);
            return;
        }
        kpw2.iXg = this.eCn.iXg;
        kpw2.iXh = this.eCn.iXh;
        kpw2.iXi = this.eCn.iXi;
        kpw2.iXj = this.eCn.iXj;
        kpw2.iXk = this.eCn.iXk;
        kpw2.iXl = this.eCn.iXl;
        kpw2.ResourceTypes = this.eCn.ResourceTypes;
        kpw2.iXm = this.eCn.iXm;
        kpw2.iXn = this.eCn.iXn;
    }
}

