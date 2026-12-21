// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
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

    @Override
    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    @Override
    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    @Override
    public float mV() {
        return this.oM;
    }

    public void al(float f2) {
        this.oM = f2;
    }

    public float getWeight() {
        return this.oN;
    }

    public void setWeight(float f2) {
        this.oN = f2;
    }

    public boolean bWd() {
        return this.jXp;
    }

    public void ns(boolean bl2) {
        this.jXp = bl2;
    }

    public int apE() {
        return this.eqC;
    }

    public void nK(int n2) {
        this.eqC = n2;
    }

    public float bWe() {
        return this.jXq;
    }

    public void iW(float f2) {
        this.jXq = f2;
    }

    @Override
    public final jyq vz() {
        return (jyq)((Object)this.aLR());
    }

    public boolean equals(Object object) {
        if (object instanceof jzy) {
            jzy jzy2 = (jzy)object;
            return this.GUID.equals(jzy2.getGUID());
        }
        return false;
    }

    @Override
    public final amb brT() {
        amb amb2 = hsj.AM(this.ResourceType);
        if (amb2 == null) {
            // empty if block
        }
        return amb2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    @Override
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

    @Override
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
        return jzy2;
    }

    @Override
    public String aLS() {
        return this.brT().getName();
    }

    @Override
    public hbe aLT() {
        return this.brT().KQ();
    }

    @Override
    public float brU() {
        return this.oN;
    }

    @Override
    public int WQ() {
        return 0;
    }

    @Override
    public boolean aLU() {
        return true;
    }

    @Override
    public ffv aLV() {
        return this.brT();
    }

    @Override
    public dsy[] ey() {
        return new dsy[0];
    }

    @Override
    public boolean jr(int n2) {
        return false;
    }

    @Override
    public int WS() {
        return -1;
    }

    @Override
    public SFEnchantmentConstants$EnchantmentSlotTypes agf() {
        return null;
    }

    @Override
    public SFPaperdollConstants$LayerTypes zr() {
        return SFPaperdollConstants$LayerTypes.LAYER_NONE;
    }

    @Override
    public boolean WU() {
        return true;
    }
}

