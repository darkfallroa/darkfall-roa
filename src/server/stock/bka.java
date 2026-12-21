// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.util.SFGUID;

public class bka
extends cbw {
    private static final int cxi = 0;
    private static final int cxj = 1;
    private List cxk = null;
    private float cxl = 0.0f;
    private float cxm = 0.0f;
    private float cxn = 0.0f;
    private SFAttributeTypes$AttributeBlockingTypes cxo = SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING;

    public final SFAttributeTypes$AttributeBlockingTypes OW() {
        return this.cxo;
    }

    public final void a(SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        assert (sFAttributeTypes$AttributeBlockingTypes != null);
        if (this.cxo != SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING && sFAttributeTypes$AttributeBlockingTypes != SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING) {
            dkh.c(5, "SFModifiableFloatAttribute", "setAttributeBlockingType() Invalid blockingtype change provided for attribute '" + this.getName() + "'");
            dkh.c(5, "SFModifiableFloatAttribute", "setAttributeBlockingType() Old: " + (Object)((Object)this.cxo) + " New: " + (Object)((Object)sFAttributeTypes$AttributeBlockingTypes));
            return;
        }
        this.cxo = sFAttributeTypes$AttributeBlockingTypes;
        this.OZ();
    }

    @Override
    public final dsy FE() {
        bka bka2 = new bka();
        this.b(bka2);
        return bka2;
    }

    @Override
    public final float OX() {
        return this.ake + this.cxn;
    }

    @Override
    public final void cK(float f2) {
        super.cK(f2);
        if (this.cxk != null && !this.cxk.isEmpty()) {
            dkh.c(5, "SFModifiableFloatAttribute", "reset() Attribute '" + this.getName() + "' contains " + this.cxk.size() + " modifiers.");
            int n2 = this.cxk.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                dkh.c(5, "SFModifiableFloatAttribute", "reset() " + this.cxk.get(i2));
            }
        }
        this.cxl = 0.0f;
        this.cxm = 0.0f;
        this.cxn = 0.0f;
    }

    @Override
    public final void cL(float f2) {
        if (this.ake == f2) {
            return;
        }
        if (nc.aZ(this.Type)) {
            if (this.abj() == null || this.abk() == null) {
                this.ake = f2;
                return;
            }
        } else if (nc.ba(this.Type)) {
            if (this.abj() == null) {
                this.ake = f2;
                return;
            }
        } else if (nc.bb(this.Type)) {
            dkh.c(5, "SFModifiableFloatAttribute", "setFloatValue() '" + this.getName() + "'");
        }
        boolean bl2 = false;
        switch (this.cxo) {
            case BLOCK_ALL_CHANGES: {
                bl2 = true;
                break;
            }
            case BLOCK_NEGATIVE_CHANGES: {
                if (!(f2 < this.ake)) break;
                bl2 = true;
                break;
            }
            case BLOCK_POSITIVE_CHANGES: {
                if (!(f2 > this.ake)) break;
                bl2 = true;
                break;
            }
            case BLOCK_NOTHING: {
                bl2 = false;
                break;
            }
            default: {
                dkh.c(5, "SFModifiableFloatAttribute", "setFloatValue() Invalid attributeblockingtype found: " + (Object)((Object)this.cxo));
                return;
            }
        }
        if (bl2) {
            return;
        }
        float f3 = this.OX();
        this.ake = f2;
        this.OY();
        if (this.dwQ) {
            this.eDg.d(this, f3);
        }
    }

    private void OY() {
        assert (this.eDg != null);
        float f2 = this.abn();
        float f3 = this.abo();
        if (this.cxl == 0.0f && this.cxm == 0.0f) {
            this.cxn = 0.0f;
            this.fiI = 1;
            if (this.ake > f2) {
                if (this.abs() && this.dwQ) {
                    ((evm)this.eDg).g(this);
                }
                this.ake = f2;
            } else if (this.ake < f3) {
                if (this.abt() && this.dwQ) {
                    ((evm)this.eDg).a(this);
                }
                this.ake = f3;
            }
            return;
        }
        float f4 = this.ake + this.cxl;
        float f5 = this.ake + this.cxm;
        if (f4 > f2) {
            if (f5 > f2) {
                float f6 = f2;
                efr efr2 = this.abj();
                if (efr2 != null && efr2 instanceof cbw) {
                    f6 = ((cbw)efr2).abn();
                }
                this.cxn = f5 > f6 ? f6 - this.ake : this.cxm;
            } else {
                if (this.abs()) {
                    this.ake = f4;
                    if (this.dwQ) {
                        ((evm)this.eDg).g(this);
                    }
                }
                this.cxn = f2 - this.ake;
            }
        } else if (f4 < f3) {
            if (this.abt()) {
                this.ake = f4;
                if (this.dwQ) {
                    ((evm)this.eDg).a(this);
                }
            }
            this.cxn = f3 - this.ake;
        } else {
            this.cxn = this.cxl;
        }
        this.fiI = this.cxn > 0.0f ? 3 : (this.cxn < 0.0f ? 2 : 1);
    }

    public final void a(dsr dsr2) {
        assert (this.eDg != null);
        if (dsr2 == null) {
            dkh.c(5, "SFModifiableFloatAttribute", "addModifier() Modifier is null for attribute '" + this.getName() + "'");
            return;
        }
        assert (dsr2.DY() == this.Type);
        if (this.cxk == null) {
            this.cxk = kvs.Il(1);
        }
        this.cxk.add(dsr2);
        this.OZ();
    }

    public final void OZ() {
        assert (this.eDg != null);
        float[] fArray = this.Pb();
        if (fArray[0] == this.cxl && fArray[1] == this.cxm) {
            return;
        }
        float f2 = this.OX();
        this.cxl = fArray[0];
        this.cxm = fArray[1];
        this.OY();
        if (this.dwQ) {
            this.eDg.d(this, f2);
        }
    }

    public final dsr cW(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFModifiableFloatAttribute", "getModifier() ModifierGUID is null for attribute '" + this.getName() + "'");
            return null;
        }
        if (this.cxk != null) {
            int n2 = this.cxk.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                dsr dsr2 = (dsr)this.cxk.get(i2);
                if (!dsr2.getGUID().equals(sFGUID)) continue;
                return (dsr)this.cxk.get(i2);
            }
        }
        return null;
    }

    public final List Pa() {
        return this.cxk;
    }

    public final boolean b(dsr dsr2) {
        switch (this.cxo) {
            case BLOCK_ALL_CHANGES: {
                return true;
            }
            case BLOCK_NEGATIVE_CHANGES: {
                if (iwi.Ef(dsr2.We())) {
                    return true;
                }
                return iwi.Eh(dsr2.We()) && dsr2.aue() < 0.0f;
            }
            case BLOCK_POSITIVE_CHANGES: {
                if (iwi.Eg(dsr2.We())) {
                    return true;
                }
                return iwi.Eh(dsr2.We()) && dsr2.aue() > 0.0f;
            }
            case BLOCK_NOTHING: {
                return false;
            }
        }
        dkh.c(5, "SFModifiableFloatAttribute", "isModifierBlocked() Invalid attributeblockingtype found: " + (Object)((Object)this.cxo));
        return true;
    }

    public final dsr cX(SFGUID sFGUID) {
        assert (this.eDg != null);
        if (sFGUID == null) {
            dkh.c(5, "SFModifiableFloatAttribute", "removeModifier() ModifierGUID is null for attribute '" + this.getName() + "'");
            return null;
        }
        dsr dsr2 = null;
        if (this.cxk != null) {
            int n2 = this.cxk.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                dsr2 = (dsr)this.cxk.get(i2);
                if (!dsr2.getGUID().equals(sFGUID)) continue;
                this.cxk.remove(i2);
                this.OZ();
                break;
            }
            if (this.cxk != null && this.cxk.isEmpty()) {
                this.cxk = null;
            }
        }
        return dsr2;
    }

    private float[] Pb() {
        if (this.cxk == null) {
            float[] fArray = new float[]{0.0f, 0.0f};
            return fArray;
        }
        boolean bl2 = nc.br(this.Type);
        float[] fArray = null;
        fArray = bl2 ? new float[14] : new float[8];
        int n2 = this.cxk.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dsr dsr2 = (dsr)this.cxk.get(i2);
            if (this.b(dsr2)) continue;
            int n3 = dsr2.We();
            if (n3 == 1) {
                fArray[1] = fArray[1] + dsr2.aue();
                continue;
            }
            if (iwi.Eg(n3)) {
                int n4;
                if (fArray[n3] < dsr2.aue()) {
                    fArray[n3] = dsr2.aue();
                }
                if (!bl2 || !dsr2.bDI() || !(fArray[n4 = n3 + 6] < dsr2.aue())) continue;
                fArray[n4] = dsr2.aue();
                continue;
            }
            if (!(fArray[n3] > dsr2.aue())) continue;
            fArray[n3] = dsr2.aue();
        }
        float[] fArray2 = new float[2];
        int n5 = 8;
        for (n2 = 0; n2 < n5; ++n2) {
            fArray2[0] = fArray2[0] + fArray[n2];
            if (n2 == 1 || !bl2) continue;
            fArray2[1] = fArray2[1] + fArray[n2 + 6];
        }
        return fArray2;
    }
}

