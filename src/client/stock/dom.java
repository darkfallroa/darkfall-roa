// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class dom
extends dol {
    private int AttributeType = 0;
    private int xvd = 0;

    public int cdo() {
        return this.AttributeType;
    }

    public void ani(int n) {
        this.AttributeType = n;
    }

    public int jce() {
        return this.xvd;
    }

    public void cbu(int n) {
        this.xvd = n;
    }

    @Override
    public dol jcd() {
        dom dom2 = new dom();
        dom2.anc(this.ubr);
        dom2.ani(this.AttributeType);
        dom2.cbu(this.xvd);
        return dom2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFXPHeirAttribute: InheritancePortion=");
        stringBuilder.append(this.ubr);
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.cbv(this.AttributeType));
        stringBuilder.append("' AdvancementRateAttributeType='");
        stringBuilder.append(this.cbv(this.xvd));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private String cbv(int n) {
        return SFAttributeTypes.adx(n);
    }
}

