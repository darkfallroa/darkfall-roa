// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class SFSessionHandler
extends cgf {
    public final SFSessionConstants$SessionTypes vsc;
    protected final int vsd;
    protected final boolean vse;
    protected SFSessionHandler$States vsf = SFSessionHandler$States.NO_SESSION;
    private dge vsg = null;

    public SFSessionHandler(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes, int n, boolean bl) {
        this.vsc = sFSessionConstants$SessionTypes;
        this.vsd = n;
        this.vse = bl;
    }

    public final SFSessionConstants$SessionTypes ikf() {
        return this.vsc;
    }

    public final int ikg() {
        return this.vsd;
    }

    public final SFSessionHandler$States ikh() {
        return this.vsf;
    }

    public final dge iki() {
        return this.vsg;
    }

    public final void aaa(dge dge2) {
        this.vsg = dge2;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
    }

    @Override
    public final void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.aab((get)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void ceg() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ");
        stringBuilder.append((Object)this.vsc);
        stringBuilder.append(" (");
        stringBuilder.append(this.vsd);
        stringBuilder.append(") GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" PlayerObject=");
        stringBuilder.append(this.vsg.gpr().getGUID());
        return stringBuilder.toString();
    }

    protected final SFGUID ikj() {
        assert (this.vse);
        assert (this.vsg != null);
        return this.vsg.gpr().hbg().ity();
    }

    protected final int ikk() {
        assert (this.vse);
        assert (this.vsg != null);
        return this.vsg.gpr().hbg().axt();
    }

    protected final SFGUID ikl() {
        assert (this.vse);
        assert (this.vsg != null);
        return net.aal(this.GUID, this.ikk(), this.ikm().getObjectSpaceGUID());
    }

    protected final SFObject bap(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.MessageDelegator.kbw().kbs().aad(sFGUID);
    }

    protected final SFGUID ikm() {
        assert (this.vse);
        assert (this.vsg != null);
        return ((cux)this.vsg.gpr()).bes().getGUID();
    }

    protected final String ikn() {
        assert (this.vse);
        assert (this.vsg != null);
        return ((cux)this.vsg.gpr()).bes().awb();
    }

    protected final SFGUID iko() {
        assert (!this.vse);
        assert (this.vsg != null);
        return net.acu(this.GUID, this.vsg.gpr().hbf().fgo());
    }

    protected void bag(SFGUID sFGUID) {
        nhv.aav(4, "SFSessionHandler", "notifyObjectObserved() Object " + String.valueOf(sFGUID) + " was observed. Nothing done in " + this.getClass().getSimpleName());
    }

    protected final void ikp() {
        this.vsg.aaa(this);
    }

    protected final void aaj(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    protected final void baq(SFGUID sFGUID) {
        assert (sFGUID != null);
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
    }

    private void aab(get get2) {
        if (get2.aixj == null) {
            return;
        }
        this.bag(get2.aixj);
    }
}

