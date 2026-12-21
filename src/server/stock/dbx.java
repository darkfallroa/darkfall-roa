// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class dbx
extends gcu
implements lct {
    protected ank emT = null;
    protected jgo emU = null;

    public dbx(boolean bl2) {
        super(bl2);
        this.ObjectType = 129;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.emU != null) {
            this.emU.remove();
            this.emU = null;
        }
    }

    public final ank anS() {
        return this.emT;
    }

    public final void a(ank ank2) {
        this.emT = ank2;
    }

    @Override
    protected void q() {
        super.q();
        ank ank2 = (ank)hsj.bwK().get(this.br());
        if (ank2 == null) {
            dkh.c(5, "SFHouse", "handleMeshObjectAdded() HouseInfo == null: " + this.getResourceName());
            assert (false);
            return;
        }
        this.a(ank2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.emU != null) {
            this.emU.doTick(sFGameTime);
        }
    }
}

