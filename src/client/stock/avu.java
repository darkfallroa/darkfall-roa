// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class avu
extends aws {
    private int ResourceType = 0;
    private SFColorRGBA gsx = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    private SFColorRGBA gsy = new SFColorRGBA(1.0f, 1.0f, 1.0f);

    public avu() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.PAPERDOLL_MANAGER;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public void aab(SFColorRGBA sFColorRGBA) {
        this.gsy = sFColorRGBA;
    }

    public void aac(SFColorRGBA sFColorRGBA) {
        this.gsx = sFColorRGBA;
    }

    private boolean aaa(cov cov2, int n) {
        assert (cov2 != null);
        assert (cov2.GUID != null);
        auf auf2 = this.ain(cov2.GUID);
        if (auf2 != null) {
            auf2.aaa(cov2);
            auf2.abn(2, this.cco());
            this.aaa(auf2.cba(), (Integer)n);
            if (this.dfl.aah(this.cci(), auf2.caz())) {
                this.dfl.aaa(this, auf2.caz());
            } else {
                nhv.aav(5, "SFPaperdollManagerStateObject", "createApparelItemProperty() Could not find eventpropertytimer for itemproperty " + String.valueOf(auf2.bzw().GUID));
                assert (false);
            }
            return true;
        }
        auf2 = new auf();
        auf2.aly(this.cdb());
        auf2.aaa(cov2);
        auf2.abn(1, this.cco());
        this.aaa(auf2);
        this.aaa(auf2.cba(), (Integer)n);
        return true;
    }

    private auf ain(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (auw auw2 : this.hac.values()) {
            if (!(auw2 instanceof auf)) continue;
            auf auf2 = (auf)auw2;
            if (!auf2.bzw().GUID.equals(sFGUID)) continue;
            return auf2;
        }
        return null;
    }

    private boolean aab(cov cov2, int n) {
        assert (cov2 != null);
        assert (cov2.GUID != null);
        auf auf2 = this.ain(cov2.GUID);
        if (auf2 == null) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "removeApparelItemProperty() ApparelItem for item " + String.valueOf(cov2.GUID) + " was not found.");
            return false;
        }
        auf2.abn(4, this.cco());
        this.aaa(auf2.cba(), (Integer)n);
        this.dfl.aab(this, auf2.caz());
        return true;
    }

    private boolean aac(cov cov2, int n) {
        assert (cov2 != null);
        assert (cov2.GUID != null);
        auf auf2 = this.ain(cov2.GUID);
        if (auf2 == null) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "updateApparelItemProperty() ApparelItem for item " + String.valueOf(cov2.GUID) + " was not found.");
            return false;
        }
        if (!auf2.bzw().qno.equals(cov2.qno)) {
            auf2.aaa(cov2);
            auf2.abn(1, this.cco());
            this.aaa(auf2.cba(), (Integer)n);
        } else if (auf2.bzw().qmg != cov2.qmg || !auf2.bzw().qmh.equalsIgnoreCase(cov2.qmh)) {
            auf2.aaa(cov2);
            auf2.abn(32, this.cco());
            this.aaa(auf2.cba(), (Integer)n);
        } else {
            return false;
        }
        return true;
    }

    private boolean aaa(cpf cpf2, int n) {
        assert (cpf2 != null);
        assert (cpf2.hdo != null);
        assert (cpf2.ResourceType > 0);
        avb avb2 = this.aab(cpf2.hdo);
        if (avb2 == null) {
            avb2 = new avb();
            avb2.aly(this.cdb());
            avb2.aaa(cpf2);
            avb2.abn(1, this.cco());
            this.aaa(avb2);
            this.aaa(avb2.cba(), (Integer)n);
        } else {
            avb2.aaa(cpf2);
            avb2.abn(8, this.cco());
            this.aaa(avb2.cba(), (Integer)n);
        }
        return true;
    }

    private avb aab(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (sFPaperdollConstants$LayerTypes != null);
        for (auw auw2 : this.hac.values()) {
            if (!(auw2 instanceof avb)) continue;
            avb avb2 = (avb)auw2;
            if (avb2.cbe().hdo != sFPaperdollConstants$LayerTypes) continue;
            return avb2;
        }
        return null;
    }

    private boolean aab(cpf cpf2, int n) {
        assert (cpf2 != null);
        assert (cpf2.hdo != null);
        assert (cpf2.ResourceType > 0);
        avb avb2 = this.aab(cpf2.hdo);
        if (avb2 == null) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "removeFeatureItemProperty() FeatureItem for layer '" + cpf2.ciz() + " was not found.");
            return false;
        }
        avb2.abn(4, this.cco());
        this.aaa(avb2.cba(), (Integer)n);
        this.dfl.aab(this, avb2.caz());
        return true;
    }

    private boolean aaa(cqd cqd2, int n) {
        assert (cqd2 != null);
        assert (cqd2.GUID != null);
        awz awz2 = this.aio(cqd2.GUID);
        if (awz2 != null) {
            awz2.ama(2048);
            if (awz2.cdf().gph) {
                awz2.ama(4096);
            }
            awz2.abn(2, this.cco());
            this.aaa(awz2.cba(), (Integer)n);
            if (this.dfl.aah(this.cci(), awz2.caz())) {
                this.dfl.aaa(this, awz2.caz());
            } else {
                nhv.aav(5, "SFPaperdollManagerStateObject", "createWeaponItemProperty() Could not find eventpropertytimer for itemproperty " + String.valueOf(awz2.cdf().GUID));
                assert (false);
            }
            return true;
        }
        awz2 = new awz();
        awz2.aly(this.cdb());
        awz2.aaa(cqd2);
        awz2.abn(1, this.cco());
        this.aaa(awz2);
        this.aaa(awz2.cba(), (Integer)n);
        return true;
    }

    private awz aio(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (auw auw2 : this.hac.values()) {
            if (!(auw2 instanceof awz)) continue;
            awz awz2 = (awz)auw2;
            if (!awz2.cdf().GUID.equals(sFGUID)) continue;
            return awz2;
        }
        return null;
    }

    private boolean aab(cqd cqd2, int n) {
        assert (cqd2 != null);
        assert (cqd2.GUID != null);
        awz awz2 = this.aio(cqd2.GUID);
        if (awz2 == null) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "removeWeaponItemProperty() WeaponItem for item " + String.valueOf(cqd2.GUID) + " was not found.");
            return false;
        }
        awz2.abn(4, this.cco());
        this.aaa(awz2.cba(), (Integer)n);
        this.dfl.aab(this, awz2.caz());
        return true;
    }

    private boolean aac(cqd cqd2, int n) {
        assert (cqd2 != null);
        assert (cqd2.GUID != null);
        awz awz2 = this.aio(cqd2.GUID);
        if (awz2 == null) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "updateWeaponItemProperty() WeaponItem for item " + String.valueOf(cqd2.GUID) + " was not found.");
            return false;
        }
        if (awz2.cdf().gph != cqd2.gph) {
            awz2.aaa(cqd2);
            if (cqd2.gph) {
                awz2.abn(2048, this.cco());
                awz2.ama(4096);
            } else {
                awz2.abn(4096, this.cco());
                awz2.ama(2048);
            }
            this.aaa(awz2.cba(), (Integer)n);
        } else if (awz2.cdf().qmg != cqd2.qmg) {
            awz2.aaa(cqd2);
            awz2.abn(32, this.cco());
            this.aaa(awz2.cba(), (Integer)n);
        } else if (!awz2.cdf().qno.equals(cqd2.qno)) {
            awz2.aaa(cqd2);
            awz2.abn(1, this.cco());
            this.aaa(awz2.cba(), (Integer)n);
        } else {
            nhv.aav(5, "SFPaperdollManagerStateObject", "updateWeaponItemProperty() Item has no changes: " + String.valueOf(cqd2));
            return false;
        }
        return true;
    }

    @Override
    public String ald(int n) {
        switch (n) {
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
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        int n2;
        boolean bl;
        if (hec2.kor() != 12042) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        boolean bl2 = false;
        heg heg2 = (heg)hec2;
        if ((heg2.afnn & 1) > 0) {
            this.gsx = heg2.gsx;
            this.abo(2, n);
            bl2 = true;
        }
        if ((heg2.afnn & 2) > 0) {
            this.gsy = heg2.gsy;
            this.abo(3, n);
            bl2 = true;
        }
        if ((heg2.afnn & 4) > 0) {
            bl = false;
            n2 = heg2.goz;
            switch (n2) {
                case 1: {
                    bl = this.aaa(heg2.qnd, n);
                    break;
                }
                case 2: {
                    bl = this.aab(heg2.qnd, n);
                    break;
                }
                case 3: {
                    bl = this.aac(heg2.qnd, n);
                    break;
                }
                default: {
                    nhv.aav(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid eventtype for apparelitem provided: " + n2);
                }
            }
            if (bl) {
                bl2 = true;
            }
        }
        if ((heg2.afnn & 8) > 0) {
            bl = false;
            n2 = heg2.goz;
            switch (n2) {
                case 4: {
                    bl = this.aaa(heg2.qnr, n);
                    break;
                }
                case 5: {
                    bl = this.aab(heg2.qnr, n);
                    break;
                }
                default: {
                    nhv.aav(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid eventtype for featureitem provided: " + n2);
                }
            }
            if (bl) {
                bl2 = true;
            }
        }
        if ((heg2.afnn & 0x10) > 0) {
            bl = false;
            n2 = heg2.goz;
            switch (n2) {
                case 6: {
                    bl = this.aaa(heg2.qmu, n);
                    break;
                }
                case 7: {
                    bl = this.aab(heg2.qmu, n);
                    break;
                }
                case 8: {
                    bl = this.aac(heg2.qmu, n);
                    break;
                }
                default: {
                    nhv.aav(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Invalid eventtype for weaponitem provided: " + n2);
                }
            }
            if (bl) {
                bl2 = true;
            }
        }
        if (bl2) {
            this.ccr();
        } else {
            nhv.aav(5, "SFPaperdollManagerStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    public void alg(int n) {
        Integer n2 = new Integer(n);
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            nhv.aav(5, "SFPaperdollManagerStateObject", "notifyEventPropertyTimerTimedOut() EventProperty " + n + " was not found.");
            return;
        }
        this.aab(auw2);
        this.aaj(n2);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.ResourceType;
                return asn2;
            }
            case 2: {
                asi asi2 = new asi();
                asi2.dhv = n;
                asi2.glo = this.gsx;
                return asi2;
            }
            case 3: {
                asi asi3 = new asi();
                asi3.dhv = n;
                asi3.glo = this.gsy;
                return asi3;
            }
        }
        return super.abi(n, n2);
    }
}

