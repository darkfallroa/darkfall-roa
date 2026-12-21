// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public abstract class amu
extends amt {
    private Map bgv = ner.rzk();
    private Map fga = ner.rzk();
    private Map fgb = ner.rzk();
    private Map fgc = ner.rzk();
    private Map fgd = ner.rzk();
    private int bgu = 1;
    private ana fge = new ana();
    private amz fgf = new amz();

    protected amu(SFPersistenceWorkerType sFPersistenceWorkerType) {
        super(sFPersistenceWorkerType);
    }

    protected void aaa(amw amw2, noo noo2) {
        nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleQueryResults: Unhandled context " + String.valueOf(amw2) + " result " + String.valueOf(noo2));
        assert (false);
    }

    protected final void aaa(String string, amw amw2, boolean bl) {
        int n = this.bgu++;
        this.bgv.put(n, amw2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg(bl ? "Darkfall_Read" : "Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    protected final void aaa(String string, amw amw2) {
        int n = this.bgu++;
        this.bgv.put(n, amw2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg("Accounts");
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    protected void aaa(amw amw2, List list) {
        nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleStorageGUIDRangeResults: Unhandled context " + String.valueOf(amw2) + " length " + String.valueOf(list == null ? "null" : Integer.valueOf(list.size())));
        assert (false);
    }

    protected final void aaa(SFGUID sFGUID, SFGUID sFGUID2, amw amw2) {
        int n = this.bgu++;
        amv amv2 = new amv(this);
        amv2.fgh = amw2;
        amv2.fgi = null;
        this.fga.put(n, amv2);
        mah mah2 = (mah)this.MessageDelegator.aaq(515, this.getGUID(), net.bovu);
        mah2.blq(sFGUID);
        mah2.blp(new SFGUID(sFGUID2.getGUID() - 1L));
        mah2.agaa = n;
        this.MessageDelegator.aab(mah2);
    }

    protected void aaa(amw amw2, mba[] mbaArray) {
        nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleReadObjectResults: Unhandled context " + String.valueOf(amw2) + " object count " + String.valueOf(mbaArray == null ? "null" : Integer.valueOf(mbaArray.length)));
        assert (false);
    }

    protected final void agw(SFGUID sFGUID) {
        maz maz2 = new maz();
        maz2.chy(1);
        maz2.ahm(sFGUID);
        this.aaa(maz2, null);
    }

    protected final void aaa(SFGUID[] sFGUIDArray, amw amw2) {
        int n = this.bgu++;
        maz[] mazArray = new maz[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            mazArray[i] = new maz();
            mazArray[i].chy(1);
            mazArray[i].ahm(sFGUIDArray[i]);
        }
        mak mak2 = (mak)this.MessageDelegator.aaq(513, this.getGUID(), net.bovu);
        mak2.dmf(n);
        mak2.bjk(true);
        mak2.aaa(mazArray);
        this.fgb.put(n, amw2);
        this.MessageDelegator.aab(mak2);
    }

    protected void aab(amw amw2, mba[] mbaArray) {
        nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleWriteObjectResults: Unhandled context " + String.valueOf(amw2) + " object count " + String.valueOf(mbaArray == null ? "null" : Integer.valueOf(mbaArray.length)));
        assert (false);
    }

    protected final void aaa(String string, mbb mbb2, SFGUID sFGUID) {
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(4);
        mazArray[0].ahm(sFGUID);
        mazArray[0].aac(mbb2);
        mazArray[0].blk(string);
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
    }

    protected final void aaa(SFGUID[] sFGUIDArray, mbb[] mbbArray, amw amw2) {
        int n = this.bgu++;
        if (sFGUIDArray.length != mbbArray.length) {
            nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "writeStorageObjects: GUIDs.length=" + sFGUIDArray.length + ", Objects.length=" + mbbArray.length);
            assert (false);
            return;
        }
        maz[] mazArray = new maz[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            mazArray[i] = new maz();
            mazArray[i].chy(2);
            mazArray[i].ahm(sFGUIDArray[i]);
            mazArray[i].aac(mbbArray[i]);
        }
        mak mak2 = (mak)this.MessageDelegator.aaq(513, this.getGUID(), net.bovu);
        mak2.dmf(n);
        mak2.bjk(true);
        mak2.aaa(mazArray);
        this.fgc.put(n, amw2);
        this.MessageDelegator.aab(mak2);
    }

    private void aaa(maz maz2, amw amw2) {
        mba[] mbaArray;
        ArrayList arrayList = ner.rzj();
        switch (maz2.kkn()) {
            case 1: {
                mbaArray = this.fge.agz(maz2.bsf());
                if (mbaArray != null && !mbaArray.isEmpty()) {
                    for (mbb mbb2 : mbaArray) {
                        mba mba2 = new mba();
                        mba2.chy(maz2.kkn());
                        mba2.ahm(maz2.bsf());
                        mba2.cib(0);
                        mba2.aac(mbb2);
                        arrayList.add(mba2);
                    }
                    break;
                }
                mba mba3 = new mba();
                mba3.chy(maz2.kkn());
                mba3.ahm(maz2.bsf());
                mba3.cib(2);
                arrayList.add(mba3);
                break;
            }
            case 3: {
                mbaArray = this.fgf.agx(maz2.bsf());
                mbaArray.ahm(maz2.bsf());
                mbaArray.chy(3);
                arrayList.add(mbaArray);
                break;
            }
        }
        mbaArray = arrayList.toArray(new mba[arrayList.size()]);
        switch (maz2.kkn()) {
            case 1: {
                this.aaa(amw2, mbaArray);
                break;
            }
            case 3: {
                this.aac(amw2, mbaArray);
            }
        }
    }

    private void aaa(maz[] mazArray, int n, amw amw2) {
        mba[] mbaArray = new mba[mazArray.length];
        int n2 = 0;
        for (maz maz2 : mazArray) {
            mba mba2 = this.fgf.agx(maz2.bsf());
            mba2.ahm(maz2.bsf());
            mba2.chy(3);
            mbaArray[n2] = mba2;
            ++n2;
        }
        this.aac(amw2, mbaArray);
    }

    protected void aac(amw amw2, mba[] mbaArray) {
        nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleDeleteObjectResults: Unhandled context " + String.valueOf(amw2) + " object count " + String.valueOf(mbaArray == null ? "null" : Integer.valueOf(mbaArray.length)));
        assert (false);
    }

    protected final void aaa(SFGUID[] sFGUIDArray) {
        mba[] mbaArray = new mba[sFGUIDArray.length];
        int n = 0;
        for (SFGUID sFGUID : sFGUIDArray) {
            mba mba2 = this.fgf.agx(sFGUID);
            mba2.ahm(sFGUID);
            mba2.chy(3);
            mbaArray[n++] = mba2;
        }
        this.aac(null, mbaArray);
    }

    protected final void aab(SFGUID[] sFGUIDArray, amw amw2) {
        int n = this.bgu++;
        maz[] mazArray = new maz[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            mazArray[i] = new maz();
            mazArray[i].chy(3);
            mazArray[i].ahm(sFGUIDArray[i]);
        }
        mak mak2 = (mak)this.MessageDelegator.aaq(513, this.getGUID(), net.bovu);
        mak2.dmf(n);
        mak2.bjk(true);
        mak2.aaa(mazArray);
        this.fgd.put(n, amw2);
        this.MessageDelegator.aab(mak2);
    }

    private void aah(man man2) {
        if (!this.bgv.containsKey(man2.qqw())) {
            nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleMiddlewareSQLResultMessage: Could not find context for " + String.valueOf(man2));
            assert (false);
            return;
        }
        amw amw2 = (amw)this.bgv.remove(man2.qqw());
        this.aaa(amw2, man2.qrc());
    }

    private void aaa(mai mai2) {
        amv amv2;
        amv amv3 = amv2 = mai2.qqv() ? (amv)this.fga.remove(mai2.agaa) : (amv)this.fga.get(mai2.agaa);
        if (amv2 == null) {
            nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "handleMiddlewarePersistenceGUIDRangeResponse: Could not find context for " + String.valueOf(mai2));
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = mai2.btb();
        if (sFGUIDArray != null) {
            if (amv2.fgi == null) {
                amv2.fgi = ner.rzo();
            }
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                amv2.fgi.add(sFGUIDArray[i]);
            }
        }
        if (mai2.qqv()) {
            this.aaa(amv2.fgh, amv2.fgi);
        }
    }

    private void aaa(mal mal2) {
        if (this.fgc.containsKey(mal2.qqw())) {
            amw amw2 = (amw)this.fgc.remove(mal2.qqw());
            this.aab(amw2, mal2.qqz());
        } else if (this.fgb.containsKey(mal2.qqw())) {
            amw amw3 = (amw)this.fgb.remove(mal2.qqw());
            this.aaa(amw3, mal2.qqz());
        } else if (this.fgd.containsKey(mal2.qqw())) {
            amw amw4 = (amw)this.fgd.remove(mal2.qqw());
            this.aac(amw4, mal2.qqz());
        } else {
            nhv.aav(5, "SFSimplePersistenceWorker(" + this.getClass().getSimpleName() + ")", "receiveMiddlewareMessage: Could not find context for " + String.valueOf(mal2));
            assert (false);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28674: {
                mba[] mbaArray = ((gbm)sFMessageBase).airr;
                switch (mbaArray[0].kkn()) {
                    case 1: 
                    case 5: {
                        this.aaa(null, mbaArray);
                        break;
                    }
                    case 2: 
                    case 4: {
                        this.aab(null, mbaArray);
                        break;
                    }
                    case 3: {
                        this.aac(null, mbaArray);
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            case 516: {
                this.aaa((mai)sFMiddlewareMessage);
                break;
            }
            case 514: {
                this.aaa((mal)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

