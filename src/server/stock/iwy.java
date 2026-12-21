// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class iwy
extends epa {
    private jrk enX = null;
    private SFVector3 HL = null;
    private duc cRP = null;

    public iwy() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.CORPSE_SPAWNER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9237) {
            this.aAC();
            return;
        }
        this.enX = (jrk)ayz2;
        if (this.enX.ResourceType <= 0) {
            this.aAC();
            return;
        }
        if (!ResourceTree.isDescendant(this.enX.ResourceType, lft.kYg) && !ResourceTree.isDescendant(this.enX.ResourceType, lft.kYd)) {
            this.aAC();
            return;
        }
        this.HL = this.enX.HL == null ? this.fh(ayz2.SourceObjectGUID) : this.enX.HL;
        boolean bl2 = ResourceTree.isDescendant(this.enX.ResourceType, lft.kYg);
        String string = this.enX.DisplayName;
        this.cRP = arw.a(bl2, this.MessageDelegator, string, this.enX.ResourceType);
        this.cRP.bu().setPosition(this.HL);
        float f2 = (float)(Math.PI * 2 * Math.random());
        this.cRP.bu().setRotation(new jei(0.0f, f2, 0.0f));
        this.cRP.oP(this.enX.ResourceType);
        this.MessageDelegator.a(this.cRP);
        if (bl2) {
            this.mx(false);
            this.aAC();
        } else {
            this.ec(this.cRP.avI());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6151: {
                this.a((jsa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void mx(boolean bl2) {
        assert (this.enX != null);
        assert (this.cRP != null);
        ft[] ftArray = this.enX.ctM;
        if (ftArray == null && bl2 && (ftArray = aph.eJ(this.cRP.avI())) == null) {
            return;
        }
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.cRP.getGUID();
        itz2.TargetObjectGUID = this.cRP.getGUID();
        itz2.ctM = ftArray;
        itz2.ctN = false;
        this.MessageDelegator.w(itz2);
    }

    private SFVector3 fh(SFGUID sFGUID) {
        assert (sFGUID != null);
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            return null;
        }
        return ((drx)kof2).bu().getPosition();
    }

    private void a(jsa jsa2) {
        if (jsa2.jOX) {
            this.mx(true);
        }
        this.aAC();
    }

    private void ec(int n2) {
        assert (n2 > 0);
        mav mav2 = (mav)this.MessageDelegator.a(6150, this.GUID, bvd.cXv);
        mav2.bu = 1;
        mav2.ResourceType = n2;
        this.MessageDelegator.w(mav2);
    }
}

