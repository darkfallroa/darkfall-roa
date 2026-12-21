// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ahi
extends ahf {
    public SFVector3 Position;

    public ahi(SFVector3 sFVector3, float f) {
        super(f);
        this.Position = sFVector3;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aau(this.Position);
    }

    public final void aav(SFVector3 sFVector3) {
        if (this.dhk == null) {
            nhv.aav(5, "SFEngineAOI", "modifyStaticPosition(): " + String.valueOf(this.getGUID()) + ": No sensor GUID");
            return;
        }
        if (this.Position == null) {
            nhv.aav(5, "SFEngineAOI", "modifyStaticPosition(): " + String.valueOf(this.getGUID()) + ": Current position == null");
            return;
        }
        if (sFVector3 == null) {
            nhv.aav(5, "SFEngineAOI", "modifyStaticPosition(): " + String.valueOf(this.getGUID()) + ": New position == null");
            return;
        }
        if (this.Position.equalsEpsilon(sFVector3)) {
            return;
        }
        this.Position = sFVector3;
        mmu mmu2 = (mmu)this.MessageDelegator.aae(541);
        mmu2.blu(this.GUID);
        mmu2.avf(false);
        mmu2.bjk(false);
        mmu2.ayg(false);
        mmu2.bni(false);
        mmu2.bll(this.dhk);
        mmu2.bni(true);
        mmu2.bmiu = this.Position;
        mmu2.bmiv = new nir();
        this.MessageDelegator.aaa(mmu2);
    }
}

