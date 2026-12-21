// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.util.SFGUID;

public class aga
extends afy {
    private static final int cyb = 0;
    private static final int cyc = 1;
    private List cxw = null;
    private float cyd = 0.0f;
    private float cye = 0.0f;
    private float cyf = 0.0f;
    private SFAttributeTypes$AttributeBlockingTypes cyg = SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING;

    public final SFAttributeTypes$AttributeBlockingTypes apk() {
        return this.cyg;
    }

    public final void aaa(SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        assert (sFAttributeTypes$AttributeBlockingTypes != null);
        if (this.cyg != SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING && sFAttributeTypes$AttributeBlockingTypes != SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING) {
            nhv.aav(5, "SFModifiableFloatAttribute", "setAttributeBlockingType() Invalid blockingtype change provided for attribute '" + this.anh() + "'");
            nhv.aav(5, "SFModifiableFloatAttribute", "setAttributeBlockingType() Old: " + String.valueOf((Object)this.cyg) + " New: " + String.valueOf((Object)sFAttributeTypes$AttributeBlockingTypes));
            return;
        }
        this.cyg = sFAttributeTypes$AttributeBlockingTypes;
        this.apm();
    }

    @Override
    public final afm anj() {
        aga aga2 = new aga();
        this.aaa(aga2);
        return aga2;
    }

    @Override
    public final float aom() {
        return this.cxp + this.cyf;
    }

    @Override
    public final void aal(float f) {
        super.aal(f);
        if (this.cxw != null && !this.cxw.isEmpty()) {
            nhv.aav(5, "SFModifiableFloatAttribute", "reset() Attribute '" + this.anh() + "' contains " + this.cxw.size() + " modifiers.");
            int n = this.cxw.size();
            for (int i = 0; i < n; ++i) {
                nhv.aav(5, "SFModifiableFloatAttribute", "reset() " + String.valueOf(this.cxw.get(i)));
            }
        }
        this.cyd = 0.0f;
        this.cye = 0.0f;
        this.cyf = 0.0f;
    }

    @Override
    public final void aak(float f) {
        if (this.cxp == f) {
            return;
        }
        if (SFAttributeTypes.adq(this.Type)) {
            if (this.aor() == null || this.aos() == null) {
                this.cxp = f;
                return;
            }
        } else if (SFAttributeTypes.adr(this.Type)) {
            if (this.aor() == null) {
                this.cxp = f;
                return;
            }
        } else if (SFAttributeTypes.ads(this.Type)) {
            nhv.aav(5, "SFModifiableFloatAttribute", "setFloatValue() '" + this.anh() + "'");
        }
        boolean bl = false;
        switch (this.cyg) {
            case BLOCK_ALL_CHANGES: {
                bl = true;
                break;
            }
            case BLOCK_NEGATIVE_CHANGES: {
                if (!(f < this.cxp)) break;
                bl = true;
                break;
            }
            case BLOCK_POSITIVE_CHANGES: {
                if (!(f > this.cxp)) break;
                bl = true;
                break;
            }
            case BLOCK_NOTHING: {
                bl = false;
                break;
            }
            default: {
                nhv.aav(5, "SFModifiableFloatAttribute", "setFloatValue() Invalid attributeblockingtype found: " + String.valueOf((Object)this.cyg));
                return;
            }
        }
        if (bl) {
            return;
        }
        float f2 = this.aom();
        this.cxp = f;
        this.gur();
        this.apl();
        if (this.cap != null && this.cxu) {
            this.cap.aaa(this, f2);
        } else {
            nhv.aav(0, "SFModifiableFloatAttribute", "setFloatValue() AttributeManager Null");
        }
    }

    private void apl() {
        assert (this.cap != null);
        float f = this.aov();
        float f2 = this.aow();
        if (Float.isNaN(this.cxp) || Float.isInfinite(this.cxp) && this.cxp < 0.0f) {
            this.cxp = f2 - 1.0f;
        } else if (Float.isInfinite(this.cxp)) {
            this.cxp = f + 1.0f;
        }
        if (this.cyd == 0.0f && this.cye == 0.0f) {
            this.cyf = 0.0f;
            this.cxq = 1;
            if (this.cxp > f) {
                if (this.apa() && this.cxu) {
                    ((afq)this.cap).aaa((afu)this);
                }
                this.cxp = f;
            } else if (this.cxp < f2) {
                if (this.apb() && this.cxu) {
                    ((afq)this.cap).aaa(this);
                }
                this.cxp = f2;
            }
            return;
        }
        float f3 = this.cxp + this.cyd;
        float f4 = this.cxp + this.cye;
        if (f3 > f) {
            if (f4 > f) {
                float f5 = f;
                afu afu2 = this.aor();
                if (afu2 != null && afu2 instanceof afy) {
                    f5 = ((afy)afu2).aov();
                }
                this.cyf = f4 > f5 ? f5 - this.cxp : this.cye;
            } else {
                if (this.apa()) {
                    this.cxp = f3;
                    if (this.cxu) {
                        ((afq)this.cap).aaa((afu)this);
                    }
                }
                float f6 = f;
                afu afu3 = this.aor();
                if (afu3 != null && afu3 instanceof afy) {
                    f6 = ((afy)afu3).aov();
                }
                this.cyf = f3 > f6 ? f6 - this.cxp : this.cyd;
            }
        } else if (f3 < f2) {
            if (this.apb()) {
                this.cxp = f3;
                if (this.cxu) {
                    ((afq)this.cap).aaa(this);
                }
            }
            this.cyf = f2 - this.cxp;
        } else {
            this.cyf = this.cyd;
        }
        this.cxq = this.cyf > 0.0f ? 3 : (this.cyf < 0.0f ? 2 : 1);
    }

    public final void aad(azz azz2) {
        assert (this.cap != null);
        if (azz2 == null) {
            nhv.aav(5, "SFModifiableFloatAttribute", "addModifier() Modifier is null for attribute '" + this.anh() + "'");
            return;
        }
        assert (azz2.cif() == this.Type);
        if (this.cxw == null) {
            this.cxw = ner.dwb(1);
        }
        this.cxw.add(azz2);
        this.apm();
    }

    public final void apm() {
        assert (this.cap != null);
        float[] fArray = this.apo();
        if (fArray[0] == this.cyd && fArray[1] == this.cye) {
            return;
        }
        float f = this.aom();
        this.cyd = fArray[0];
        this.cye = fArray[1];
        this.apl();
        if (this.cxu) {
            this.cap.aaa(this, f);
        }
    }

    private void gur() {
        if (!this.gus()) {
            return;
        }
        float[] fArray = this.apo();
        this.cyd = fArray[0];
        this.cye = fArray[1];
    }

    private boolean gus() {
        if (this.cxw == null) {
            return false;
        }
        int n = this.cxw.size();
        for (int i = 0; i < n; ++i) {
            if (!ced.cyv(((azz)this.cxw.get(i)).cit())) continue;
            return true;
        }
        return false;
    }

    private float aak(azz azz2) {
        if (ced.cyv(azz2.cit())) {
            return this.cxp * azz2.cih() / 100.0f;
        }
        return azz2.cih();
    }

    public final azz abo(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFModifiableFloatAttribute", "getModifier() ModifierGUID is null for attribute '" + this.anh() + "'");
            return null;
        }
        if (this.cxw != null) {
            int n = this.cxw.size();
            for (int i = 0; i < n; ++i) {
                azz azz2 = (azz)this.cxw.get(i);
                if (!azz2.cik().equals(sFGUID)) continue;
                return (azz)this.cxw.get(i);
            }
        }
        return null;
    }

    public final List apn() {
        return this.cxw;
    }

    public final boolean aae(azz azz2) {
        switch (this.cyg) {
            case BLOCK_ALL_CHANGES: {
                return true;
            }
            case BLOCK_NEGATIVE_CHANGES: {
                if (bac.aph(azz2.cim())) {
                    return true;
                }
                return bac.apj(azz2.cim()) && azz2.cih() < 0.0f;
            }
            case BLOCK_POSITIVE_CHANGES: {
                if (bac.api(azz2.cim())) {
                    return true;
                }
                return bac.apj(azz2.cim()) && azz2.cih() > 0.0f;
            }
            case BLOCK_NOTHING: {
                return false;
            }
        }
        nhv.aav(5, "SFModifiableFloatAttribute", "isModifierBlocked() Invalid attributeblockingtype found: " + String.valueOf((Object)this.cyg));
        return true;
    }

    public final azz abp(SFGUID sFGUID) {
        assert (this.cap != null);
        if (sFGUID == null) {
            nhv.aav(5, "SFModifiableFloatAttribute", "removeModifier() ModifierGUID is null for attribute '" + this.anh() + "'");
            return null;
        }
        azz azz2 = null;
        if (this.cxw != null) {
            int n = this.cxw.size();
            for (int i = 0; i < n; ++i) {
                azz2 = (azz)this.cxw.get(i);
                if (!azz2.cik().equals(sFGUID)) continue;
                this.cxw.remove(i);
                this.apm();
                break;
            }
            if (this.cxw != null && this.cxw.isEmpty()) {
                this.cxw = null;
            }
        }
        return azz2;
    }

    private float[] apo() {
        if (this.cxw == null) {
            float[] fArray = new float[]{0.0f, 0.0f};
            return fArray;
        }
        boolean bl = SFAttributeTypes.aek(this.Type);
        float[] fArray = null;
        fArray = bl ? new float[14] : new float[8];
        int n = this.cxw.size();
        for (int i = 0; i < n; ++i) {
            azz azz2 = (azz)this.cxw.get(i);
            if (this.aae(azz2)) continue;
            float f = this.aak(azz2);
            int n2 = azz2.cim();
            if (n2 == 1) {
                fArray[1] = fArray[1] + f;
                continue;
            }
            if (bac.api(n2)) {
                int n3;
                if (fArray[n2] < f) {
                    fArray[n2] = f;
                }
                if (!bl || !azz2.cje() || !(fArray[n3 = n2 + 6] < f)) continue;
                fArray[n3] = f;
                continue;
            }
            if (!(fArray[n2] > f)) continue;
            fArray[n2] = f;
        }
        float[] fArray2 = new float[2];
        int n4 = 8;
        for (n = 0; n < n4; ++n) {
            fArray2[0] = fArray2[0] + fArray[n];
            if (n == 1 || !bl) continue;
            fArray2[1] = fArray2[1] + fArray[n + 6];
        }
        return fArray2;
    }
}

