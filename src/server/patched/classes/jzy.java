// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class jzy
extends jyq
implements hkl {
    private int ResourceType = 0;
    private int jW = 0;
    private float oM = 0.0f;
    private float oN = 0.0f;
    private boolean jXp = false;
    private int eqC = 0;
    private float jXq = 0.0f;
    float wbGoldPrice;

    public int br() {
        return this.ResourceType;
    }

    public void S(int n) {
        this.ResourceType = n;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n) {
        this.jW = n;
    }

    public float mV() {
        return this.oM;
    }

    public void al(float f) {
        this.oM = f;
    }

    public float getWeight() {
        return this.oN;
    }

    public void setWeight(float f) {
        this.oN = f;
    }

    public boolean bWd() {
        return this.jXp;
    }

    public void ns(boolean bl) {
        this.jXp = bl;
    }

    public int apE() {
        return this.eqC;
    }

    public void nK(int n) {
        this.eqC = n;
    }

    public float bWe() {
        return this.jXq;
    }

    public void iW(float f) {
        this.jXq = f;
    }

    public final jyq vz() {
        return (jyq)this.aLR();
    }

    public boolean equals(Object object) {
        if (object instanceof jzy) {
            jzy jzy2 = (jzy)((Object)object);
            return this.GUID.equals((Object)jzy2.getGUID());
        }
        return false;
    }

    public final amb brT() {
        amb amb2 = hsj.AM((int)this.ResourceType);
        if (amb2 == null) {
            // empty if block
        }
        return amb2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" Cost=");
        stringBuilder.append(this.oM);
        stringBuilder.append(" Weight=");
        stringBuilder.append(this.oN);
        stringBuilder.append(" ExtraItem=");
        stringBuilder.append(this.jXp);
        stringBuilder.append(" MaxQuantity=");
        stringBuilder.append(this.eqC);
        stringBuilder.append(" RegenerationRate=");
        stringBuilder.append(this.jXq);
        return stringBuilder.toString();
    }

    public fbg aLR() {
        jzy jzy2 = new jzy();
        jzy2.setGUID(this.GUID);
        jzy2.S(this.ResourceType);
        jzy2.aa(this.jW);
        jzy2.al(this.oM);
        jzy2.setWeight(this.oN);
        jzy2.ns(this.jXp);
        jzy2.nK(this.eqC);
        jzy2.iW(this.jXq);
        jzy2.wbGoldPrice = this.wbGoldPrice;
        return jzy2;
    }

    public String aLS() {
        return this.brT().getName();
    }

    public hbe aLT() {
        return this.brT().KQ();
    }

    public float brU() {
        return this.oN;
    }

    public int WQ() {
        return 0;
    }

    public boolean aLU() {
        return true;
    }

    public ffv aLV() {
        return this.brT();
    }

    public dsy[] ey() {
        return new dsy[0];
    }

    public boolean jr(int n) {
        return false;
    }

    public int WS() {
        return -1;
    }

    public SFEnchantmentConstants.EnchantmentSlotTypes agf() {
        return null;
    }

    public SFPaperdollConstants$LayerTypes zr() {
        return SFPaperdollConstants$LayerTypes.LAYER_NONE;
    }

    public boolean WU() {
        return true;
    }
}

