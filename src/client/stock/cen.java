// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGamelogicInfo;

public class cen
extends ceh
implements cfj {
    private int ResourceType = 0;
    private int orh = 0;
    private int gjm = 0;
    private float gpi = 0.0f;
    private float god = 0.0f;
    private boolean ori = false;
    private int ngp = 0;
    private float orj = 0.0f;
    private String Skin = null;

    @Override
    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int fsf() {
        return this.orh;
    }

    public void bcs(int n) {
        this.orh = n;
    }

    @Override
    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    @Override
    public float cbu() {
        return this.gpi;
    }

    public void abs(float f) {
        this.gpi = f;
    }

    public float cat() {
        return this.god;
    }

    public void abp(float f) {
        this.god = f;
    }

    public boolean fsg() {
        return this.ori;
    }

    public void all(boolean bl) {
        this.ori = bl;
    }

    public int fbx() {
        return this.ngp;
    }

    public void aym(int n) {
        this.ngp = n;
    }

    public float fsh() {
        return this.orj;
    }

    public void ahn(float f) {
        this.orj = f;
    }

    public String wml() {
        return this.Skin;
    }

    public void cii(String string) {
        this.Skin = string == null || string.trim().length() == 0 ? null : string.trim();
    }

    private agi wwf() {
        if (this.Skin == null) {
            return null;
        }
        agi agi2 = new agi();
        agi2.setType(3079);
        agi2.ach(this.Skin);
        return agi2;
    }

    @Override
    public final ceh flo() {
        return (ceh)((Object)this.fsj());
    }

    public boolean equals(Object object) {
        if (object instanceof cen) {
            cen cen2 = (cen)object;
            return this.GUID.equals(cen2.getGUID());
        }
        return false;
    }

    @Override
    public final cfm fsi() {
        cfm cfm2 = SFGamelogicInfo.dxb(this.ResourceType);
        if (cfm2 == null) {
            // empty if block
        }
        return cfm2;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" Cost=");
        stringBuilder.append(this.gpi);
        stringBuilder.append(" Weight=");
        stringBuilder.append(this.god);
        stringBuilder.append(" ExtraItem=");
        stringBuilder.append(this.ori);
        stringBuilder.append(" MaxQuantity=");
        stringBuilder.append(this.ngp);
        stringBuilder.append(" RegenerationRate=");
        stringBuilder.append(this.orj);
        stringBuilder.append(" Skin=");
        stringBuilder.append(this.Skin);
        return stringBuilder.toString();
    }

    @Override
    public cfh fsj() {
        cen cen2 = new cen();
        cen2.ath(this.GUID);
        cen2.aai(this.ResourceType);
        cen2.bcs(this.orh);
        cen2.akx(this.gjm);
        cen2.abs(this.gpi);
        cen2.abp(this.god);
        cen2.all(this.ori);
        cen2.aym(this.ngp);
        cen2.ahn(this.orj);
        cen2.cii(this.Skin);
        return cen2;
    }

    @Override
    public String fsk() {
        return this.fsi().getName();
    }

    @Override
    public nlg fsl() {
        return this.fsi().getNameUtterance();
    }

    @Override
    public float fsm() {
        return this.god;
    }

    @Override
    public int cbi() {
        return 0;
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
    public afm[] bpj() {
        afm[] afmArray;
        agi agi2 = this.wwf();
        if (agi2 == null) {
            afmArray = new afm[]{};
        } else {
            afm[] afmArray2 = new afm[1];
            afmArray = afmArray2;
            afmArray2[0] = agi2;
        }
        return afmArray;
    }

    @Override
    public boolean acw(int n) {
        return n == 3079 && this.Skin != null;
    }

    @Override
    public int cbj() {
        return -1;
    }

    @Override
    public SFEnchantmentConstants$EnchantmentSlotTypes fsp() {
        return null;
    }

    @Override
    public SFPaperdollConstants$LayerTypes fnn() {
        return SFPaperdollConstants$LayerTypes.LAYER_NONE;
    }

    @Override
    public boolean cbl() {
        return true;
    }
}

