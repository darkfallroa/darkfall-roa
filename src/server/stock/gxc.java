// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class gxc
extends epa {
    private fnw hMe = null;
    private SFGUID hMf = null;

    public gxc() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.CHANGE_VISUAL_FEATURE;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFChangeVisualFeatureFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9241) {
            dkh.c(5, "SFChangeVisualFeatureFO", "doFunction() Invalid message received: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.hMe = (fnw)ayz2;
        this.hMf = this.gi(this.hMe.SourceObjectGUID);
        if (this.hMf == null) {
            dkh.c(5, "SFChangeVisualFeatureFO", "doFunction() SourceObjectInventoryGUID is null.");
            this.aAC();
            return;
        }
        switch (this.hMe.FO) {
            case 1: 
            case 2: {
                int n3 = this.hMe.ResourceType;
                kts kts2 = this.xX(n3);
                if (kts2 == null) {
                    dkh.c(5, "SFChangeVisualFeatureFO", "doFunction() Could not create featureitem for resource '" + ResourceTree.getName(n3) + "'");
                    this.aAC();
                    return;
                }
                this.a(this.hMf, this.hMe.FO, kts2);
                break;
            }
            case 3: 
            case 4: {
                if (this.hMe.Color == null) {
                    dkh.c(5, "SFChangeVisualFeatureFO", "doFunction() Color is null.");
                    this.aAC();
                    return;
                }
                this.a(this.hMf, this.hMe.FO, this.hMe.Color);
                break;
            }
            default: {
                dkh.c(5, "SFChangeVisualFeatureFO", "doFunction() Invalid operationtype provided: " + this.hMe.FO);
                this.aAC();
                return;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private kts xX(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFChangeVisualFeatureFO", "createFeatureItem() ResourceType is invalid.");
            return null;
        }
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            dkh.c(5, "SFChangeVisualFeatureFO", "createFeatureItem() No resourcelistitem found for resourcetype " + n2);
            return null;
        }
        if (!ResourceTree.b(n2, lft.laO, false)) {
            dkh.c(5, "SFChangeVisualFeatureFO", "createFeatureItem() ResourceType '" + cex2.getName() + "' is not a 'Visual Feature'");
            return null;
        }
        if (cex2.zr() == SFPaperdollConstants$LayerTypes.LAYER_NONE) {
            dkh.c(5, "SFChangeVisualFeatureFO", "createFeatureItem() Resource '" + cex2.getName() + "' has invalid layertype.");
            return null;
        }
        kts kts2 = new kts();
        kts2.ResourceType = n2;
        kts2.br = cex2.zr();
        return kts2;
    }

    private void a(kvq kvq2) {
        if (!kvq2.fm) {
            // empty if block
        }
        this.aAC();
    }

    private void a(SFGUID sFGUID, int n2, SFColorRGBA sFColorRGBA) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (sFColorRGBA != null);
        hdm hdm2 = (hdm)this.MessageDelegator.a(7975, this.GUID, sFGUID);
        hdm2.FO = n2;
        hdm2.Color = sFColorRGBA;
        this.MessageDelegator.w(hdm2);
    }

    private void a(SFGUID sFGUID, int n2, kts kts2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (kts2 != null);
        hdm hdm2 = (hdm)this.MessageDelegator.a(7975, this.GUID, sFGUID);
        hdm2.FO = n2;
        hdm2.cQd = kts2;
        this.MessageDelegator.w(hdm2);
    }
}

