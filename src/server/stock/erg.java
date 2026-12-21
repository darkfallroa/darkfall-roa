// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class erg
extends gcu
implements lct {
    protected ld vO = null;
    protected aas fyd = null;

    public erg(boolean bl2) {
        super(bl2);
        this.ObjectType = 99;
    }

    public final ld jE() {
        return this.vO;
    }

    public final void a(ld ld2) {
        this.vO = ld2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.fyd != null) {
            this.fyd.doTick(sFGameTime);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.fyd != null) {
            this.fyd.remove();
            this.fyd = null;
        }
    }

    @Override
    protected void q() {
        super.q();
        ld ld2 = (ld)hsj.bwx().get(this.br());
        if (ld2 == null) {
            assert (false);
            return;
        }
        this.vO = ld2;
        this.aHx();
    }

    private void aHx() {
        dsy dsy2 = this.aup().js(1408);
        if (dsy2 == null) {
            return;
        }
        if (!(dsy2 instanceof exf)) {
            dkh.c(5, "SFBuildingServer", "handleObjectInitialized() Not a boolean attribute");
            assert (false);
            return;
        }
        if (this.vO.hD() == null) {
            assert (false);
            return;
        }
        exf exf2 = (exf)dsy2;
        this.fyd = new aas(this);
        this.fyd.au(exf2.getBooleanValue());
        this.fyd.setMeshXML(this.vO.hD());
        this.fyd.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.fyd);
    }

    public boolean canToggleGate() {
        if (this.fyd == null) {
            return false;
        }
        return this.fyd.canToggleGate();
    }

    public void rc() {
        if (this.fyd == null) {
            return;
        }
        this.fyd.rc();
    }
}

