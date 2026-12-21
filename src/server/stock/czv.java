// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class czv
extends esw {
    public static czv eiO = null;
    private Set dyC = kvs.cgA();
    private Set eiP = kvs.cgA();

    public czv() {
        assert (eiO == null);
        eiO = this;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void ff(SFGUID sFGUID) {
        if (this.dyC.isEmpty()) {
            ahd ahd2 = (ahd)this.MessageDelegator.b(275, this.getGUID(), bvd.cUC);
            ahd2.awN = 0;
            ahd2.fg = 5000;
            ahd2.awO = 16383;
            ahd2.awP = true;
            this.MessageDelegator.b(ahd2);
            ahd2 = (ahd)this.MessageDelegator.b(275, this.getGUID(), bvd.cUD);
            ahd2.awN = 0;
            ahd2.fg = 5000;
            ahd2.awO = 16383;
            ahd2.awP = true;
            this.MessageDelegator.b(ahd2);
        }
        this.dyC.add(sFGUID);
    }

    public void en(SFGUID sFGUID) {
        if (!this.dyC.remove(sFGUID)) {
            // empty if block
        }
        if (this.dyC.isEmpty()) {
            for (SFGUID sFGUID2 : this.eiP) {
                ahd ahd2 = (ahd)this.MessageDelegator.b(275, this.getGUID(), sFGUID2);
                ahd2.ab = sFGUID2;
                ahd2.awN = 2;
                ahd2.fg = 0;
                ahd2.awO = 0;
                ahd2.awP = true;
                this.MessageDelegator.b(ahd2);
            }
            this.eiP.clear();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11059: {
                this.a((ljo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.b((dky)sFMiddlewareMessage);
                break;
            }
            case 276: {
                this.a((dfj)sFMiddlewareMessage);
                break;
            }
            case 277: {
                this.a((jiu)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(ljo ljo2) {
        if (ljo2.llP != null && ljo2.llP.gS.equals("AI") && ljo2.llP.gP == 0 && !this.dyC.isEmpty()) {
            if (ljo2.dMP) {
                ahd ahd2 = (ahd)this.MessageDelegator.b(275, this.getGUID(), new SFGUID(ljo2.llP.NodeID, 1800, 2));
                ahd2.awN = 0;
                ahd2.fg = 5000;
                ahd2.awO = 16383;
                ahd2.awP = true;
                this.MessageDelegator.b(ahd2);
            } else {
                Iterator iterator = this.eiP.iterator();
                while (iterator.hasNext()) {
                    SFGUID sFGUID = (SFGUID)iterator.next();
                    if (sFGUID.getNodeID() != ljo2.llP.NodeID) continue;
                    iterator.remove();
                    for (SFGUID sFGUID2 : this.dyC) {
                        jiu jiu2 = (jiu)this.MessageDelegator.b(277, this.getGUID(), sFGUID2);
                        jiu2.ab = sFGUID;
                        jiu2.jCv = 0L;
                        jiu2.jCz = 0;
                        jiu2.jCy = 0;
                        jiu2.jCx = 0;
                        jiu2.jCB = 0;
                        jiu2.jCw = 0;
                        jiu2.jCA = 0;
                        jiu2.jCD = 0;
                        jiu2.jCF = 0;
                        jiu2.jCC = 0;
                        jiu2.jCE = 0;
                        jiu2.axc = 0;
                        jiu2.axf = 0;
                        jiu2.axe = 0;
                        jiu2.axd = 0;
                        this.MessageDelegator.b(jiu2);
                    }
                }
            }
        }
    }

    private void b(dky dky2) {
        if (this.dyC.contains(dky2.euc)) {
            this.en(dky2.euc);
        }
    }

    private void a(dfj dfj2) {
        if (dfj2.awN == 0) {
            if (dfj2.epO) {
                this.eiP.add(dfj2.ab);
                if (this.dyC.isEmpty()) {
                    ahd ahd2 = (ahd)this.MessageDelegator.b(275, this.getGUID(), dfj2.ab);
                    ahd2.ab = dfj2.ab;
                    ahd2.awN = 2;
                    ahd2.fg = 0;
                    ahd2.awO = 0;
                    ahd2.awP = true;
                    this.MessageDelegator.b(ahd2);
                }
            }
        } else if (dfj2.awN == 2 && dfj2.epO) {
            this.eiP.remove(dfj2.ab);
        }
    }

    private void a(jiu jiu2) {
        for (SFGUID sFGUID : this.dyC) {
            jiu jiu3 = (jiu)this.MessageDelegator.b(277, this.getGUID(), sFGUID);
            jiu3.ab = jiu2.ab;
            jiu3.hD(sFGUID);
            jiu3.jCv = jiu2.jCv;
            jiu3.jCz = jiu2.jCz;
            jiu3.jCy = jiu2.jCy;
            jiu3.jCx = jiu2.jCx;
            jiu3.jCB = jiu2.jCB;
            jiu3.jCw = jiu2.jCw;
            jiu3.jCA = jiu2.jCA;
            jiu3.jCD = jiu2.jCD;
            jiu3.jCF = jiu2.jCF;
            jiu3.jCC = jiu2.jCC;
            jiu3.jCE = jiu2.jCE;
            jiu3.axc = jiu2.axc;
            jiu3.axf = jiu2.axf;
            jiu3.axe = jiu2.axe;
            jiu3.axd = jiu2.axd;
            this.MessageDelegator.b(jiu3);
        }
    }
}

