// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class gxp
extends flh {
    private Map hMI = kvs.cgz();
    private Map hMJ = kvs.cgz();
    private Map hMK = kvs.cgz();
    private int C = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19201: {
                this.a((glq)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 19203: {
                this.a((joc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(glq glq2) {
        assert (glq2.br() > 0);
        if (glq2.acQ() != null) assert (glq2.acP());
        this.hMK.put(new Integer(this.C), glq2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = glq2.acQ() == null ? this.GUID : glq2.acQ();
        gzg2.ResourceType = glq2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ejw ejw2) {
        glq glq2 = (glq)this.hMK.remove(ejw2.ac());
        assert (glq2 != null);
        if (ejw2.aDe == null) {
            dkh.c(5, "SFGuardTowerManagerServer", "handleResourceCreateResponse() Couldn't create guardtower.");
            if (glq2.acP()) {
                this.a(glq2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof lwh);
        lwh lwh2 = (lwh)ejw2.aDe;
        this.a(lwh2, glq2);
        if (glq2.acP()) {
            this.a(glq2, lwh2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = lwh2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(glq glq2, lwh lwh2) {
        bxa bxa2 = (bxa)this.MessageDelegator.a(19202, this.getGUID(), glq2.cC());
        this.MessageDelegator.a(glq2, bxa2);
        if (lwh2 == null) {
            bxa2.dS(null);
            bxa2.a(null);
        } else {
            bxa2.a(lwh2);
            bxa2.dS(lwh2.getGUID());
        }
        this.MessageDelegator.w(bxa2);
    }

    private void a(lwh lwh2, glq glq2) {
        bdf bdf2 = lwh2.bbb();
        lwh2.b(bdf2);
        bdf2.setPosition(glq2.getPosition());
        bdf2.setRotation(glq2.getRotation());
        lwh2.bu().setPosition(glq2.getPosition());
        lwh2.bu().setRotation(glq2.getRotation());
        if (glq2.acQ() == null) {
            this.MessageDelegator.a(lwh2);
            this.hMI.put(lwh2.getGUID(), lwh2);
            lwh2.jo();
        } else {
            this.hMJ.put(lwh2.getGUID(), lwh2);
        }
    }

    private void a(joc joc2) {
        assert (joc2.Yq() != null);
        lwh lwh2 = null;
        if (joc2.bTa()) {
            lwh2 = (lwh)this.hMJ.get(joc2.Yq());
            if (lwh2 == null) {
                dkh.c(5, "SFGuardTowerManagerServer", "handleGuardTowerRemoveMessage() Could NOT remove EXTERNAL guardtower: " + joc2.Yq());
                return;
            }
        } else {
            lwh2 = (lwh)this.hMI.get(joc2.Yq());
            if (lwh2 == null) {
                dkh.c(5, "SFGuardTowerManagerServer", "handleGuardTowerRemoveMessage() Could NOT remove guardtower: " + joc2.Yq());
                return;
            }
            this.MessageDelegator.bv(lwh2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = lwh2.br();
        this.MessageDelegator.w(dct2);
    }
}

