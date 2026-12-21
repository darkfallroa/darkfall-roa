// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cxj
extends cxc {
    private List sip = ner.rzj();
    private cdp rev = new cdp();
    protected boolean siq = false;

    public cxj() {
        super(true);
    }

    @Override
    public final cdl hag() {
        return this.rev;
    }

    @Override
    public void aab(cdl cdl2) {
        this.rev = (cdp)cdl2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (!this.sip.isEmpty()) {
            Iterator iterator = this.sip.iterator();
            while (iterator.hasNext()) {
                cxl cxl2 = (cxl)iterator.next();
                this.ayb(cxl2.sjf);
                iterator.remove();
            }
        }
        if (this.rev != null) {
            this.MessageDelegator.aoi(this.rev.getGUID());
        }
    }

    public void hof() {
        if (!this.sip.isEmpty()) {
            for (cxl cxl2 : this.sip) {
                fzx fzx2 = (fzx)this.MessageDelegator.aap(25864, this.getGUID(), cxl2.och);
                this.MessageDelegator.abc(fzx2);
            }
        }
    }

    public void blj(int n) {
        cxl cxl2;
        SFGUID sFGUID = this.bll(n);
        if (sFGUID != null && (cxl2 = this.axz(sFGUID)) != null) {
            fzx fzx2 = (fzx)this.MessageDelegator.aap(25864, this.getGUID(), cxl2.och);
            this.MessageDelegator.abc(fzx2);
        }
    }

    public boolean hog() {
        return !this.sip.isEmpty();
    }

    public final cxl blk(int n) {
        int n2 = this.sip.size();
        for (int i = 0; i < n2; ++i) {
            cxl cxl2 = (cxl)this.sip.get(i);
            if (cxl2.sjf.getNodeID() != n) continue;
            return cxl2;
        }
        return null;
    }

    public final SFGUID fah(int n) {
        cxl cxl2 = this.blk(n);
        return cxl2 == null ? null : cxl2.och;
    }

    @Override
    public void initialize() {
        assert (this.rev != null);
        assert (this.rev.fgb() != null);
        super.initialize();
        boolean bl = this.ObjectType == 116;
        this.rev.aab(this);
        this.rev.setObjectType(119);
        this.rev.alf(bl);
        this.MessageDelegator.aaa(this.rev);
        this.aam(1032, this.GUID, this.rev.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 7936: {
                if (this.rev == null) {
                    nhv.aav(5, "SFStorageObjectServer", "receiveMessage() InventoryManager is null.");
                    return;
                }
                this.rev.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 9988: {
                        this.aaa((guc)sFMessageBase);
                        break block0;
                    }
                    case 4878: {
                        this.aaa((gko)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.rev != null) {
            this.MessageDelegator.aoi(this.rev.getGUID());
        }
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        assert (this.rev.fgb() != null);
        super.aap(sFPhysicalObject);
        cxj cxj2 = (cxj)sFPhysicalObject;
        cxj2.hag().aab(this.rev.fgb().fml());
    }

    protected final SFGUID bll(int n) {
        int n2 = this.sip.size();
        for (int i = 0; i < n2; ++i) {
            cxl cxl2 = (cxl)this.sip.get(i);
            if (cxl2.och.getObjectSpaceGUID() != n) continue;
            return cxl2.och;
        }
        return null;
    }

    protected final void hoh() {
        if (this.sip.isEmpty()) {
            return;
        }
        int n = this.sip.size();
        for (int i = 0; i < n; ++i) {
            cxl cxl2 = (cxl)this.sip.get(i);
            this.aya(cxl2.och);
        }
    }

    private cxl axz(SFGUID sFGUID) {
        int n = this.sip.size();
        for (int i = 0; i < n; ++i) {
            cxl cxl2 = (cxl)this.sip.get(i);
            if (!cxl2.och.equals(sFGUID)) continue;
            return cxl2;
        }
        return null;
    }

    private void aaa(gko gko2) {
        cxl cxl2 = this.axz(gko2.aej());
        if (cxl2 == null) {
            nhv.aav(5, "SFStorageObjectServer", "handlePlayerSessionEndMessage() Could not find storagesession for sessionhandler " + String.valueOf(gko2.aej()));
            return;
        }
        this.sip.remove(cxl2);
        if (this.isScheduledForRemoval()) {
            return;
        }
        SFGUID sFGUID = this.aaf(net.bowd, cxl2.sjf.getNodeID(), gko2.aej().getObjectSpaceGUID());
        switch (this.ObjectType) {
            case 108: 
            case 115: {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.GUID};
                this.aab(sFGUID, sFGUIDArray, null);
                break;
            }
            case 116: {
                this.aab(sFGUID, new SFGUID[]{this.GUID}, null);
                break;
            }
            case 117: {
                this.aab(sFGUID, new SFGUID[]{this.rev.getGUID()}, this.rev.getGUID());
                break;
            }
            case 157: {
                this.aab(sFGUID, new SFGUID[]{this.rev.getGUID()}, this.rev.getGUID());
                break;
            }
            default: {
                nhv.aav(5, "SFStorageObjectServer", "handleStorageSessionActivateMessage() Invalid objecttype found for storageobject: " + this.ObjectType);
                return;
            }
        }
    }

    private void aaa(guc guc2) {
        if (guc2.dcl <= 0) {
            nhv.aav(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() ClientNodeID is invalid.");
            return;
        }
        if (guc2.dgh == null) {
            nhv.aav(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() PersistentSessionObjectGUID is null.");
            return;
        }
        if (this.siq) {
            this.aay(guc2.aej(), false);
            return;
        }
        if (ResourceTree.adz(this.getResourceType(), SFResourceConstants.ukc) && !this.sip.isEmpty()) {
            this.aay(guc2.aej(), false);
            return;
        }
        cxl cxl2 = this.blk(guc2.dcl);
        if (cxl2 != null) {
            nhv.aav(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() Client on node " + guc2.dcl + " already has a storagesession running with " + String.valueOf(this.GUID));
            this.aay(guc2.aej(), false);
            return;
        }
        cxl2 = new cxl();
        cxl2.och = guc2.aej();
        cxl2.sjf = this.aaf(this.GUID, guc2.dcl, 0);
        this.sip.add(cxl2);
        SFGUID sFGUID = this.aaf(net.bowd, guc2.dcl, guc2.dgh.getObjectSpaceGUID());
        switch (this.ObjectType) {
            case 108: 
            case 115: {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.GUID, this.rev.getGUID(), this.rev.fgb().getGUID()};
                this.aaa(sFGUID, sFGUIDArray, null);
                break;
            }
            case 116: {
                this.aaa(sFGUID, new SFGUID[]{this.GUID}, null);
                break;
            }
            case 117: {
                this.aaa(sFGUID, new SFGUID[]{this.rev.getGUID()}, this.rev.getGUID());
                break;
            }
            case 157: {
                this.aaa(sFGUID, new SFGUID[]{this.rev.getGUID()}, this.rev.getGUID());
                break;
            }
            default: {
                nhv.aav(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() Invalid objecttype found for storageobject: " + this.ObjectType);
                return;
            }
        }
        this.aay(guc2.aej(), true);
    }

    private void aya(SFGUID sFGUID) {
        assert (sFGUID != null);
        gub gub2 = (gub)this.MessageDelegator.aap(9990, this.GUID, sFGUID);
        this.MessageDelegator.abd(gub2);
    }

    private void aay(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        gud gud2 = (gud)this.MessageDelegator.aap(9989, this.GUID, sFGUID);
        gud2.airk = bl;
        this.MessageDelegator.abd(gud2);
    }

    private void ayb(SFGUID sFGUID) {
        assert (sFGUID != null);
        gue gue2 = (gue)this.MessageDelegator.aap(9986, this.GUID, sFGUID);
        this.MessageDelegator.abd(gue2);
    }

    private void aaa(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        guw guw2 = (guw)this.MessageDelegator.aap(21762, this.GUID, net.boyz);
        guw2.eeq = sFGUID;
        guw2.ajev = sFGUIDArray;
        guw2.ees = sFGUID2;
        guw2.eex = false;
        this.MessageDelegator.abd(guw2);
    }

    private void aab(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        gvd gvd2 = (gvd)this.MessageDelegator.aap(21764, this.GUID, net.boyz);
        gvd2.eeq = sFGUID;
        gvd2.ajev = sFGUIDArray;
        gvd2.ajxu = sFGUID2;
        gvd2.eex = false;
        this.MessageDelegator.abd(gvd2);
    }
}

