// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class byi
extends bvy {
    private foh nqq = null;
    private SFPhysicalObject nsk = null;
    private static final float nsl = 2.0f;
    private static final float nsm = 4.0f;

    public byi() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SUMMON_OBJECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9234) {
            this.fdb();
            return;
        }
        this.nqq = (foh)foo2;
        if (this.nqq.ResourceType <= 0) {
            this.fdb();
            return;
        }
        if (this.nqq.SourceObjectGUID == null) {
            this.fdb();
            return;
        }
        this.aaa(-1, this.nqq.ResourceType, net.boxl, 1);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                gny gny2 = (gny)sFMessageBase;
                SFPhysicalObject sFPhysicalObject = gny2.ajmn;
                if (sFPhysicalObject == null) {
                    this.fdb();
                    return;
                }
                this.nsk = sFPhysicalObject;
                this.ffj();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ffj() {
        assert (this.nsk.gvw() != null);
        assert (this.nsk.gdz() != null);
        SFVector3 sFVector3 = this.nqq.Rotation.shq();
        sFVector3.x = 0.0f;
        sFVector3.z = 0.0f;
        this.nsk.gdz().ado(this.nqq.Position);
        this.nsk.gdz().aag(new nir(sFVector3));
        ckn ckn2 = ((cjz)this.nsk.gdz()).gdj();
        ckn2.aap(this.nqq.Rotation);
        ckn2.and(true);
        this.MessageDelegator.aaa(this.nsk);
        this.fdb();
    }
}

