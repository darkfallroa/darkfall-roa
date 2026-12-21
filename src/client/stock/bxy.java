// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;

public class bxy
extends bvy {
    private fno nqu = null;

    public bxy() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CREATE_RESOURCE;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFCreateResourceFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9243) {
            nhv.aav(5, "SFCreateResourceFO", "doFunction() Invalid message received: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nqu = (fno)foo2;
        if (this.nqu.ResourceType <= 0) {
            nhv.aav(5, "SFCreateResourceFO", "doFunction() ResourceType is invalid.");
            this.fdb();
            return;
        }
        if (this.nqu.gjm > 0) {
            this.aaa(-1, this.nqu.ResourceType, this.GUID, this.nqu.gjm);
        } else {
            this.aak(this.nqu.ResourceType, this.GUID);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFCreateResourceFO", "handleResourceCreateResponse() Resource received from resourcemanager is null.");
            nhv.aav(5, "SFCreateResourceFO", "handleResourceCreateResponse() Resource '" + ResourceTree.dww(this.nqu.ResourceType) + "' could not be created.");
            if (this.nqu.lbw()) {
                this.aaa(this.nqu, false);
            }
            this.fdb();
            return;
        }
        if (this.nqu.caq != null) {
            afm[] afmArray;
            block4: for (afm afm2 : afmArray = this.nqu.caq) {
                if (afm2 == null) {
                    nhv.aav(5, "SFCreateResourceFO", "handleResourceCreateResponse() Attribute is null for: " + sFPhysicalObject.gwa());
                    continue;
                }
                afm afm3 = sFPhysicalObject.gvx().acx(afm2.getType());
                if (afm3 == null) {
                    nhv.aav(5, "SFCreateResourceFO", "handleResourceCreateResponse() Could not find attribute '" + afm2.anh() + "' in resource '" + sFPhysicalObject.gwa() + "'");
                    assert (false);
                    continue;
                }
                switch (afm2.ane()) {
                    case 2: {
                        float f = ((afu)afm2).aom();
                        ((afu)afm3).aak(f);
                        continue block4;
                    }
                    case 7: {
                        String string = ((agi)afm2).aqc();
                        ((agi)afm3).ach(string);
                        continue block4;
                    }
                    default: {
                        nhv.aav(5, "SFCreateResourceFO", "handleResourceCreateResponse() Invalid attribute provided: " + afm2.anm());
                        assert (false);
                        continue block4;
                    }
                }
            }
        }
        this.MessageDelegator.aaa(sFPhysicalObject);
        if (this.nqu.lbw()) {
            this.aaa(this.nqu.SourceObjectGUID, this.nqu, true, sFPhysicalObject.getGUID());
        }
        this.fdb();
    }
}

