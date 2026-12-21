// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;

public class aur
extends avx {
    private boolean gqy = false;
    private cnw gqz = new cnw();

    public aur() {
        super(5);
        this.gyt = SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT;
    }

    public aur(int n) {
        super(n);
        this.gyt = SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT;
    }

    public void afb(boolean bl) {
        this.gqy = bl;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "AlternativeAttackEnabled";
            }
            case 4: {
                return "ObjectState";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        boolean bl;
        if (hec2 instanceof hej) {
            super.aaa(hec2, n);
            return;
        }
        if (!(hec2 instanceof hds)) {
            nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        boolean bl2 = false;
        hds hds2 = (hds)hec2;
        if ((hds2.afnn & 1) > 0) {
            if (this.gqy == hds2.gqy) {
                return;
            }
            this.gqy = hds2.gqy;
            return;
        }
        if ((hds2.afnn & 2) > 0) {
            if (hds2.gqz == null) {
                nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage() ObjectState is null.");
                return;
            }
            if (this.gqz.gnk() == hds2.gqz.gnk()) {
                return;
            }
            this.gqz.bfr(hds2.gqz.gnk());
            this.abo(4, n);
            bl2 = true;
        }
        if ((hds2.afnn & 4) > 0) {
            if (hds2.goz <= 0) {
                nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage(BLOCKING_ITEM) EventType is invalid.");
                return;
            }
            bl = false;
            switch (hds2.goz) {
                case 1: {
                    if (hds2.akjb instanceof dil) {
                        bl = this.aaa((dil)hds2.akjb, n);
                        break;
                    }
                    bl = this.aaa((dim)hds2.akjb, n);
                    break;
                }
                case 2: {
                    if (hds2.akjb instanceof dil) {
                        bl = this.aab((dil)hds2.akjb, n);
                        break;
                    }
                    bl = this.aab((dim)hds2.akjb, n);
                    break;
                }
                default: {
                    nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Invalid EventType provided for blockingitem.");
                    nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() " + String.valueOf(hds2.akjb));
                }
            }
            if (bl) {
                bl2 = true;
            }
        }
        if ((hds2.afnn & 8) > 0) {
            if (hds2.goz <= 0) {
                nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage(SKILL_EXTENSION) EventType is invalid.");
                return;
            }
            bl = false;
            switch (hds2.goz) {
                case 3: {
                    bl = this.aaa(hds2.akjc, n);
                    break;
                }
                case 5: {
                    bl = this.aab(hds2.akjc, n);
                    break;
                }
                case 4: {
                    bl = this.aac(hds2.akjc, n);
                    break;
                }
                default: {
                    nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Invalid EventType provided for skillextension.");
                    nhv.aav(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() " + String.valueOf(hds2.akjc));
                }
            }
            if (bl) {
                bl2 = true;
            }
        }
        if (bl2) {
            this.ccr();
        } else {
            nhv.aav(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    public final void alg(int n) {
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            nhv.aav(5, "SFCreatureObjectStateObject", "notifyEventPropertyTimerTimedOut() Invalid PropertyID provided: " + n);
            return;
        }
        if (auw2 instanceof aui) {
            aui aui2 = (aui)auw2;
            this.aab(aui2);
            this.aaj(aui2.cba());
        } else if (auw2 instanceof awe) {
            awe awe2 = (awe)auw2;
            this.aab(awe2);
            this.aaj(awe2.cba());
        } else {
            super.alg(n);
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asf asf2 = new asf();
                asf2.dhv = n;
                asf2.cxf = this.gqy;
                return asf2;
            }
            case 4: {
                aso aso2 = new aso();
                aso2.dhv = n;
                if (this.gqz != null) {
                    aso2.glr = this.gqz.gnp();
                }
                return aso2;
            }
        }
        return super.abi(n, n2);
    }

    private boolean aaa(dil dil2, int n) {
        assert (dil2 != null);
        auj auj2 = this.aaa(dil2.xap, dil2.xau, dil2.xav, dil2.xaw);
        if (auj2 != null) {
            auj2.aaz(dil2.xau);
            auj2.aba(dil2.xav);
            auj2.abn(2, this.cco());
            this.aaa(auj2.cba(), (Integer)n);
            if (this.dfl.aah(this.cci(), auj2.caz())) {
                this.dfl.aaa(this, auj2.caz());
            } else {
                nhv.aav(5, "SFCreatureObjectStateObject", "createBlockingItemGroupProperty() Could not find eventpropertytimer for blockingitem for skill '" + dil2.isk() + "'");
                assert (false);
            }
            return true;
        }
        auj2 = new auj();
        auj2.aly(this.cdb());
        auj2.ali(dil2.xap);
        auj2.aaz(dil2.xau);
        auj2.aba(dil2.xav);
        auj2.alk(dil2.xaw.ordinal());
        auj2.aew(dil2.xax);
        auj2.abn(1, this.cco());
        this.aaa(auj2);
        this.aaa(auj2.cba(), (Integer)n);
        return true;
    }

    private auj aaa(int n, double d, double d2, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        assert (n > 0);
        assert (d > 0.0);
        assert (d2 > 0.0);
        assert (sFSkillConstants$BlockingGroupTypes != null);
        int n2 = sFSkillConstants$BlockingGroupTypes.ordinal();
        for (auw auw2 : this.hac.values()) {
            auj auj2;
            if (!(auw2 instanceof auj) || (auj2 = (auj)auw2).cah() != n || auj2.cai() != d || auj2.caj() != d2 || auj2.cak() != n2) continue;
            return auj2;
        }
        return null;
    }

    private boolean aab(dil dil2, int n) {
        assert (dil2 != null);
        auj auj2 = this.aaa(dil2.xap, dil2.xau, dil2.xav, dil2.xaw);
        if (auj2 == null) {
            nhv.aav(5, "SFCreatureObjectStateObject", "removeBlockingItemGroupProperty() BlockingItem for skill '" + dil2.isk() + "' was not found.");
            return false;
        }
        auj2.abn(4, this.cco());
        this.aaa(auj2.cba(), (Integer)n);
        this.dfl.aab(this, auj2.caz());
        return true;
    }

    private boolean aaa(dim dim2, int n) {
        assert (dim2 != null);
        auk auk2 = this.abk(dim2.xap, dim2.xay);
        if (auk2 != null) {
            auk2.aaz(dim2.xau);
            auk2.aba(dim2.xav);
            auk2.abn(2, this.cco());
            this.aaa(auk2.cba(), (Integer)n);
            if (this.dfl.aah(this.cci(), auk2.caz())) {
                this.dfl.aaa(this, auk2.caz());
            } else {
                nhv.aav(5, "SFCreatureObjectStateObject", "createBlockingItemSingleProperty() Could not find eventpropertytimer for blockingitem for skill '" + dim2.isk() + "'");
                assert (false);
            }
            return true;
        }
        auk2 = new auk();
        auk2.aly(this.cdb());
        auk2.ali(dim2.xap);
        auk2.aaz(dim2.xau);
        auk2.aba(dim2.xav);
        auk2.all(dim2.xay);
        auk2.abn(1, this.cco());
        this.aaa(auk2);
        this.aaa(auk2.cba(), (Integer)n);
        return true;
    }

    private auk abk(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        for (auw auw2 : this.hac.values()) {
            auk auk2;
            if (!(auw2 instanceof auk) || (auk2 = (auk)auw2).cah() != n || auk2.cal() != n2) continue;
            return auk2;
        }
        return null;
    }

    private boolean aab(dim dim2, int n) {
        assert (dim2 != null);
        auk auk2 = this.abk(dim2.xap, dim2.xay);
        if (auk2 == null) {
            nhv.aav(5, "SFCreatureObjectStateObject", "removeBlockingItemSingleProperty() BlockingItem for skill '" + dim2.isk() + "' was not found.");
            return false;
        }
        auk2.abn(4, this.cco());
        this.aaa(auk2.cba(), (Integer)n);
        this.dfl.aab(this, auk2.caz());
        return true;
    }

    private boolean aaa(SFSkillExtension sFSkillExtension, int n) {
        assert (sFSkillExtension != null);
        awe awe2 = this.alr(sFSkillExtension.xqv);
        if (awe2 != null) {
            awe2.aaj(sFSkillExtension.jaa());
            awe2.abn(2, this.cco());
            this.aaa(awe2.cba(), (Integer)n);
            if (this.dfl.aah(this.cci(), awe2.caz())) {
                this.dfl.aaa(this, awe2.caz());
            } else {
                nhv.aav(5, "SFCreatureObjectStateObject", "createSkillExtensionProperty() Could not find eventpropertytimer for skillextension for skill '" + sFSkillExtension.getSkillName() + "'");
                assert (false);
            }
            return true;
        }
        awe2 = new awe();
        awe2.aly(this.cdb());
        awe2.aep(sFSkillExtension.xqv);
        awe2.aaj(sFSkillExtension.jaa());
        awe2.abn(1, this.cco());
        this.aaa(awe2);
        this.aaa(awe2.cba(), (Integer)n);
        return true;
    }

    private awe alr(int n) {
        assert (n > 0);
        for (auw auw2 : this.hac.values()) {
            awe awe2;
            if (!(auw2 instanceof awe) || (awe2 = (awe)auw2).aod() != n) continue;
            return awe2;
        }
        return null;
    }

    private boolean aab(SFSkillExtension sFSkillExtension, int n) {
        assert (sFSkillExtension != null);
        awe awe2 = this.alr(sFSkillExtension.xqv);
        if (awe2 == null) {
            nhv.aav(5, "SFCreatureObjectStateObject", "removeSkillExtensionProperty() SkillExtension for skill '" + sFSkillExtension.getSkillName() + "' was not found.");
            return false;
        }
        awe2.abn(4, this.cco());
        this.aaa(awe2.cba(), (Integer)n);
        this.dfl.aab(this, awe2.caz());
        return true;
    }

    private boolean aac(SFSkillExtension sFSkillExtension, int n) {
        assert (sFSkillExtension != null);
        awe awe2 = this.alr(sFSkillExtension.xqv);
        if (awe2 == null) {
            nhv.aav(5, "SFCreatureObjectStateObject", "updateSkillExtensionProperty() SkillExtension for skill '" + sFSkillExtension.getSkillName() + "' was not found.");
            return false;
        }
        awe2.aaj(sFSkillExtension.jaa());
        awe2.abn(8, this.cco());
        this.aaa(awe2.cba(), (Integer)n);
        return true;
    }
}

