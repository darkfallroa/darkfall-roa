// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class lgm
extends epa {
    private ayz gaO = null;
    private int[] ResourceTypes = null;

    public lgm() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.RESOURCE_SPAWNER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        this.gaO = ayz2;
        String string = this.a(this.fuB, n2);
        anh anh2 = (anh)this.MessageDelegator.a(11526, this.GUID, bvd.cUQ);
        anh2.setObjectType(71);
        anh2.er(n2);
        anh2.setServerObject(true);
        anh2.setDirectoryName(null);
        anh2.aL(string);
        anh2.mo(true);
        anh2.kh(this.GUID);
        anh2.j(1);
        this.MessageDelegator.d(anh2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11527: {
                this.a((fmo)sFMessageBase);
                break;
            }
            case 11530: {
                this.aAC();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fmo fmo2) {
        Object object = fmo2.ghI;
        if (object == null) {
            this.aAC();
            return;
        }
        this.ResourceTypes = (int[])object;
        if (Oz.isDescendant(this.gaO.bt, lmr.lnV)) {
            ft[] ftArray = new ft[this.ResourceTypes.length];
            for (int i2 = 0; i2 < ftArray.length; ++i2) {
                ftArray[i2] = new ft();
                ftArray[i2].ResourceType = this.ResourceTypes[i2];
                ftArray[i2].jX = false;
            }
            this.b(lmr.lnS, ftArray);
        } else {
            this.aAC();
        }
    }

    private void b(int n2, ft[] ftArray) {
        assert (ftArray != null);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.bt = n2;
        itz2.SourceObjectGUID = this.gaO.SourceObjectGUID;
        itz2.TargetObjectGUID = this.gaO.SourceObjectGUID;
        itz2.ctM = ftArray;
        this.MessageDelegator.w(itz2);
    }
}

