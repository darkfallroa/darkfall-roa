// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class cep {
    public SFPaperdollConstants$LayerTypes hdo = null;
    public ceq[] orl = null;

    public cep fsq() {
        assert (this.hdo != null);
        assert (this.orl != null);
        cep cep2 = new cep();
        cep2.hdo = this.hdo;
        ceq[] ceqArray = new ceq[this.orl.length];
        int n = this.orl.length;
        for (int i = 0; i < n; ++i) {
            ceqArray[i] = this.orl[i].fss();
        }
        cep2.orl = ceqArray;
        return cep2;
    }

    public ceq fsr() {
        assert (this.orl != null);
        int n = this.orl.length;
        for (int i = 0; i < n; ++i) {
            if (this.orl[i].orn != null) continue;
            return this.orl[i];
        }
        return null;
    }

    public String ciz() {
        return this.hdo.name();
    }

    public ceq bct(int n) {
        assert (this.orl != null);
        int n2 = this.orl.length;
        for (int i = 0; i < n2; ++i) {
            if (this.orl[i].gpe != n) continue;
            return this.orl[i];
        }
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLayerNode: LayerType='");
        stringBuilder.append(this.ciz());
        stringBuilder.append("'");
        if (this.orl != null) {
            stringBuilder.append(" LayerSlotNodes=");
            stringBuilder.append(this.orl.length);
        } else {
            stringBuilder.append(" LayerSlotNodes=null");
        }
        return stringBuilder.toString();
    }
}

