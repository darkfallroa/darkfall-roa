// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hkx
extends esw {
    private gjz inQ;
    private ggx inR = null;
    private Map inS = kvs.cgz();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12057: {
                this.a((ggx)sFMessageBase);
                break;
            }
            case 521: {
                this.a((ev)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void a(ev ev2) {
        bes bes2 = (bes)this.MessageDelegator.a(522, this.getGUID(), ev2.cC());
        this.MessageDelegator.a(ev2, bes2);
        switch (ev2.ia) {
            case 1: {
                if (ev2.ab == null) {
                    bes2.cW = 4;
                    break;
                }
                if (this.inS.containsKey(ev2.ab)) {
                    bes2.cW = 1;
                    break;
                }
                this.inS.put(ev2.ab, ev2.cC());
                this.a(bes2);
                break;
            }
            case 2: {
                if (ev2.ab == null) {
                    bes2.cW = 4;
                    break;
                }
                if (!this.inS.containsKey(ev2.ab)) {
                    bes2.cW = 2;
                    break;
                }
                this.inS.remove(ev2.ab);
                bes2.cW = 5;
                break;
            }
            default: {
                bes2.cW = 3;
            }
        }
        this.MessageDelegator.w(bes2);
    }

    private void a(bes bes2) {
        bes2.cW = 5;
        if (this.inR == null) {
            bes2.cnM = false;
            bes2.cnN = false;
        } else {
            bes2.cnM = this.inR.anq;
            bes2.cnN = this.inR.cnN;
        }
    }

    private void a(ggx ggx2) {
        this.inR = ggx2;
        if (!this.inR.anq) {
            this.brX();
            this.brZ();
            return;
        }
        this.brX();
        this.brY();
        assert (this.inQ != null);
        this.inQ.aB(ggx2.ekB);
        this.inQ.aC(ggx2.ekC);
        this.inQ.beY();
        if (this.inR.cnN) {
            this.inQ.beX();
        } else {
            this.inQ.bfa();
        }
    }

    private void brX() {
        if (!this.inS.isEmpty()) {
            for (Map.Entry entry : this.inS.entrySet()) {
                bes bes2 = (bes)this.MessageDelegator.a(522, this.getGUID(), (SFGUID)entry.getValue());
                bes2.ab = (SFGUID)entry.getKey();
                this.a(bes2);
                this.MessageDelegator.w(bes2);
            }
        }
    }

    private void brY() {
        if (this.inQ != null) {
            return;
        }
        this.inQ = new gjz();
        this.inQ.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.inQ);
    }

    private void brZ() {
        if (this.inQ == null) {
            return;
        }
        this.MessageDelegator.bv(this.inQ.getGUID());
        this.inQ = null;
    }
}

