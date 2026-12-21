// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public abstract class etv
extends jqk {
    private Map fAU = kvs.cgz();
    private Map fAV = kvs.cgz();
    private Map fAW = kvs.cgz();
    private Map fAX = kvs.cgz();
    private Map fAY = kvs.cgz();
    private int fAZ = 1;

    protected etv(SFPersistenceWorkerType sFPersistenceWorkerType) {
        super(sFPersistenceWorkerType);
    }

    protected void a(ckj ckj2, hsy hsy2) {
        dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleQueryResults: Unhandled context " + ckj2 + " result " + hsy2);
        assert (false);
    }

    protected final void a(String string, ckj ckj2, boolean bl2) {
        int n2 = this.fAZ++;
        this.fAU.put(n2, ckj2);
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.dw(bl2 ? "Darkfall_Read" : "Darkfall");
        bck2.setContext(n2);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    protected final void a(String string, ckj ckj2) {
        int n2 = this.fAZ++;
        this.fAU.put(n2, ckj2);
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.dw("Accounts");
        bck2.setContext(n2);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    protected void a(ckj ckj2, List list) {
        dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleStorageGUIDRangeResults: Unhandled context " + ckj2 + " length " + (list == null ? "null" : Integer.valueOf(list.size())));
        assert (false);
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2, ckj ckj2) {
        int n2 = this.fAZ++;
        hjb hjb2 = new hjb(this, null);
        hjb2.ilS = ckj2;
        hjb2.fTT = null;
        this.fAV.put(n2, hjb2);
        lgj lgj2 = (lgj)this.MessageDelegator.b(515, this.getGUID(), bvd.cUy);
        lgj2.mF(sFGUID);
        lgj2.mE(new SFGUID(sFGUID2.getGUID() - 1L));
        lgj2.bxN = n2;
        this.MessageDelegator.b(lgj2);
    }

    protected void c(ckj ckj2, isq[] isqArray) {
        dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleReadObjectResults: Unhandled context " + ckj2 + " object count " + (isqArray == null ? "null" : Integer.valueOf(isqArray.length)));
        assert (false);
    }

    protected final void a(SFGUID[] sFGUIDArray, ckj ckj2) {
        int n2 = this.fAZ++;
        bro[] broArray = new bro[sFGUIDArray.length];
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            broArray[i2] = new bro();
            broArray[i2].iY(1);
            broArray[i2].c(sFGUIDArray[i2]);
        }
        ckf ckf2 = (ckf)this.MessageDelegator.b(513, this.getGUID(), bvd.cUy);
        ckf2.setContext(n2);
        ckf2.ey(true);
        ckf2.a(broArray);
        this.fAW.put(n2, ckj2);
        this.MessageDelegator.b(ckf2);
    }

    protected void b(ckj ckj2, isq[] isqArray) {
        dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleWriteObjectResults: Unhandled context " + ckj2 + " object count " + (isqArray == null ? "null" : Integer.valueOf(isqArray.length)));
        assert (false);
    }

    protected final void a(SFGUID[] sFGUIDArray, dox[] doxArray, ckj ckj2) {
        int n2 = this.fAZ++;
        if (sFGUIDArray.length != doxArray.length) {
            dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "writeStorageObjects: GUIDs.length=" + sFGUIDArray.length + ", Objects.length=" + doxArray.length);
            assert (false);
            return;
        }
        bro[] broArray = new bro[sFGUIDArray.length];
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            broArray[i2] = new bro();
            broArray[i2].iY(2);
            broArray[i2].c(sFGUIDArray[i2]);
            broArray[i2].a(doxArray[i2]);
        }
        ckf ckf2 = (ckf)this.MessageDelegator.b(513, this.getGUID(), bvd.cUy);
        ckf2.setContext(n2);
        ckf2.ey(true);
        ckf2.a(broArray);
        this.fAX.put(n2, ckj2);
        this.MessageDelegator.b(ckf2);
    }

    protected void a(ckj ckj2, isq[] isqArray) {
        dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleDeleteObjectResults: Unhandled context " + ckj2 + " object count " + (isqArray == null ? "null" : Integer.valueOf(isqArray.length)));
        assert (false);
    }

    protected final void b(SFGUID[] sFGUIDArray, ckj ckj2) {
        int n2 = this.fAZ++;
        bro[] broArray = new bro[sFGUIDArray.length];
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            broArray[i2] = new bro();
            broArray[i2].iY(3);
            broArray[i2].c(sFGUIDArray[i2]);
        }
        ckf ckf2 = (ckf)this.MessageDelegator.b(513, this.getGUID(), bvd.cUy);
        ckf2.setContext(n2);
        ckf2.ey(true);
        ckf2.a(broArray);
        this.fAY.put(n2, ckj2);
        this.MessageDelegator.b(ckf2);
    }

    private final void j(ekn ekn2) {
        if (!this.fAU.containsKey(ekn2.getContext())) {
            dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleMiddlewareSQLResultMessage: Could not find context for " + ekn2);
            assert (false);
            return;
        }
        ckj ckj2 = (ckj)this.fAU.remove(ekn2.getContext());
        this.a(ckj2, ekn2.aDP());
    }

    private final void a(ewn ewn2) {
        hjb hjb2;
        hjb hjb3 = hjb2 = ewn2.aJQ() ? (hjb)this.fAV.remove(ewn2.bxN) : (hjb)this.fAV.get(ewn2.bxN);
        if (hjb2 == null) {
            dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleMiddlewarePersistenceGUIDRangeResponse: Could not find context for " + ewn2);
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = ewn2.Mo();
        if (sFGUIDArray != null) {
            if (hjb2.fTT == null) {
                hjb2.fTT = kvs.cgD();
            }
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                hjb2.fTT.add(sFGUIDArray[i2]);
            }
        }
        if (ewn2.aJQ()) {
            this.a(hjb2.ilS, hjb2.fTT);
        }
    }

    private final void a(gks gks2) {
        if (this.fAX.containsKey(gks2.getContext())) {
            ckj ckj2 = (ckj)this.fAX.remove(gks2.getContext());
            this.b(ckj2, gks2.bfl());
        } else if (this.fAW.containsKey(gks2.getContext())) {
            ckj ckj3 = (ckj)this.fAW.remove(gks2.getContext());
            this.c(ckj3, gks2.bfl());
        } else if (this.fAY.containsKey(gks2.getContext())) {
            ckj ckj4 = (ckj)this.fAY.remove(gks2.getContext());
            this.a(ckj4, gks2.bfl());
        } else {
            dkh.c(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "receiveMiddlewareMessage: Could not find context for " + gks2);
            assert (false);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.j((ekn)sFMiddlewareMessage);
                break;
            }
            case 516: {
                this.a((ewn)sFMiddlewareMessage);
                break;
            }
            case 514: {
                this.a((gks)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

