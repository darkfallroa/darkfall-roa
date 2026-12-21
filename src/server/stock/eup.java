// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class eup
extends hun {
    private Map fBO = kvs.cgz();
    private Map fBP = kvs.cgz();
    private Map fBQ = kvs.cgz();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        for (frf frf2 : this.fBO.values()) {
            if (!frf2.aTg() || frf2.aTf() != 0.0) continue;
            kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.getGUID(), this.getGUID());
            kdc2.apc = false;
            kdc2.fo = frf2.getGUID();
            this.MessageDelegator.w(kdc2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25345: {
                this.a((lkj)sFMessageBase);
                break;
            }
            case 25347: {
                this.a((kdc)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 25348: {
                this.a((jju)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean gp(SFGUID sFGUID) {
        return false;
    }

    private void a(lkj lkj2) {
        assert (lkj2.br() > 0);
        if (lkj2.acQ() != null) assert (lkj2.acP());
        this.fBQ.put(this.C, lkj2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = lkj2.acQ() == null ? this.GUID : lkj2.acQ();
        gzg2.ResourceType = lkj2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(kdc kdc2) {
        assert (kdc2.fo != null);
        frf frf2 = null;
        if (kdc2.isExternal()) {
            frf2 = (frf)this.fBP.remove(kdc2.bS());
            if (frf2 == null) {
                assert (false);
                return;
            }
        } else {
            frf2 = (frf)this.fBO.remove(kdc2.bS());
            if (frf2 == null) {
                return;
            }
            this.MessageDelegator.bv(frf2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = frf2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(jju jju2) {
        frf frf2 = (frf)this.fBO.get(jju2.bS());
        if (frf2 == null) {
            return;
        }
        if (jju2.bRQ() == 0.0) {
            // empty if block
        }
        frf2.aA(jju2.bRQ());
    }

    private void a(ejw ejw2) {
        lkj lkj2 = (lkj)this.fBQ.remove(ejw2.ac());
        if (lkj2 == null) {
            dkh.c(5, "SFGenericPhysicalObjectManagerServer", "handleResourceCreateResponse() Could not find StationCreateMessage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            dkh.c(5, "SFGenericPhysicalObjectManagerServer", "handleResourceCreateResponse() Could not create GPO: " + hsj.bvJ().getName(lkj2.ResourceType));
            if (lkj2.acP()) {
                this.a(lkj2, null);
            }
            return;
        }
        if (!(ejw2.aDe instanceof frf)) {
            // empty if block
        }
        assert (ejw2.aDe instanceof frf);
        frf frf2 = (frf)ejw2.aDe;
        this.a(frf2, lkj2);
        if (lkj2.acP()) {
            this.a(lkj2, frf2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = frf2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(lkj lkj2, frf frf2) {
        dh dh2 = (dh)this.MessageDelegator.a(25346, this.getGUID(), lkj2.cC());
        this.MessageDelegator.a(lkj2, dh2);
        if (frf2 != null) {
            dh2.k(frf2.getGUID());
            dh2.a(frf2);
        } else {
            dh2.k(null);
            dh2.a(null);
        }
        this.MessageDelegator.w(dh2);
    }

    private void a(frf frf2, lkj lkj2) {
        bdf bdf2 = frf2.bu();
        if (bdf2 == null) {
            bdf2 = frf2.bbb();
            frf2.b(bdf2);
        }
        bdf2.setPosition(lkj2.getPosition());
        bdf2.setRotation(lkj2.getRotation());
        frf2.bu().setPosition(lkj2.getPosition());
        frf2.bu().setRotation(lkj2.getRotation());
        if (lkj2.acQ() == null) {
            this.MessageDelegator.a(frf2);
            if (lkj2.lmJ > 0.0) {
                frf2.aA(lkj2.lmJ);
            }
            this.fBO.put(frf2.getGUID(), frf2);
        } else {
            this.fBP.put(frf2.getGUID(), frf2);
        }
    }
}

