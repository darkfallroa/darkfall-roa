// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cdi
extends ceh {
    private static final nhi cnld = new nhl("enchanting_transmute_gem_postfix", 1);
    private int ResourceType = 0;
    private int hij = 0;
    private String ont = "";
    private String onu = null;
    private afm[] onv;
    private int gpd = 0;
    private int gjm = 0;
    private SFPaperdollConstants$LayerTypes hdo = null;
    private int gpg = -1;
    private int gpe = -1;
    private SFGUID jih = null;
    private boolean gph = true;
    private boolean onw = false;
    private List onx = null;

    public cdi() {
        this.abp(0.0f);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int fnm() {
        return this.adj(12608);
    }

    public int cbi() {
        return this.gpd;
    }

    public void ami(int n) {
        this.gpd = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        assert (this.gjm >= 0);
        if (n < 0) {
            nhv.aav(5, "SFInventoryItem", "setQuantity() Quantity is invalid: " + n);
            nhv.aav(5, "SFInventoryItem", "setQuantity() " + this.toString());
            assert (false);
            return;
        }
        this.gjm = n;
    }

    public SFPaperdollConstants$LayerTypes fnn() {
        return this.hdo;
    }

    public void aac(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.hdo = sFPaperdollConstants$LayerTypes;
    }

    public int cbk() {
        return this.gpg;
    }

    public void amk(int n) {
        this.gpg = n;
    }

    public int cbj() {
        return this.gpe;
    }

    public void amj(int n) {
        this.gpe = n;
    }

    public SFGUID fno() {
        return this.jih;
    }

    public void asn(SFGUID sFGUID) {
        this.jih = sFGUID;
    }

    public boolean cbl() {
        return this.gph;
    }

    public void afc(boolean bl) {
        this.gph = bl;
    }

    public boolean fnp() {
        return this.onw;
    }

    public void aky(boolean bl) {
        this.onw = bl;
    }

    @Override
    public final ceh flo() {
        cdi cdi2 = new cdi();
        cdi2.ath(this.GUID);
        cdi2.ami(this.gpd);
        cdi2.aai(this.ResourceType);
        cdi2.akx(this.gjm);
        cdi2.aac(this.hdo);
        cdi2.amk(-1);
        cdi2.amj(-1);
        cdi2.afc(true);
        cdi2.aky(false);
        afu afu2 = this.adb(1104);
        if (afu2 != null) {
            cdi2.aag(afu2.ank());
        }
        if (SFResourceConstants.brj(this.ResourceType)) {
            afu2 = this.adb(1232);
            if (afu2 != null) {
                cdi2.aag(afu2.ank());
            }
            if ((afu2 = this.adb(1234)) != null) {
                cdi2.aag(afu2.ank());
            }
        }
        return cdi2;
    }

    public cfl fnq() {
        cfl cfl2 = new cfl();
        cfl2.setGUID(this.GUID);
        cfl2.ami(this.gpd);
        cfl2.aai(this.ResourceType);
        cfl2.akx(this.gjm);
        cfl2.aac(this.hdo);
        if (this.gpg >= 0) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(this.gpg);
            cfl2.aad(sFEnchantmentConstants$EnchantmentSlotTypes);
        }
        cfl2.amj(this.gpe);
        cfl2.afc(this.gph);
        cfl2.setDisplayName(this.foj());
        if (this.onx != null) {
            int n = this.onx.size();
            for (int i = 0; i < n; ++i) {
                afm afm2 = (afm)this.onx.get(i);
                cfl2.aag(afm2.anj());
            }
        }
        cfl2.arw(this.cbp());
        cfl2.aim(this.fqp());
        cfl2.att(this.fqq());
        return cfl2;
    }

    public boolean equals(Object object) {
        if (object instanceof cdi) {
            cdi cdi2 = (cdi)object;
            return SFGUID.equal(this.GUID, cdi2.getGUID());
        }
        return false;
    }

    public cei akz(boolean bl) {
        assert (this.ResourceType > 0);
        assert (this.gjm >= 0);
        return new cei(this.ResourceType, this.gjm, bl);
    }

    public cej fnr() {
        assert (this.ResourceType > 0);
        assert (this.gjm >= 0);
        cej cej2 = new cej();
        cej2.GUID = this.GUID;
        cej2.ResourceType = this.ResourceType;
        cej2.gjm = this.gjm;
        return cej2;
    }

    public String getDisplayName() {
        agi agi2;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        String string = njb2.getNameUtterance().fjh();
        if (njb2.getDisplayName() != null && !njb2.getDisplayName().equals("")) {
            string = njb2.getDisplayName();
        }
        if ((agi2 = (agi)this.acx(1328)) == null || agi2.aqc() == null) {
            return string;
        }
        return agi2.aqc();
    }

    public float fns() {
        afu afu2 = (afu)this.acx(1232);
        if (afu2 != null) {
            return afu2.aom();
        }
        return 0.0f;
    }

    public Float fnt() {
        afm afm2 = this.acx(12688);
        if (afm2 == null) {
            return null;
        }
        Float f = Float.valueOf(((afu)afm2).aom());
        return f;
    }

    public boolean ahj(float f) {
        Float f2 = this.fnt();
        if (f2 == null) {
            nhv.acx("SFInventoryItem", String.format("Dura loss on gank rules: %s:: Dura loss on gank cooldown attribute is null", this.getDisplayName()));
            return false;
        }
        float f3 = f - f2.floatValue();
        nhv.acx("SFInventoryItem", String.format("Dura loss on gank rules: %s:: Time elapsed since last trigger: %f", this.getDisplayName(), Float.valueOf(f3)));
        return f3 < SFGamelogicInfo.sey().flq();
    }

    public boolean fnu() {
        String string = this.adm(4100);
        if (string == null) {
            return false;
        }
        SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(string.toUpperCase());
        if (sFAttributeTypes$DropTypes == SFAttributeTypes$DropTypes.NO_DROP_ON_EQUIP) {
            return true;
        }
        if (sFAttributeTypes$DropTypes == SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH) {
            return true;
        }
        return sFAttributeTypes$DropTypes == SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE;
    }

    public boolean abj(boolean bl, boolean bl2) {
        if (SFResourceConstants.bup(this.getResourceType())) {
            return true;
        }
        if (bl) {
            return false;
        }
        String string = this.adm(4100);
        if (string == null) {
            return false;
        }
        SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(string.toUpperCase());
        if (sFAttributeTypes$DropTypes == SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE) {
            return true;
        }
        return !bl2 && (sFAttributeTypes$DropTypes == SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH || sFAttributeTypes$DropTypes == SFAttributeTypes$DropTypes.NO_DROP_ON_EQUIP);
    }

    public String fnv() {
        agi agi2 = (agi)this.acx(10368);
        if (agi2 != null) {
            return agi2.aqc();
        }
        return null;
    }

    public void alw(String string) {
        this.onu = string;
    }

    public nlg fnw() {
        return new nmc(this.getDisplayName());
    }

    public String ciz() {
        if (this.hdo != null) {
            return this.hdo.name();
        }
        return "null";
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public float cat() {
        return this.adf(1104);
    }

    public boolean dpb() {
        return this.gpe >= 0;
    }

    public boolean fnx() {
        assert (this.ResourceType > 0);
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.ukc) || SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.urt);
    }

    public boolean fny() {
        return this.gpg >= 0;
    }

    public final boolean aar(cdi cdi2) {
        if (!this.fnz()) {
            return false;
        }
        if (cdi2.getResourceType() != this.getResourceType()) {
            return false;
        }
        return cdi2.wvv() == this.wvv();
    }

    public final boolean wvv() {
        return SFResourceConstants.acu(this.getResourceType(), this.acx(12592) != null);
    }

    public final boolean fnz() {
        return SFResourceConstants.buv(this.ResourceType);
    }

    public final boolean foa() {
        return !this.gph;
    }

    public void fob() {
        this.gpg = -1;
    }

    public void foc() {
        this.gpe = -1;
    }

    public void fod() {
        this.fob();
        this.foc();
    }

    public void abp(float f) {
        this.aan(1104, f);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.fdv());
        stringBuilder.append(" LayerType='");
        stringBuilder.append(this.ciz());
        stringBuilder.append("'");
        if (this.dpb()) {
            stringBuilder.append(" LayerSlotNumber=");
            stringBuilder.append(this.gpe);
        } else if (this.fny()) {
            stringBuilder.append(" EnchantmentSlotNumber=");
            stringBuilder.append(this.gpg);
        }
        stringBuilder.append(" PersistentID=");
        stringBuilder.append(this.gpd & Integer.MAX_VALUE);
        return stringBuilder.toString();
    }

    public String fdv() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        return stringBuilder.toString();
    }

    public boolean dwj() {
        if (this.GUID == null) {
            nhv.aav(5, "SFInventoryItem", "validate() GUID is null.");
            return false;
        }
        if (this.ResourceType <= 0) {
            nhv.aav(5, "SFInventoryItem", "validate() ResourceType is invalid.");
            return false;
        }
        if (this.gjm <= 0) {
            nhv.aav(5, "SFInventoryItem", "validate() Quantity is invalid.");
            return false;
        }
        if (!this.acw(1104)) {
            nhv.aav(5, "SFInventoryItem", "validate() Attribute 'Weight' was not found.");
            return false;
        }
        return true;
    }

    public afm[] foe() {
        if (this.onx == null) {
            return null;
        }
        afm[] afmArray = new afm[this.onx.size()];
        this.onx.toArray(afmArray);
        return afmArray;
    }

    public List fof() {
        return this.onx;
    }

    public afm[] fog() {
        ArrayList arrayList = ner.rzj();
        for (afm afm2 : arrayList) {
            if (afm2.getType() != 1232) continue;
            ((afu)afm2).aak(this.adf(1232));
        }
        afm[] afmArray = new afm[arrayList.size()];
        return arrayList.toArray(afmArray);
    }

    public boolean acw(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryItem", "containsAttribute() AttributeType is invalid.");
            return false;
        }
        if (this.onx == null) {
            return false;
        }
        return this.bca(n) != null;
    }

    public afm acx(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryItem", "getAttribute() AttributeType is invalid.");
            return null;
        }
        return this.bca(n);
    }

    public boolean wvw() {
        return SFResourceConstants.brj(this.ResourceType) && this.acw(1232) && this.acw(1234) && this.adf(1234) > 0.0f;
    }

    public float foh() {
        float f = this.adf(1232);
        float f2 = this.adf(1234);
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return f / f2;
    }

    public String foi() {
        agi agi2 = this.adl(12544);
        if (agi2 == null) {
            return "";
        }
        return agi2.aqc();
    }

    public afu adb(int n) {
        if (n <= 0) {
            return null;
        }
        return (afu)this.bca(n);
    }

    public float adf(int n) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aom();
    }

    public agi adl(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryItem", "getStringAttribute() attributeType is invalid.");
            return null;
        }
        return (agi)this.bca(n);
    }

    public String adm(int n) {
        agi agi2 = this.adl(n);
        if (agi2 == null) {
            return SFAttributeTypes$DropTypes.FULL_DROP.name();
        }
        return agi2.aqc();
    }

    public afx adi(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryItem", "getIntegerAttribute() AttributeType is invalid.");
            return null;
        }
        return (afx)this.bca(n);
    }

    public int adj(int n) {
        afx afx2 = this.adi(n);
        if (afx2 == null) {
            return 0;
        }
        return afx2.aop();
    }

    public void acy(int n) {
        if (this.onx != null) {
            int n2 = this.onx.size();
            for (int i = 0; i < n2; ++i) {
                afm afm2 = (afm)this.onx.get(i);
                if (afm2.getType() != n) continue;
                this.onx.remove(i);
                return;
            }
        }
        nhv.aav(5, "SFInventoryItem", "removeAttribute() Could not find attribute '" + SFAttributeTypes.adx(n) + "'");
    }

    public void aan(int n, float f) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            afu2 = new afu();
            afu2.setType(n);
            afu2.aak(f);
            this.aab(afu2);
        } else {
            afu2.aak(f);
        }
    }

    public void aag(afm afm2) {
        if (afm2 == null) {
            nhv.aav(5, "SFInventoryItem", "updateAttribute() Attribute is null.");
            return;
        }
        switch (afm2.ane()) {
            case 1: {
                this.aab((aft)afm2);
                break;
            }
            case 2: {
                this.aae((afu)afm2);
                break;
            }
            case 3: {
                this.aaa((afx)afm2);
                break;
            }
            case 6: {
                this.aaa((agj)afm2);
                break;
            }
            case 7: {
                this.aab((agi)afm2);
                break;
            }
            case 8: {
                this.aaa((SFRuneBookPositions)afm2);
                break;
            }
            case 0: {
                this.aaa((afs)afm2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryItem", "updateAttribute() Unhandled datatype provided: '" + afm2.ani() + "'");
                return;
            }
        }
    }

    private void aab(afm afm2) {
        if (afm2 == null) {
            nhv.aav(5, "SFInventoryItem", "addAttribute() Attribute is null.");
            return;
        }
        if (this.acw(afm2.getType())) {
            nhv.aav(5, "SFInventoryItem", "addAttribute() Item " + String.valueOf(this.GUID) + " already contains attribute '" + afm2.anh() + "'");
            this.aag(afm2);
            return;
        }
        if (this.onx == null) {
            this.onx = new ArrayList(2);
        }
        this.onx.add(afm2);
    }

    private String foj() {
        Object object = this.getDisplayName();
        if (this.ResourceType == SFResourceConstants.vcw || this.ResourceType == SFResourceConstants.vcx) {
            afx afx2 = (afx)this.acx(10384);
            if (afx2 != null) {
                object = (String)object + " for " + SFSkillConstants.bwo(afx2.aop());
            }
            return object;
        }
        if (!SFResourceConstants.brh(this.ResourceType)) {
            return object;
        }
        aft aft2 = (aft)this.acx(1440);
        if (aft2 != null && aft2.getEnchantmentInfo() != null) {
            object = aft2.getEnchantmentInfo().PrefixName + " " + (String)object;
        }
        if ((aft2 = (aft)this.acx(1600)) != null && aft2.getEnchantmentInfo() != null) {
            object = aft2.getEnchantmentInfo().PrefixName + " " + (String)object;
        }
        if ((aft2 = (aft)this.acx(1584)) != null && aft2.getEnchantmentInfo() != null) {
            object = (String)object + " " + aft2.getEnchantmentInfo().PostfixName;
        }
        if (this.acx(1616) != null && SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.umi)) {
            SFRecipeTransmutation sFRecipeTransmutation;
            agi agi2 = (agi)this.acx(11072);
            SFRecipeTransmutation sFRecipeTransmutation2 = sFRecipeTransmutation = agi2 != null ? SFRecipeTransmutation.getGemRecipe(agi2.aqc()) : null;
            if (sFRecipeTransmutation != null) {
                object = (String)object + " " + cnld.aad(new nmc(sFRecipeTransmutation.ResourceGroupName)).fjh();
            }
        }
        return object;
    }

    private afm bca(int n) {
        assert (n > 0);
        if (this.onx != null) {
            int n2 = this.onx.size();
            for (int i = 0; i < n2; ++i) {
                afm afm2 = (afm)this.onx.get(i);
                if (afm2.getType() != n) continue;
                return afm2;
            }
        }
        return null;
    }

    private void aab(aft aft2) {
        assert (aft2 != null);
        aft aft3 = (aft)this.acx(aft2.getType());
        if (aft3 == null) {
            this.aab((afm)aft2);
            return;
        }
        aft3.aeo(aft2.aoc());
        aft3.aai(aft2.aog());
        aft3.aaa(aft2.aoh());
        aft3.aep(aft2.aod());
        aft3.aeq(aft2.aoe());
        aft3.aah(aft2.aof());
    }

    private void aae(afu afu2) {
        assert (afu2 != null);
        afu afu3 = this.adb(afu2.getType());
        if (afu3 == null) {
            this.aab(afu2);
            return;
        }
        afu3.aak(afu2.aom());
    }

    private void aaa(afx afx2) {
        assert (afx2 != null);
        afx afx3 = this.adi(afx2.getType());
        if (afx3 == null) {
            this.aab(afx2);
            return;
        }
        afx3.aet(afx2.aop());
    }

    private void aab(agi agi2) {
        assert (agi2 != null);
        agi agi3 = (agi)this.acx(agi2.getType());
        if (agi3 == null) {
            this.aab((afm)agi2);
            return;
        }
        agi3.ach(agi2.aqc());
    }

    private void aaa(afs afs2) {
        afs afs3 = (afs)this.acx(afs2.getType());
        if (afs3 == null) {
            this.aab(afs2);
            return;
        }
        afs3.acc(afs2.aoa());
    }

    private void aaa(SFRuneBookPositions sFRuneBookPositions) {
        assert (sFRuneBookPositions != null);
        SFRuneBookPositions sFRuneBookPositions2 = (SFRuneBookPositions)this.acx(sFRuneBookPositions.getType());
        if (sFRuneBookPositions2 == null) {
            this.aab(sFRuneBookPositions);
            return;
        }
        agh[] aghArray = sFRuneBookPositions.aqa();
        if (aghArray != null) {
            agh[] aghArray2 = new agh[aghArray.length];
            for (int i = 0; i < aghArray.length; ++i) {
                aghArray2[i] = aghArray[i] != null ? aghArray[i].apy() : new agh();
            }
            sFRuneBookPositions2.aaa(aghArray2);
        } else {
            sFRuneBookPositions2.aaa((agh[])null);
        }
    }

    private void aaa(agj agj2) {
        assert (agj2 != null);
        agj agj3 = (agj)this.acx(agj2.getType());
        if (agj3 == null) {
            this.aab(agj2);
            return;
        }
        agj3.aat(agj2.aqe());
    }
}

