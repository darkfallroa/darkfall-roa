// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class ceg
extends cdb {
    private static final int oqj = 1000000000;
    private static final int oqk = 1000;
    private static final int oql = 1000000;
    private ccq oqm = null;

    public ceg() {
        this(true);
    }

    public ceg(boolean bl) {
        super(bl ? 8 : 0);
        this.setObjectType(63);
    }

    public final ccq fqm() {
        return this.oqm;
    }

    @Override
    public final boolean aaa(ceh ceh2, cem cem2) {
        assert (!this.Initialized);
        if (ceh2 == null) {
            return false;
        }
        if (cem2 == null) {
            return false;
        }
        if (this.oie.atl(ceh2.getGUID())) {
            return false;
        }
        if (ceh2 instanceof cen && ((cen)ceh2).getResourceType() == SFResourceConstants.ukv) {
            return false;
        }
        if (ceh2 instanceof cen) {
            return this.aaa((cen)ceh2, this.oie.fri(), true);
        }
        if (ceh2 instanceof cfb) {
            return this.aaa((cfb)ceh2, this.oie.fri(), true);
        }
        return super.aaa(ceh2, cem2);
    }

    public final void ahm(float f) {
        assert (f > 0.0f);
        for (cem cem2 : this.oie.fqr().values()) {
            if (!(cem2.frw() instanceof cen)) continue;
            cen cen2 = (cen)cem2.frw();
            float f2 = 0.0f;
            f2 = (int)(cen2.cbu() * 2.0f);
            cen2.abs(f2);
            hep hep2 = (hep)this.MessageDelegator.aap(12050, this.GUID, net.boyy);
            hep2.goz = 10;
            hep2.akmg = 1;
            hep2.ili = cen2.getGUID();
            hep2.gpi = cen2.cbu();
            this.MessageDelegator.abc(hep2);
        }
    }

    @Override
    protected final void fmp() {
        assert (this.Initialized);
        super.fmp();
        if (this.oii) {
            cem cem2 = this.oie.fri();
            this.oie.fqu();
            cem cem3 = this.oie.fri();
            cem3.frw().ath(this.GUID);
            this.fqn();
            this.aaa(cem2, cem3);
        }
    }

    private void aaa(cem cem2, cem cem3) {
        assert (cem2 != null);
        assert (cem3 != null);
        if (!cem2.frx()) {
            return;
        }
        List list = cem2.frv();
        for (int i = 0; i < list.size(); ++i) {
            cem cem4 = (cem)list.get(i);
            if (cem4.frw() instanceof cen) {
                this.aaa((cen)cem4.frw(), cem3, false);
                continue;
            }
            if (!(cem4.frw() instanceof cfb)) continue;
            this.aaa((cfb)cem4.frw(), cem3, false);
        }
    }

    private void fqn() {
        assert (this.Initialized);
        assert (this.oie.fri() != null);
        this.oqm = new ccq();
        this.oqm.aai(SFResourceConstants.ukv);
        this.oqm.ath(this.MessageDelegator.kbu());
        this.oqm.akx(0);
        this.oqm.aen(null);
        this.oqm.bbl(0);
        this.aab(this.oqm, this.oie.fri());
        this.oqm.akx(1000000);
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 7937: {
                this.aaa((fuq)fwj2);
                break;
            }
            case 7938: {
                this.aaa((fur)fwj2);
                break;
            }
            case 7940: {
                this.aaa((fws)fwj2);
                break;
            }
            case 7953: {
                this.aaa((fvy)fwj2);
                break;
            }
            case 7939: {
                this.aaa((fvf)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    private void aaa(fws fws2) {
        assert (this.Initialized);
        assert (this.oii);
        if (fws2.ili == null) {
            return;
        }
        if (fws2.ord == null) {
            return;
        }
        boolean bl = true;
        SFGUID sFGUID = fws2.ili;
        ceh ceh2 = this.ary(sFGUID);
        if (ceh2 == null) {
            bl = false;
        } else if (!this.oig.aab(sFGUID, fws2.ord)) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fws2.aej(), 2, false, fws2.hqo());
            return;
        }
        boolean bl2 = false;
        bl2 = ceh2 instanceof cen ? this.aaa((cen)ceh2) : (ceh2 instanceof cfb ? this.aaa((cfb)ceh2) : false);
        if (bl2) {
            this.aaa(fws2.aej(), 2, true, fws2.hqo());
            if (fws2.aikj) {
                ceo ceo2 = new ceo();
                ceo2.orf = ceh2;
                fwt fwt2 = (fwt)this.MessageDelegator.aap(7941, this.GUID, fws2.aej());
                this.MessageDelegator.aab(fws2, fwt2);
                fwt2.aikk = ceo2;
                this.MessageDelegator.abd(fwt2);
            }
        } else {
            this.aaa(fws2.aej(), 2, false, fws2.hqo());
        }
    }

    private void aan(int n, SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.oii);
        hep hep2 = (hep)this.MessageDelegator.aap(12050, this.GUID, net.boyy);
        hep2.goz = 4;
        hep2.akmg = n;
        hep2.ili = sFGUID;
        this.MessageDelegator.abc(hep2);
    }

    public final boolean bcq(int n) {
        assert (this.Initialized);
        assert (this.oqm != null);
        assert (this.oqm.getResourceType() == SFResourceConstants.ukv);
        assert (this.oqm.byd() >= 0);
        assert (n != 0);
        if (n < 0) assert (this.oqm.byd() >= n);
        this.oqm.akx(this.oqm.byd() + n);
        if (this.oqm.byd() >= 1000000000) {
            this.oqm.akx(this.oqm.byd() - 1000000);
        } else if (this.oqm.byd() <= 1000) {
            this.oqm.akx(this.oqm.byd() + 1000000);
        }
        return true;
    }

    private void aaa(fvf fvf2) {
        assert (this.Initialized);
        assert (this.oqm != null);
        assert (this.oqm.getGUID() != null);
        if (fvf2.ili == null) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() ItemGUID is null.");
            return;
        }
        if (fvf2.ord == null) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() ItemLockID is null.");
            return;
        }
        if (fvf2.aihh == 0) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() QuantityChange is invalid.");
            return;
        }
        boolean bl = true;
        ccq ccq2 = (ccq)this.ary(fvf2.ili);
        if (ccq2 == null) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() CurrencyItem " + String.valueOf(fvf2.ili) + " was not found.");
            bl = false;
        } else if (!this.oqm.getGUID().equals(ccq2.getGUID())) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() CurrencyItem.GUID=" + String.valueOf(this.oqm.getGUID()) + " Item.GUID=" + String.valueOf(fvf2.ili));
            bl = false;
        } else if (this.oqm.byd() <= 0) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() CurrencyItem " + String.valueOf(fvf2.ili) + " has invalid quantity. Quantity=" + this.oqm.byd());
            bl = false;
        } else if (fvf2.aihh < 0 && this.oqm.byd() < -fvf2.aihh) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() Item " + String.valueOf(fvf2.ili) + " does not have enough quantity.");
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() Item.Quantity=" + this.oqm.byd() + " QuantityChange=" + fvf2.aihh);
            bl = false;
        } else if (!this.oig.aab(fvf2.ili, fvf2.ord)) {
            nhv.aav(5, "SFInventoryVendor", "handleCurrencyQuantityChangeMessage() ItemLock " + String.valueOf(fvf2.ord) + " is invalid for item " + String.valueOf(fvf2.ili));
            bl = false;
        }
        if (!bl) {
            this.aaa(fvf2.aej(), 15, false, fvf2.hqo());
            return;
        }
        boolean bl2 = this.bcq(fvf2.aihh);
        this.aaa(fvf2.aej(), 15, bl2, fvf2.hqo());
    }

    public final cen atf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        ceh ceh2 = this.ary(sFGUID);
        if (ceh2 == null) {
            return null;
        }
        if (ceh2 instanceof cen) {
            return (cen)ceh2;
        }
        return null;
    }

    private void aaa(fuq fuq2) {
        assert (this.Initialized);
        assert (this.oii);
        if (fuq2.ili == null) {
            return;
        }
        if (fuq2.aigt == null) {
            return;
        }
        boolean bl = true;
        if (this.arx(fuq2.ili)) {
            bl = false;
        } else if (!this.oig.aab(this.GUID, fuq2.aigt)) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fuq2.aej(), 1, false, fuq2.hqo());
            return;
        }
        cen cen2 = new cen();
        cen2.ath(fuq2.ili);
        cen2.aai(fuq2.ResourceType);
        cen2.akx(fuq2.gjm);
        cen2.abs(fuq2.gpi);
        cen2.abp(fuq2.god);
        boolean bl2 = this.aaa(cen2, this.oie.fri(), false);
        this.aaa(fuq2.aej(), 1, bl2, fuq2.hqo());
    }

    private void aaa(fvy fvy2) {
        assert (this.Initialized);
        if (fvy2.ili == null) {
            return;
        }
        if (fvy2.ord == null) {
            return;
        }
        if (fvy2.aiic <= 0) {
            return;
        }
        boolean bl = true;
        cen cen2 = this.atf(fvy2.ili);
        if (cen2 == null) {
            bl = false;
        } else if (cen2.byd() < fvy2.aiic) {
            bl = false;
        } else if (!this.oig.aab(fvy2.ili, fvy2.ord)) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fvy2.aej(), 7, false, fvy2.hqo());
            return;
        }
        boolean bl2 = this.aaa(cen2, fvy2.aiic);
        this.aaa(fvy2.aej(), 7, bl2, fvy2.hqo());
        if (fvy2.aiid) {
            cen cen3 = (cen)cen2.fsj();
            cen3.ath(null);
            cen3.akx(fvy2.aiic);
            fvz fvz2 = (fvz)this.MessageDelegator.aap(7954, this.GUID, fvy2.aej());
            this.MessageDelegator.aab(fvy2, fvz2);
            fvz2.orf = cen3;
            this.MessageDelegator.abd(fvz2);
        }
    }

    private boolean aaa(cen cen2, cem cem2, boolean bl) {
        assert (cen2 != null);
        assert (cem2 != null);
        assert (cen2.cbu() > 0.0f);
        this.aab(cen2, cem2);
        if (bl) {
            return true;
        }
        if (this.oii) {
            hep hep2 = (hep)this.MessageDelegator.aap(12050, this.GUID, net.boyy);
            hep2.goz = 1;
            hep2.akmg = 1;
            hep2.ili = cen2.getGUID();
            hep2.ResourceType = cen2.getResourceType();
            hep2.gjm = cen2.byd();
            hep2.gpi = cen2.cbu();
            hep2.god = cen2.cat();
            hep2.Skin = cen2.wml();
            this.MessageDelegator.abc(hep2);
        }
        return true;
    }

    private boolean aaa(cen cen2, int n) {
        assert (this.Initialized);
        assert (cen2 != null);
        assert (cen2.byd() >= n);
        assert (n > 0);
        cen2.akx(cen2.byd() - n);
        assert (cen2.byd() >= 0);
        if (cen2.byd() != 0) {
            hep hep2 = (hep)this.MessageDelegator.aap(12050, this.GUID, net.boyy);
            hep2.goz = 18;
            hep2.akmg = 1;
            hep2.ili = cen2.getGUID();
            hep2.gjm = cen2.byd();
            this.MessageDelegator.abc(hep2);
        }
        return true;
    }

    private boolean aaa(cen cen2) {
        assert (this.Initialized);
        assert (cen2 != null);
        boolean bl = this.arz(cen2.getGUID());
        if (bl && this.oii) {
            this.aan(1, cen2.getGUID());
        }
        return bl;
    }

    public final cfb atg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        ceh ceh2 = this.ary(sFGUID);
        if (ceh2 == null) {
            return null;
        }
        if (ceh2 instanceof cfb) {
            return (cfb)ceh2;
        }
        return null;
    }

    private void aaa(fur fur2) {
        assert (this.Initialized);
        assert (this.oii);
        if (fur2.ili == null) {
            return;
        }
        if (fur2.aigt == null) {
            return;
        }
        boolean bl = true;
        if (this.arx(fur2.ili)) {
            bl = false;
        } else if (!this.oig.aab(this.GUID, fur2.aigt)) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fur2.aej(), 1, false, fur2.hqo());
            return;
        }
        cfb cfb2 = new cfb();
        cfb2.ath(fur2.ili);
        cfb2.aep(fur2.SkillType);
        cfb2.abx(fur2.SkillLevel);
        cfb2.abs(fur2.gpi);
        boolean bl2 = this.aaa(cfb2, this.oie.fri(), false);
        this.aaa(fur2.aej(), 1, bl2, fur2.hqo());
    }

    private boolean aaa(cfb cfb2, cem cem2, boolean bl) {
        assert (cfb2 != null);
        assert (cem2 != null);
        assert (cfb2.cbu() > 0.0f);
        this.aab(cfb2, cem2);
        if (bl) {
            return true;
        }
        if (this.oii) {
            hep hep2 = (hep)this.MessageDelegator.aap(12050, this.GUID, net.boyy);
            hep2.goz = 1;
            hep2.akmg = 2;
            hep2.ili = cfb2.getGUID();
            hep2.SkillType = cfb2.aod();
            hep2.SkillLevel = cfb2.cce();
            hep2.gpi = cfb2.cbu();
            this.MessageDelegator.abc(hep2);
        }
        return true;
    }

    private boolean aaa(cfb cfb2) {
        assert (this.Initialized);
        assert (cfb2 != null);
        boolean bl = this.arz(cfb2.getGUID());
        if (bl && this.oii) {
            this.aan(2, cfb2.getGUID());
        }
        return bl;
    }

    @Override
    protected void aaa(asq asq2) {
        assert (asq2 != null);
        if (asq2.dhv < 160) {
            super.aaa(asq2);
            return;
        }
        switch (asq2.glt) {
            case 25: {
                this.aaa((atp)asq2);
                break;
            }
            case 33: {
                this.aaa((atw)asq2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(atp atp2) {
        cen cen2;
        assert (atp2 != null);
        atp2.GUID = this.asb(atp2.GUID);
        boolean bl = false;
        if ((atp2.goz & 1) > 0) {
            cen2 = new cen();
            cen2.ath(atp2.GUID);
            cen2.aai(atp2.ResourceType);
            cen2.akx(atp2.gjm);
            cen2.abs(atp2.gpi);
            cen2.abp(atp2.god);
            cen2.cii(atp2.Skin);
            this.aaa(cen2, this.oie.fri(), false);
            bl = true;
        }
        if ((atp2.goz & 8) > 0) {
            cen2 = (cen)this.ary(atp2.GUID);
            if (cen2 == null) {
                return;
            }
            if ((atp2.goz & 0x80) > 0) {
                cen2.akx(atp2.gjm);
            }
            if ((atp2.goz & 0x10) > 0) {
                cen2.abs(atp2.gpi);
            }
            bl = true;
        }
        if ((atp2.goz & 4) > 0) {
            cen2 = (cen)this.ary(atp2.GUID);
            if (cen2 == null) {
                return;
            }
            this.aaa(cen2);
            bl = true;
        }
        if (bl) {
            this.bbp(1);
        }
    }

    private void aaa(atw atw2) {
        cfb cfb2;
        assert (atw2 != null);
        atw2.GUID = this.asb(atw2.GUID);
        if ((atw2.goz & 1) > 0) {
            cfb2 = new cfb();
            cfb2.ath(atw2.GUID);
            cfb2.aep(atw2.SkillType);
            cfb2.abx(atw2.SkillLevel);
            cfb2.abs(atw2.gpi);
            this.aaa(cfb2, this.oie.fri(), false);
        }
        if ((atw2.goz & 8) > 0) {
            cfb2 = (cfb)this.ary(atw2.GUID);
            if (cfb2 == null) {
                return;
            }
            cfb2.abx(atw2.SkillLevel);
            cfb2.abs(atw2.gpi);
        }
        if ((atw2.goz & 4) > 0) {
            cfb2 = (cfb)this.ary(atw2.GUID);
            if (cfb2 == null) {
                return;
            }
            this.aaa(cfb2);
        }
    }
}

