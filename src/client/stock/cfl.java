// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cfl
implements cfj {
    private SFGUID GUID = null;
    private SFGUID gpb = null;
    private SFGUID gpc = null;
    private SFGUID odg = null;
    private int gpd = 0;
    private int ResourceType = 0;
    private int hij = 0;
    private int gjm = 0;
    private SFPaperdollConstants$LayerTypes hdo = null;
    private SFEnchantmentConstants$EnchantmentSlotTypes hha;
    private int gpe = -1;
    private boolean gph = true;
    private String DisplayName = null;
    private afm[] caq = null;

    public cfl() {
    }

    public cfl(cfl cfl2) {
        this.GUID = cfl2.GUID;
        this.ResourceType = cfl2.ResourceType;
        this.aab(cfl2);
    }

    @Override
    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    @Override
    public SFGUID cbp() {
        return this.gpb;
    }

    public void arw(SFGUID sFGUID) {
        this.gpb = sFGUID;
    }

    public SFGUID cbo() {
        return this.gpc;
    }

    public void aim(SFGUID sFGUID) {
        this.gpc = sFGUID;
    }

    @Override
    public SFGUID fqq() {
        return this.odg;
    }

    public void att(SFGUID sFGUID) {
        this.odg = sFGUID;
    }

    @Override
    public int cbi() {
        return this.gpd;
    }

    public void ami(int n) {
        this.gpd = n;
    }

    @Override
    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int fnm() {
        return this.hij;
    }

    public void bdd(int n) {
        this.hij = n;
    }

    @Override
    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    @Override
    public SFPaperdollConstants$LayerTypes fnn() {
        return this.hdo;
    }

    public void aac(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.hdo = sFPaperdollConstants$LayerTypes;
    }

    @Override
    public SFEnchantmentConstants$EnchantmentSlotTypes fsp() {
        return this.hha;
    }

    public void aad(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        this.hha = sFEnchantmentConstants$EnchantmentSlotTypes;
    }

    @Override
    public int cbj() {
        return this.gpe;
    }

    public void amj(int n) {
        this.gpe = n;
    }

    @Override
    public boolean cbl() {
        return this.gph;
    }

    public void afc(boolean bl) {
        this.gph = bl;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public void aab(cfl cfl2) {
        assert (cfl2 != null);
        assert (this.GUID.equals(cfl2.getGUID()));
        assert (this.ResourceType == cfl2.getResourceType());
        this.gpb = cfl2.cbp();
        this.gpc = cfl2.cbo();
        this.odg = cfl2.fqq();
        this.gjm = cfl2.byd();
        this.hdo = cfl2.hdo;
        this.gpe = cfl2.cbj();
        this.hha = cfl2.fsp();
        this.gph = cfl2.cbl();
        this.gpd = cfl2.gpd;
        this.DisplayName = cfl2.getDisplayName();
        this.caq = new afm[cfl2.caq.length];
        int n = this.caq.length;
        for (int i = 0; i < n; ++i) {
            this.caq[i] = cfl2.caq[i].anj();
        }
    }

    public final boolean aac(cfl cfl2) {
        return this.GUID.equals(cfl2.GUID);
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof cfl) {
            return this.aac((cfl)object);
        }
        nhv.aav(0, "SFResourceItem", "equals() Comparing to different object: " + object.getClass().getName());
        assert (false);
        return false;
    }

    public String ciz() {
        return this.hdo.name();
    }

    @Override
    public final cfm fsi() {
        cfm cfm2 = SFGamelogicInfo.dxb(this.ResourceType);
        if (cfm2 == null) {
            nhv.aav(5, "SFResourceItem", "getResourceItemClass() No ResourceItemClass found for item " + String.valueOf(this.GUID) + " with resourcetype=" + this.ResourceType);
            assert (false);
        }
        return cfm2;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public boolean ftx() {
        cfm cfm2 = this.fsi();
        if (cfm2 == null) {
            nhv.aav(5, "SFResourceItem", "isAttachable() No ResourceItemClass found for item " + String.valueOf(this.GUID) + " with resourcetype=" + this.ResourceType);
            return false;
        }
        return cfm2.ftx();
    }

    public boolean dpb() {
        return this.gpe >= 0;
    }

    public boolean fny() {
        return this.hha != null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceItem: ");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ");
        stringBuilder.append(this.getResourceName());
        if (this.fsi().fnz()) {
            stringBuilder.append(" (");
            stringBuilder.append(this.gjm);
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    public String fdv() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceItem: ");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        return stringBuilder.toString();
    }

    @Override
    public afm[] bpj() {
        return this.caq;
    }

    @Override
    public boolean acw(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceItem", "containsAttribute() AttributeType is invalid.");
            return false;
        }
        if (this.caq == null) {
            return false;
        }
        return this.bca(n) != null;
    }

    public afm acx(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceItem", "getAttribute() AttributeType is invalid.");
            return null;
        }
        return this.bca(n);
    }

    public afu adb(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceItem", "getFloatAttribute() AttributeType is invalid.");
            return null;
        }
        return (afu)this.bca(n);
    }

    public float adf(int n) {
        afu afu2 = this.adb(n);
        if (afu2 == null) {
            nhv.aav(0, "SFResourceItem", "getFloatAttributeValue() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return 0.0f;
        }
        return afu2.aom();
    }

    public afx adi(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceItem", "getIntegerAttribute() AttributeType is invalid.");
            return null;
        }
        return (afx)this.bca(n);
    }

    public void aac(int n, float f) {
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
            nhv.aav(5, "SFResourceItem", "updateAttribute() Attribute is null.");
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
                this.aab((SFRuneBookPositions)afm2);
                break;
            }
            case 0: {
                this.aaa((afs)afm2);
                break;
            }
            default: {
                nhv.aav(5, "SFResourceItem", "updateAttribute() Unhandled datatype provided: '" + afm2.ani() + "'");
                return;
            }
        }
    }

    private void aab(afm afm2) {
        if (afm2 == null) {
            nhv.aav(5, "SFResourceItem", "addAttribute() Attribute is null.");
            return;
        }
        if (this.acw(afm2.getType())) {
            nhv.aav(5, "SFResourceItem", "addAttribute() Item " + String.valueOf(this.GUID) + " already contains attribute '" + afm2.anh() + "'");
            this.aag(afm2);
            return;
        }
        if (this.caq == null) {
            this.caq = new afm[1];
            this.caq[0] = afm2;
            return;
        }
        afm[] afmArray = new afm[this.caq.length + 1];
        for (afm afmArray[var3_3] : this.caq) {
        }
        afmArray[this.caq.length] = afm2;
        this.caq = afmArray;
    }

    private afm bca(int n) {
        assert (n > 0);
        if (this.caq == null) {
            return null;
        }
        int n2 = this.caq.length;
        for (int i = 0; i < n2; ++i) {
            if (this.caq[i].getType() != n) continue;
            return this.caq[i];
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
        nhv.aav(0, "SFResourceItem", "updateEnchantmentAttribute() Updating attribute '" + aft2.anh() + "' with enchantment " + aft2.getEnchantmentName() + "'");
        nhv.aav(0, "SFResourceItem", "updateEnchantmentAttribute() Updating strength from " + aft3.aog() + " to " + aft2.aog());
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
        nhv.aav(0, "SFResourceItem", "updateStringAttribute() Updating Attribute '" + agi2.anh() + "' from " + agi3.aqc() + " to " + agi2.aqc());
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

    private void aab(SFRuneBookPositions sFRuneBookPositions) {
        SFRuneBookPositions sFRuneBookPositions2 = (SFRuneBookPositions)this.acx(sFRuneBookPositions.getType());
        if (sFRuneBookPositions2 == null) {
            this.aab((afm)sFRuneBookPositions);
        } else {
            sFRuneBookPositions2.aaa(sFRuneBookPositions.aqa());
        }
    }

    private void aaa(agj agj2) {
        assert (agj2 != null);
        agj agj3 = (agj)this.acx(agj2.getType());
        if (agj3 == null) {
            this.aab(agj2);
            return;
        }
        nhv.aav(0, "SFResourceItem", "updateVector3Attribute() Updating Attribute '" + agj2.anh() + "' from " + String.valueOf(agj3.aqe()) + " to " + String.valueOf(agj2.aqe()));
        agj3.aat(agj2.aqe());
    }

    @Override
    public cfh fsj() {
        return new cfl(this);
    }

    @Override
    public String fsk() {
        return this.fsi().getName();
    }

    @Override
    public nlg fsl() {
        return new nly(this.DisplayName);
    }

    @Override
    public float fsm() {
        return this.adf(1104);
    }

    @Override
    public boolean fsn() {
        return true;
    }

    @Override
    public cfi fso() {
        return this.fsi();
    }

    @Override
    public float cbu() {
        return 0.0f;
    }
}

