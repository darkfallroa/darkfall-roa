// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jua
extends gxu
implements bp {
    private Map iEV = kvs.d(SFEnchantmentConstants$EnchantmentSlotTypes.class);
    private Map jQL = kvs.d(SFPaperdollConstants$LayerTypes.class);
    private Map jQM = kvs.cgz();
    private geu jQN = null;
    private fcn cmG = null;
    private int jQO = 1;
    private boolean jQP = false;

    public jua() {
        super(105);
        this.setObjectType(55);
        this.y(this.iEV);
        this.jQN = new geu(this);
    }

    public final Map bUF() {
        return this.jQL;
    }

    public final fcn bUG() {
        return this.cmG;
    }

    public final void b(fcn fcn2) {
        this.cmG = fcn2;
    }

    public final int bUH() {
        return this.jQO;
    }

    public final void FQ(int n2) {
        this.jQO = n2;
    }

    public boolean bUI() {
        return this.jQP;
    }

    public void nn(boolean bl2) {
        this.jQP = bl2;
    }

    public final void a(gan gan2) {
        if (gan2 == null) {
            return;
        }
        if (this.jQL.containsKey((Object)gan2.br)) {
            return;
        }
        this.jQL.put(gan2.br, gan2);
    }

    @Override
    protected void c(kna kna2) {
        jua jua2 = (jua)kna2;
        for (gan gan2 : this.jQL.values()) {
            jua2.a(gan2.baa());
        }
        super.c(kna2);
    }

    @Override
    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7942: {
                this.a((chw)jnu2);
                break;
            }
            case 7943: {
                this.a((bui)jnu2);
                break;
            }
            case 7947: {
                this.a((auv)jnu2);
                break;
            }
            case 7948: {
                this.a((chb)jnu2);
                break;
            }
            case 7973: {
                this.a((dao)jnu2);
                break;
            }
            case 7975: {
                this.a((hdm)jnu2);
                break;
            }
            case 7979: {
                this.a((ips)jnu2);
                break;
            }
            case 7984: {
                this.a((lbn)jnu2);
                break;
            }
            case 7996: {
                this.a((eww)jnu2);
                break;
            }
            case 7997: {
                this.a((fvw)jnu2);
                break;
            }
            default: {
                super.a(jnu2);
            }
        }
    }

    @Override
    protected final void hE() {
        assert (this.fGQ != null);
        assert (this.fGQ.br() > 0);
        super.hE();
        aji aji2 = this.kBf.api();
        this.kBf.reset();
        this.bUJ();
        this.a(aji2, this.kBf.api());
    }

    private void a(aji aji2, aji aji3) {
        assert (aji2 != null);
        assert (aji3 != null);
        if (!aji2.xB()) {
            return;
        }
        List list = aji2.xz();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object;
            aji aji4 = (aji)list.get(i2);
            if (aji4.xA() instanceof cip) {
                if (!(aji4.xA() instanceof ewq)) continue;
                object = this.kBf.aph();
                this.a(aji4, (aji)object);
                continue;
            }
            if (aji4.xA() instanceof buk) {
                object = (buk)aji4.xA();
                this.a((buk)object, aji3, false);
                if (((buk)object).Xa()) {
                    assert (((jyq)object).bVU().xy().xA() instanceof ewq);
                    this.a((buk)object, ((buk)object).WS(), false, false);
                } else if (((buk)object).Xb()) {
                    this.b((buk)object, ((buk)object).WR(), false, false);
                }
                if (!((buk)object).zv()) continue;
                aji aji5 = this.kBf.fp(((jyq)object).getGUID());
                this.a(aji4, aji5);
                continue;
            }
            this.b(aji4.xA(), aji3);
        }
    }

    private void bUJ() {
        for (gan gan2 : this.jQL.values()) {
            kgb[] kgbArray = gan2.hbX;
            int n2 = kgbArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                kgbArray[i2].kqF = null;
            }
        }
    }

    @Override
    protected final void iw(SFGUID sFGUID) {
        super.iw(sFGUID);
        if (this.fGQ instanceof beo) {
            this.jQM.remove(sFGUID);
        }
    }

    private void a(dao dao2) {
        boolean bl2;
        assert (this.Initialized);
        boolean bl3 = true;
        if (dao2.dZf == null) {
            bl3 = false;
        } else if (dao2.dZi == null) {
            bl3 = false;
        } else if (dao2.Mb == null) {
            bl3 = false;
        } else if (!this.lZ(dao2.dZf)) {
            bl3 = false;
        } else if (!this.lZ(dao2.dZi)) {
            bl3 = false;
        } else if (!this.lZ(dao2.Mb)) {
            bl3 = false;
        }
        if (!bl3) {
            this.b(dao2.cC(), 12, false, dao2.ac());
            return;
        }
        aji aji2 = this.kBf.fp(dao2.dZf);
        assert (aji2 != null);
        aji aji3 = this.kBf.fp(dao2.dZi);
        assert (aji3 != null);
        buk buk2 = this.e(dao2.Mb);
        assert (buk2 != null);
        if (!aji2.equals(buk2.bVU().xy())) {
            this.b(dao2.cC(), 12, false, dao2.ac());
            return;
        }
        if (buk2.Xc() && (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD || buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) && !this.I(buk2)) {
            this.b(dao2.cC(), 12, false, dao2.ac());
            return;
        }
        boolean bl4 = aji3.xA() instanceof ewq;
        boolean bl5 = aji2.xA() instanceof ewq;
        assert (!bl4 || bl4 != bl5);
        boolean bl6 = aji3.xA() instanceof lnh;
        boolean bl7 = aji2.xA() instanceof lnh;
        assert (!bl6 || bl6 != bl7);
        boolean bl8 = aji3.xA() instanceof lbi;
        boolean bl9 = aji2.xA() instanceof lbi;
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        if (aji2.xA() instanceof lbi) {
            sFGUID2 = this.iv(buk2.getGUID());
        } else if (aji3.xA() instanceof lbi) {
            sFGUID = (bl5 || bl7) && buk2.aek() != null ? this.a(buk2, buk2.aek()) : this.C(buk2);
        }
        aji2.e(buk2.bVU());
        if (bl4 || bl6) {
            if (!(bl5 || bl7 || bl9)) {
                assert (aji2.xA().aJS());
                buk2.ez(aji2.xA().getGUID());
            }
        } else if (!bl8) {
            buk2.ez(null);
        }
        aji3.b(buk2.bVU());
        if (gsr.xp(this.rY())) {
            this.c(buk2.getGUID(), buk2.rL(), buk2.aek());
        }
        boolean bl10 = true;
        if (bl5) {
            bl2 = this.b(buk2, false, false);
            if (!bl2) {
                // empty if block
            }
            bl10 = bl2;
        } else if (bl7) {
            bl2 = this.c(buk2, false, true);
            if (!bl2) {
                // empty if block
            }
            bl10 = bl2;
        }
        if (!bl10) {
            if (sFGUID != null) {
                this.iv(buk2.getGUID());
            } else if (sFGUID2 != null) {
                this.a(buk2, sFGUID2);
            }
            this.b(dao2.cC(), 12, bl10, dao2.ac());
            return;
        }
        if (bl4) {
            bl2 = this.a(buk2, dao2.GU, false, false);
            if (!bl2) {
                if (bl7) {
                    this.B(buk2);
                } else {
                    this.b(buk2, aji2);
                }
            }
            bl10 = bl2;
        } else if (bl6) {
            bl2 = this.b(buk2, dao2.GU, false, false);
            if (!bl2) {
                boolean bl11;
                this.b(buk2, aji2);
                if (bl5 && !(bl11 = this.a(buk2, buk2.WS(), false, false))) {
                    this.B(buk2);
                }
            }
            bl10 = bl2;
        }
        if (!bl10) {
            if (sFGUID != null) {
                this.iv(buk2.getGUID());
            } else if (sFGUID2 != null) {
                this.a(buk2, sFGUID2);
            }
        }
        this.b(dao2.cC(), 12, bl10, dao2.ac());
    }

    public final boolean bUK() {
        for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
            boolean bl2 = this.e(sFPaperdollConstants$LayerTypes);
            if (bl2) continue;
            dkh.c(5, "SFInventoryPlayerServer", "detachAllApparels() Could not detach item in layer " + (Object)((Object)sFPaperdollConstants$LayerTypes));
            return false;
        }
        return true;
    }

    private void a(chw chw2) {
        assert (this.Initialized);
        if (chw2.Mb == null) {
            dkh.c(5, "SFInventoryPlayerServer", "handleAttachItemMessage() ItemGUID is null.");
            return;
        }
        boolean bl2 = true;
        buk buk2 = this.e(chw2.Mb);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryPlayerServer", "handleAttachItemMessage() Item " + chw2.Mb + " was not found.");
            bl2 = false;
        } else if (!this.kBg.ix(chw2.Mb)) {
            dkh.c(5, "SFInventoryPlayerServer", "handleAttachItemMessage() Item " + chw2.Mb + " can't be locked.");
            bl2 = false;
        } else if (buk2.Xa()) {
            dkh.c(5, "SFInventoryPlayerServer", "handleAttachItemMessage() Item " + chw2.Mb + " is already attached.");
            bl2 = false;
        } else {
            SFGUID sFGUID = buk2.rL();
            jyq jyq2 = this.fo(sFGUID);
            if (jyq2 == null) {
                dkh.c(5, "SFInventoryPlayerServer", "handleAttachItemMessage() ContainerItem " + sFGUID + " was not found.");
                bl2 = false;
            } else if (!this.kBg.ix(sFGUID)) {
                dkh.c(5, "SFInventoryPlayerServer", "handleAttachItemMessage() ContainerItem " + sFGUID + " can't be locked.");
                bl2 = false;
            }
        }
        if (!bl2) {
            this.b(chw2.cC(), 3, false, chw2.bu);
            return;
        }
        boolean bl3 = this.a(buk2, chw2.cRt, true, false);
        this.b(chw2.cC(), 3, bl3, chw2.bu);
    }

    private void a(bui bui2) {
        assert (this.Initialized);
        if (bui2.Mb == null) {
            return;
        }
        boolean bl2 = true;
        buk buk2 = this.e(bui2.Mb);
        if (buk2 == null) {
            bl2 = false;
        } else if (!this.kBg.ix(bui2.Mb)) {
            bl2 = false;
        } else if (!buk2.Xa()) {
            bl2 = false;
        }
        if (!bl2) {
            this.b(bui2.cC(), 4, false, bui2.ac());
            return;
        }
        boolean bl3 = this.b(buk2, true, false);
        this.b(bui2.cC(), 4, bl3, bui2.ac());
    }

    @Override
    protected final boolean a(buk buk2, int n2, boolean bl2, boolean bl3) {
        boolean bl4;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        if (this.jQP && ResourceTree.isDescendant(buk2.br(), lft.kZT)) {
            return false;
        }
        kgb kgb2 = null;
        boolean bl5 = false;
        if (n2 >= 0) {
            kgb2 = this.b(buk2.zr(), n2);
            if (kgb2 == null) {
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerSlotNode was not found. ResourceTree.xml might be misconfigured.");
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerName='" + buk2.WZ() + "' LayerSlotNumber=" + n2);
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() " + buk2);
                return false;
            }
            if (kgb2.kqF != null) {
                if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && kgb2.kqF.Xc()) {
                    SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(buk2.br());
                    if (sFInventoryConstants$WeaponTypes == null) {
                        dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + buk2.getGUID() + " is null.");
                        return false;
                    }
                    bl5 = true;
                }
                if (!(bl4 = this.b(kgb2.kqF, true, bl3))) {
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + kgb2.kqF.getGUID());
                    return false;
                }
            }
        } else {
            kgb2 = this.f(buk2.zr());
            if (kgb2 == null) {
                kgb2 = this.b(buk2.zr(), 0);
                if (kgb2 == null) {
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerSlotNode was not found. ResourceTree.xml might be misconfigured.");
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerName='" + buk2.WZ() + "' LayerSlotNumber=" + 0);
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() " + buk2);
                    return false;
                }
                if (kgb2.kqF != null) {
                    if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && kgb2.kqF.Xc()) {
                        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(buk2.br());
                        if (sFInventoryConstants$WeaponTypes == null) {
                            dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + buk2.getGUID() + " is null.");
                            return false;
                        }
                        bl5 = true;
                    }
                    if (!(bl4 = this.b(kgb2.kqF, true, bl3))) {
                        dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + kgb2.kqF.getGUID());
                        return false;
                    }
                }
            }
        }
        if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD) {
            kgb kgb3 = this.b(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
            if (kgb3 == null) {
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON) + "'");
                return false;
            }
            if (kgb3.kqF != null) {
                boolean bl6;
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(kgb3.kqF.br());
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + kgb3.kqF.getGUID() + " is null.");
                    return false;
                }
                if (!(SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes) && sFInventoryConstants$WeaponTypes != SFInventoryConstants$WeaponTypes.TOOL || (bl6 = this.b(kgb3.kqF, true, bl3)))) {
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + kgb3.kqF.getGUID());
                    return false;
                }
            }
        } else if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(buk2.br());
            if (sFInventoryConstants$WeaponTypes == null) {
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + buk2.getGUID() + " is null.");
                return false;
            }
            if (!SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes) || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.TOOL) {
                boolean bl7;
                kgb kgb4 = this.b(SFPaperdollConstants$LayerTypes.LAYER_SHIELD, 0);
                if (kgb4 == null) {
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_SHIELD) + "'");
                    return false;
                }
                if (kgb4.kqF != null && !(bl7 = this.b(kgb4.kqF, true, bl3))) {
                    dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + kgb4.kqF.getGUID());
                    return false;
                }
            }
        } else if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_ROBE) {
            bl4 = this.bUL();
            if (!bl4) {
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() All armor could not be detached.");
                return false;
            }
        } else if (SFPaperdollConstants$LayerTypes.isArmorLayer(buk2.zr()) && ResourceTree.isDescendant(buk2.br(), lft.kZU)) {
            boolean bl8;
            kgb kgb5 = this.b(SFPaperdollConstants$LayerTypes.LAYER_ROBE, 0);
            if (kgb5 == null) {
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_ROBE) + "'");
                return false;
            }
            if (kgb5.kqF != null && !(bl8 = this.b(kgb5.kqF, true, bl3))) {
                dkh.c(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + kgb5.kqF.getGUID());
                return false;
            }
        }
        kgb2.kqF = buk2;
        buk2.jq(kgb2.cRt);
        if (bl2) {
            this.b(buk2, this.kBf.apg().bVU());
        }
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 66;
            czm2.Mb = buk2.getGUID();
            czm2.cRt = buk2.WS();
            this.MessageDelegator.d(czm2);
        }
        this.f(buk2, bl3);
        if (bl5) {
            this.h(buk2, true);
        }
        return true;
    }

    @Override
    protected boolean b(buk buk2, boolean bl2, boolean bl3) {
        Object object;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        if (!buk2.Xa()) {
            dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() Trying to detach an item that is not attached in inventory " + this.GUID);
            dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() " + buk2);
            dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() " + buk2.bVU().xy());
            this.kBf.BL();
            return false;
        }
        boolean bl4 = false;
        if (buk2.Xc()) {
            bl4 = true;
            boolean bl5 = this.a(buk2, true, true, bl3);
            if (!bl5) {
                dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() Failed to sheathe item " + buk2.getGUID() + " before detaching it.");
                return false;
            }
        }
        if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) {
            kgb kgb2 = this.b(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
            if (kgb2 == null) {
                dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON) + "'");
                return false;
            }
            if (kgb2.kqF != null) {
                boolean bl6;
                object = SFInventoryConstants$WeaponTypes.getWeaponType(kgb2.kqF.br());
                if (object == null) {
                    dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() WeaponType of item " + kgb2.kqF.getGUID() + " is null.");
                    return false;
                }
                if (object == SFInventoryConstants$WeaponTypes.BOW && kgb2.kqF.Xc() && !(bl6 = this.a(kgb2.kqF, true, false, bl3))) {
                    dkh.c(5, "SFInventoryPlayerServer", "detachInventoryItem() Could not sheathe item " + kgb2.kqF.getGUID());
                    return false;
                }
            }
        }
        kgb kgb3 = this.b(buk2.zr(), buk2.WS());
        kgb3.kqF = null;
        if (bl2) {
            this.A(buk2);
        }
        if (gsr.xp(this.rY())) {
            object = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            ((czm)object).aGI = 130;
            ((czm)object).Mb = buk2.getGUID();
            this.MessageDelegator.d((SFMessageBase)object);
        }
        buk2.Xe();
        this.g(buk2, bl4);
        return true;
    }

    private void f(buk buk2, boolean bl2) {
        int n2 = buk2.br();
        if (ResourceTree.isDescendant(n2, lft.kZw)) {
            if (ctf.m(buk2.br(), true)) {
                this.cmG.p(buk2);
            }
            this.a(buk2, false, false, bl2);
        } else if (ResourceTree.isDescendant(n2, lft.laG)) {
            if (ctf.m(buk2.br(), true)) {
                this.cmG.a(buk2, false);
            }
            if (lft.Jf(n2)) {
                this.jQN.u(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.kZT)) {
            if (SFPaperdollConstants$LayerTypes.containsVisuallyAttachedApparels(buk2.zr())) {
                this.cmG.a(buk2, true);
            }
            if (lft.Jf(n2)) {
                this.jQN.u(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.lcr)) {
            if (ctf.m(buk2.br(), true)) {
                this.cmG.p(buk2);
            }
            this.a(buk2, false, false, bl2);
        }
        if (lft.Jh(n2)) {
            this.kBf.apk();
        }
    }

    private void g(buk buk2, boolean bl2) {
        int n2 = buk2.br();
        if (ResourceTree.isDescendant(n2, lft.kZw)) {
            if (bl2) {
                if (ctf.m(buk2.br(), false)) {
                    this.cmG.q(buk2);
                }
            } else if (ctf.m(buk2.br(), true)) {
                this.cmG.q(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.laG)) {
            assert (!bl2);
            if (ctf.m(buk2.br(), true)) {
                this.cmG.o(buk2);
            }
            if (lft.Jf(n2)) {
                this.jQN.o(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.kZT)) {
            if (SFPaperdollConstants$LayerTypes.containsVisuallyAttachedApparels(buk2.zr())) {
                this.cmG.o(buk2);
            }
            if (lft.Jf(n2)) {
                this.jQN.o(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.lcr)) {
            if (bl2) {
                if (ctf.m(buk2.br(), false)) {
                    this.cmG.q(buk2);
                }
            } else if (ctf.m(buk2.br(), true)) {
                this.cmG.q(buk2);
            }
        }
        if (lft.Jh(n2)) {
            this.kBf.apk();
        }
    }

    private boolean bUL() {
        int n2 = SFPaperdollConstants$LayerTypes.ArmorLayerTypes.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            boolean bl2 = this.d(SFPaperdollConstants$LayerTypes.ArmorLayerTypes[i2]);
            if (bl2) continue;
            return false;
        }
        return true;
    }

    private boolean d(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        kgb kgb2 = this.b(sFPaperdollConstants$LayerTypes, 0);
        if (kgb2 == null) {
            return false;
        }
        if (kgb2.kqF == null) {
            return true;
        }
        if (ResourceTree.isDescendant(kgb2.kqF.br(), lft.lah)) {
            return true;
        }
        boolean bl2 = this.b(kgb2.kqF, true, false);
        if (!bl2) {
            // empty if block
        }
        return bl2;
    }

    private boolean e(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        kgb kgb2 = this.b(sFPaperdollConstants$LayerTypes, 0);
        if (kgb2 == null) {
            dkh.c(5, "SFInventoryPlayerServer", "detachItemInLayer() Could not find the layerslotnode for layer " + (Object)((Object)sFPaperdollConstants$LayerTypes));
            return false;
        }
        if (kgb2.kqF == null) {
            return true;
        }
        boolean bl2 = this.b(kgb2.kqF, true, false);
        if (!bl2) {
            dkh.c(5, "SFInventoryPlayerServer", "detachItemInLayer() Could not detach item " + kgb2.kqF);
        }
        return bl2;
    }

    private kgb f(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (sFPaperdollConstants$LayerTypes != null);
        gan gan2 = (gan)this.jQL.get((Object)sFPaperdollConstants$LayerTypes);
        if (gan2 == null) {
            return null;
        }
        kgb kgb2 = gan2.bab();
        if (kgb2 != null) {
            return kgb2;
        }
        return null;
    }

    private kgb b(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n2) {
        assert (sFPaperdollConstants$LayerTypes != null);
        assert (n2 >= 0);
        gan gan2 = (gan)this.jQL.get((Object)sFPaperdollConstants$LayerTypes);
        if (gan2 == null) {
            return null;
        }
        kgb kgb2 = gan2.uZ(n2);
        if (kgb2 == null) {
            return null;
        }
        return kgb2;
    }

    public final buk c(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        kgb kgb2;
        assert (this.Initialized);
        assert (sFPaperdollConstants$LayerTypes != null);
        gan gan2 = (gan)this.jQL.get((Object)sFPaperdollConstants$LayerTypes);
        if (gan2 == null) {
            dkh.c(5, "SFInventoryPlayerServer", "getInventoryItemInLayer() Layer '" + (Object)((Object)sFPaperdollConstants$LayerTypes) + "' was not found.");
            return null;
        }
        int n2 = 0;
        if (gan2.hbX.length > 1) {
            n2 = (int)(lbh.ckg().nextFloat() * (float)gan2.hbX.length);
        }
        if ((kgb2 = gan2.uZ(n2)) == null) {
            dkh.c(5, "SFInventoryPlayerServer", "getInventoryItemInLayer() LayerSlot " + n2 + " was not found in layer '" + (Object)((Object)sFPaperdollConstants$LayerTypes) + "'");
            return null;
        }
        return kgb2.kqF;
    }

    public final void bUM() {
        buk buk2 = this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (buk2 == null) {
            return;
        }
        if (buk2.Xc()) {
            this.a(buk2, true, false, false);
        }
    }

    private void a(auv auv2) {
        assert (this.Initialized);
        boolean bl2 = true;
        buk buk2 = this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (buk2 == null) {
            bl2 = false;
        } else if (this.kBg.iz(buk2.getGUID())) {
            bl2 = false;
        } else if (buk2.WU()) {
            bl2 = false;
        } else if (buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            bl2 = false;
        }
        if (!bl2) {
            this.b(auv2.cC(), 5, false, auv2.ac());
            return;
        }
        boolean bl3 = this.a(buk2, true, false, false);
        this.b(auv2.cC(), 5, bl3, auv2.ac());
    }

    private void a(chb chb2) {
        assert (this.Initialized);
        boolean bl2 = true;
        buk buk2 = this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (buk2 == null) {
            bl2 = false;
        } else if (this.kBg.iz(buk2.getGUID())) {
            bl2 = false;
        } else if (buk2.Xc()) {
            bl2 = false;
        } else if (buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            bl2 = false;
        }
        if (!bl2) {
            this.b(chb2.cC(), 6, false, chb2.ac());
            return;
        }
        boolean bl3 = this.h(buk2, true);
        this.b(chb2.cC(), 6, bl3, chb2.ac());
    }

    private boolean a(buk buk2, boolean bl2, boolean bl3, boolean bl4) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xa());
        if (bl2) assert (buk2.Xc());
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(buk2.br());
        if (sFInventoryConstants$WeaponTypes == null) {
            return false;
        }
        if (!bl4 && !((drx)this.fGQ).atU().bWN()) {
            return false;
        }
        buk2.dG(true);
        this.d(buk2, bl2, !bl3);
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 258;
            czm2.Mb = buk2.getGUID();
            czm2.cRu = buk2.WU();
            this.MessageDelegator.d(czm2);
        }
        return true;
    }

    private boolean h(buk buk2, boolean bl2) {
        int n2;
        int n3;
        drx drx2;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xa());
        if (bl2) assert (buk2.WU());
        if (ResourceTree.isDescendant(buk2.br(), lft.kZx) && !(drx2 = (drx)this.fGQ).oG(n3 = lji.a(n2 = lji.Ln(buk2.br()), SFSkillConstants$RelationTypes.DEFAULT_WEAPON_SKILL))) {
            String string = arc.eY(n3);
            dkh.c(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() InventoryOwner doesn't have skill '" + string + "'");
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MISSING_WEAPON_SKILL, new lns(string));
            return false;
        }
        if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(buk2.br());
            if (sFInventoryConstants$WeaponTypes == null) {
                dkh.c(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() WeaponType of item " + buk2.getGUID() + "' is null.");
                return false;
            }
            if (((drx)this.fGQ).iH().LI().bXY() && !SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                dkh.c(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() Only some single handed weapons can be unsheathed while mounted.");
                return false;
            }
            if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.BOW) {
                kgb kgb2 = this.b(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION, 0);
                if (kgb2 == null) {
                    dkh.c(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) + "'");
                    return false;
                }
                if (kgb2.kqF == null) {
                    return false;
                }
            }
        }
        buk2.dG(false);
        this.J(buk2);
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 514;
            czm2.Mb = buk2.getGUID();
            czm2.cRu = buk2.WU();
            this.MessageDelegator.d(czm2);
        }
        return true;
    }

    private boolean I(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON || buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
        kgb kgb2 = this.b(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
        if (kgb2 == null) {
            return false;
        }
        if (kgb2.kqF == null) {
            return true;
        }
        if (kgb2.kqF.WU()) {
            return true;
        }
        return ((drx)this.fGQ).atU().bWN();
    }

    private void d(buk buk2, boolean bl2, boolean bl3) {
        drx drx2 = (drx)this.fGQ;
        int n2 = buk2.br();
        if (ResourceTree.isDescendant(n2, lft.kZw)) {
            if (!bl2) {
                return;
            }
            drx2.j(buk2);
            if (ctf.m(buk2.br(), false)) {
                this.cmG.j(buk2);
            }
            if (lft.Jf(buk2.br())) {
                this.jQN.v(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.lcr)) {
            if (!bl2) {
                return;
            }
            drx2.h(buk2);
            if (ctf.m(buk2.br(), false)) {
                this.cmG.j(buk2);
            }
        }
    }

    private void J(buk buk2) {
        drx drx2 = (drx)this.fGQ;
        int n2 = buk2.br();
        if (ResourceTree.isDescendant(n2, lft.kZw)) {
            drx2.k(buk2);
            if (ctf.m(buk2.br(), false)) {
                this.cmG.k(buk2);
            }
            if (lft.Jf(buk2.br())) {
                this.jQN.w(buk2);
            }
        } else if (ResourceTree.isDescendant(n2, lft.lcr)) {
            drx2.i(buk2);
            if (ctf.m(buk2.br(), false)) {
                this.cmG.k(buk2);
            }
        }
    }

    @Override
    public final dix a(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return null;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            return null;
        }
        return dix2;
    }

    @Override
    protected final boolean b(buk buk2, int n2, boolean bl2, boolean bl3) {
        boolean bl4;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n2);
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return false;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            return false;
        }
        if (dix2.esB != null && !(bl4 = this.c(dix2.esB, true, bl3))) {
            return false;
        }
        dix2.esB = buk2;
        buk2.jp(dix2.esz.sa.ordinal());
        if (bl2) {
            this.b(buk2, this.kBf.ape().bVU());
        }
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 1026;
            czm2.Mb = buk2.getGUID();
            czm2.cRs = buk2.WR();
            this.MessageDelegator.d(czm2);
        }
        return true;
    }

    @Override
    protected final boolean c(buk buk2, boolean bl2, boolean bl3) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xb()) : buk2;
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(buk2.WR());
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return false;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            return false;
        }
        if (dix2.esB == null) {
            return false;
        }
        if (!dix2.esB.getGUID().equals(buk2.getGUID())) {
            return false;
        }
        if (!bl3) {
            if (((drx)this.fGQ).atU().Gq(arc.aSM)) {
                return false;
            }
            if (this.kBg.iz(buk2.getGUID())) {
                return false;
            }
        }
        dix2.esB = null;
        buk2.Xd();
        if (bl2) {
            this.A(buk2);
        }
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 2050;
            czm2.Mb = buk2.getGUID();
            this.MessageDelegator.d(czm2);
        }
        if (sFEnchantmentConstants$EnchantmentSlotTypes == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            this.blx();
        }
        return true;
    }

    private boolean i(buk buk2, int n2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xa() || buk2.Xb());
        if (buk2.Xa()) {
            czm czm2;
            if (buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_RINGS) {
                return false;
            }
            kgb kgb2 = this.b(buk2.zr(), buk2.WS());
            if (kgb2 == null) {
                return false;
            }
            kgb kgb3 = this.b(buk2.zr(), n2);
            if (kgb3 == null) {
                return false;
            }
            buk buk3 = null;
            if (kgb3.kqF != null) {
                if (this.kBg.iz(kgb3.kqF.getGUID())) {
                    dkh.c(5, "SFInventoryPlayerServer", "changeSlotForItem() Item to be replaced is locked.");
                    dkh.c(5, "SFInventoryPlayerServer", "changeSlotForItem() " + kgb3.kqF);
                    return false;
                }
                buk3 = kgb3.kqF;
            }
            kgb2.kqF = null;
            kgb3.kqF = buk2;
            buk2.jq(kgb3.cRt);
            if (gsr.xp(this.rY())) {
                czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
                czm2.aGI = 4098;
                czm2.Mb = buk2.getGUID();
                czm2.cRt = buk2.WS();
                this.MessageDelegator.d(czm2);
            }
            if (buk3 != null) {
                kgb2.kqF = buk3;
                buk3.jq(kgb2.cRt);
                if (gsr.xp(this.rY())) {
                    czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
                    czm2.aGI = 4098;
                    czm2.Mb = buk3.getGUID();
                    czm2.cRt = buk3.WS();
                    this.MessageDelegator.d(czm2);
                }
            }
        } else {
            czm czm3;
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n2);
            if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
                return false;
            }
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes2 = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(buk2.WR());
            dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes2);
            if (dix2 == null) {
                return false;
            }
            dix dix3 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
            if (dix3 == null) {
                return false;
            }
            buk buk4 = null;
            if (dix3.esB != null) {
                if (this.kBg.iz(dix3.esB.getGUID())) {
                    dkh.c(5, "SFInventoryPlayerServer", "changeSlotForItem() Item to be replaced is locked.");
                    dkh.c(5, "SFInventoryPlayerServer", "changeSlotForItem() " + dix3.esB);
                    return false;
                }
                buk4 = dix3.esB;
            }
            dix2.esB = null;
            dix3.esB = buk2;
            buk2.jp(dix3.esz.sa.ordinal());
            if (gsr.xp(this.rY())) {
                czm3 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
                czm3.aGI = 4098;
                czm3.Mb = buk2.getGUID();
                czm3.cRs = buk2.WR();
                this.MessageDelegator.d(czm3);
            }
            if (buk4 != null) {
                dix2.esB = buk4;
                buk4.jp(dix2.esz.sa.ordinal());
                if (gsr.xp(this.rY())) {
                    czm3 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
                    czm3.aGI = 4098;
                    czm3.Mb = buk4.getGUID();
                    czm3.cRs = buk4.WR();
                    this.MessageDelegator.d(czm3);
                }
            }
        }
        return true;
    }

    private void a(lbn lbn2) {
        assert (this.Initialized);
        if (lbn2.Mb == null) {
            return;
        }
        if (lbn2.ahZ == null) {
            dkh.c(5, "SFInventoryPlayerServer", "handleChangeSlotMessage() ItemLockID is null.");
            return;
        }
        if (lbn2.GU < 0) {
            return;
        }
        boolean bl2 = true;
        buk buk2 = this.e(lbn2.Mb);
        if (buk2 == null) {
            bl2 = false;
        } else if (!buk2.Xa() && !buk2.Xb()) {
            bl2 = false;
        } else if (!this.kBg.b(buk2.getGUID(), lbn2.ahZ)) {
            dkh.c(5, "SFInventoryPlayerServer", "handleChangeSlotMessage() ItemLock " + lbn2.ahZ + " is invalid for item " + buk2.getGUID());
            bl2 = false;
        }
        if (!bl2) {
            this.b(lbn2.cC(), 13, false, lbn2.ac());
            return;
        }
        boolean bl3 = this.i(buk2, lbn2.GU);
        this.b(lbn2.cC(), 13, bl3, lbn2.ac());
    }

    private void a(hdm hdm2) {
        assert (this.Initialized);
        switch (hdm2.FO) {
            case 1: {
                if (hdm2.cQd == null) {
                    return;
                }
                boolean bl2 = this.cmG.b(hdm2.cQd);
                this.b(hdm2.cC(), 14, bl2, hdm2.ac());
                break;
            }
            case 2: {
                if (hdm2.cQd == null) {
                    return;
                }
                boolean bl3 = this.cmG.c(hdm2.cQd);
                this.b(hdm2.cC(), 14, bl3, hdm2.ac());
                break;
            }
            case 3: {
                if (hdm2.Color == null) {
                    return;
                }
                this.cmG.K(hdm2.Color);
                this.b(hdm2.cC(), 14, true, hdm2.ac());
                break;
            }
            case 4: {
                if (hdm2.Color == null) {
                    return;
                }
                this.cmG.L(hdm2.Color);
                this.b(hdm2.cC(), 14, true, hdm2.ac());
                break;
            }
            default: {
                return;
            }
        }
    }

    public final void ls(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.kBf.fn(sFGUID)) {
            return;
        }
        lbi lbi2 = new lbi();
        lbi2.setGUID(sFGUID);
        aji aji2 = new aji();
        aji2.a(lbi2);
        lbi2.l(aji2);
        this.kBf.b(aji2, this.kBf.api());
        if (gsr.xp(this.rY())) {
            apf apf2 = (apf)this.MessageDelegator.a(12037, this.GUID, bvd.cVY);
            apf2.aGI = 1;
            apf2.Mb = sFGUID;
            this.MessageDelegator.d(apf2);
        }
    }

    public final void lt(SFGUID sFGUID) {
        Object object;
        assert (sFGUID != null);
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            return;
        }
        if (aji2.xB()) {
            object = aji2.xC();
            int n2 = object.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aji aji3;
                aji aji4 = (aji)object.get(i2);
                buk buk2 = (buk)aji4.xA();
                SFGUID sFGUID2 = this.iv(buk2.getGUID());
                if (sFGUID2 == null) {
                    sFGUID2 = this.kBf.api().xA().getGUID();
                }
                if ((aji3 = this.kBf.fp(sFGUID2)) == null) {
                    this.b(buk2, this.kBf.api());
                    continue;
                }
                if (aji3.xA() instanceof cip) {
                    this.A(buk2);
                    continue;
                }
                this.b(buk2, aji3);
            }
        }
        this.kBf.c(aji2, aji2.xy());
        if (gsr.xp(this.rY())) {
            object = (apf)this.MessageDelegator.a(12037, this.GUID, bvd.cVY);
            ((apf)object).aGI = 2;
            ((apf)object).Mb = sFGUID;
            this.MessageDelegator.d((SFMessageBase)object);
        }
    }

    public final void iN(float f2) {
        Object object;
        assert (f2 < 0.0f);
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.chooseRandomArmorLayer(this.jQL);
        if (sFPaperdollConstants$LayerTypes != null) {
            object = this.c(sFPaperdollConstants$LayerTypes);
            if (object == null) {
                return;
            }
            float f3 = -f2 / 77.0f + 0.05f;
            f3 = izc.r(f3, 0.025f, 0.5f);
            this.a((buk)object, f3, null);
        }
        if ((object = SFPaperdollConstants$LayerTypes.chooseRandomNonArmorLayer(this.jQL)) != null) {
            buk buk2 = this.c((SFPaperdollConstants$LayerTypes)((Object)object));
            if (buk2 == null) {
                return;
            }
            float f4 = -f2 / 55.0f + 0.05f;
            f4 = izc.r(f4, 0.025f, 0.5f);
            this.a(buk2, f4, null);
        }
    }

    public final boolean a(SFGUID sFGUID, fgx fgx2) {
        assert (sFGUID != null);
        assert (fgx2 != null);
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryPlayerServer", "consumeItemDurability() Could not find item " + sFGUID);
            return false;
        }
        if (lft.Km(buk2.br())) {
            return false;
        }
        float f2 = lbh.ckg().nextFloat() * 0.1f + 0.05f;
        f2 = izc.r(f2, 0.025f, 0.5f);
        return this.a(buk2, f2, fgx2);
    }

    @Override
    public final buk ax() {
        return this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
    }

    public final void bUN() {
        assert (this.Initialized);
        this.cmG.aMV();
    }

    public final void no(boolean bl2) {
        assert (this.Initialized);
        if (bl2) {
            this.bUP();
        }
    }

    public final void bUO() {
        assert (this.Initialized);
        buk buk2 = this.c(SFPaperdollConstants$LayerTypes.LAYER_HELMET);
        if (buk2 != null) {
            this.b(buk2, true, false);
        }
        this.cmG.aMW();
    }

    public final void w(int n2, float f2) {
        assert (n2 > 0);
        assert (f2 > 0.0f);
        for (aji aji2 : this.kBf.aoX().values()) {
            buk buk2 = (buk)aji2.xA();
            if (!ResourceTree.isDescendant(buk2.br(), n2)) continue;
            float f3 = buk2.q(1232);
            cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, buk2.getGUID());
            cds2.cpc = 2;
            cds2.AttributeType = 1232;
            cds2.dzS = f2;
            this.MessageDelegator.w(cds2);
        }
    }

    @Override
    protected final void a(buk buk2, SFGUID sFGUID, int n2, bee bee2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (bee2 != null);
        super.a(buk2, sFGUID, n2, bee2);
        bee2 = (bee)buk2.js(bee2.getType());
        assert (bee2 != null);
        if (ResourceTree.isDescendant(buk2.br(), lft.kZw)) {
            if (buk2.Xc()) {
                this.jQN.a(buk2, bee2);
            }
        } else if (buk2.Xa()) {
            this.jQN.a(buk2, bee2);
        }
    }

    private boolean a(buk buk2, float f2, fgx fgx2) {
        Object object;
        assert (buk2 != null);
        assert (f2 <= 0.5f);
        assert (f2 >= 0.025f);
        if (!lft.Jg(buk2.br())) {
            dkh.c(5, "SFInventoryPlayerServer", "consumeDurabilityFromItem() Item doesn't contain durability.");
            dkh.c(5, "SFInventoryPlayerServer", "consumeDurabilityFromItem() " + buk2);
            dkh.c(5, "SFInventoryPlayerServer", "consumeDurabilityFromItem() " + fgx2);
            return false;
        }
        float f3 = buk2.q(1232);
        if (this.fGQ instanceof beo) {
            Object object2;
            object = (beo)this.fGQ;
            if (((drx)object).aty().oG(arc.aTn)) {
                object2 = ((drx)object).aty().jm(arc.aTn);
                if (object2 != null) {
                    float f4 = ((kor)object2).cdy() * 0.25f;
                    f2 *= 1.0f - f4;
                    f2 = izc.r(f2, 0.025f, 0.5f);
                } else assert (false);
            }
            if ((object2 = (eds)this.jQM.get(buk2.getGUID())) == null) {
                object2 = new eds(buk2.getGUID());
                this.jQM.put(((eds)object2).Mb, object2);
            }
            if (Math.abs(((eds)object2).fgd - f3) >= 1.0f) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_DURABILITY_CONSUMED, new lns(buk2.getDisplayName()));
                ((eds)object2).fgd = f3;
            }
        }
        if (f3 - f2 <= 0.0f) {
            if (this.fGQ instanceof beo) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_BROKEN_ITEM_REMOVED, new lns(buk2.getDisplayName()));
            }
            if (fgx2 != null) {
                fgx2.col();
            }
            this.y(buk2);
            return true;
        }
        object = (cds)this.MessageDelegator.a(10755, this.GUID, buk2.getGUID());
        ((cds)object).cpc = 1;
        ((cds)object).AttributeType = 1232;
        ((cds)object).dzS = -f2;
        this.MessageDelegator.w((SFMessageBase)object);
        return false;
    }

    private void bUP() {
        for (aji aji2 : this.kBf.aoX().values()) {
            buk buk2;
            if (!(aji2.xA() instanceof buk) || this.kBg.q((buk2 = (buk)aji2.xA()).getGUID(), false)) continue;
            if (buk2.Xa()) {
                this.b(buk2, true, false);
                continue;
            }
            if (!buk2.Xb()) continue;
            this.c(buk2, true, false);
        }
    }

    private void a(ips ips2) {
        buk buk2;
        int n2;
        assert (this.Initialized);
        boolean bl2 = true;
        float f2 = ips2.jdh;
        gkw[] gkwArray = ips2.lv;
        buk[] bukArray = new buk[gkwArray.length];
        if (f2 <= 0.0f) {
            bl2 = false;
        } else if (gkwArray == null || gkwArray.length == 0) {
            bl2 = false;
        } else {
            n2 = gkwArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                buk buk3 = this.e(gkwArray[i2].GUID);
                if (buk3 == null) {
                    bl2 = false;
                    continue;
                }
                if (buk3.eo() < gkwArray[i2].jW) {
                    bl2 = false;
                    continue;
                }
                if (!this.kBg.ix(buk3.getGUID())) {
                    bl2 = false;
                    continue;
                }
                bukArray[i2] = buk3;
            }
        }
        if (!bl2) {
            this.a(ips2, false, 0.0f);
            return;
        }
        float f3 = 0.0f;
        int n3 = gkwArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            buk buk4 = bukArray[n2];
            float f4 = this.kBf.a(buk4, gkwArray[n2].jW, f2, true);
            if (f4 <= 0.0f) continue;
            f3 += f4;
            if (gkwArray[n2].jW == buk4.eo()) {
                this.b(buk4, true);
                continue;
            }
            this.c(buk4, gkwArray[n2].jW);
        }
        if (f3 < 0.0f) {
            f3 = 2.14748365E9f;
        }
        if ((buk2 = this.kBh.sL(lft.las)) == null) {
            ft ft2 = new ft();
            ft2.ResourceType = lft.las;
            ft2.jW = (int)f3;
            ft2.jX = false;
            this.a(new ft[]{ft2});
        } else {
            assert (buk2.zu());
            assert (buk2.eo() > 0);
            buk2.aa(buk2.eo() + (int)f3);
            float f5 = this.yb(buk2.br());
            float f6 = f5 * (float)buk2.eo();
            this.a(buk2.getGUID(), buk2.eo(), f6);
            if (gsr.xp(this.rY())) {
                this.B(buk2.getGUID(), buk2.eo());
            }
            if (this.fGQ instanceof beo && gsr.xk(this.rY())) {
                ((beo)this.fGQ).b(buk2.WX(), (int)f3);
            }
        }
        this.a(ips2, true, f3);
    }

    private void a(fvw fvw2) {
        Object object;
        jis jis2;
        boolean bl2 = true;
        boolean bl3 = false;
        SFGUID sFGUID = this.aKg().getGUID();
        kof kof2 = this.MessageDelegator.aKm().br(sFGUID);
        if (kof2 != null && kof2 instanceof beo && (jis2 = ((beo)(object = (beo)kof2)).Kw()) != null && jis2.IM()) {
            bl2 = false;
            bl3 = true;
        }
        if (bl2) {
            switch (fvw2.cOj) {
                case 1: {
                    if (!lft.Kg(fvw2.cxE)) {
                        bl2 = false;
                        break;
                    }
                    if (this.jQO >= 3) {
                        bl2 = false;
                        break;
                    }
                    if (this.kBh.sL(fvw2.cxE) == null) break;
                    bl2 = false;
                    break;
                }
                default: {
                    bl2 = false;
                }
            }
        }
        object = (ehr)this.MessageDelegator.a(7998, this.GUID, fvw2.cC());
        ((ehr)object).fmO = bl2;
        ((ehr)object).lIc = bl3;
        this.MessageDelegator.w((SFMessageBase)object);
    }

    private void a(eww eww2) {
        if (eww2.GU < 0) {
            return;
        }
        if (eww2.fGr == null) {
            return;
        }
        buk buk2 = eww2.fGr;
        if (this.kBf.fn(buk2.getGUID())) {
            return;
        }
        if (buk2.zr() == null) {
            cex cex2 = (cex)ResourceTree.pi(buk2.br());
            buk2.a(cex2.zr());
        }
        switch (eww2.RV) {
            case 1: {
                boolean bl2 = this.x(buk2);
                if (bl2) {
                    ++this.jQO;
                }
                this.b(eww2.cC(), 16, bl2, eww2.ac());
                break;
            }
            case 2: {
                boolean bl3 = true;
                buk buk3 = null;
                if (eww2.fGp == null) {
                    bl3 = false;
                } else if (eww2.fGq == null) {
                    bl3 = false;
                } else {
                    buk3 = this.e(eww2.fGp);
                    if (buk3 == null) {
                        bl3 = false;
                    } else if (!this.kBg.b(buk3.getGUID(), eww2.fGq)) {
                        bl3 = false;
                    }
                }
                if (!bl3) {
                    this.b(eww2.cC(), 17, false, eww2.ac());
                    return;
                }
                boolean bl4 = this.a(buk3, true, true);
                if (!bl4) {
                    this.b(eww2.cC(), 17, false, eww2.ac());
                    return;
                }
                boolean bl5 = this.x(buk2);
                this.b(eww2.cC(), 17, bl5, eww2.ac());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe hbe2) {
        assert (sFChatConstants$ChatNotificationType != null);
        assert (hbe2 != null);
        if (this.fGQ == null) {
            return;
        }
        if (!(this.fGQ instanceof beo)) {
            return;
        }
        if (((beo)this.fGQ).Kw() == null) {
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cXO, ((beo)this.fGQ).Kw().kP().getNodeID());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = new hbe[]{hbe2};
        this.MessageDelegator.w(heu2);
    }

    private void a(ft[] ftArray) {
        assert (this.Initialized);
        assert (ftArray != null);
        assert (ftArray.length > 0);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.bt = lmr.lnS;
        itz2.TargetObjectGUID = itz2.SourceObjectGUID = this.fGQ.getGUID();
        itz2.ctM = ftArray;
        itz2.ctN = false;
        this.MessageDelegator.w(itz2);
    }

    private void a(ips ips2, boolean bl2, float f2) {
        assert (ips2 != null);
        hmh hmh2 = (hmh)this.MessageDelegator.a(7980, this.GUID, ips2.cC());
        this.MessageDelegator.a(ips2, hmh2);
        hmh2.ipo = bl2;
        if (hmh2.ipo) {
            hmh2.ipp = f2;
        }
        this.MessageDelegator.w(hmh2);
    }

    public void bUQ() {
        if (this.kBf.aph() == null) {
            return;
        }
        List list = this.kBf.aph().xz();
        if (list == null) {
            return;
        }
        for (aji aji2 : list) {
            buk buk2;
            if (aji2 == null || !(aji2.xA() instanceof buk) || (buk2 = (buk)aji2.xA()).zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && buk2.WU() || !lft.Jf(buk2.br())) continue;
            bee bee2 = (bee)buk2.js(1440);
            if (bee2 != null) {
                drx drx2 = (drx)this.aKg();
                if (drx2 != null) {
                    drx2.d(bee2);
                }
                this.MessageDelegator.gA(bee2.Kh());
                bee2.cJ(null);
            }
            if ((bee2 = (bee)buk2.js(1456)) != null) {
                this.MessageDelegator.gA(bee2.Kh());
                bee2.cJ(null);
            }
            if ((bee2 = (bee)buk2.js(1568)) != null) {
                this.MessageDelegator.gA(bee2.Kh());
                bee2.cJ(null);
            }
            if ((bee2 = (bee)buk2.js(1584)) != null) {
                this.MessageDelegator.gA(bee2.Kh());
                bee2.cJ(null);
            }
            if ((bee2 = (bee)buk2.js(1600)) != null) {
                this.MessageDelegator.gA(bee2.Kh());
                bee2.cJ(null);
            }
            this.jQN.u(buk2);
        }
    }
}

