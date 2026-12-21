// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class bxk
extends bvy {
    private dru noo = null;
    private fnv nop = null;

    public bxk() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.REMOVE_INVENTORY_ITEM;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9232) {
            this.fdb();
            return;
        }
        this.nop = (fnv)foo2;
        boolean bl = true;
        if (this.nop.ahvi <= 0) {
            bl = false;
        } else if (this.nop.odg == null) {
            bl = false;
        } else if (this.nop.gpb == null) {
            bl = false;
        } else if (this.nop.ili == null) {
            bl = false;
        } else if (this.nop.ord == null) {
            bl = false;
        }
        if (!bl) {
            this.fdb();
            return;
        }
        dsd dsd2 = new dsd();
        dsd2.GUID = this.nop.ili;
        dsd2.odl = this.nop.ord;
        this.noo = new dru();
        this.noo.yzr = this.MessageDelegator.getGUID();
        this.noo.afs = this.GUID;
        this.noo.yzs = this.nop.ahvi;
        this.noo.yzt = this.nop.ahvi;
        this.noo.odg = this.nop.odg;
        this.noo.gpb = this.nop.gpb;
        this.noo.zap = dsd2;
        this.noo.dgh = null;
        this.noo.yzp = false;
        this.aaa(this.noo);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11266: {
                this.aaa((hdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hdk hdk2) {
        if (hdk2.aigr) {
            // empty if block
        }
        if (this.nop.lbw()) {
            this.aaa(this.nop.SourceObjectGUID, this.nop, hdk2.aigr, null);
        }
        if (hdk2.yzi != null && hdk2.yzi.yzr != null) {
            this.MessageDelegator.bel(hdk2.yzi.yzr);
        }
        this.fdb();
    }
}

