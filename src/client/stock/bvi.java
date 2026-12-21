// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bvi
extends cgf {
    public static bvi neq = null;
    private Set ddi = ner.rzl();
    private Set ndr = ner.rzl();

    public bvi() {
        assert (neq == null);
        neq = this;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void api(SFGUID sFGUID) {
        if (this.ddi.isEmpty()) {
            mar mar2 = (mar)this.MessageDelegator.aaq(275, this.getGUID(), net.bovs);
            mar2.ajyf = 0;
            mar2.ned = 5000;
            mar2.ajnd = 16383;
            mar2.ajnu = true;
            this.MessageDelegator.aab(mar2);
            mar2 = (mar)this.MessageDelegator.aaq(275, this.getGUID(), net.bovt);
            mar2.ajyf = 0;
            mar2.ned = 5000;
            mar2.ajnd = 16383;
            mar2.ajnu = true;
            this.MessageDelegator.aab(mar2);
        }
        this.ddi.add(sFGUID);
    }

    public void afd(SFGUID sFGUID) {
        if (!this.ddi.remove(sFGUID)) {
            // empty if block
        }
        if (this.ddi.isEmpty()) {
            for (SFGUID sFGUID2 : this.ndr) {
                mar mar2 = (mar)this.MessageDelegator.aaq(275, this.getGUID(), sFGUID2);
                mar2.dhk = sFGUID2;
                mar2.ajyf = 2;
                mar2.ned = 0;
                mar2.ajnd = 0;
                mar2.ajnu = true;
                this.MessageDelegator.aab(mar2);
            }
            this.ndr.clear();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11059: {
                this.aaa((gwe)sFMessageBase);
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
            case 270: {
                this.aaa((lzy)sFMiddlewareMessage);
                break;
            }
            case 276: {
                this.aab((mas)sFMiddlewareMessage);
                break;
            }
            case 277: {
                this.aab((maq)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(gwe gwe2) {
        if (gwe2.ajzh != null && gwe2.ajzh.aoo.equals("AI") && gwe2.ajzh.aol == 0 && !this.ddi.isEmpty()) {
            if (gwe2.ajzi) {
                mar mar2 = (mar)this.MessageDelegator.aaq(275, this.getGUID(), new SFGUID(gwe2.ajzh.NodeID, 1800, 2));
                mar2.ajyf = 0;
                mar2.ned = 5000;
                mar2.ajnd = 16383;
                mar2.ajnu = true;
                this.MessageDelegator.aab(mar2);
            } else {
                Iterator iterator = this.ndr.iterator();
                while (iterator.hasNext()) {
                    SFGUID sFGUID = (SFGUID)iterator.next();
                    if (sFGUID.getNodeID() != gwe2.ajzh.NodeID) continue;
                    iterator.remove();
                    for (SFGUID sFGUID2 : this.ddi) {
                        maq maq2 = (maq)this.MessageDelegator.aaq(277, this.getGUID(), sFGUID2);
                        maq2.dhk = sFGUID;
                        maq2.biws = 0L;
                        maq2.biww = 0;
                        maq2.biwv = 0;
                        maq2.biwu = 0;
                        maq2.biwy = 0;
                        maq2.biwt = 0;
                        maq2.biwx = 0;
                        maq2.bixa = 0;
                        maq2.bixc = 0;
                        maq2.biwz = 0;
                        maq2.bixb = 0;
                        maq2.bixd = 0;
                        maq2.bixe = 0;
                        maq2.bixg = 0;
                        maq2.bixf = 0;
                        this.MessageDelegator.aab(maq2);
                    }
                }
            }
        }
    }

    private void aaa(lzy lzy2) {
        if (this.ddi.contains(lzy2.acon)) {
            this.afd(lzy2.acon);
        }
    }

    private void aab(mas mas2) {
        if (mas2.ajyf == 0) {
            if (mas2.bixy) {
                this.ndr.add(mas2.dhk);
                if (this.ddi.isEmpty()) {
                    mar mar2 = (mar)this.MessageDelegator.aaq(275, this.getGUID(), mas2.dhk);
                    mar2.dhk = mas2.dhk;
                    mar2.ajyf = 2;
                    mar2.ned = 0;
                    mar2.ajnd = 0;
                    mar2.ajnu = true;
                    this.MessageDelegator.aab(mar2);
                }
            }
        } else if (mas2.ajyf == 2 && mas2.bixy) {
            this.ndr.remove(mas2.dhk);
        }
    }

    private void aab(maq maq2) {
        for (SFGUID sFGUID : this.ddi) {
            maq maq3 = (maq)this.MessageDelegator.aaq(277, this.getGUID(), sFGUID);
            maq3.dhk = maq2.dhk;
            maq3.bfa(sFGUID);
            maq3.biws = maq2.biws;
            maq3.biww = maq2.biww;
            maq3.biwv = maq2.biwv;
            maq3.biwu = maq2.biwu;
            maq3.biwy = maq2.biwy;
            maq3.biwt = maq2.biwt;
            maq3.biwx = maq2.biwx;
            maq3.bixa = maq2.bixa;
            maq3.bixc = maq2.bixc;
            maq3.biwz = maq2.biwz;
            maq3.bixb = maq2.bixb;
            maq3.bixd = maq2.bixd;
            maq3.bixe = maq2.bixe;
            maq3.bixg = maq2.bixg;
            maq3.bixf = maq2.bixf;
            this.MessageDelegator.aab(maq3);
        }
    }
}

