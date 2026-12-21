// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class gan {
    public SFPaperdollConstants$LayerTypes br = null;
    public kgb[] hbX = null;

    public gan baa() {
        assert (this.br != null);
        assert (this.hbX != null);
        gan gan2 = new gan();
        gan2.br = this.br;
        kgb[] kgbArray = new kgb[this.hbX.length];
        int n2 = this.hbX.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            kgbArray[i2] = this.hbX[i2].cam();
        }
        gan2.hbX = kgbArray;
        return gan2;
    }

    public kgb bab() {
        assert (this.hbX != null);
        int n2 = this.hbX.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.hbX[i2].kqF != null) continue;
            return this.hbX[i2];
        }
        return null;
    }

    public String WZ() {
        return this.br.name();
    }

    public kgb uZ(int n2) {
        assert (this.hbX != null);
        int n3 = this.hbX.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.hbX[i2].cRt != n2) continue;
            return this.hbX[i2];
        }
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLayerNode: LayerType='");
        stringBuilder.append(this.WZ());
        stringBuilder.append("'");
        if (this.hbX != null) {
            stringBuilder.append(" LayerSlotNodes=");
            stringBuilder.append(this.hbX.length);
        } else {
            stringBuilder.append(" LayerSlotNodes=null");
        }
        return stringBuilder.toString();
    }
}

