// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byg
extends bvy {
    private nhw abk = new nhw("SFSchematicFO");
    private cux nsa;
    private foj nsb;
    private int nsc = 0;
    private SFGUID nsd;

    public byg() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SCHEMATIC;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFSchematicFO", "doFunction() functionMessage is null");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9257) {
            this.fdb();
            return;
        }
        this.nsb = (foj)foo2;
        this.nsa = (cux)this.apq(this.nsb.SourceObjectGUID);
        this.nsc = this.nsb.ggx;
        this.aaa(-1, this.nsb.ggx, this.nsb.SourceObjectGUID, 1);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 11266: {
                this.aaa((hdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gny gny2) {
        Object object2;
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFCraftingFO", "handleResourceCreateResponse() ResourcList returned from resourcemanager is null.");
            if (this.nsb.lbw()) {
                this.aaa(this.nsb, false);
            }
            this.fdb();
            return;
        }
        String string = null;
        if (!SFResourceConstants.buv(sFPhysicalObject.getResourceType())) {
            object2 = (agi)sFPhysicalObject.gvx().acx(1360);
            if (object2 == null) {
                object2 = new agi();
                ((afm)object2).setType(1360);
                sFPhysicalObject.gvx().aab((afm)object2);
            }
            string = this.nsa.bes().awb();
            ((agi)object2).ach(string);
        }
        for (afm object3 : this.nsb.ahwf) {
            afm afm2 = sFPhysicalObject.gvx().acx(object3.getType());
            if (afm2 == null) {
                sFPhysicalObject.gvx().aab(object3.anj());
                continue;
            }
            afm2.aae(object3.anl());
        }
        object2 = this.aag(sFPhysicalObject);
        if (object2 == null) {
            nhv.aav(5, "SFCraftingFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + sFPhysicalObject.gwa() + "'");
            this.fdb();
            return;
        }
        this.MessageDelegator.aaa(sFPhysicalObject);
        ceo ceo2 = new ceo();
        ceo2.orf = object2;
        dro dro2 = new dro();
        dro2.yzr = this.MessageDelegator.kbu();
        dro2.afs = this.GUID;
        dro2.yzs = this.nsa.getResourceType();
        dro2.yzt = this.nsa.getResourceType();
        dro2.odg = this.nsa.hag().fgb().getGUID();
        SFGUID sFGUID = this.fdw();
        dro2.gpb = sFGUID != null ? sFGUID : dro2.odg;
        dro2.yzv = new ceo[]{ceo2};
        this.nsd = sFPhysicalObject.getGUID();
        this.aaa(dro2);
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.ahuc && fnl2.TargetObjectGUID == null) {
            return;
        }
        if (!fnl2.ahuc) {
            if (this.nsb.lbw()) {
                this.aaa(this.nsb, false);
            }
            this.fdb();
            return;
        }
        this.nsd = fnl2.TargetObjectGUID;
        cdi cdi2 = this.abf(this.nsd, this.nsc);
        ceo ceo2 = new ceo();
        ceo2.orf = cdi2;
        dro dro2 = new dro();
        dro2.yzr = this.MessageDelegator.kbu();
        dro2.afs = this.GUID;
        dro2.yzs = this.nsb.ahwe;
        dro2.yzt = this.nsb.ahwe;
        dro2.odg = this.nsb.ahwg;
        dro2.gpb = this.nsb.ahwg;
        dro2.yzv = new ceo[]{ceo2};
        this.aaa(dro2);
    }

    private void aaa(hdk hdk2) {
        cdi cdi2;
        if (hdk2.yzi == null) {
            nhv.aav(5, "SFSchematicFO", "handleTransactionResponse() Info is null.");
            this.fdb();
            return;
        }
        if (this.nsb.lbw()) {
            this.aaa(this.nsb, true);
        }
        if ((cdi2 = this.nsa.haj().ase(this.nsd)) == null) {
            nhv.aav(5, "SFSchematicFO", "handleTransactionResponse() Could not find inventoryitem " + String.valueOf(this.nsd));
            assert (false);
        } else {
            cej cej2 = cdi2.fnr();
            this.nsa.bes().aaa(cej2, this.nsb.hjm, this.nsb.afsi);
        }
        this.fdb();
    }

    private SFGUID fdw() {
        dfx dfx2 = (dfx)this.nsa.hgr().aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if (dfx2 != null) {
            SFGUID sFGUID = dfx2.ijc();
            cea cea2 = this.nsa.hag().fgb().fmk();
            cdi cdi2 = cea2.ata(sFGUID);
            if (cdi2 != null) {
                return cdi2.getGUID();
            }
        }
        return null;
    }
}

