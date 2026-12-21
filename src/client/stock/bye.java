// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class bye
extends bvy {
    private foo nll = null;
    private int[] ResourceTypes = null;

    public bye() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.RESOURCE_SPAWNER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        this.nll = foo2;
        String string = this.aaa(this.njf, n);
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.amu(71);
        fyi2.amv(n);
        fyi2.ams(true);
        fyi2.adh(null);
        fyi2.avo(string);
        fyi2.axg(true);
        fyi2.bhw(this.GUID);
        fyi2.blt(1);
        this.MessageDelegator.abc(fyi2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11527: {
                this.aab((fyh)sFMessageBase);
                break;
            }
            case 11530: {
                this.fdb();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(fyh fyh2) {
        Object object = fyh2.aink;
        if (object == null) {
            this.fdb();
            return;
        }
        this.ResourceTypes = (int[])object;
        if (nht.adz(this.nll.hig, SFFunctionConstants.niq)) {
            ddr[] ddrArray = new ddr[this.ResourceTypes.length];
            for (int i = 0; i < ddrArray.length; ++i) {
                ddrArray[i] = new ddr();
                ddrArray[i].ResourceType = this.ResourceTypes[i];
                ddrArray[i].twr = false;
            }
            this.aaa(SFFunctionConstants.nin, ddrArray);
        } else {
            this.fdb();
        }
    }

    private void aaa(int n, ddr[] ddrArray) {
        assert (ddrArray != null);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.hig = n;
        fnr2.SourceObjectGUID = this.nll.SourceObjectGUID;
        fnr2.TargetObjectGUID = this.nll.SourceObjectGUID;
        fnr2.nra = ddrArray;
        this.MessageDelegator.abd(fnr2);
    }
}

