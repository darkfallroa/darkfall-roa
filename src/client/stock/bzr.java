// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public abstract class bzr
extends cgf
implements cds {
    protected int grt = 0;
    protected float gru = 1.0f;
    protected float nvb = 1.0f;
    protected ceg nvc = null;
    protected List nvd = ner.dwb(8);
    private SFGUID nla = null;
    protected String gct = null;

    public bzr() {
        this.ObjectType = 65;
    }

    public final int ffy() {
        return this.grt;
    }

    public final void azn(int n) {
        this.grt = n;
    }

    public final float ffz() {
        return this.gru;
    }

    public final void agz(float f) {
        this.gru = f;
    }

    public final float fga() {
        return this.nvb;
    }

    public final void aha(float f) {
        this.nvb = f;
    }

    public cdb fgb() {
        return this.nvc;
    }

    public ceg fgc() {
        return this.nvc;
    }

    public final SFGUID fgd() {
        return this.nla;
    }

    public final void aqh(SFGUID sFGUID) {
        this.nla = sFGUID;
    }

    public final String fge() {
        return this.gct;
    }

    public final void alg(String string) {
        this.gct = string;
    }

    @Override
    public final void addRelation(dyr dyr2) {
        switch (dyr2.getRelationType()) {
            case 1029: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject == null) {
                    nhv.aav(5, "SFInteractionManager", "addRelation() EndPoint " + String.valueOf(dyr2.ccc()) + " of relation is null.");
                    return;
                }
                if (!(sFObject instanceof bzj)) {
                    nhv.aav(5, "SFInteractionManager", "addRelation() EndPoint " + String.valueOf(dyr2.ccc()) + " is not an interactionlogic: " + sFObject.getClass().getName());
                    return;
                }
                bzj bzj2 = (bzj)sFObject;
                this.aab(bzj2);
                break;
            }
            case 1030: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject instanceof ceg) {
                    this.nvc = (ceg)sFObject;
                    this.nvc.aaa(this);
                    this.fgg();
                    break;
                }
                nhv.aav(5, "SFInteractionManager", "addRelation() EndPoint " + String.valueOf(dyr2.ccc()) + " is not an inventory: " + sFObject.getClass().getName());
                break;
            }
            default: {
                super.addRelation(dyr2);
            }
        }
    }

    public final boolean fgf() {
        return this.azp(1);
    }

    @Override
    public final void removeRelation(dyr dyr2) {
        switch (dyr2.getRelationType()) {
            case 1029: {
                bzj bzj2 = this.aqi(dyr2.ccc());
                if (bzj2 == null) {
                    nhv.aav(5, "SFInteractionManager", "removeRelation() InteractionLogic " + String.valueOf(dyr2.ccc()) + " was not found.");
                    return;
                }
                this.aac(bzj2);
                break;
            }
            case 1030: {
                if (this.nvc == null) break;
                if (!this.nvc.getGUID().equals(dyr2.ccc())) {
                    nhv.aav(5, "SFInteractionManager", "removeRelation() Inventory " + String.valueOf(this.nvc.getGUID()) + " does not equal EndPoint " + String.valueOf(dyr2.ccc()));
                    return;
                }
                this.nvc.aaa((cds)null);
                this.nvc = null;
                this.fgh();
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    protected void fgg() {
    }

    protected void fgh() {
    }

    public final void aab(bzj bzj2) {
        if (this.azp(bzj2.fft())) {
            nhv.aav(5, "SFInteractionManager", "addInteractionLogic() InteractionManager " + String.valueOf(this.GUID) + " already contains interactionlogic of type " + bzj2.fft());
            return;
        }
        this.nvd.add(bzj2);
        if (!this.Initialized) {
            return;
        }
        bzj2.aab(this);
        if ((this.grt & bzj2.fft()) <= 0) {
            this.grt |= bzj2.fft();
        }
        this.aad(bzj2);
    }

    public final bzj azo(int n) {
        int n2 = this.nvd.size();
        for (int i = 0; i < n2; ++i) {
            bzj bzj2 = (bzj)this.nvd.get(i);
            if (bzj2.fft() != n) continue;
            return bzj2;
        }
        nhv.aav(5, "SFInteractionManager", "getInteractionLogic() InteractionLogic with type=" + n + " was not found.");
        return null;
    }

    public final bzj aqi(SFGUID sFGUID) {
        int n = this.nvd.size();
        for (int i = 0; i < n; ++i) {
            bzj bzj2 = (bzj)this.nvd.get(i);
            if (!bzj2.getGUID().equals(sFGUID)) continue;
            return bzj2;
        }
        nhv.aav(5, "SFInteractionManager", "getInteractionLogic() InteractionLogic with GUID=" + String.valueOf(sFGUID) + " was not found.");
        return null;
    }

    public final void aac(bzj bzj2) {
        assert (this.Initialized);
        if (!this.azp(bzj2.fft())) {
            nhv.aav(5, "SFInteractionManager", "removeInteractionLogic() InteractionManager " + String.valueOf(this.GUID) + " doesn't contain interactionlogic of type " + bzj2.fft());
            return;
        }
        this.nvd.remove(bzj2);
        if (!this.Initialized) {
            return;
        }
        bzj2.aab((bzr)null);
    }

    protected final boolean azp(int n) {
        int n2 = this.nvd.size();
        for (int i = 0; i < n2; ++i) {
            bzj bzj2 = (bzj)this.nvd.get(i);
            if (bzj2.fft() != n) continue;
            return true;
        }
        return false;
    }

    protected void aad(bzj bzj2) {
    }

    protected final void fgi() {
        int n = this.nvd.size();
        for (int i = 0; i < n; ++i) {
            ((bzj)this.nvd.get(i)).ffw();
        }
    }

    @Override
    public int getResourceType() {
        return -1;
    }

    public final SFGUID fgj() {
        return null;
    }

    @Override
    public final boolean dpd() {
        return false;
    }
}

