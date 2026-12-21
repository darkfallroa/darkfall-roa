// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class dzd
extends epa {
    private mg eLe = null;

    public dzd() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.CREATE_RESOURCE;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFCreateResourceFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9243) {
            dkh.c(5, "SFCreateResourceFO", "doFunction() Invalid message received: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.eLe = (mg)ayz2;
        if (this.eLe.ResourceType <= 0) {
            dkh.c(5, "SFCreateResourceFO", "doFunction() ResourceType is invalid.");
            this.aAC();
            return;
        }
        if (this.eLe.jW > 0) {
            this.b(-1, this.eLe.ResourceType, this.GUID, this.eLe.jW);
        } else {
            this.g(this.eLe.ResourceType, this.GUID);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ejw ejw2) {
        gcu gcu2 = ejw2.aDe;
        if (gcu2 == null) {
            dkh.c(5, "SFCreateResourceFO", "handleResourceCreateResponse() Resource received from resourcemanager is null.");
            dkh.c(5, "SFCreateResourceFO", "handleResourceCreateResponse() Resource '" + ResourceTree.getName(this.eLe.ResourceType) + "' could not be created.");
            if (this.eLe.Cq()) {
                this.a(this.eLe, false);
            }
            this.aAC();
            return;
        }
        if (this.eLe.jZ != null) {
            dsy[] dsyArray = this.eLe.jZ;
            int n2 = dsyArray.length;
            block4: for (int i2 = 0; i2 < n2; ++i2) {
                dsy dsy2 = gcu2.aup().js(dsyArray[i2].getType());
                if (dsy2 == null) {
                    dkh.c(5, "SFCreateResourceFO", "handleResourceCreateResponse() Could not find attribute '" + dsyArray[i2].getName() + "' in resource '" + gcu2.getResourceName() + "'");
                    assert (false);
                    continue;
                }
                switch (dsyArray[i2].getDataType()) {
                    case 2: {
                        float f2 = ((efr)dsyArray[i2]).OX();
                        ((efr)dsy2).cL(f2);
                        continue block4;
                    }
                    case 7: {
                        String string = ((eme)dsyArray[i2]).getStringValue();
                        ((eme)dsy2).ib(string);
                        continue block4;
                    }
                    default: {
                        dkh.c(5, "SFCreateResourceFO", "handleResourceCreateResponse() Invalid attribute provided: " + dsyArray[i2].NU());
                        assert (false);
                        continue block4;
                    }
                }
            }
        }
        this.MessageDelegator.a(gcu2);
        if (this.eLe.Cq()) {
            this.a(this.eLe.SourceObjectGUID, this.eLe, true, gcu2.getGUID());
        }
        this.aAC();
    }
}

