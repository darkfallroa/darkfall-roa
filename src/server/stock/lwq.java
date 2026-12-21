// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class lwq
extends gmv {
    private int ResourceType = 0;
    private SFColorRGBA kD = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    private SFColorRGBA kE = new SFColorRGBA(1.0f, 1.0f, 1.0f);

    public lwq() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.PAPERDOLL_MANAGER;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public void ac(SFColorRGBA sFColorRGBA) {
        this.kE = sFColorRGBA;
    }

    public void ab(SFColorRGBA sFColorRGBA) {
        this.kD = sFColorRGBA;
    }

    private boolean a(eec eec2, int n2) {
        assert (eec2 != null);
        assert (eec2.GUID != null);
        iud iud2 = this.na(eec2.GUID);
        if (iud2 != null) {
            iud2.b(eec2);
            iud2.bd(2, this.baS());
            this.a(iud2.aWz(), (Integer)n2);
            if (this.aFA.O(this.getGUID(), iud2.aPj())) {
                this.aFA.b(this, iud2.aPj());
            } else {
                dkh.c(5, "SFPaperdollManagerStateObject", "createApparelItemProperty() Could not find eventpropertytimer for itemproperty " + iud2.bKj().GUID);
                assert (false);
            }
            return true;
        }
        iud2 = new iud();
        iud2.th(this.bgn());
        iud2.b(eec2);
        iud2.bd(1, this.baS());
        this.a(iud2);
        this.a(iud2.aWz(), (Integer)n2);
        return true;
    }

    private iud na(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (fui fui2 : this.hub.values()) {
            if (!(fui2 instanceof iud)) continue;
            iud iud2 = (iud)fui2;
            if (!iud2.bKj().GUID.equals(sFGUID)) continue;
            return iud2;
        }
        return null;
    }

    private boolean b(eec eec2, int n2) {
        assert (eec2 != null);
        assert (eec2.GUID != null);
        iud iud2 = this.na(eec2.GUID);
        if (iud2 == null) {
            dkh.c(5, "SFPaperdollManagerStateObject", "removeApparelItemProperty() ApparelItem for item " + eec2.GUID + " was not found.");
            return false;
        }
        iud2.bd(4, this.baS());
        this.a(iud2.aWz(), (Integer)n2);
        this.aFA.c(this, iud2.aPj());
        return true;
    }

    private boolean c(eec eec2, int n2) {
        assert (eec2 != null);
        assert (eec2.GUID != null);
        iud iud2 = this.na(eec2.GUID);
        if (iud2 == null) {
            dkh.c(5, "SFPaperdollManagerStateObject", "updateApparelItemProperty() ApparelItem for item " + eec2.GUID + " was not found.");
            return false;
        }
        iud2.b(eec2);
        iud2.bd(32, this.baS());
        this.a(iud2.aWz(), (Integer)n2);
        return true;
    }

    private boolean a(kts kts2, int n2) {
        assert (kts2 != null);
        assert (kts2.br != null);
        assert (kts2.ResourceType > 0);
        lyw lyw2 = this.g(kts2.br);
        if (lyw2 == null) {
            lyw2 = new lyw();
            lyw2.th(this.bgn());
            lyw2.d(kts2);
            lyw2.bd(1, this.baS());
            this.a(lyw2);
            this.a(lyw2.aWz(), (Integer)n2);
        } else {
            lyw2.d(kts2);
            lyw2.bd(8, this.baS());
            this.a(lyw2.aWz(), (Integer)n2);
        }
        return true;
    }

    private lyw g(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (sFPaperdollConstants$LayerTypes != null);
        for (fui fui2 : this.hub.values()) {
            if (!(fui2 instanceof lyw)) continue;
            lyw lyw2 = (lyw)fui2;
            if (lyw2.csg().br != sFPaperdollConstants$LayerTypes) continue;
            return lyw2;
        }
        return null;
    }

    private boolean b(kts kts2, int n2) {
        assert (kts2 != null);
        assert (kts2.br != null);
        assert (kts2.ResourceType > 0);
        lyw lyw2 = this.g(kts2.br);
        if (lyw2 == null) {
            dkh.c(5, "SFPaperdollManagerStateObject", "removeFeatureItemProperty() FeatureItem for layer '" + kts2.WZ() + " was not found.");
            return false;
        }
        lyw2.bd(4, this.baS());
        this.a(lyw2.aWz(), (Integer)n2);
        this.aFA.c(this, lyw2.aPj());
        return true;
    }

    private boolean a(kfq kfq2, int n2) {
        assert (kfq2 != null);
        assert (kfq2.GUID != null);
        ljq ljq2 = this.nb(kfq2.GUID);
        if (ljq2 != null) {
            ljq2.us(2048);
            if (ljq2.cmJ().cRu) {
                ljq2.us(4096);
            }
            ljq2.bd(2, this.baS());
            this.a(ljq2.aWz(), (Integer)n2);
            if (this.aFA.O(this.getGUID(), ljq2.aPj())) {
                this.aFA.b(this, ljq2.aPj());
            } else {
                dkh.c(5, "SFPaperdollManagerStateObject", "createWeaponItemProperty() Could not find eventpropertytimer for itemproperty " + ljq2.cmJ().GUID);
                assert (false);
            }
            return true;
        }
        ljq2 = new ljq();
        ljq2.th(this.bgn());
        ljq2.a(kfq2);
        ljq2.bd(1, this.baS());
        this.a(ljq2);
        this.a(ljq2.aWz(), (Integer)n2);
        return true;
    }

    private ljq nb(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (fui fui2 : this.hub.values()) {
            if (!(fui2 instanceof ljq)) continue;
            ljq ljq2 = (ljq)fui2;
            if (!ljq2.cmJ().GUID.equals(sFGUID)) continue;
            return ljq2;
        }
        return null;
    }

    private boolean b(kfq kfq2, int n2) {
        assert (kfq2 != null);
        assert (kfq2.GUID != null);
        ljq ljq2 = this.nb(kfq2.GUID);
        if (ljq2 == null) {
            dkh.c(5, "SFPaperdollManagerStateObject", "removeWeaponItemProperty() WeaponItem for item " + kfq2.GUID + " was not found.");
            return false;
        }
        ljq2.bd(4, this.baS());
        this.a(ljq2.aWz(), (Integer)n2);
        this.aFA.c(this, ljq2.aPj());
        return true;
    }

    private boolean c(kfq kfq2, int n2) {
        assert (kfq2 != null);
        assert (kfq2.GUID != null);
        ljq ljq2 = this.nb(kfq2.GUID);
        if (ljq2 == null) {
            dkh.c(5, "SFPaperdollManagerStateObject", "updateWeaponItemProperty() WeaponItem for item " + kfq2.GUID + " was not found.");
            return false;
        }
        if (ljq2.cmJ().cRu != kfq2.cRu) {
            ljq2.a(kfq2);
            if (kfq2.cRu) {
                ljq2.bd(2048, this.baS());
                ljq2.us(4096);
            } else {
                ljq2.bd(4096, this.baS());
                ljq2.us(2048);
            }
            this.a(ljq2.aWz(), (Integer)n2);
        } else if (ljq2.cmJ().fgm != kfq2.fgm) {
            ljq2.a(kfq2);
            ljq2.bd(32, this.baS());
            this.a(ljq2.aWz(), (Integer)n2);
        } else {
            dkh.c(5, "SFPaperdollManagerStateObject", "updateWeaponItemProperty() Item has no changes: " + kfq2);
            return false;
        }
        return true;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "ResourceType";
            }
            case 2: {
                return "HairColor";
            }
            case 3: {
                return "SkinColor";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        int n3;
        boolean bl2;
        if (cps2.caC() != 12042) {
            dkh.c(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        boolean bl3 = false;
        egk egk2 = (egk)cps2;
        if ((egk2.RV & 1) > 0) {
            this.kD = egk2.kD;
            this.bg(2, n2);
            bl3 = true;
        }
        if ((egk2.RV & 2) > 0) {
            this.kE = egk2.kE;
            this.bg(3, n2);
            bl3 = true;
        }
        if ((egk2.RV & 4) > 0) {
            bl2 = false;
            n3 = egk2.aGI;
            switch (n3) {
                case 1: {
                    bl2 = this.a(egk2.dxc, n2);
                    break;
                }
                case 2: {
                    bl2 = this.b(egk2.dxc, n2);
                    break;
                }
                case 3: {
                    bl2 = this.c(egk2.dxc, n2);
                    break;
                }
                default: {
                    dkh.c(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid eventtype for apparelitem provided: " + n3);
                }
            }
            if (bl2) {
                bl3 = true;
            }
        }
        if ((egk2.RV & 8) > 0) {
            bl2 = false;
            n3 = egk2.aGI;
            switch (n3) {
                case 4: {
                    bl2 = this.a(egk2.cQd, n2);
                    break;
                }
                case 5: {
                    bl2 = this.b(egk2.cQd, n2);
                    break;
                }
                default: {
                    dkh.c(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid eventtype for featureitem provided: " + n3);
                }
            }
            if (bl2) {
                bl3 = true;
            }
        }
        if ((egk2.RV & 0x10) > 0) {
            bl2 = false;
            n3 = egk2.aGI;
            switch (n3) {
                case 6: {
                    bl2 = this.a(egk2.ej, n2);
                    break;
                }
                case 7: {
                    bl2 = this.b(egk2.ej, n2);
                    break;
                }
                case 8: {
                    bl2 = this.c(egk2.ej, n2);
                    break;
                }
                default: {
                    dkh.c(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid eventtype for weaponitem provided: " + n3);
                }
            }
            if (bl2) {
                bl3 = true;
            }
        }
        if (bl3) {
            this.baU();
        } else {
            dkh.c(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    public void nb(int n2) {
        Integer n3 = new Integer(n2);
        fui fui2 = this.wE(n2);
        if (fui2 == null) {
            dkh.c(5, "SFPaperdollManagerStateObject", "notifyEventPropertyTimerTimedOut() EventProperty " + n2 + " was not found.");
            return;
        }
        this.b(fui2);
        this.e(n3);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.ResourceType;
                return kyx2;
            }
            case 2: {
                vk vk2 = new vk();
                vk2.tj = n2;
                vk2.TY = this.kD;
                return vk2;
            }
            case 3: {
                vk vk3 = new vk();
                vk3.tj = n2;
                vk3.TY = this.kE;
                return vk3;
            }
        }
        return super.h(n2, n3);
    }
}

