// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;

public class cmm
extends cmk {
    private cod qer = null;
    private cod qes = null;
    private nfj qet = null;
    private nfj qeu = new nfj();
    private boolean qev;

    public cmm(csz csz2) {
        super(csz2);
    }

    @Override
    public final cod gmk() {
        return this.qer;
    }

    public final nfj gml() {
        return this.qet;
    }

    public final void aaa(nfj nfj2) {
        this.qeu = this.qet;
        this.qet = nfj2;
        this.qel.glb();
    }

    public final nfj gmm() {
        return this.qeu;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qer = new cod();
    }

    @Override
    public void aaa(cnw cnw2, boolean bl) {
        super.aaa(cnw2, bl);
        this.qek.had().aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    @Override
    public final void aab(cod cod2) {
        assert (cod2 != null);
        if (this.qer.equals(cod2)) {
            return;
        }
        this.qes = this.qer;
        this.qer = cod2;
        if (this.qer.qkh != this.qes.qkh) {
            if (this.qer.qkh) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        this.qel.glb();
    }

    @Override
    public void gmn() {
        super.gmn();
        this.qer = new cod();
    }

    @Override
    protected void aaa(coa coa2) {
        if (!this.goy().fnf()) {
            return;
        }
        switch (coa2.qjt) {
            case 5: {
                this.qem = true;
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                this.qem = false;
                break;
            }
            default: {
                return;
            }
        }
    }
}

