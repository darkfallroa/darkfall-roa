// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class cly
extends cgf {
    private static final String qcx = "SFObeliskSystemPersistenceHandler";
    clr qcy;
    private Set qcz = ner.rzl();
    private Map qda = ner.rzk();
    private gja qdb;
    boolean qdc;

    public cly(clr clr2) {
        this.qcy = clr2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7190: {
                this.aaa((ghm)sFMessageBase);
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
            case 514: {
                this.aab((mal)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    public void aac(ghb ghb2) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        this.MessageDelegator.aab(ghb2, ghc2);
        ghc2.fid = ghb2.fid;
        if (!(ghb2.fus instanceof mce)) {
            nhv.acz(qcx, "restoreObeliskFromPersistence: Wrong storable class!");
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            return;
        }
        mce mce2 = (mce)ghb2.fus;
        clu clu2 = mce2.bjdb;
        if (clu2 == null) {
            nhv.acz(qcx, "restoreObeliskFromPersistence: OBELISK NULL!");
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            return;
        }
        ghc2.agf = true;
        ghc2.eer = ghb2.fid;
        this.MessageDelegator.abc(ghc2);
        clu2.avr(this.MessageDelegator.kbu());
        if (clu2.gkb() || clu2.gkd()) {
            clu2.ano(true);
        }
        this.qcy.aaa(clu2);
        nhv.acv(qcx, String.format("restoreObeliskFromPersistence: Obelisk restored from persistence: [%s]", clu2.toString()));
    }

    public void avv(SFGUID sFGUID) {
        ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.GUID, net.acu(net.tzr, 101));
        ghl2.ajcs = sFGUID;
        ghl2.aae(SFPersistenceStorableCategory.OBELISK);
        ghl2.kym = 1;
        this.MessageDelegator.abd(ghl2);
        this.qcz.add(sFGUID);
    }

    private void aaa(ghm ghm2) {
        if (ghm2.bsi() != SFPersistenceStorableCategory.OBELISK) {
            nhv.acz(qcx, "handlePersistenceManagerGUIDAllocationResponseMessage: Category is not obelisk. WTF?");
            return;
        }
        if (ghm2.ajcs == null) {
            nhv.acz(qcx, "handlePersistenceManagerGUIDAllocationResponseMessage: Null associatedGUID");
            return;
        }
        if (ghm2.fux == null) {
            nhv.acz(qcx, "handlePersistenceManagerGUIDAllocationResponseMessage: Null GUIDs");
            return;
        }
        SFGUID sFGUID = ghm2.ajcs;
        if (!this.qcz.remove(sFGUID)) {
            nhv.acz(qcx, "handlePersistenceManagerGUIDAllocationResponseMessage: GUID does not exist in pending set");
            return;
        }
        SFGUID sFGUID2 = ghm2.fux[0];
        this.qcy.abv(sFGUID2, sFGUID);
    }

    public void aaa(gja gja2, List list) {
        this.qdb = gja2;
        this.qdc = false;
        this.qda = ner.rzk();
        mce[] mceArray = this.ack(list);
        if (mceArray.length == 0) {
            gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
            gjb2.agf = true;
            this.MessageDelegator.abc(gjb2);
            return;
        }
        for (int i = 0; i < mceArray.length; ++i) {
            mak mak2 = (mak)this.MessageDelegator.aaq(513, this.getGUID(), net.bovu);
            mak2.dmf(i);
            maz[] mazArray = new maz[]{this.aaa(mceArray[i])};
            mak2.aaa(mazArray);
            this.MessageDelegator.aab(mak2);
            this.qda.put(i, mak2);
        }
    }

    private maz aaa(mce mce2) {
        int n = mce2.bjdb.gkg() ? 3 : 2;
        maz maz2 = new maz();
        maz2.chy(n);
        maz2.ahm(mce2.bjdb.bol());
        maz2.aac(mce2);
        maz2.blk("obelisk_data");
        return maz2;
    }

    private mce[] ack(List list) {
        mce[] mceArray = new mce[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            clu clu2 = (clu)list.get(i);
            mceArray[i] = new mce(clu2, clu2.bol());
        }
        return mceArray;
    }

    private void aab(mal mal2) {
        if (this.qdb == null) {
            return;
        }
        mak mak2 = (mak)this.qda.remove(mal2.qqw());
        if (mak2 == null) {
            return;
        }
        int n = mal2.qqz()[0].kph();
        if (n != 0) {
            this.qdc = true;
            nhv.acv(qcx, String.format("An obelisk failed to persist. Result code: [%d]", n));
        } else {
            nhv.acv(qcx, "An obelisk was persisted successfully");
        }
        maz maz2 = mak2.qqx()[0];
        if (maz2.kkn() == 3) {
            this.qcy.aab(((mce)maz2.qrv()).bjdb);
        }
        if (!this.qda.isEmpty()) {
            return;
        }
        nhv.acv(qcx, "Finished persisting obelisks");
        gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), this.qdb.aej());
        gjb2.agf = !this.qdc;
        this.MessageDelegator.abc(gjb2);
        this.qdb = null;
    }
}

