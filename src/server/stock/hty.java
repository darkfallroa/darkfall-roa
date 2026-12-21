// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hty
extends jsx {
    private List izC = kvs.cgy();
    private fba aEM = new fba();
    protected boolean vP = false;

    public hty() {
        super(true);
    }

    @Override
    public final exn eR() {
        return this.aEM;
    }

    @Override
    public void a(exn exn2) {
        this.aEM = (fba)exn2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (!this.izC.isEmpty()) {
            Iterator iterator = this.izC.iterator();
            while (iterator.hasNext()) {
                dar dar2 = (dar)iterator.next();
                this.jl(dar2.ekT);
                iterator.remove();
            }
        }
        if (this.aEM != null) {
            this.MessageDelegator.bv(this.aEM.getGUID());
        }
    }

    public void bxj() {
        if (!this.izC.isEmpty()) {
            for (dar dar2 : this.izC) {
                ahz ahz2 = (ahz)this.MessageDelegator.a(25864, this.getGUID(), dar2.cQe);
                this.MessageDelegator.d(ahz2);
            }
        }
    }

    public final dar AS(int n2) {
        int n3 = this.izC.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            dar dar2 = (dar)this.izC.get(i2);
            if (dar2.ekT.getNodeID() != n2) continue;
            return dar2;
        }
        return null;
    }

    @Override
    public void initialize() {
        assert (this.aEM != null);
        assert (this.aEM.rK() != null);
        super.initialize();
        boolean bl2 = this.ObjectType == 116;
        this.aEM.a(this);
        this.aEM.setObjectType(119);
        this.aEM.ic(bl2);
        this.MessageDelegator.a(this.aEM);
        this.j(1032, this.GUID, this.aEM.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 7936: {
                if (this.aEM == null) {
                    dkh.c(5, "SFStorageObjectServer", "receiveMessage() InventoryManager is null.");
                    return;
                }
                this.aEM.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 9988: {
                        this.a((hxd)sFMessageBase);
                        break block0;
                    }
                    case 4878: {
                        this.c((ixw)sFMessageBase);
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
        if (this.aEM != null) {
            this.MessageDelegator.bv(this.aEM.getGUID());
        }
    }

    @Override
    protected void f(gcu gcu2) {
        assert (this.aEM.rK() != null);
        super.f(gcu2);
        hty hty2 = (hty)gcu2;
        hty2.eR().a(this.aEM.rK().ccZ());
    }

    protected final SFGUID AT(int n2) {
        int n3 = this.izC.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            dar dar2 = (dar)this.izC.get(i2);
            if (dar2.cQe.getObjectSpaceGUID() != n2) continue;
            return dar2.cQe;
        }
        return null;
    }

    protected final void bxk() {
        if (this.izC.isEmpty()) {
            return;
        }
        int n2 = this.izC.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dar dar2 = (dar)this.izC.get(i2);
            this.jk(dar2.cQe);
        }
    }

    private dar jj(SFGUID sFGUID) {
        int n2 = this.izC.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dar dar2 = (dar)this.izC.get(i2);
            if (!dar2.cQe.equals(sFGUID)) continue;
            return dar2;
        }
        return null;
    }

    private void c(ixw ixw2) {
        dar dar2 = this.jj(ixw2.cC());
        if (dar2 == null) {
            dkh.c(5, "SFStorageObjectServer", "handlePlayerSessionEndMessage() Could not find storagesession for sessionhandler " + ixw2.cC());
            return;
        }
        this.izC.remove(dar2);
        if (this.isScheduledForRemoval()) {
            return;
        }
        SFGUID sFGUID = this.j(bvd.cUM, dar2.ekT.getNodeID(), ixw2.cC().getObjectSpaceGUID());
        switch (this.ObjectType) {
            case 108: 
            case 115: {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.GUID};
                this.b(sFGUID, sFGUIDArray, null);
                break;
            }
            case 116: {
                this.b(sFGUID, new SFGUID[]{this.GUID}, null);
                break;
            }
            case 117: {
                this.b(sFGUID, new SFGUID[]{this.aEM.getGUID()}, this.aEM.getGUID());
                break;
            }
            default: {
                dkh.c(5, "SFStorageObjectServer", "handleStorageSessionActivateMessage() Invalid objecttype found for storageobject: " + this.ObjectType);
                return;
            }
        }
    }

    private void a(hxd hxd2) {
        if (hxd2.ano <= 0) {
            dkh.c(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() ClientNodeID is invalid.");
            return;
        }
        if (hxd2.my == null) {
            dkh.c(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() PersistentSessionObjectGUID is null.");
            return;
        }
        if (this.vP) {
            this.r(hxd2.cC(), false);
            return;
        }
        dar dar2 = this.AS(hxd2.ano);
        if (dar2 != null) {
            dkh.c(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() Client on node " + hxd2.ano + " already has a storagesession running with " + this.GUID);
            this.r(hxd2.cC(), false);
            return;
        }
        dar2 = new dar();
        dar2.cQe = hxd2.cC();
        dar2.ekT = this.j(this.GUID, hxd2.ano, 0);
        this.izC.add(dar2);
        SFGUID sFGUID = this.j(bvd.cUM, hxd2.ano, hxd2.my.getObjectSpaceGUID());
        switch (this.ObjectType) {
            case 108: 
            case 115: {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.GUID, this.aEM.getGUID(), this.aEM.rK().getGUID()};
                this.a(sFGUID, sFGUIDArray, null);
                break;
            }
            case 116: {
                this.a(sFGUID, new SFGUID[]{this.GUID}, null);
                break;
            }
            case 117: {
                this.a(sFGUID, new SFGUID[]{this.aEM.getGUID()}, this.aEM.getGUID());
                break;
            }
            default: {
                dkh.c(5, "SFStorageObjectServer", "handleStorageSessionCreateRequest() Invalid objecttype found for storageobject: " + this.ObjectType);
                return;
            }
        }
        this.r(hxd2.cC(), true);
    }

    private void jk(SFGUID sFGUID) {
        assert (sFGUID != null);
        aij aij2 = (aij)this.MessageDelegator.a(9990, this.GUID, sFGUID);
        this.MessageDelegator.w(aij2);
    }

    private void r(SFGUID sFGUID, boolean bl2) {
        assert (sFGUID != null);
        akt akt2 = (akt)this.MessageDelegator.a(9989, this.GUID, sFGUID);
        akt2.aEY = bl2;
        this.MessageDelegator.w(akt2);
    }

    private void jl(SFGUID sFGUID) {
        assert (sFGUID != null);
        hoj hoj2 = (hoj)this.MessageDelegator.a(9986, this.GUID, sFGUID);
        this.MessageDelegator.w(hoj2);
    }

    private void a(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        cko cko2 = (cko)this.MessageDelegator.a(21762, this.GUID, bvd.cVZ);
        cko2.mv = sFGUID;
        cko2.cKp = sFGUIDArray;
        cko2.dHH = sFGUID2;
        cko2.dHI = false;
        this.MessageDelegator.w(cko2);
    }

    private void b(SFGUID sFGUID, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        gno gno2 = (gno)this.MessageDelegator.a(21764, this.GUID, bvd.cVZ);
        gno2.mv = sFGUID;
        gno2.cKp = sFGUIDArray;
        gno2.hvi = sFGUID2;
        gno2.dHI = false;
        this.MessageDelegator.w(gno2);
    }
}

