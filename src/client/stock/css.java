// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class css
extends SFPhysicalObject
implements cdt,
cgj {
    private static final int rco = 0;
    private static final int rcp = 0;
    private boolean gqy = false;
    private boolean pxh = false;
    private boolean rcq = false;
    private int qea = -1;
    private double rcr = 0.0;
    protected diz rcs;
    private csx rct;
    protected doi rcu = null;
    protected dmh rcv = null;
    private Map rcw = null;
    private Map rcx = null;
    private csu rcy = null;
    private nhe rcz = null;
    private nhe rda = null;
    private csr rdb = null;
    private List rdc = null;
    private SFGUID rdd = null;
    private int rde = 0;
    private int rdf = 0;
    private List rdg = ner.rzj();
    private float rdh = 5.0f;
    private int rdi = 2;
    private float rdj = 0.15f;

    public css(boolean bl) {
        super(bl);
        this.rcu = new doi();
        this.rcv = new dmh();
        if (bl) {
            this.rcs = new djf(this);
            this.rcu.xut = ner.dwb(5);
        } else {
            this.rcs = new djd(this);
        }
        this.rcy = new csu(this);
    }

    public final boolean haa() {
        return this.gqy;
    }

    public final boolean hab() {
        return this.pxh;
    }

    public final boolean hac() {
        return this.rcq;
    }

    public final void aoj(boolean bl) {
        this.rcq = bl;
        if (!this.gvu() && this.dph()) {
            ((cuv)this).hfy().hfb();
            this.hah().gme().glb();
        }
    }

    public final diz had() {
        return this.rcs;
    }

    public final csx hae() {
        return this.rct;
    }

    public final doi haf() {
        return this.rcu;
    }

    public abstract cdl hag();

    public abstract void aab(cdl var1);

    public abstract cnx hah();

    public cva hai() {
        return null;
    }

    @Override
    public void addRelation(dyr dyr2) {
        if (dyr2 == null) {
            nhv.aav(5, "SFCreatureObject", "addRelation() Relation is null.");
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            nhv.aav(5, "SFCreatureObject", "addRelation() Both relation startpoint and endpoint equals GUID " + String.valueOf(this.GUID));
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1028: {
                dhf dhf2 = (dhf)this.MessageDelegator.aad(dyr2.ccc());
                if (dhf2 == null) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() Skill " + String.valueOf(dyr2.ccc()) + " was not found.");
                    return;
                }
                if (this.rcs.bzh(dhf2.aod())) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() Object " + String.valueOf(this.GUID) + " already contains skill '" + dhf2.ioq() + "'");
                    return;
                }
                if (this.rcs.bax(dhf2.getGUID())) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() Object " + String.valueOf(this.GUID) + " already contains skill " + String.valueOf(dhf2.getGUID()));
                    return;
                }
                this.rcs.aaa(dhf2, this.dpd());
                break;
            }
            case 1032: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject == null) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() EndPoint " + String.valueOf(dyr2.ccc()) + " of relation is null.");
                    return;
                }
                if (!(sFObject instanceof cdl)) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() EndPoint " + String.valueOf(dyr2.ccc()) + " is not an inventorymanager but: " + sFObject.getClass().getName());
                    return;
                }
                if (this.hag() == null) {
                    this.aab((cdl)sFObject);
                    this.hag().aab(this);
                    break;
                }
                if (this.hag().getGUID().equals(sFObject.getGUID())) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() Object already contains inventorymanager " + String.valueOf(sFObject.getGUID()));
                    break;
                }
                this.aab((cdl)sFObject);
                this.hag().aab(this);
                break;
            }
            case 1036: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject == null) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() EndPoint " + String.valueOf(dyr2.ccc()) + " of relation is null.");
                    return;
                }
                if (this.rct != null) {
                    nhv.aav(5, "SFCreatureObject", "addRelation() SkillRelationManager is already set for " + this.toString());
                    assert (false);
                    return;
                }
                this.rct = (csx)sFObject;
                this.rct.aad(this);
                break;
            }
            default: {
                super.addRelation(dyr2);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rcs.doTick(sFGameTime);
        if (this.rcr > 0.0 && sFGameTime.TotalTime >= this.rcr) {
            this.hav();
        }
    }

    public final cdv haj() {
        assert (this.hag().fgb() instanceof cdv);
        return (cdv)((Object)this.hag().fgb());
    }

    @Override
    public void aad(afu afu2, float f) {
        if (this.qva) {
            if (afu2.getType() == 1520) {
                this.hao().ajh(afu2.aom());
            }
        } else {
            switch (afu2.getType()) {
                case 768: {
                    this.aaa(SFPhysicalObject$Aspects.ASPECT_CREATURE_STATS);
                    break;
                }
                default: {
                    if (!SFAttributeTypes.aeh(afu2.getType())) break;
                    this.aaa(SFPhysicalObject$Aspects.ASPECT_CREATURE_STATS);
                }
            }
        }
        super.aad(afu2, f);
    }

    public final boolean hak() {
        int n = this.gvx().adj(10400);
        return n >= 4;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.rcs.ite();
        if (this.qva) {
            this.rct = new csx(true);
            this.rct.setGUID(this.MessageDelegator.kbu());
            this.rct.aad(this);
            for (dhf dhf2 : this.rcs.itf().values()) {
                this.rct.abw(dhf2.getGUID(), dhf2.aod());
            }
            this.MessageDelegator.aaa(this.rct);
            this.aam(1036, this.GUID, this.rct.getGUID());
            this.rcw = ner.rzk();
            this.rcx = ner.rzk();
            dmi dmi2 = this.rcv.izb();
            this.rcx.put(0, dmi2);
        }
    }

    public boolean hal() {
        return false;
    }

    public final boolean ham() {
        return ResourceTree.adz(this.getResourceType(), SFResourceConstants.ufd);
    }

    @Override
    public final boolean gwi() {
        return this.hah().goy().fnf();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 7936: {
                this.aab((fwj)sFMessageBase);
                return;
            }
            case 4608: {
                this.aaa((gqy)sFMessageBase);
                return;
            }
            case 12800: {
                this.aaa((erv)sFMessageBase);
                break;
            }
            case 16640: {
                this.aaa((fei)sFMessageBase);
                return;
            }
            case 23552: {
                this.aaa((fjd)sFMessageBase);
                return;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 1042: {
                        this.aaa((gcw)sFMessageBase);
                        break block0;
                    }
                    case 6403: {
                        this.aaa((gjo)sFMessageBase);
                        break block0;
                    }
                    case 6169: {
                        this.aaa((gog)sFMessageBase);
                        break block0;
                    }
                    case 6175: {
                        this.aab((qhi)sFMessageBase);
                        break block0;
                    }
                    case 8199: 
                    case 8200: {
                        if (this.gvu()) {
                            sFMessageBase.bfa(net.bpgr);
                            this.MessageDelegator.abd(sFMessageBase);
                            return;
                        }
                        sFMessageBase.bfa(this.fpd());
                        this.MessageDelegator.abd(sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void removeRelation(dyr dyr2) {
        if (dyr2 == null) {
            nhv.aav(5, "SFCreatureObject", "removeRelation() Relation is null.");
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            nhv.aav(5, "SFCreatureObject", "removeRelation() Both relation startpoint and endpoint equals GUID: " + String.valueOf(this.GUID));
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1028: {
                dhf dhf2 = this.rcs.bbb(dyr2.ccc());
                if (dhf2 == null) {
                    nhv.aav(5, "SFCreatureObject", "removeRelation() Skill " + String.valueOf(dyr2.ccc()) + " was not found.");
                    return;
                }
                this.rcs.bzk(dhf2.aod());
                break;
            }
            case 1032: {
                if (this.hag() == null) {
                    nhv.aav(5, "SFCreatureObject", "removeRelation() InventoryManager is null for object " + String.valueOf(this.GUID));
                    return;
                }
                if (!this.hag().getGUID().equals(dyr2.ccc())) {
                    nhv.aav(5, "SFCreatureObject", "removeRelation() " + String.valueOf(this.GUID) + " is not connected to inventorymanager " + String.valueOf(dyr2.ccc()) + " but to " + String.valueOf(this.hag().getGUID()));
                    return;
                }
                this.hag().aab((cds)null);
                this.aab((cdl)null);
                break;
            }
            case 1036: {
                this.rct.aad(null);
                this.rct = null;
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    public void han() {
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.qva) {
            this.rcs.itl();
            this.rcs.cleanUp();
            Iterator iterator = this.rcs.itf().values().iterator();
            while (iterator.hasNext()) {
                dhf dhf2 = (dhf)iterator.next();
                iterator.remove();
                this.MessageDelegator.aoi(dhf2.getGUID());
            }
            if (this.rct != null) {
                this.MessageDelegator.aoi(this.rct.getGUID());
            }
        }
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        css css2 = (css)sFPhysicalObject;
        if (this.hag() != null) {
            css2.hag().aab(this.hag().fgb().fml());
        }
        for (dhf dhf2 : this.rcs.itf().values()) {
            css2.aab(dhf2.ion());
        }
    }

    protected void aaa(fei fei2) {
        switch (fei2.kor()) {
            case 16643: {
                fdz fdz2 = (fdz)fei2;
                if (fdz2.agvm) {
                    if (this.had().iti()) {
                        this.hah().gme().aaa(fdz2);
                    }
                    return;
                }
                this.hah().gme().aaa(fdz2);
                return;
            }
            case 16662: {
                rsl rsl2 = (rsl)fei2;
                if (rsl2.NoteIndex != -2 && !this.had().iti()) {
                    return;
                }
                this.hah().gme().aaa(rsl2);
                return;
            }
        }
        nhv.aav(5, "SFCreatureObject", "handleCommandMessage() Unhandled commandmessage received: " + fei2.getClass().getName());
    }

    protected void aaa(erv erv2) {
        switch (erv2.kor()) {
            case 12805: {
                cnw cnw2 = this.hah().goy().gnp();
                this.aaa(erv2.aej(), cnw2);
                break;
            }
            case 12823: {
                this.aaa((ess)erv2);
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureObject", "handleCharacterMessage() Unhandled charactermessage received: " + erv2.getClass().getName());
                return;
            }
        }
    }

    protected final void aab(fwj fwj2) {
        if (this.hag() == null) {
            nhv.aav(5, "SFCreatureObject", "handleInventoryMessage() InventoryManager is null.");
        }
        this.hag().receiveMessage(fwj2);
    }

    @Override
    public void aaa(int n, boolean bl, gdw gdw2) {
        if ((n & 8) > 0 && this.hag() != null && this.hag().fgb() != null) {
            gdw2.odg = this.hag().fgb().getGUID();
        }
        if ((n & 0x10) > 0) {
            if (this.gvu()) {
                if (this.has() != null) {
                    gdw2.dgi = this.has().getGUID();
                }
            } else {
                nhv.aav(5, "SFCreatureObject", "handleObjectInfoGUIDResponse() Object " + String.valueOf(this.GUID) + " is not a serverobject.");
                gdw2.dgi = null;
            }
        }
        if ((n & 0x20) > 0) {
            if (this.gvu()) {
                if (this.bes() != null) {
                    gdw2.dgh = this.bes().getGUID();
                }
            } else {
                nhv.aav(5, "SFCreatureObject", "handleObjectInfoGUIDResponse() Object " + String.valueOf(this.GUID) + " is not a serverobject.");
                gdw2.dgh = null;
            }
        }
        if ((n & 0x40) > 0) {
            if (this.gvu()) {
                gdw2.aiws = this.hbg().ity();
            } else {
                nhv.aav(5, "SFCreatureObject", "handleObjectInfoGUIDResponse() Object " + String.valueOf(this.GUID) + " is not a serverobject.");
                gdw2.aiws = null;
            }
        }
        if ((n & 0x400) > 0) {
            gdw2.pai = this.getResourceType();
        }
        super.aaa(n, bl, gdw2);
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                if (this.dpd()) {
                    return;
                }
                if (this.Initialized) {
                    return;
                }
                this.gqy = ((asf)asq2).cxf;
                break;
            }
            default: {
                if (asq2 instanceof ata) {
                    ata ata2 = (ata)asq2;
                    if ((ata2.goz & 1) > 0) {
                        this.rcs.aaa(ata2.SkillType, ata2.gnu, ata2.dhw, ata2.gnt);
                    }
                    if ((ata2.goz & 2) > 0) {
                        this.rcs.aaa(ata2.SkillType, ata2.gnu, ata2.dhw, ata2.gnt);
                    }
                    if ((ata2.goz & 4) <= 0) break;
                    this.rcs.aet(ata2.SkillType, ata2.gnt);
                    break;
                }
                if (asq2 instanceof atc) {
                    atc atc2 = (atc)asq2;
                    if ((atc2.goz & 1) > 0) {
                        this.rcs.aab(atc2.SkillType, atc2.gnu, atc2.dhw, atc2.gnv);
                    }
                    if ((atc2.goz & 2) > 0) {
                        this.rcs.aab(atc2.SkillType, atc2.gnu, atc2.dhw, atc2.gnv);
                    }
                    if ((atc2.goz & 4) <= 0) break;
                    nhv.aav(5, "SFCreatureObject", "handlePropertyUpdate() Should never happen.");
                    nhv.aav(5, "SFCreatureObject", "handlePropertyUpdate() Skill='" + kps.dww(atc2.SkillType) + "' Timeout=" + atc2.dhw);
                    assert (false);
                    break;
                }
                if (asq2 instanceof atu) {
                    atu atu2 = (atu)asq2;
                    if ((atu2.goz & 1) > 0) {
                        this.rcs.aad(atu2.SkillType, atu2.gpl);
                    }
                    if ((atu2.goz & 2) > 0) {
                        this.rcs.aad(atu2.SkillType, atu2.gpl);
                    }
                    if ((atu2.goz & 8) > 0) {
                        this.rcs.aaf(atu2.SkillType, atu2.gpl);
                    }
                    if ((atu2.goz & 4) <= 0) break;
                    this.rcs.aae(atu2.SkillType, atu2.gpl);
                    break;
                }
                super.aaa(asq2);
            }
        }
    }

    protected final void ajj(float f) {
        assert (this.qva);
        assert (f > 0.0f);
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = f;
        this.MessageDelegator.abd(hbm2);
    }

    protected final void awr(SFGUID sFGUID) {
        assert (this.qva);
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }

    public csk hao() {
        assert (this.qva);
        nhv.aav(5, "SFCreatureObject", "getAttributeRegenerationManager() Method not overrided by subclass: " + this.getClass().getName());
        assert (false);
        return null;
    }

    public abstract cso hap();

    public final csp haq() {
        assert (!this.qva);
        return (csp)this.hap();
    }

    public aiq bes() {
        return null;
    }

    public chk har() {
        return null;
    }

    public ajr has() {
        nhv.aav(5, "SFCreatureObject", "getSessionObject() Method not overrided by subclass: " + this.getClass().getName());
        assert (false);
        return null;
    }

    public void aaa(ajr ajr2) {
        nhv.aav(5, "SFCreatureObject", "setSessionObject() Method not overrided by subclass: " + this.getClass().getName());
        assert (false);
    }

    @Override
    public final void fpe() {
    }

    @Override
    public final SFGUID fpd() {
        assert (!this.qva);
        return this.hbf().itt();
    }

    public final boolean hat() {
        return this.rcr > 0.0;
    }

    public final void hau() {
        ((cmg)this.hah().gme()).anp(true);
        this.rcs.aaa(SFSkillConstants.vym, (double)0.3f, SFSkillConstants$BlockingGroupTypes.BLOCK_SPECIAL_MOVEMENT, true);
        if (this.qva) {
            return;
        }
        this.haq().gzw();
        fjh fjh2 = (fjh)this.MessageDelegator.aap(23562, this.GUID, this.fpd());
        fjh2.ahnd = 1;
        this.MessageDelegator.abd(fjh2);
    }

    public final void bin(int n) {
        if (this.qea >= 0) {
            return;
        }
        this.qea = n;
        double d = 0.3f;
        this.rcr = this.MessageDelegator.fcs().TotalTime + d;
        cmg cmg2 = (cmg)this.hah().gme();
        cmg2.glb();
        cmg2.bfi(n);
        this.rcs.aaa(SFSkillConstants.vyx, d, SFSkillConstants$BlockingGroupTypes.BLOCK_SPECIAL_MOVEMENT, true);
        if (this.qva) {
            return;
        }
        this.haq().bim(n);
        fjh fjh2 = (fjh)this.MessageDelegator.aap(23562, this.GUID, this.fpd());
        fjh2.ahnd = 2;
        fjh2.qea = this.qea;
        this.MessageDelegator.abd(fjh2);
    }

    public final void hav() {
        if (this.qea < 0) {
            return;
        }
        this.qea = -1;
        this.rcr = 0.0;
        ((cmg)this.hah().gme()).bfi(-1);
        this.rcs.aeu(SFSkillConstants.vyx, SFSkillConstants.wdk);
    }

    @Override
    public void aab(afs afs2, boolean bl) {
        afx afx2;
        if (this.qva && afs2.getType() == 10448 && (afx2 = this.gvx().adi(10912)) != null) {
            if (!afs2.aoa()) {
                afx2.aet(afx2.aop() | 4);
            } else {
                afx2.aet(afx2.aop() & 0xFFFFFFFB);
            }
        }
        super.aab(afs2, bl);
    }

    public final void ajk(float f) {
        boolean bl;
        assert (this.Initialized);
        assert (!this.qva);
        boolean bl2 = bl = f > this.hag().fgb().fmh();
        if (this.pxh == bl) {
            return;
        }
        this.pxh = bl;
        if (!(this.had().bzl(SFSkillConstants.vxt) || this.had().bzl(SFSkillConstants.vxy) || this.had().bzl(SFSkillConstants.vxu) || this.had().bzl(SFSkillConstants.wee))) {
            this.hah().gme().glb();
        }
        if (this.dph()) {
            ((cuv)this).hfy().hfa();
        }
        fiw fiw2 = (fiw)this.MessageDelegator.aap(23553, this.GUID, this.fpd());
        fiw2.ahmy = 2;
        fiw2.pxh = this.pxh;
        fiw2.ahmz = f;
        this.MessageDelegator.abd(fiw2);
    }

    public void aah(SFActiveSkill sFActiveSkill) {
        if (this.hag().fos() != null) {
            this.hag().fos().aae(sFActiveSkill);
        }
        if (css.ezw(sFActiveSkill.aod()) && this.qva && this.bes() != null && this.gdz() != null) {
            this.bes().aaa(sFActiveSkill.aod(), SFResourceConstants.ucs, this.gdz().gav());
        }
        if (!this.qva && this.rdb != null) {
            this.rdb.aaa((dhs)sFActiveSkill);
        }
    }

    private static boolean ezw(int n) {
        return n == SFSkillConstants.wdz || n == SFSkillConstants.vyd || n == SFSkillConstants.vya || n == SFSkillConstants.vxt || n == SFSkillConstants.vyg;
    }

    public final void aac(aft aft2) {
        afx afx2;
        if (this.qva && (afx2 = this.gvx().adi(10912)) != null) {
            if (aft2.getEnchantmentInfo().Name.toLowerCase().startsWith("bloodcraft")) {
                afx2.aet(afx2.aop() | 1);
                ++this.rde;
            } else if (aft2.getEnchantmentInfo().Name.toLowerCase().startsWith("shadecraft")) {
                ++this.rdf;
                afx2.aet(afx2.aop() | 2);
            }
        }
    }

    public final void aad(aft aft2) {
        afx afx2;
        if (this.qva && (afx2 = this.gvx().adi(10912)) != null) {
            if (aft2.getEnchantmentInfo().Name.toLowerCase().startsWith("bloodcraft")) {
                --this.rde;
                if (this.rde <= 0) {
                    afx2.aet(afx2.aop() & 0xFFFFFFFE);
                    this.rde = 0;
                }
            } else if (aft2.getEnchantmentInfo().Name.toLowerCase().startsWith("shadecraft")) {
                --this.rdf;
                if (this.rdf <= 0) {
                    afx2.aet(afx2.aop() & 0xFFFFFFFD);
                    this.rdf = 0;
                }
            }
        }
    }

    protected final void aae(cnw cnw2) {
        if (this.rdc == null) {
            return;
        }
        int n = this.rdc.size();
        for (int i = 0; i < n; ++i) {
            ((csv)this.rdc.get(i)).bij(cnw2.gnk());
        }
    }

    private void aaa(fjd fjd2) {
        switch (fjd2.kor()) {
            case 23553: {
                this.aaa((fiw)fjd2);
                break;
            }
            case 23555: {
                this.aaa((fiy)fjd2);
                break;
            }
            case 23556: {
                this.aaa((fiz)fjd2);
                break;
            }
            case 23558: {
                this.aaa((fjb)fjd2);
                break;
            }
            case 23559: {
                this.aaa((fjc)fjd2);
                break;
            }
            case 23560: {
                this.gvx().receiveMessage(fjd2);
                break;
            }
            case 23562: {
                this.aaa((fjh)fjd2);
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureObject", "handleCreatureMessage() Unhandled creaturemessage received: " + fjd2.getClass().getName());
                nhv.aav(5, "SFCreatureObject", "handleCreatureMessage() " + String.valueOf(fjd2));
                return;
            }
        }
    }

    private void aaa(fiw fiw2) {
        switch (fiw2.ahmy) {
            case 1: {
                if (this.gvu()) {
                    this.gqy = fiw2.gqy;
                    hds hds2 = (hds)this.MessageDelegator.aap(12038, this.GUID, net.boyy);
                    hds2.afnn = 1;
                    hds2.gqy = this.gqy;
                    this.MessageDelegator.abd(hds2);
                    return;
                }
                this.gqy = !this.gqy;
                fiw2.aal(this.GUID);
                fiw2.bfa(this.fpd());
                fiw2.gqy = this.gqy;
                this.MessageDelegator.abd(fiw2);
                break;
            }
            case 2: {
                if (!this.gvu()) {
                    nhv.aav(5, "SFCreatureObject", "handleCreatureConfigureMessage() Message received by client object.");
                    nhv.aav(5, "SFCreatureObject", "handleCreatureConfigureMessage() ResourceType='" + this.gwa() + "' GUID=" + String.valueOf(this.GUID));
                    return;
                }
                this.pxh = fiw2.pxh;
                this.hag().fgb().fmi().aap(1536, fiw2.ahmz);
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureObject", "handleCreatureConfigureMessage() Invalid configuretype provided: " + fiw2.ahmy);
                return;
            }
        }
    }

    private void aaa(fiy fiy2) {
        if (this.rdc == null) {
            this.rdc = ner.dwb(1);
        }
        csv csv2 = new csv(this, fiy2.aej());
        this.rdc.add(csv2);
    }

    private void aaa(fiz fiz2) {
        if (this.rdc == null) {
            nhv.aav(5, "SFCreatureObject", "handleCreatureLifeModeListenerUnregisterMessage() No lifemode listener is registered.");
            nhv.aav(5, "SFCreatureObject", "handleCreatureLifeModeListenerUnregisterMessage() NotifyObjectGUID=" + String.valueOf(fiz2.aej()));
            return;
        }
        Iterator iterator = this.rdc.iterator();
        while (iterator.hasNext()) {
            csv csv2 = (csv)iterator.next();
            if (!csv2.reh.equals(fiz2.aej())) continue;
            iterator.remove();
        }
        if (this.rdc.isEmpty()) {
            this.rdc = null;
        }
    }

    private void aaa(fjb fjb2) {
        if (this.rdb != null) {
            nhv.aav(5, "SFCreatureObject", "handleCreatureListenerRegisterMessage() A creature listener is already registered.");
            return;
        }
        this.rdb = new csr(this, fjb2.aej());
    }

    private void aaa(fjc fjc2) {
        if (this.rdb == null) {
            nhv.aav(5, "SFCreatureObject", "handleCreatureListenerUnregisterMessage() No creature listener is registered.");
            return;
        }
        this.rdb = null;
    }

    private void aaa(fjh fjh2) {
        assert (this.qva);
        switch (fjh2.ahnd) {
            case 1: {
                this.hau();
                break;
            }
            case 2: {
                if (fjh2.qea < 0) {
                    nhv.aav(5, "SFCreatureObject", "handleCreatureSpecialMoveMessage() SideStepDirectionType is invalid.");
                    return;
                }
                this.bin(fjh2.qea);
                if (SFSkillConstants.vyx <= 0 || this.bes() == null) break;
                this.bes().amm(SFSkillConstants.vyx, SFResourceConstants.ucs);
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureObject", "handleCreatureSpecialMoveMessage() Invalid movetype provided: " + fjh2.ahnd);
                return;
            }
        }
    }

    public final float haw() {
        if (this.gvx() == null) {
            nhv.aav(5, "SFCreatureObject", "computeTotalEncumbrance() AttributeManager is null.");
            return 0.0f;
        }
        if (this.hag() == null) {
            nhv.aav(5, "SFCreatureObject", "computeTotalEncumbrance() InventoryManager is null.");
            return 0.0f;
        }
        if (this.hag().fgb() == null) {
            nhv.aav(5, "SFCreatureObject", "computeTotalEncumbrance() Inventory is null.");
            return 0.0f;
        }
        float f = this.gvx().adf(768);
        float f2 = this.hag().fgb().fmi().fqs();
        return f + f2;
    }

    public final afu bio(int n) {
        assert (n > 0);
        float f = this.haw();
        float f2 = 0.0f;
        switch (n) {
            case 720: {
                f2 = cqq.aaa(6, this);
                break;
            }
            case 736: {
                f2 = cqq.aaa(7, this);
                break;
            }
            case 752: {
                f2 = cqq.aaa(8, this);
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureObject", "getCreaturePenalty() Invalid attributetype provided: '" + SFAttributeTypes.adx(n) + "'");
                return null;
            }
        }
        afu afu2 = new afu();
        afu2.setType(n);
        afu2.aae(Float.valueOf(f2));
        if (f2 > 0.0f) {
            afu2.aer(2);
        } else {
            afu2.aer(1);
        }
        return afu2;
    }

    public final afu bip(int n) {
        assert (n > 0);
        int n2 = this.biq(n);
        if (n2 <= 0) {
            nhv.aav(5, "SFCreatureObject", "getCreatureProtection() EffectType is invalid.");
            return null;
        }
        float f = this.gvx().adn(n2);
        afu afu2 = new afu();
        afu2.setType(n);
        afu2.aak(f);
        return afu2;
    }

    private int biq(int n) {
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
        nhv.aav(5, "SFCreatureObject", "getEffectForProtection() Invalid attributetype provided: '" + SFAttributeTypes.adx(n) + "'");
        return -1;
    }

    private void aaa(ess ess2) {
        if (ess2.nok == null) {
            nhv.aav(5, "SFCreatureObject", "handleCharacterStatsRequest() AttributeTypes array is null.");
            return;
        }
        afu[] afuArray = new afu[ess2.nok.length];
        int n = afuArray.length;
        block4: for (int i = 0; i < n; ++i) {
            int n2 = ess2.nok[i];
            if (n2 <= 0) {
                nhv.aav(5, "SFCreatureObject", "handleCharacterStatsRequest() AttributeType " + i + " is invalid.");
                continue;
            }
            switch (n2) {
                case 768: {
                    afu afu2 = new afu();
                    afu2.setType(768);
                    afu2.aak(this.haw());
                    afuArray[i] = afu2;
                    continue block4;
                }
                case 720: 
                case 736: 
                case 752: {
                    afuArray[i] = this.bio(n2);
                    continue block4;
                }
                default: {
                    if (SFAttributeTypes.aen((int)n2).cbj) {
                        afuArray[i] = this.bip(n2);
                        continue block4;
                    }
                    nhv.aav(5, "SFCreatureObject", "handleCharacterStatsRequest() Invalid attributetype provided: '" + SFAttributeTypes.adx(n2) + "'");
                }
            }
        }
        est est2 = (est)this.MessageDelegator.aap(12824, this.GUID, ess2.aej());
        est2.afyw = afuArray;
        this.MessageDelegator.abd(est2);
    }

    public final bsi hax() {
        return (bsi)this.gwl();
    }

    public final void aac(int n, SFGUID sFGUID, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        this.hax().aaa(n, sFGUID, n2, false);
    }

    public final void abv(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        this.wai();
        this.hax().aab(8, sFGUID, n);
    }

    private void wai() {
        if (!this.dpd() || this.gdz() == null || this.getMessageDelegator() == null) {
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled()) {
            return;
        }
        int n = SFSpecialEffectConstants.ago("se_pe_mastery_taunt_mark");
        if (n <= 0) {
            return;
        }
        gsk gsk2 = (gsk)this.getMessageDelegator().aap(13057, this.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.getMessageDelegator().azx(net.bpfx);
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.gdz().gav();
        this.getMessageDelegator().abd(gsk2);
    }

    public final void hay() {
        if (this.rdd != null) {
            this.MessageDelegator.bel(this.rdd);
            this.rdd = null;
        }
        this.rde = 0;
        this.rdf = 0;
    }

    public final void aok(boolean bl) {
        this.rcs.itl();
        if (this.qva) {
            this.pxh = false;
            this.han();
        }
    }

    public final void haz() {
        this.rcs.itl();
    }

    public final void hba() {
        this.rcs.itl();
    }

    public final void hbb() {
        this.rcs.itl();
    }

    public final void hbc() {
        ((aga)this.gvx().acx(352)).acd(true);
    }

    public final void hbd() {
    }

    public final void aaa(float f, float f2, int n) {
        assert (!this.qva);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        if (n <= 0) {
            nhv.aav(5, "SFCreatureObject", "handleObjectImpactInWater() Watercontactresourcetype less than 0: " + n);
            return;
        }
        gcw gcw2 = (gcw)this.MessageDelegator.aap(1042, this.GUID, this.fpd());
        gcw2.aitt = f;
        gcw2.aitu = f2;
        gcw2.qkm = n;
        this.MessageDelegator.abd(gcw2);
        if (this.dpd()) {
            return;
        }
        assert (this.rcy != null);
        this.rcy.aab(f, f2, n);
    }

    public final void aaa(float f, float f2, int[] nArray) {
        assert (!this.qva);
        assert (f > 0.0f);
        assert (f2 > 0.0f);
        assert (nArray != null);
        if (nArray.length == 0) {
            nhv.aav(5, "SFCreatureObject", "handleObjectImpactOnLand() Contactresourcetypes contains no values!");
            return;
        }
        gcw gcw2 = (gcw)this.MessageDelegator.aap(1042, this.GUID, this.fpd());
        gcw2.aitt = f;
        gcw2.aitu = f2;
        gcw2.qkn = nArray;
        this.MessageDelegator.abd(gcw2);
        if (this.dpd()) {
            return;
        }
        this.rcy.aab(f, f2, nArray);
    }

    public void ael(SFVector3 sFVector3) {
        this.rcy.aem(sFVector3);
    }

    public void aab(cnw cnw2, boolean bl) {
        assert (cnw2 != null);
        if (this.qva) {
            hds hds2 = (hds)this.MessageDelegator.aap(12038, this.GUID, net.boyy);
            hds2.afnn = 2;
            hds2.gqz = cnw2.gnp();
            this.MessageDelegator.abd(hds2);
        } else {
            if (bl) {
                gyf gyf2 = (gyf)this.MessageDelegator.aap(11010, this.GUID, this.fpd());
                gyf2.qlu = cnw2;
                gyf2.qjl = this.hah().gou();
                this.MessageDelegator.abd(gyf2);
            }
            if (this.rdb != null) {
                this.rdb.aaa(cnw2);
            }
        }
        if (this.dph() && this.hag() != null && this.hag().fos() != null) {
            this.hag().fos().aaa(cnw2);
        }
    }

    private void aaa(gcw gcw2) {
        assert (this.qva);
        if (this.gdz() == null) {
            nhv.aav(5, "SFCreatureObject", "handleObjectImpactDataMessage() MeshObject is null. Not handling impact.");
            return;
        }
        if (gcw2.aitt <= 0.0f) {
            nhv.aav(5, "SFCreatureObject", "handleObjectImpactDataMessage() FallHeight is invalid.");
            return;
        }
        if (gcw2.aitu <= 0.0f) {
            nhv.aav(5, "SFCreatureObject", "handleObjectImpactDataMessage() SpeedOnImpact is invalid.");
            return;
        }
        afz afz2 = (afz)this.gvx().acz(1377);
        if (afz2 != null && afz2.aoa()) {
            if (this.gvz() != null) {
                this.gvz().anv();
            }
            return;
        }
        float f = 0.0f;
        float f2 = this.gvx().adf(352);
        float f3 = this.gvx().adc(352);
        if (gcw2.qkm > 0) {
            this.rcy.aab(gcw2.aitt, gcw2.aitu, gcw2.qkm);
        } else {
            assert (gcw2.qkn != null);
            assert (gcw2.qkn.length > 0);
            this.rcy.aab(gcw2.aitt, gcw2.aitu, gcw2.qkn);
            float f4 = this.rcy.aaa(gcw2.aitt, gcw2.aitu, gcw2.qkn, f2, f3);
            if (f4 > 0.0f) {
                f4 = -f4;
                int n = 352;
                int n2 = bsb.mqd;
                int n3 = SFSkillConstants.vym;
                this.aaa(n, n2, this.getResourceType(), n3, f4, null);
            }
        }
    }

    private void aaa(gjo gjo2) {
        assert (this.qva);
        ddy ddy2 = (ddy)SFGamelogicInfo.seh().get(gjo2.qkm);
        if (ddy2 == null) {
            if (this.rdd != null) {
                this.gvz().abh(this.rdd);
                this.MessageDelegator.bel(this.rdd);
                this.rdd = null;
            }
        } else {
            if (!this.gwi()) {
                return;
            }
            if (this.rdd != null) {
                this.gvz().abh(this.rdd);
                this.MessageDelegator.bel(this.rdd);
                this.rdd = null;
            }
            assert (this.rdd == null);
            azz azz2 = new azz();
            azz2.aiu(this.MessageDelegator.kbu());
            azz2.abc(-2.0);
            azz2.aou(1);
            azz2.aov(5);
            azz2.aow(1);
            azz2.aiv(net.boys);
            azz2.aox(gjo2.qkm);
            azz2.aoy(SFSkillConstants.wgt);
            azz2.aoz(ddy2.ual);
            azz2.apa(1);
            azz2.aot(352);
            azz2.acl(ddy2.uak);
            azz2.ack(0.0f);
            azz2.acm(0.0f);
            this.aaa(azz2, this.gdz().gav());
            this.rdd = azz2.cik();
        }
    }

    private void aaa(gog gog2) {
        gog2.bfa(net.bpbf);
        gog2.aal(this.GUID);
        this.MessageDelegator.abd(gog2);
    }

    private void aab(qhi qhi2) {
        qhi2.bfa(net.bpbf);
        qhi2.aal(this.GUID);
        this.MessageDelegator.abd(qhi2);
    }

    public final void hbe() {
        this.aaa(SFPhysicalObject$Aspects.ASPECT_CREATURE_STATS);
    }

    @Override
    public void aac(geo geo2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(geo2.aiph);
        if (sFPhysicalObject$Aspects == null) {
            nhv.aav(5, "SFCreatureObject", "handleAddObserverMessage() AspectID is invalid.");
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_CREATURE_STATS: {
                if (geo2.pnz <= 0) {
                    nhv.aav(5, "SFCreatureObject", "handleAddObserverMessage() Unable to add observer. EventID is invalid.");
                    return;
                }
                if (this.rcz != null) {
                    nhv.aav(5, "SFCreatureObject", "handleAddObserverMessage() An observer has already been added for the creaturestats aspect.");
                    return;
                }
                this.rcz = new nhe();
                this.rcz.ahsc = geo2.aej();
                this.rcz.pnz = geo2.pnz;
                break;
            }
            case ASPECT_OBJECT_STATE: {
                if (geo2.pnz <= 0) {
                    nhv.aav(5, "SFCreatureObject", "handleAddObserverMessage() Unable to add observer. EventID is invalid.");
                    return;
                }
                if (this.rda != null) {
                    nhv.aav(5, "SFCreatureObject", "handleAddObserverMessage() An observer has already been added for the objectstate aspect.");
                    return;
                }
                this.rda = new nhe();
                this.rda.ahsc = geo2.aej();
                this.rda.pnz = geo2.pnz;
                break;
            }
            case ASPECT_SKILL_EXTENSIONS: 
            case ASPECT_SKILLS: {
                this.rcs.aad(geo2);
                break;
            }
            default: {
                super.aac(geo2);
            }
        }
    }

    @Override
    public void aab(geu geu2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(geu2.aiph);
        if (sFPhysicalObject$Aspects == null) {
            nhv.aav(5, "SFCreatureObject", "handleRemoveObserverMessage() AspectID is invalid.");
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_CREATURE_STATS: {
                if (this.rcz == null) {
                    nhv.aav(5, "SFCreatureObject", "handleRemoveObserverMessage() Unable to remove the creaturestats observer. Eventsink is null.");
                    return;
                }
                this.rcz = null;
                break;
            }
            case ASPECT_OBJECT_STATE: {
                if (this.rda == null) {
                    nhv.aav(5, "SFCreatureObject", "handleRemoveObserverMessage() Unable to remove the objectstate observer. Eventsink is null.");
                    return;
                }
                this.rda = null;
                break;
            }
            case ASPECT_SKILL_EXTENSIONS: 
            case ASPECT_SKILLS: {
                this.rcs.aac(geu2);
                break;
            }
            default: {
                super.aab(geu2);
            }
        }
    }

    @Override
    public void aaa(SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_CREATURE_STATS: {
                if (this.rcz == null || this.rcz.bthu >= this.MessageDelegator.fcs().TickCount) break;
                this.aaa(this.rcz.ahsc, this.rcz.pnz, sFPhysicalObject$Aspects);
                this.rcz.bthu = this.MessageDelegator.fcs().TickCount;
                break;
            }
            case ASPECT_OBJECT_STATE: {
                if (this.rda == null || this.rda.bthu >= this.MessageDelegator.fcs().TickCount) break;
                this.aaa(this.rda.ahsc, this.hah().goy().gnp());
                this.rda.bthu = this.MessageDelegator.fcs().TickCount;
                break;
            }
            default: {
                super.aaa(sFPhysicalObject$Aspects);
            }
        }
    }

    protected final void aaa(SFGUID sFGUID, cnw cnw2) {
        esc esc2 = (esc)this.MessageDelegator.aap(12806, this.GUID, sFGUID);
        esc2.qlu = cnw2;
        this.MessageDelegator.abd(esc2);
    }

    public final void aab(dhf dhf2) {
        if (dhf2 == null) {
            nhv.aav(5, "SFCreatureObject", "addSkill() Skill is null.");
            return;
        }
        this.rcs.aaa(dhf2, this.dpd());
        this.afc(dhf2);
        if (this.Initialized) {
            this.MessageDelegator.aaa(dhf2);
        }
    }

    protected void afc(dhf dhf2) {
    }

    public final boolean bir(int n) {
        return this.rcs.bzh(n);
    }

    public final djd hbf() {
        if (this.gvu()) {
            nhv.aav(5, "SFCreatureObject", "getSkillManagerClient() Object " + String.valueOf(this.GUID) + " is a serverobject.");
            assert (false);
            return null;
        }
        return (djd)this.rcs;
    }

    public final djf hbg() {
        if (!this.gvu()) {
            nhv.aav(5, "SFCreatureObject", "getSkillManagerServer() Object " + String.valueOf(this.GUID) + " is not a serverobject.");
            assert (false);
            return null;
        }
        return (djf)this.rcs;
    }

    public final void bis(int n) {
        dhf dhf2 = this.rcs.bzk(n);
        if (dhf2 == null) {
            nhv.aav(5, "SFCreatureObject", "removeSkill() Could not find skill '" + kps.dww(n) + "'");
            return;
        }
        if (this.Initialized) {
            this.MessageDelegator.aoi(dhf2.getGUID());
        }
    }

    protected final void aaa(gqy gqy2) {
        switch (gqy2.kor()) {
            case 4611: {
                this.aaa((gql)gqy2);
                break;
            }
            case 4612: {
                this.aaa((grd)gqy2);
                break;
            }
            case 4613: {
                this.rcs.aab((gqu)gqy2);
                break;
            }
            case 4615: {
                this.rcs.aaa((gqw)gqy2);
                break;
            }
            case 4617: {
                this.rcs.aaf((grh)gqy2);
                break;
            }
            case 4618: {
                this.rcs.aab((grj)gqy2);
                break;
            }
            case 4619: {
                this.rcs.aac((grl)gqy2);
                break;
            }
            case 4620: {
                this.rcs.aab((gri)gqy2);
                break;
            }
            case 4624: {
                this.rcs.aaa((gqm)gqy2);
                break;
            }
            case 4625: {
                if (!this.qva) {
                    nhv.aav(5, "SFCreatureObject", "handleSkillMessage() SkillStopPerformingMessage should only be sent between client and server.");
                    return;
                }
                this.hbg().aaa((grk)gqy2);
                break;
            }
            case 4626: {
                this.rcs.aaa((grc)gqy2);
                break;
            }
            case 4627: {
                this.rcs.aaa((grb)gqy2);
                break;
            }
            case 4628: {
                this.rcs.aaa((gra)gqy2);
                break;
            }
            case 4629: {
                if (this.qva) {
                    nhv.aav(5, "SFCreatureObject", "handleSkillMessage() SkillRestartMessage should only be sent between server and client.");
                    return;
                }
                this.hbf().aaa((grf)gqy2);
                break;
            }
            case 4630: {
                if (!this.qva) {
                    nhv.aav(5, "SFCreatureObject", "handleSkillMessage() SkillEffectPerformedMessage should only be handled on the server.");
                    return;
                }
                if (this.dpd()) {
                    return;
                }
                if (!(this instanceof cux)) break;
                cux cux2 = (cux)this;
                cux2.hgq().aaa((gqp)gqy2);
                break;
            }
            case 4631: {
                if (this.qva) {
                    nhv.aav(5, "SFCreatureObject", "handleSkillMessage() SkillSheatheAndStartMessage should only be handled on the client.");
                    return;
                }
                if (this.dpd()) {
                    return;
                }
                this.hbf().aaa((grg)gqy2);
                break;
            }
            default: {
                nhv.aav(5, "SFCreatureObject", "handleSkillMessage() Unhandled skillmessage received: " + gqy2.getClass().getName());
                nhv.aav(5, "SFCreatureObject", "handleSkillMessage() " + String.valueOf(gqy2));
                return;
            }
        }
    }

    private void aaa(gql gql2) {
        dhf[] dhfArray = gql2.ajqd;
        if (dhfArray == null || dhfArray.length == 0) {
            nhv.aav(5, "SFCreatureObject", "handleSkillAddMessage() Skills array is null or empty.");
            return;
        }
        int n = dhfArray.length;
        for (int i = 0; i < n; ++i) {
            this.aab(dhfArray[i]);
        }
    }

    private void aaa(grd grd2) {
        int[] nArray = grd2.xqc;
        if (nArray == null || nArray.length == 0) {
            nhv.aav(5, "SFCreatureObject", "handleSkillRemoveMessage() SkillTypes array is null or empty.");
            return;
        }
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            this.bis(nArray[i]);
        }
    }

    public final void aca(cdi cdi2) {
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "notifyArmorDetached() invItem is null");
            return;
        }
        if (!cdi2.fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_ROBE) && !cdi2.fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_TORSO)) {
            return;
        }
        this.rcv.reset();
        if (this.qva) {
            dmi dmi2 = this.rcv.izb();
            this.rcx.put(0, dmi2);
        }
    }

    public final void acb(cdi cdi2) {
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "notifyArmorAttached() item is null");
            return;
        }
        if (!cdi2.fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_ROBE) && !cdi2.fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_TORSO)) {
            return;
        }
        if (this.rcv.xoa != null) {
            if (!this.rcv.xoa.equals(cdi2.getGUID())) {
                nhv.aav(5, "SFCreatureObject", "notifyArmorAttached() " + String.valueOf(this.rcv));
                nhv.aav(5, "SFCreatureObject", "notifyArmorAttached() " + String.valueOf(cdi2));
            }
            return;
        }
        SFGUID sFGUID = cdi2.getGUID();
        int n = cdi2.getResourceType();
        this.rcv.xoa = sFGUID;
        this.rcv.xob = n;
        if (this.qva) {
            dmi dmi2 = this.rcv.izb();
            this.rcx.put(0, dmi2);
        }
        this.acc(cdi2);
    }

    public final void acc(cdi cdi2) {
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "updateArmorInfo() item is null");
            return;
        }
        if (!this.rcv.xoa.equals(cdi2.getGUID())) {
            nhv.aav(5, "SFCreatureObject", "updateArmorInfo() armorInfo.GUID " + String.valueOf(this.rcv.xoa) + " - itemGUID=" + String.valueOf(cdi2.getGUID()));
            return;
        }
        List list = cdi2.fof();
        if (!list.isEmpty()) {
            for (afm afm2 : list) {
                if (!SFAttributeTypes.aah(afm2)) continue;
                this.rcv.aae((aft)afm2);
            }
            if (this.qva) {
                this.hbl();
            }
        }
    }

    public final void acd(cdi cdi2) {
        assert (this.rcu != null);
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "notifyToolSheathed() Item is null.");
            return;
        }
        if (!this.rcu.jca()) {
            nhv.aav(5, "SFCreatureObject", "notifyToolSheathed() No tool is sheathed.");
            return;
        }
        if (!this.qva) {
            this.hbf().cab(this.rcu.wyn);
        }
        this.rcu.reset();
        this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_TOOL_DETACHED);
        this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
        if (!this.qva) {
            this.hbi();
        }
    }

    public final void ace(cdi cdi2) {
        assert (this.rcu != null);
        assert (!this.rcu.jca());
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "notifyToolUnsheathed() Item is null.");
            return;
        }
        int n = dho.bza(cdi2.getResourceType());
        if (n <= 0) {
            nhv.aav(5, "SFCreatureObject", "notifyToolUnsheathed() WeaponSkillType is invalid for WeaponResourceType='" + cdi2.getResourceName() + "'");
            return;
        }
        this.rcu.ili = cdi2.getGUID();
        this.rcu.gdu = cdi2.getResourceType();
        this.rcu.wyn = n;
        dnl dnl2 = dho.bys(n);
        if (dnl2 != null) {
            this.rcu.xui = dnl2.xrx;
        }
        this.ach(cdi2);
        this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_TOOL_ATTACHED);
        if (!this.qva) {
            this.hbi();
            this.hbf().cac(n);
            SFActiveSkill sFActiveSkill = this.rcs.bzi(n);
            if (sFActiveSkill == null) {
                nhv.aav(5, "SFCreatureObject", "notifyToolUnsheathed() Could not find skill '" + kps.dww(n) + "'");
                return;
            }
        }
    }

    public final void hbh() {
        if (this.qva) {
            this.hbk();
        }
    }

    public final void acf(cdi cdi2) {
        assert (this.rcu != null);
        if (!this.rcu.jca()) {
            nhv.aav(5, "SFCreatureObject", "notifyWeaponSheathed() No weapon is unsheathed.");
            return;
        }
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "notifyWeaponSheathed() Item is null.");
            return;
        }
        if (this.qva) {
            if (this.rcu.xus != null && this.hai() != null) {
                this.hai().aab(this.rcu.xus);
            }
            this.han();
        } else {
            this.hbf().cab(this.rcu.wyn);
            if (this.dph()) {
                ((cuv)this).hfz();
            }
        }
        this.rcu.reset();
        int n = dho.bza(cdi2.getResourceType());
        if (kps.adz(n, SFSkillConstants.way)) {
            this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_WEAPON_SHEATHED);
        } else if (kps.adz(n, SFSkillConstants.wdl)) {
            this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_MAGIC_STAFF_SHEATHED);
        }
        this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
        if (!this.qva) {
            this.hbi();
        }
    }

    public final void acg(cdi cdi2) {
        Object object;
        assert (this.rcu != null);
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "notifyWeaponUnsheathed() Item is null.");
            return;
        }
        if (this.rcu.jca()) {
            if (!this.rcu.ili.equals(cdi2.getGUID())) {
                nhv.aav(5, "SFCreatureObject", "notifyWeaponUnsheathed() " + String.valueOf(this.rcu));
                nhv.aav(5, "SFCreatureObject", "notifyWeaponUnsheathed() " + String.valueOf(cdi2));
                assert (false);
            }
            return;
        }
        SFGUID sFGUID = cdi2.getGUID();
        int n = cdi2.getResourceType();
        int n2 = dho.bza(cdi2.getResourceType());
        if (n2 <= 0) {
            nhv.aav(5, "SFCreatureObject", "notifyWeaponUnsheathed() WeaponSkillType is invalid for WeaponResourceType='" + ResourceTree.dww(n) + "'");
            return;
        }
        this.rcu.ili = cdi2.getGUID();
        this.rcu.gdu = cdi2.getResourceType();
        this.rcu.wyn = n2;
        dnl dnl2 = dho.bys(n2);
        if (dnl2 != null) {
            this.rcu.xui = dnl2.xrx;
        }
        if (this.qva && SFResourceConstants.brl(cdi2.getResourceType())) {
            object = (dex)SFGamelogicInfo.scr().get(cdi2.getResourceName());
            if (object == null) {
                nhv.aav(5, "SFCreatureObject", "notifyWeaponUnsheathed() Could not find weaponpropertyinfo for '" + cdi2.getResourceName() + "'");
                this.rcu.vkq = 0.0f;
                this.rcu.vkr = 0.0f;
                this.rcu.ikd = 2.0f;
            } else {
                this.rcu.vkq = ((dex)object).vkq;
                this.rcu.vkr = ((dex)object).vkr;
                this.rcu.ikd = ((dex)object).ikd + 0.0f;
            }
            if (ddt.txz) {
                this.rcu.vkq = 45.0f;
                this.rcu.vkr = 0.0f;
                this.rcu.ikd = 1.5f;
            }
        }
        this.rcu.xus = this.rcs.bzt(n2);
        if (this.rcu.xus != null) {
            // empty if block
        }
        if (this.qva) {
            object = this.rcu.jbp();
            this.rcw.put(0, object);
        }
        this.ach(cdi2);
        if (kps.adz(n2, SFSkillConstants.way)) {
            this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_WEAPON_UNSHEATHED);
        } else if (kps.adz(n2, SFSkillConstants.wdl)) {
            this.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_MAGIC_STAFF_UNSHEATHED);
        }
        if (this.qva) {
            if (this.rcu.xus != null && this.hai() != null) {
                this.hai().aaa(this.rcu.xus);
            }
        } else {
            this.hbi();
            this.hbf().cac(n2);
        }
    }

    public final void ach(cdi cdi2) {
        assert (this.rcu != null);
        assert (this.rcu.jca());
        if (cdi2 == null) {
            nhv.aav(5, "SFCreatureObject", "updateWeaponInfo() Item is null.");
            return;
        }
        if (!this.rcu.ili.equals(cdi2.getGUID())) {
            nhv.aav(5, "SFCreatureObject", "updateWeaponInfo() WeaponInfo.ItemGUID=" + String.valueOf(this.rcu.ili) + " ItemGUID=" + String.valueOf(cdi2.getGUID()));
            return;
        }
        if (cdi2.acw(624)) {
            this.rcu.xuj = cdi2.adf(624);
        }
        if (cdi2.acw(640)) {
            this.rcu.xuk = cdi2.adf(640) * qww.acq(cdi2);
        }
        if (cdi2.acw(656)) {
            this.rcu.xul = cdi2.adf(656) * qww.acq(cdi2);
        }
        if (cdi2.acw(688)) {
            this.rcu.xum = cdi2.adf(688);
        }
        if (cdi2.acw(1104)) {
            this.rcu.xun = cdi2.cat();
        }
        if (this.qva) {
            cdx cdx2;
            cdi cdi3;
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.rcu.jbr();
            if (SFInventoryConstants$WeaponTypes.isWeaponWithAmmunition(sFInventoryConstants$WeaponTypes) && (cdi3 = (cdx2 = (cdx)this.hag().fgb()).aaj(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION)) != null) {
                this.rcu.xuo = cdi3.adf(5824);
            }
            this.hbk();
        }
    }

    protected void hbi() {
    }

    public final void adi(int n, int n2) {
        if (!SFSkillConstants.bws(n)) {
            return;
        }
        doj doj2 = (doj)this.rcw.get(0);
        if (doj2 == null) {
            nhv.aav(5, "SFCreatureObject", "createWeaponInfoCache() No default weaponinfocache found.");
            assert (false);
            return;
        }
        this.rcw.put(n2, doj2);
    }

    public final doj hbj() {
        return this.bit(0);
    }

    public final doj bit(int n) {
        doj doj2 = (doj)this.rcw.get(n);
        if (doj2 == null) {
            nhv.aav(5, "SFCreatureObject", "getWeaponInfoCache() No weaponinfocache mapped to sessionID " + n);
            return null;
        }
        return doj2;
    }

    public final void adj(int n, int n2) {
        if (!SFSkillConstants.bws(n)) {
            return;
        }
        dmi dmi2 = (dmi)this.rcx.get(0);
        if (dmi2 == null) {
            nhv.aav(5, "SFCreatureObject", "createArmorInfoCache() No default armorInfoCache found.");
            assert (false);
            return;
        }
        this.rcx.put(n2, dmi2);
    }

    public final dmi biu(int n) {
        dmi dmi2 = (dmi)this.rcx.get(n);
        if (dmi2 == null) {
            nhv.aav(5, "SFCreatureObject", "getArmorInfoCache() No Armor Info cache mapped to sessionid " + n);
            return null;
        }
        return dmi2;
    }

    public final void biv(int n) {
        doj doj2 = (doj)this.rcw.remove(n);
        if (doj2 == null) {
            nhv.aav(5, "SFCreatureObject", "removeWeaponInfoCache() No weaponinfocache mapped to sessionID " + n);
            return;
        }
    }

    private void hbk() {
        if (this.rcu.jbz()) {
            return;
        }
        doj doj2 = (doj)this.rcw.get(0);
        if (doj2 == null) {
            nhv.aav(5, "SFCreatureObject", "updateDefaultWeaponInfoCache() No default weaponinfocache found.");
            assert (false);
            return;
        }
        doj2.xuj = this.rcu.xuj;
        doj2.xuk = this.rcu.xuk;
        doj2.xul = this.rcu.xul;
        doj2.xum = this.rcu.xum;
        doj2.xun = this.rcu.xun;
        doj2.xuo = this.rcu.xuo;
        doj2.ResourceTypes = this.rcu.ResourceTypes;
        doj2.xup = this.rcu.xup;
        doj2.xuq = this.rcu.xuq;
    }

    private void hbl() {
        dmi dmi2 = (dmi)this.rcx.get(0);
        if (dmi2 == null) {
            nhv.aav(5, "SFCreatureObject", "updateDefaultArmorInfoCache() no default armor info cache found");
            return;
        }
        dmi2.xoc = this.rcv.xoc;
    }
}

