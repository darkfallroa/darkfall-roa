// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jua
extends gxu
implements bp,
DfAutoAmmoHost {
    private Map iEV = kvs.d(SFEnchantmentConstants.EnchantmentSlotTypes.class);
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

    public final void FQ(int n) {
        this.jQO = n;
    }

    public boolean bUI() {
        return this.jQP;
    }

    public void nn(boolean bl) {
        this.jQP = bl;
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
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            aji aji4;
            aji aji5 = (aji)list.get(i);
            if (aji5.xA() instanceof cip) {
                if (!(aji5.xA() instanceof ewq)) continue;
                aji4 = this.kBf.aph();
                this.a(aji5, aji4);
                continue;
            }
            if (aji5.xA() instanceof buk) {
                aji4 = (buk)aji5.xA();
                this.a((buk)aji4, aji3, false);
                if (aji4.Xa()) {
                    assert (aji4.bVU().xy().xA() instanceof ewq);
                    this.a((buk)aji4, aji4.WS(), false, false);
                } else if (aji4.Xb()) {
                    this.b((buk)aji4, aji4.WR(), false, false);
                }
                if (!aji4.zv()) continue;
                aji aji6 = this.kBf.fp(aji4.getGUID());
                this.a(aji5, aji6);
                continue;
            }
            this.b(aji5.xA(), aji3);
        }
    }

    private void bUJ() {
        for (gan gan2 : this.jQL.values()) {
            kgb[] kgbArray = gan2.hbX;
            int n = kgbArray.length;
            for (int i = 0; i < n; ++i) {
                kgbArray[i].kqF = null;
            }
        }
    }

    @Override
    protected final void iw(SFGUID sFGUID) {
        super.iw(sFGUID);
        if (this.fGQ instanceof beo) {
            this.jQM.remove(sFGUID);
        }
        DfAutoAmmo.afterRemoved(this, sFGUID);
    }

    private void a(dao dao2) {
        boolean bl;
        if (!DfGridInventory.move(this, dao2)) {
            return;
        }
        assert (this.Initialized);
        boolean bl2 = true;
        if (dao2.dZf == null) {
            bl2 = false;
        } else if (dao2.dZi == null) {
            bl2 = false;
        } else if (dao2.Mb == null) {
            bl2 = false;
        } else if (!this.lZ(dao2.dZf)) {
            bl2 = false;
        } else if (!this.lZ(dao2.dZi)) {
            bl2 = false;
        } else if (!this.lZ(dao2.Mb)) {
            bl2 = false;
        }
        if (!bl2) {
            this.b(dao2.cC(), 12, false, dao2.ac());
            DfAutoAmmo.afterMove(this, dao2);
            return;
        }
        aji aji2 = this.kBf.fp(dao2.dZf);
        assert (aji2 != null);
        aji aji3 = this.kBf.fp(dao2.dZi);
        assert (aji3 != null);
        buk buk2 = this.e(dao2.Mb);
        assert (buk2 != null);
        if (!aji2.equals((Object)buk2.bVU().xy())) {
            this.b(dao2.cC(), 12, false, dao2.ac());
            DfAutoAmmo.afterMove(this, dao2);
            return;
        }
        if (buk2.Xc() && (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD || buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) && !this.I(buk2)) {
            this.b(dao2.cC(), 12, false, dao2.ac());
            DfAutoAmmo.afterMove(this, dao2);
            return;
        }
        boolean bl3 = aji3.xA() instanceof ewq;
        boolean bl4 = aji2.xA() instanceof ewq;
        assert (!bl3 || bl3 != bl4);
        boolean bl5 = aji3.xA() instanceof lnh;
        boolean bl6 = aji2.xA() instanceof lnh;
        assert (!bl5 || bl5 != bl6);
        boolean bl7 = aji3.xA() instanceof lbi;
        boolean bl8 = aji2.xA() instanceof lbi;
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        if (aji2.xA() instanceof lbi) {
            sFGUID2 = this.iv(buk2.getGUID());
        } else if (aji3.xA() instanceof lbi) {
            sFGUID = (bl4 || bl6) && buk2.aek() != null ? this.a(buk2, buk2.aek()) : this.C(buk2);
        }
        aji2.e(buk2.bVU());
        if (bl3 || bl5) {
            if (!(bl4 || bl6 || bl8)) {
                assert (aji2.xA().aJS());
                buk2.ez(aji2.xA().getGUID());
            }
        } else if (!bl7) {
            buk2.ez(null);
        }
        aji3.b(buk2.bVU());
        if (gsr.xp(this.rY())) {
            this.c(buk2.getGUID(), buk2.rL(), buk2.aek());
        }
        boolean bl9 = true;
        if (bl4) {
            bl = this.b(buk2, false, false);
            if (!bl) {
                // empty if block
            }
            bl9 = bl;
        } else if (bl6) {
            bl = this.c(buk2, false, true);
            if (!bl) {
                // empty if block
            }
            bl9 = bl;
        }
        if (!bl9) {
            if (sFGUID != null) {
                this.iv(buk2.getGUID());
            } else if (sFGUID2 != null) {
                this.a(buk2, sFGUID2);
            }
            this.b(dao2.cC(), 12, bl9, dao2.ac());
            DfAutoAmmo.afterMove(this, dao2);
            return;
        }
        if (bl3) {
            bl = this.a(buk2, dao2.GU, false, false);
            if (!bl) {
                if (bl6) {
                    this.B(buk2);
                } else {
                    this.b(buk2, aji2);
                }
            }
            bl9 = bl;
        } else if (bl5) {
            bl = this.b(buk2, dao2.GU, false, false);
            if (!bl) {
                boolean bl10;
                this.b(buk2, aji2);
                if (bl4 && !(bl10 = this.a(buk2, buk2.WS(), false, false))) {
                    this.B(buk2);
                }
            }
            bl9 = bl;
        }
        if (!bl9) {
            if (sFGUID != null) {
                this.iv(buk2.getGUID());
            } else if (sFGUID2 != null) {
                this.a(buk2, sFGUID2);
            }
        }
        this.b(dao2.cC(), 12, bl9, dao2.ac());
        DfAutoAmmo.afterMove(this, dao2);
    }

    public final boolean bUK() {
        for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
            boolean bl = this.e(sFPaperdollConstants$LayerTypes);
            if (bl) continue;
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachAllApparels() Could not detach item in layer " + (Object)((Object)sFPaperdollConstants$LayerTypes)));
            return false;
        }
        return true;
    }

    private void a(chw chw2) {
        assert (this.Initialized);
        if (chw2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"handleAttachItemMessage() ItemGUID is null.");
            DfAutoAmmo.afterMove(this, chw2);
            return;
        }
        boolean bl = true;
        buk buk2 = this.e(chw2.Mb);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("handleAttachItemMessage() Item " + chw2.Mb + " was not found."));
            bl = false;
        } else if (!this.kBg.ix(chw2.Mb)) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("handleAttachItemMessage() Item " + chw2.Mb + " can't be locked."));
            bl = false;
        } else if (buk2.Xa()) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("handleAttachItemMessage() Item " + chw2.Mb + " is already attached."));
            bl = false;
        } else {
            SFGUID sFGUID = buk2.rL();
            jyq jyq2 = this.fo(sFGUID);
            if (jyq2 == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("handleAttachItemMessage() ContainerItem " + sFGUID + " was not found."));
                bl = false;
            } else if (!this.kBg.ix(sFGUID)) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("handleAttachItemMessage() ContainerItem " + sFGUID + " can't be locked."));
                bl = false;
            }
        }
        if (!bl) {
            this.b(chw2.cC(), 3, false, chw2.bu);
            DfAutoAmmo.afterMove(this, chw2);
            return;
        }
        boolean bl2 = this.a(buk2, chw2.cRt, true, false);
        this.b(chw2.cC(), 3, bl2, chw2.bu);
        DfAutoAmmo.afterMove(this, chw2);
    }

    private void a(bui bui2) {
        assert (this.Initialized);
        if (bui2.Mb == null) {
            return;
        }
        boolean bl = true;
        buk buk2 = this.e(bui2.Mb);
        if (buk2 == null) {
            bl = false;
        } else if (!this.kBg.ix(bui2.Mb)) {
            bl = false;
        } else if (!buk2.Xa()) {
            bl = false;
        }
        if (!bl) {
            this.b(bui2.cC(), 4, false, bui2.ac());
            return;
        }
        boolean bl2 = this.b(buk2, true, false);
        this.b(bui2.cC(), 4, bl2, bui2.ac());
    }

    @Override
    protected final boolean a(buk buk2, int n, boolean bl, boolean bl2) {
        boolean bl3;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        if (this.jQP && ResourceTree.isDescendant(buk2.br(), lft.kZT)) {
            return false;
        }
        kgb kgb2 = null;
        boolean bl4 = false;
        if (n >= 0) {
            kgb2 = this.b(buk2.zr(), n);
            if (kgb2 == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"attachInventoryItem() LayerSlotNode was not found. ResourceTree.xml might be misconfigured.");
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() LayerName='" + buk2.WZ() + "' LayerSlotNumber=" + n));
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() " + buk2));
                return false;
            }
            if (kgb2.kqF != null) {
                if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && kgb2.kqF.Xc()) {
                    SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)buk2.br());
                    if (weaponTypes == null) {
                        dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() WeaponType of item " + buk2.getGUID() + " is null."));
                        return false;
                    }
                    bl4 = true;
                }
                if (!(bl3 = this.b(kgb2.kqF, true, bl2))) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not detach item " + kgb2.kqF.getGUID()));
                    return false;
                }
            }
        } else {
            kgb2 = this.f(buk2.zr());
            if (kgb2 == null) {
                kgb2 = this.b(buk2.zr(), 0);
                if (kgb2 == null) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"attachInventoryItem() LayerSlotNode was not found. ResourceTree.xml might be misconfigured.");
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() LayerName='" + buk2.WZ() + "' LayerSlotNumber=" + 0));
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() " + buk2));
                    return false;
                }
                if (kgb2.kqF != null) {
                    if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && kgb2.kqF.Xc()) {
                        SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)buk2.br());
                        if (weaponTypes == null) {
                            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() WeaponType of item " + buk2.getGUID() + " is null."));
                            return false;
                        }
                        bl4 = true;
                    }
                    if (!(bl3 = this.b(kgb2.kqF, true, bl2))) {
                        dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not detach item " + kgb2.kqF.getGUID()));
                        return false;
                    }
                }
            }
        }
        if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD) {
            kgb kgb3 = this.b(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
            if (kgb3 == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON) + "'"));
                return false;
            }
            if (kgb3.kqF != null) {
                boolean bl5;
                SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)kgb3.kqF.br());
                if (weaponTypes == null) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() WeaponType of item " + kgb3.kqF.getGUID() + " is null."));
                    return false;
                }
                if (!(SFInventoryConstants.WeaponTypes.isOneHandedWeapon((SFInventoryConstants.WeaponTypes)weaponTypes) && weaponTypes != SFInventoryConstants.WeaponTypes.TOOL || (bl5 = this.b(kgb3.kqF, true, bl2)))) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not detach item " + kgb3.kqF.getGUID()));
                    return false;
                }
            }
        } else if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)buk2.br());
            if (weaponTypes == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() WeaponType of item " + buk2.getGUID() + " is null."));
                return false;
            }
            if (!SFInventoryConstants.WeaponTypes.isOneHandedWeapon((SFInventoryConstants.WeaponTypes)weaponTypes) || weaponTypes == SFInventoryConstants.WeaponTypes.TOOL) {
                boolean bl6;
                kgb kgb4 = this.b(SFPaperdollConstants$LayerTypes.LAYER_SHIELD, 0);
                if (kgb4 == null) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_SHIELD) + "'"));
                    return false;
                }
                if (kgb4.kqF != null && !(bl6 = this.b(kgb4.kqF, true, bl2))) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not detach item " + kgb4.kqF.getGUID()));
                    return false;
                }
            }
        } else if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_ROBE) {
            bl3 = this.bUL();
            if (!bl3) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"attachInventoryItem() All armor could not be detached.");
                return false;
            }
        } else if (SFPaperdollConstants$LayerTypes.isArmorLayer(buk2.zr()) && ResourceTree.isDescendant(buk2.br(), lft.kZU)) {
            boolean bl7;
            kgb kgb5 = this.b(SFPaperdollConstants$LayerTypes.LAYER_ROBE, 0);
            if (kgb5 == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_ROBE) + "'"));
                return false;
            }
            if (kgb5.kqF != null && !(bl7 = this.b(kgb5.kqF, true, bl2))) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("attachInventoryItem() Could not detach item " + kgb5.kqF.getGUID()));
                return false;
            }
        }
        kgb2.kqF = buk2;
        buk2.jq(kgb2.cRt);
        if (bl) {
            this.b(buk2, this.kBf.apg().bVU());
        }
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 66;
            czm2.Mb = buk2.getGUID();
            czm2.cRt = buk2.WS();
            this.MessageDelegator.d((SFMessageBase)czm2);
        }
        this.f(buk2, bl2);
        if (bl4) {
            this.h(buk2, true);
        }
        return true;
    }

    @Override
    protected boolean b(buk buk2, boolean bl, boolean bl2) {
        SFInventoryConstants.WeaponTypes weaponTypes;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        if (!buk2.Xa()) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() Trying to detach an item that is not attached in inventory " + this.GUID));
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() " + buk2));
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() " + buk2.bVU().xy()));
            this.kBf.BL();
            return false;
        }
        boolean bl3 = false;
        if (buk2.Xc()) {
            bl3 = true;
            boolean bl4 = this.a(buk2, true, true, bl2);
            if (!bl4) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() Failed to sheathe item " + buk2.getGUID() + " before detaching it."));
                return false;
            }
        }
        if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) {
            kgb kgb2 = this.b(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
            if (kgb2 == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON) + "'"));
                return false;
            }
            if (kgb2.kqF != null) {
                boolean bl5;
                weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)kgb2.kqF.br());
                if (weaponTypes == null) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() WeaponType of item " + kgb2.kqF.getGUID() + " is null."));
                    return false;
                }
                if (weaponTypes == SFInventoryConstants.WeaponTypes.BOW && kgb2.kqF.Xc() && !(bl5 = DfAutoAmmo.sheatheForAmmoDetach(this, kgb2.kqF, true, false, bl2))) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachInventoryItem() Could not sheathe item " + kgb2.kqF.getGUID()));
                    return false;
                }
            }
        }
        kgb kgb3 = this.b(buk2.zr(), buk2.WS());
        kgb3.kqF = null;
        if (bl) {
            this.A(buk2);
        }
        if (gsr.xp(this.rY())) {
            weaponTypes = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            weaponTypes.aGI = 130;
            weaponTypes.Mb = buk2.getGUID();
            this.MessageDelegator.d((SFMessageBase)weaponTypes);
        }
        buk2.Xe();
        this.g(buk2, bl3);
        return true;
    }

    private void f(buk buk2, boolean bl) {
        int n = buk2.br();
        if (ResourceTree.isDescendant(n, lft.kZw)) {
            if (ctf.m((int)buk2.br(), (boolean)true)) {
                this.cmG.p(buk2);
            }
            this.a(buk2, false, false, bl);
        } else if (ResourceTree.isDescendant(n, lft.laG)) {
            if (ctf.m((int)buk2.br(), (boolean)true)) {
                this.cmG.a(buk2, false);
            }
            if (lft.Jf(n)) {
                this.jQN.u(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.kZT)) {
            if (SFPaperdollConstants$LayerTypes.containsVisuallyAttachedApparels(buk2.zr())) {
                this.cmG.a(buk2, true);
            }
            if (lft.Jf(n)) {
                this.jQN.u(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.lcr)) {
            if (ctf.m((int)buk2.br(), (boolean)true)) {
                this.cmG.p(buk2);
            }
            this.a(buk2, false, false, bl);
        }
        if (lft.Jh(n)) {
            this.kBf.apk();
        }
    }

    private void g(buk buk2, boolean bl) {
        int n = buk2.br();
        if (ResourceTree.isDescendant(n, lft.kZw)) {
            if (bl) {
                if (ctf.m((int)buk2.br(), (boolean)false)) {
                    this.cmG.q(buk2);
                }
            } else if (ctf.m((int)buk2.br(), (boolean)true)) {
                this.cmG.q(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.laG)) {
            assert (!bl);
            if (ctf.m((int)buk2.br(), (boolean)true)) {
                this.cmG.o(buk2);
            }
            if (lft.Jf(n)) {
                this.jQN.o(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.kZT)) {
            if (SFPaperdollConstants$LayerTypes.containsVisuallyAttachedApparels(buk2.zr())) {
                this.cmG.o(buk2);
            }
            if (lft.Jf(n)) {
                this.jQN.o(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.lcr)) {
            if (bl) {
                if (ctf.m((int)buk2.br(), (boolean)false)) {
                    this.cmG.q(buk2);
                }
            } else if (ctf.m((int)buk2.br(), (boolean)true)) {
                this.cmG.q(buk2);
            }
        }
        if (lft.Jh(n)) {
            this.kBf.apk();
        }
    }

    private boolean bUL() {
        int n = SFPaperdollConstants$LayerTypes.ArmorLayerTypes.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.d(SFPaperdollConstants$LayerTypes.ArmorLayerTypes[i]);
            if (bl) continue;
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
        boolean bl = this.b(kgb2.kqF, true, false);
        if (!bl) {
            // empty if block
        }
        return bl;
    }

    private boolean e(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        kgb kgb2 = this.b(sFPaperdollConstants$LayerTypes, 0);
        if (kgb2 == null) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachItemInLayer() Could not find the layerslotnode for layer " + (Object)((Object)sFPaperdollConstants$LayerTypes)));
            return false;
        }
        if (kgb2.kqF == null) {
            return true;
        }
        boolean bl = this.b(kgb2.kqF, true, false);
        if (!bl) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("detachItemInLayer() Could not detach item " + kgb2.kqF));
        }
        return bl;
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

    private kgb b(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n) {
        assert (sFPaperdollConstants$LayerTypes != null);
        assert (n >= 0);
        gan gan2 = (gan)this.jQL.get((Object)sFPaperdollConstants$LayerTypes);
        if (gan2 == null) {
            return null;
        }
        kgb kgb2 = gan2.uZ(n);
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
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("getInventoryItemInLayer() Layer '" + (Object)((Object)sFPaperdollConstants$LayerTypes) + "' was not found."));
            return null;
        }
        int n = 0;
        if (gan2.hbX.length > 1) {
            n = (int)(lbh.ckg().nextFloat() * (float)gan2.hbX.length);
        }
        if ((kgb2 = gan2.uZ(n)) == null) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("getInventoryItemInLayer() LayerSlot " + n + " was not found in layer '" + (Object)((Object)sFPaperdollConstants$LayerTypes) + "'"));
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
        boolean bl = true;
        buk buk2 = this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (buk2 == null) {
            bl = false;
        } else if (this.kBg.iz(buk2.getGUID())) {
            bl = false;
        } else if (buk2.WU()) {
            bl = false;
        } else if (buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            bl = false;
        }
        if (!bl) {
            this.b(auv2.cC(), 5, false, auv2.ac());
            return;
        }
        boolean bl2 = this.a(buk2, true, false, false);
        this.b(auv2.cC(), 5, bl2, auv2.ac());
    }

    private void a(chb chb2) {
        assert (this.Initialized);
        boolean bl = true;
        buk buk2 = this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (buk2 == null) {
            bl = false;
        } else if (this.kBg.iz(buk2.getGUID())) {
            bl = false;
        } else if (buk2.Xc()) {
            bl = false;
        } else if (buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            bl = false;
        }
        if (!bl) {
            this.b(chb2.cC(), 6, false, chb2.ac());
            return;
        }
        boolean bl2 = this.h(buk2, true);
        this.b(chb2.cC(), 6, bl2, chb2.ac());
    }

    private boolean a(buk buk2, boolean bl, boolean bl2, boolean bl3) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xa());
        if (bl) assert (buk2.Xc());
        SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)buk2.br());
        if (weaponTypes == null) {
            return false;
        }
        if (!bl3 && !((drx)this.fGQ).atU().bWN()) {
            return false;
        }
        buk2.dG(true);
        this.d(buk2, bl, !bl2);
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 258;
            czm2.Mb = buk2.getGUID();
            czm2.cRu = buk2.WU();
            this.MessageDelegator.d((SFMessageBase)czm2);
        }
        return true;
    }

    private boolean h(buk buk2, boolean bl) {
        int n;
        int n2;
        drx drx2;
        DfAutoAmmo.beforeUnsheathe(this, buk2);
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xa());
        if (bl) assert (buk2.WU());
        if (ResourceTree.isDescendant(buk2.br(), lft.kZx) && !(drx2 = (drx)this.fGQ).oG(n2 = lji.a((int)(n = lji.Ln((int)buk2.br())), (SFSkillConstants.RelationTypes)SFSkillConstants.RelationTypes.DEFAULT_WEAPON_SKILL))) {
            String string = arc.eY(n2);
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("unsheatheInventoryItem() InventoryOwner doesn't have skill '" + string + "'"));
            this.a(SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_MISSING_WEAPON_SKILL, (hbe)new lns(string));
            return false;
        }
        if (buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)buk2.br());
            if (weaponTypes == null) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("unsheatheInventoryItem() WeaponType of item " + buk2.getGUID() + "' is null."));
                return false;
            }
            if (((drx)this.fGQ).iH().LI().bXY() && !SFInventoryConstants.WeaponTypes.isAllowedWhileMounted((SFInventoryConstants.WeaponTypes)weaponTypes)) {
                dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"unsheatheInventoryItem() Only some single handed weapons can be unsheathed while mounted.");
                return false;
            }
            if (weaponTypes == SFInventoryConstants.WeaponTypes.BOW) {
                kgb kgb2 = this.b(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION, 0);
                if (kgb2 == null) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("unsheatheInventoryItem() Could not find the layerslotnode for layer '" + (Object)((Object)SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) + "'"));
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
            this.MessageDelegator.d((SFMessageBase)czm2);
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

    private void d(buk buk2, boolean bl, boolean bl2) {
        drx drx2 = (drx)this.fGQ;
        int n = buk2.br();
        if (ResourceTree.isDescendant(n, lft.kZw)) {
            if (!bl) {
                return;
            }
            drx2.j(buk2);
            if (ctf.m((int)buk2.br(), (boolean)false)) {
                this.cmG.j(buk2);
            }
            if (lft.Jf(buk2.br())) {
                this.jQN.v(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.lcr)) {
            if (!bl) {
                return;
            }
            drx2.h(buk2);
            if (ctf.m((int)buk2.br(), (boolean)false)) {
                this.cmG.j(buk2);
            }
        }
    }

    private void J(buk buk2) {
        drx drx2 = (drx)this.fGQ;
        int n = buk2.br();
        if (ResourceTree.isDescendant(n, lft.kZw)) {
            drx2.k(buk2);
            if (ctf.m((int)buk2.br(), (boolean)false)) {
                this.cmG.k(buk2);
            }
            if (lft.Jf(buk2.br())) {
                this.jQN.w(buk2);
            }
        } else if (ResourceTree.isDescendant(n, lft.lcr)) {
            drx2.i(buk2);
            if (ctf.m((int)buk2.br(), (boolean)false)) {
                this.cmG.k(buk2);
            }
        }
    }

    public final dix a(SFEnchantmentConstants.EnchantmentSlotTypes enchantmentSlotTypes) {
        if (enchantmentSlotTypes == null) {
            return null;
        }
        dix dix2 = (dix)this.iEV.get(enchantmentSlotTypes);
        if (dix2 == null) {
            return null;
        }
        return dix2;
    }

    @Override
    protected final boolean b(buk buk2, int n, boolean bl, boolean bl2) {
        boolean bl3;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        SFEnchantmentConstants.EnchantmentSlotTypes enchantmentSlotTypes = SFEnchantmentConstants.EnchantmentSlotTypes.getEnchantmentSlotType((int)n);
        if (enchantmentSlotTypes == null) {
            return false;
        }
        dix dix2 = (dix)this.iEV.get(enchantmentSlotTypes);
        if (dix2 == null) {
            return false;
        }
        if (dix2.esB != null && !(bl3 = this.c(dix2.esB, true, bl2))) {
            return false;
        }
        dix2.esB = buk2;
        buk2.jp(dix2.esz.sa.ordinal());
        if (bl) {
            this.b(buk2, this.kBf.ape().bVU());
        }
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 1026;
            czm2.Mb = buk2.getGUID();
            czm2.cRs = buk2.WR();
            this.MessageDelegator.d((SFMessageBase)czm2);
        }
        return true;
    }

    @Override
    protected final boolean c(buk buk2, boolean bl, boolean bl2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        assert (buk2.Xb()) : buk2;
        SFEnchantmentConstants.EnchantmentSlotTypes enchantmentSlotTypes = SFEnchantmentConstants.EnchantmentSlotTypes.getEnchantmentSlotType((int)buk2.WR());
        if (enchantmentSlotTypes == null) {
            return false;
        }
        dix dix2 = (dix)this.iEV.get(enchantmentSlotTypes);
        if (dix2 == null) {
            return false;
        }
        if (dix2.esB == null) {
            return false;
        }
        if (!dix2.esB.getGUID().equals((Object)buk2.getGUID())) {
            return false;
        }
        if (!bl2) {
            if (((drx)this.fGQ).atU().Gq(arc.aSM)) {
                return false;
            }
            if (this.kBg.iz(buk2.getGUID())) {
                return false;
            }
        }
        dix2.esB = null;
        buk2.Xd();
        if (bl) {
            this.A(buk2);
        }
        if (gsr.xp(this.rY())) {
            czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            czm2.aGI = 2050;
            czm2.Mb = buk2.getGUID();
            this.MessageDelegator.d((SFMessageBase)czm2);
        }
        if (enchantmentSlotTypes == SFEnchantmentConstants.EnchantmentSlotTypes.ITEM) {
            this.blx();
        }
        return true;
    }

    private boolean i(buk buk2, int n) {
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
            kgb kgb3 = this.b(buk2.zr(), n);
            if (kgb3 == null) {
                return false;
            }
            buk buk3 = null;
            if (kgb3.kqF != null) {
                if (this.kBg.iz(kgb3.kqF.getGUID())) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"changeSlotForItem() Item to be replaced is locked.");
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("changeSlotForItem() " + kgb3.kqF));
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
                this.MessageDelegator.d((SFMessageBase)czm2);
            }
            if (buk3 != null) {
                kgb2.kqF = buk3;
                buk3.jq(kgb2.cRt);
                if (gsr.xp(this.rY())) {
                    czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
                    czm2.aGI = 4098;
                    czm2.Mb = buk3.getGUID();
                    czm2.cRt = buk3.WS();
                    this.MessageDelegator.d((SFMessageBase)czm2);
                }
            }
        } else {
            czm czm3;
            SFEnchantmentConstants.EnchantmentSlotTypes enchantmentSlotTypes = SFEnchantmentConstants.EnchantmentSlotTypes.getEnchantmentSlotType((int)n);
            if (enchantmentSlotTypes == null) {
                return false;
            }
            SFEnchantmentConstants.EnchantmentSlotTypes enchantmentSlotTypes2 = SFEnchantmentConstants.EnchantmentSlotTypes.getEnchantmentSlotType((int)buk2.WR());
            dix dix2 = (dix)this.iEV.get(enchantmentSlotTypes2);
            if (dix2 == null) {
                return false;
            }
            dix dix3 = (dix)this.iEV.get(enchantmentSlotTypes);
            if (dix3 == null) {
                return false;
            }
            buk buk4 = null;
            if (dix3.esB != null) {
                if (this.kBg.iz(dix3.esB.getGUID())) {
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"changeSlotForItem() Item to be replaced is locked.");
                    dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("changeSlotForItem() " + dix3.esB));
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
                this.MessageDelegator.d((SFMessageBase)czm3);
            }
            if (buk4 != null) {
                dix2.esB = buk4;
                buk4.jp(dix2.esz.sa.ordinal());
                if (gsr.xp(this.rY())) {
                    czm3 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
                    czm3.aGI = 4098;
                    czm3.Mb = buk4.getGUID();
                    czm3.cRs = buk4.WR();
                    this.MessageDelegator.d((SFMessageBase)czm3);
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
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"handleChangeSlotMessage() ItemLockID is null.");
            return;
        }
        if (lbn2.GU < 0) {
            return;
        }
        boolean bl = true;
        buk buk2 = this.e(lbn2.Mb);
        if (buk2 == null) {
            bl = false;
        } else if (!buk2.Xa() && !buk2.Xb()) {
            bl = false;
        } else if (!this.kBg.b(buk2.getGUID(), lbn2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("handleChangeSlotMessage() ItemLock " + lbn2.ahZ + " is invalid for item " + buk2.getGUID()));
            bl = false;
        }
        if (!bl) {
            this.b(lbn2.cC(), 13, false, lbn2.ac());
            return;
        }
        boolean bl2 = this.i(buk2, lbn2.GU);
        this.b(lbn2.cC(), 13, bl2, lbn2.ac());
    }

    private void a(hdm hdm2) {
        assert (this.Initialized);
        switch (hdm2.FO) {
            case 1: {
                if (hdm2.cQd == null) {
                    return;
                }
                boolean bl = this.cmG.b(hdm2.cQd);
                this.b(hdm2.cC(), 14, bl, hdm2.ac());
                break;
            }
            case 2: {
                if (hdm2.cQd == null) {
                    return;
                }
                boolean bl = this.cmG.c(hdm2.cQd);
                this.b(hdm2.cC(), 14, bl, hdm2.ac());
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
        aji2.a((jyq)lbi2);
        lbi2.l(aji2);
        this.kBf.b(aji2, this.kBf.api());
        if (gsr.xp(this.rY())) {
            apf apf2 = (apf)this.MessageDelegator.a(12037, this.GUID, bvd.cVY);
            apf2.aGI = 1;
            apf2.Mb = sFGUID;
            this.MessageDelegator.d((SFMessageBase)apf2);
        }
    }

    public final void lt(SFGUID sFGUID) {
        List list;
        assert (sFGUID != null);
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            return;
        }
        if (aji2.xB()) {
            list = aji2.xC();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                aji aji3;
                aji aji4 = (aji)list.get(i);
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
            list = (apf)this.MessageDelegator.a(12037, this.GUID, bvd.cVY);
            ((apf)list).aGI = 2;
            ((apf)list).Mb = sFGUID;
            this.MessageDelegator.d((SFMessageBase)list);
        }
    }

    public final void iN(float f) {
        Object object;
        assert (f < 0.0f);
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.chooseRandomArmorLayer(this.jQL);
        if (sFPaperdollConstants$LayerTypes != null) {
            object = this.c(sFPaperdollConstants$LayerTypes);
            if (object == null) {
                return;
            }
            float f2 = -f / 77.0f + 0.05f;
            f2 = izc.r((float)f2, (float)0.025f, (float)0.5f);
            this.a((buk)object, f2, null);
        }
        if ((object = SFPaperdollConstants$LayerTypes.chooseRandomNonArmorLayer(this.jQL)) != null) {
            buk buk2 = this.c((SFPaperdollConstants$LayerTypes)((Object)object));
            if (buk2 == null) {
                return;
            }
            float f3 = -f / 55.0f + 0.05f;
            f3 = izc.r((float)f3, (float)0.025f, (float)0.5f);
            this.a(buk2, f3, null);
        }
    }

    public final boolean a(SFGUID sFGUID, fgx fgx2) {
        assert (sFGUID != null);
        assert (fgx2 != null);
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("consumeItemDurability() Could not find item " + sFGUID));
            return false;
        }
        if (lft.Km(buk2.br())) {
            return false;
        }
        float f = lbh.ckg().nextFloat() * 0.1f + 0.05f;
        f = izc.r((float)f, (float)0.025f, (float)0.5f);
        return this.a(buk2, f, fgx2);
    }

    public final buk ax() {
        return this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
    }

    public final void bUN() {
        assert (this.Initialized);
        this.cmG.aMV();
    }

    public final void no(boolean bl) {
        assert (this.Initialized);
        if (bl) {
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

    public final void w(int n, float f) {
        assert (n > 0);
        assert (f > 0.0f);
        for (aji aji2 : this.kBf.aoX().values()) {
            buk buk2 = (buk)aji2.xA();
            if (!ResourceTree.isDescendant(buk2.br(), n)) continue;
            float f2 = buk2.q(1232);
            cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, buk2.getGUID());
            cds2.cpc = 2;
            cds2.AttributeType = 1232;
            cds2.dzS = f;
            this.MessageDelegator.w((SFMessageBase)cds2);
        }
    }

    @Override
    protected final void a(buk buk2, SFGUID sFGUID, int n, bee bee2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (bee2 != null);
        super.a(buk2, sFGUID, n, bee2);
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

    private boolean a(buk buk2, float f, fgx fgx2) {
        beo beo2;
        assert (buk2 != null);
        assert (f <= 0.5f);
        assert (f >= 0.025f);
        if (!lft.Jg(buk2.br())) {
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)"consumeDurabilityFromItem() Item doesn't contain durability.");
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("consumeDurabilityFromItem() " + buk2));
            dkh.c((int)5, (String)"SFInventoryPlayerServer", (String)("consumeDurabilityFromItem() " + (Object)((Object)fgx2)));
            return false;
        }
        float f2 = buk2.q(1232);
        if (this.fGQ instanceof beo) {
            kor kor2;
            beo2 = (beo)this.fGQ;
            if (beo2.aty().oG(arc.aTn)) {
                kor2 = beo2.aty().jm(arc.aTn);
                if (kor2 != null) {
                    float f3 = kor2.cdy() * 0.25f;
                    f *= 1.0f - f3;
                    f = izc.r((float)f, (float)0.025f, (float)0.5f);
                } else assert (false);
            }
            if ((kor2 = (eds)this.jQM.get(buk2.getGUID())) == null) {
                kor2 = new eds(buk2.getGUID());
                this.jQM.put(kor2.Mb, kor2);
            }
            if (Math.abs(kor2.fgd - f2) >= 1.0f) {
                this.a(SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_DURABILITY_CONSUMED, (hbe)new lns(buk2.getDisplayName()));
                kor2.fgd = f2;
            }
        }
        if (f2 - f <= 0.0f) {
            if (this.fGQ instanceof beo) {
                this.a(SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_BROKEN_ITEM_REMOVED, (hbe)new lns(buk2.getDisplayName()));
            }
            if (fgx2 != null) {
                fgx2.col();
            }
            this.y(buk2);
            return true;
        }
        beo2 = (cds)this.MessageDelegator.a(10755, this.GUID, buk2.getGUID());
        ((cds)beo2).cpc = 1;
        ((cds)beo2).AttributeType = 1232;
        ((cds)beo2).dzS = -f;
        this.MessageDelegator.w((SFMessageBase)beo2);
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
        int n;
        assert (this.Initialized);
        boolean bl = true;
        float f = ips2.jdh;
        gkw[] gkwArray = ips2.lv;
        buk[] bukArray = new buk[gkwArray.length];
        if (f <= 0.0f) {
            bl = false;
        } else if (gkwArray == null || gkwArray.length == 0) {
            bl = false;
        } else {
            n = gkwArray.length;
            for (int i = 0; i < n; ++i) {
                buk buk2 = this.e(gkwArray[i].GUID);
                if (buk2 == null) {
                    bl = false;
                    continue;
                }
                if (buk2.eo() < gkwArray[i].jW) {
                    bl = false;
                    continue;
                }
                if (!this.kBg.ix(buk2.getGUID())) {
                    bl = false;
                    continue;
                }
                bukArray[i] = buk2;
            }
        }
        if (!bl) {
            this.a(ips2, false, 0.0f);
            return;
        }
        float f2 = 0.0f;
        int n2 = gkwArray.length;
        for (n = 0; n < n2; ++n) {
            buk buk3 = bukArray[n];
            float f3 = this.kBf.a(buk3, gkwArray[n].jW, f, true);
            if (f3 <= 0.0f) continue;
            f2 += f3;
            if (gkwArray[n].jW == buk3.eo()) {
                this.b(buk3, true);
                continue;
            }
            this.c(buk3, gkwArray[n].jW);
        }
        if (f2 < 0.0f) {
            f2 = 2.14748365E9f;
        }
        if (f2 <= 0.0f) {
            this.a(ips2, false, 0.0f);
            return;
        }
        buk buk4 = this.kBh.sL(lft.las);
        if (buk4 == null) {
            ft ft2 = new ft();
            ft2.ResourceType = lft.las;
            ft2.jW = (int)f2;
            ft2.jX = false;
            this.a(new ft[]{ft2});
        } else {
            assert (buk4.zu());
            assert (buk4.eo() > 0);
            buk4.aa(buk4.eo() + (int)f2);
            float f4 = this.yb(buk4.br());
            float f5 = f4 * (float)buk4.eo();
            this.a(buk4.getGUID(), buk4.eo(), f5);
            if (gsr.xp(this.rY())) {
                this.B(buk4.getGUID(), buk4.eo());
            }
            if (this.fGQ instanceof beo && gsr.xk(this.rY())) {
                ((beo)this.fGQ).b(buk4.WX(), (int)f2);
            }
        }
        this.a(ips2, true, f2);
    }

    private void a(fvw fvw2) {
        beo beo2;
        jis jis2;
        boolean bl = true;
        boolean bl2 = false;
        SFGUID sFGUID = this.aKg().getGUID();
        kof kof2 = this.MessageDelegator.aKm().br(sFGUID);
        if (kof2 != null && kof2 instanceof beo && (jis2 = (beo2 = (beo)kof2).Kw()) != null && jis2.IM()) {
            bl = false;
            bl2 = true;
        }
        if (bl) {
            switch (fvw2.cOj) {
                case 1: {
                    if (!lft.Kg(fvw2.cxE)) {
                        bl = false;
                        break;
                    }
                    if (this.jQO >= 3) {
                        bl = false;
                        break;
                    }
                    if (this.kBh.sL(fvw2.cxE) == null) break;
                    bl = false;
                    break;
                }
                default: {
                    bl = false;
                }
            }
        }
        beo2 = (ehr)this.MessageDelegator.a(7998, this.GUID, fvw2.cC());
        ((ehr)beo2).fmO = bl;
        ((ehr)beo2).lIc = bl2;
        this.MessageDelegator.w((SFMessageBase)beo2);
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
                boolean bl = this.x(buk2);
                if (bl) {
                    ++this.jQO;
                }
                this.b(eww2.cC(), 16, bl, eww2.ac());
                break;
            }
            case 2: {
                boolean bl = true;
                buk buk3 = null;
                if (eww2.fGp == null) {
                    bl = false;
                } else if (eww2.fGq == null) {
                    bl = false;
                } else {
                    buk3 = this.e(eww2.fGp);
                    if (buk3 == null) {
                        bl = false;
                    } else if (!this.kBg.b(buk3.getGUID(), eww2.fGq)) {
                        bl = false;
                    }
                }
                if (!bl) {
                    this.b(eww2.cC(), 17, false, eww2.ac());
                    return;
                }
                boolean bl2 = this.a(buk3, true, true);
                if (!bl2) {
                    this.b(eww2.cC(), 17, false, eww2.ac());
                    return;
                }
                boolean bl3 = this.x(buk2);
                this.b(eww2.cC(), 17, bl3, eww2.ac());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(SFChatConstants.ChatNotificationType chatNotificationType, hbe hbe2) {
        assert (chatNotificationType != null);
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
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)((beo)this.fGQ).Kw().kP().getNodeID());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(chatNotificationType);
        heu2.aKO = new hbe[]{hbe2};
        this.MessageDelegator.w((SFMessageBase)heu2);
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
        this.MessageDelegator.w((SFMessageBase)itz2);
    }

    private void a(ips ips2, boolean bl, float f) {
        assert (ips2 != null);
        hmh hmh2 = (hmh)this.MessageDelegator.a(7980, this.GUID, ips2.cC());
        this.MessageDelegator.a((SFMessageBase)ips2, (SFMessageBase)hmh2);
        hmh2.ipo = bl;
        if (hmh2.ipo) {
            hmh2.ipp = f;
        }
        this.MessageDelegator.w((SFMessageBase)hmh2);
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

    @Override
    public boolean dfAutoAmmoSheathe(buk buk2, boolean bl, boolean bl2, boolean bl3) {
        return this.a(buk2, bl, bl2, bl3);
    }
}

