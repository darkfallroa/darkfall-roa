// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class bxv
extends bvy {
    private foz nqn = null;
    private SFGUID nqo = null;

    public bxv() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CHANGE_VISUAL_FEATURE;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9241) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "doFunction() Invalid message received: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nqn = (foz)foo2;
        this.nqo = this.app(this.nqn.SourceObjectGUID);
        if (this.nqo == null) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "doFunction() SourceObjectInventoryGUID is null.");
            this.fdb();
            return;
        }
        switch (this.nqn.rjq) {
            case 1: 
            case 2: {
                int n2 = this.nqn.ResourceType;
                cpf cpf2 = this.azi(n2);
                if (cpf2 == null) {
                    nhv.aav(5, "SFChangeVisualFeatureFO", "doFunction() Could not create featureitem for resource '" + ResourceTree.dww(n2) + "'");
                    this.fdb();
                    return;
                }
                this.aaa(this.nqo, this.nqn.rjq, cpf2);
                break;
            }
            case 3: 
            case 4: {
                if (this.nqn.Color == null) {
                    nhv.aav(5, "SFChangeVisualFeatureFO", "doFunction() Color is null.");
                    this.fdb();
                    return;
                }
                this.aaa(this.nqo, this.nqn.rjq, this.nqn.Color);
                break;
            }
            default: {
                nhv.aav(5, "SFChangeVisualFeatureFO", "doFunction() Invalid operationtype provided: " + this.nqn.rjq);
                this.fdb();
                return;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private cpf azi(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "createFeatureItem() ResourceType is invalid.");
            return null;
        }
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "createFeatureItem() No resourcelistitem found for resourcetype " + n);
            return null;
        }
        if (!ResourceTree.aak(n, SFResourceConstants.ulw, false)) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "createFeatureItem() ResourceType '" + njb2.getName() + "' is not a 'Visual Feature'");
            return null;
        }
        if (njb2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_NONE) {
            nhv.aav(5, "SFChangeVisualFeatureFO", "createFeatureItem() Resource '" + njb2.getName() + "' has invalid layertype.");
            return null;
        }
        cpf cpf2 = new cpf();
        cpf2.ResourceType = n;
        cpf2.hdo = njb2.fnn();
        return cpf2;
    }

    private void aaa(fwl fwl2) {
        if (!fwl2.agf) {
            // empty if block
        }
        this.fdb();
    }

    private void aaa(SFGUID sFGUID, int n, SFColorRGBA sFColorRGBA) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFColorRGBA != null);
        fvd fvd2 = (fvd)this.MessageDelegator.aap(7975, this.GUID, sFGUID);
        fvd2.rjq = n;
        fvd2.Color = sFColorRGBA;
        this.MessageDelegator.abd(fvd2);
    }

    private void aaa(SFGUID sFGUID, int n, cpf cpf2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (cpf2 != null);
        fvd fvd2 = (fvd)this.MessageDelegator.aap(7975, this.GUID, sFGUID);
        fvd2.rjq = n;
        fvd2.qnr = cpf2;
        this.MessageDelegator.abd(fvd2);
    }
}

