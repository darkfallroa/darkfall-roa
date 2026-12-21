// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class kux
extends epa {
    private cbr eqs = null;
    private gcu kLh = null;
    private static final float hgV = 2.0f;
    private static final float hgU = 4.0f;

    public kux() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.SUMMON_OBJECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9234) {
            this.aAC();
            return;
        }
        this.eqs = (cbr)ayz2;
        if (this.eqs.ResourceType <= 0) {
            this.aAC();
            return;
        }
        if (this.eqs.SourceObjectGUID == null) {
            this.aAC();
            return;
        }
        this.b(-1, this.eqs.ResourceType, bvd.cVs, 1);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                ejw ejw2 = (ejw)sFMessageBase;
                gcu gcu2 = ejw2.aDe;
                if (gcu2 == null) {
                    this.aAC();
                    return;
                }
                this.kLh = gcu2;
                this.cgv();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void cgv() {
        assert (this.kLh.baX() != null);
        assert (this.kLh.bu() != null);
        SFVector3 sFVector3 = this.eqs.Rotation.bPb();
        sFVector3.x = 0.0f;
        sFVector3.z = 0.0f;
        this.kLh.bu().setPosition(this.eqs.Position);
        this.kLh.bu().setRotation(new jei(sFVector3));
        fka fka2 = ((kbz)this.kLh.bu()).NX();
        fka2.x(this.eqs.Rotation);
        fka2.gM(true);
        this.MessageDelegator.a(this.kLh);
        this.aAC();
    }
}

