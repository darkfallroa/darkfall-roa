// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byf
extends bvy {
    private fos nrx = null;
    private SFPhysicalObject nry = null;
    private int npq = 0;

    public byf() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.RESOURCE_UNSPAWNER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9238) {
            this.fdb();
            return;
        }
        this.nrx = (fos)foo2;
        this.nry = (SFPhysicalObject)this.MessageDelegator.aad(this.nrx.TargetObjectGUID);
        if (this.nry == null) {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
        this.npq = SFResourceConstants.brv(this.nry.getResourceType());
        if (this.npq <= 0) {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
        if (!(this.nry instanceof cys)) {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
        cys cys2 = (cys)this.nry;
        if (!cys2.hut()) {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
        cys2.htm();
        this.removeObject();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1044: {
                this.aab((gdh)sFMessageBase);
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

    private afm[] bpj() {
        ArrayList<afm> arrayList = new ArrayList<afm>();
        agi agi2 = (agi)this.nry.gvx().acx(1360);
        if (agi2 != null) {
            arrayList.add(agi2.ank());
        }
        afu afu2 = (afu)this.nry.gvx().acx(352);
        if (afu2 != null) {
            arrayList.add(afu2.ank());
            ((afm)arrayList.get(1)).setType(9472);
        }
        afu afu3 = (afu)this.nry.gvx().acx(400);
        if (afu3 != null) {
            arrayList.add(afu3.ank());
            ((afm)arrayList.get(2)).setType(12352);
        }
        afm[] afmArray = new afm[arrayList.size()];
        afmArray = arrayList.toArray(afmArray);
        return afmArray;
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.ahuc && fnl2.TargetObjectGUID == null) {
            return;
        }
        if (!fnl2.ahuc) {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
        SFGUID sFGUID = fnl2.TargetObjectGUID;
        cdi cdi2 = this.abf(sFGUID, this.npq);
        ceo ceo2 = new ceo();
        ceo2.orf = cdi2;
        dro dro2 = new dro();
        dro2.yzr = this.MessageDelegator.kbu();
        dro2.afs = this.GUID;
        dro2.yzs = this.nrx.pyg;
        dro2.yzt = this.nrx.pyg;
        dro2.odg = this.nrx.odg;
        dro2.gpb = this.nrx.odg;
        dro2.yzv = new ceo[]{ceo2};
        this.aaa(dro2);
        gty gty2 = (gty)this.MessageDelegator.aap(3598, this.GUID, net.bpgk);
        gty2.dbz = net.bmt(this.nrx.SourceObjectGUID);
        gty2.mvz = this.nrx.mvz;
        gty2.ResourceType = this.nry.getResourceType();
        this.MessageDelegator.abd(gty2);
    }

    private void aab(gdh gdh2) {
        if (!gdh2.aiva) {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
        this.aaa(this.nrx.SourceObjectGUID, this.npq, this.bpj());
    }

    private void aaa(hdk hdk2) {
        if (hdk2.yzi == null) {
            this.fdb();
            return;
        }
        if (this.nrx.lbw()) {
            this.aaa(this.nrx, true);
        }
        if (hdk2.yzi.yzr != null) {
            this.MessageDelegator.bel(hdk2.yzi.yzr);
        }
        this.fdb();
    }

    private void removeObject() {
        assert (this.nry != null);
        if (ResourceTree.adz(this.nry.getResourceType(), SFResourceConstants.utq)) {
            hal hal2 = (hal)this.MessageDelegator.aap(17666, this.GUID, net.bozy);
            hal2.akfg = this.nry.getGUID();
            this.MessageDelegator.abd(hal2);
        } else if (ResourceTree.adz(this.nry.getResourceType(), SFResourceConstants.uco)) {
            gce gce2 = (gce)this.MessageDelegator.aap(14594, this.GUID, net.bozz);
            gce2.aisq = this.nry.getGUID();
            this.MessageDelegator.abd(gce2);
        } else if (ResourceTree.adz(this.nry.getResourceType(), SFResourceConstants.uub)) {
            eqg eqg2 = (eqg)this.MessageDelegator.aap(3074, this.GUID, net.bozu);
            eqg2.afua = this.nry.getGUID();
            this.MessageDelegator.abd(eqg2);
        } else {
            if (this.nrx.lbw()) {
                this.aaa(this.nrx, false);
            }
            this.fdb();
            return;
        }
    }

    private void aaa(SFGUID sFGUID, int n, afm[] afmArray) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (afmArray != null);
        fno fno2 = (fno)this.MessageDelegator.aap(9243, this.GUID, sFGUID.getOSGUID());
        fno2.ahvp = 8;
        fno2.hig = SFFunctionConstants.nio;
        fno2.SourceObjectGUID = this.GUID;
        fno2.TargetObjectGUID = sFGUID;
        fno2.ResourceType = n;
        fno2.caq = afmArray;
        this.MessageDelegator.abd(fno2);
    }
}

