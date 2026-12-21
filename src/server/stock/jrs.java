// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jrs
extends llg {
    private Map jOH = kvs.cgz();
    private Map jOI = kvs.cgz();
    private Map jOJ = kvs.cgz();
    private int C = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23041: {
                this.a((fyj)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 23043: {
                this.a((ecc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fyj fyj2) {
        assert (fyj2.aYO() > 0);
        this.jOJ.put(this.C, fyj2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = fyj2.acQ() != null ? fyj2.acQ() : this.GUID;
        gzg2.ResourceType = fyj2.aYO();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ecc ecc2) {
        assert (ecc2.aAb() != null);
        dqt dqt2 = null;
        if (ecc2.aAa()) {
            dqt2 = (dqt)this.jOI.remove(ecc2.aAb());
            if (dqt2 == null) {
                dkh.c(5, "SFPortalManagerServer", "handlePortalRemoveMessage() Could not find EXTERNAL portal: " + ecc2.aAb());
                return;
            }
        } else {
            dqt2 = (dqt)this.jOH.remove(ecc2.aAb());
            if (dqt2 == null) {
                dkh.c(5, "SFPortalManagerServer", "handlePortalRemoveMessage() Could not find portal: " + ecc2.aAb());
                return;
            }
            this.MessageDelegator.bv(dqt2.getGUID());
        }
    }

    private void a(ejw ejw2) {
        fyj fyj2 = (fyj)this.jOJ.remove(ejw2.ac());
        assert (fyj2 != null);
        if (ejw2.aDe == null) {
            this.a(fyj2, null, null);
            return;
        }
        assert (ejw2.aDe instanceof dqt);
        dqt dqt2 = (dqt)ejw2.aDe;
        this.a(dqt2, fyj2);
        if (fyj2.acQ() != null) {
            this.jOI.put(dqt2.getGUID(), dqt2);
        } else {
            this.MessageDelegator.a(dqt2);
            this.jOH.put(dqt2.getGUID(), dqt2);
        }
        this.a(fyj2, dqt2, dqt2.getGUID());
    }

    private void a(dqt dqt2, fyj fyj2) {
        bdf bdf2 = dqt2.bbb();
        dqt2.b(bdf2);
        bdf2.setPosition(fyj2.aYJ());
        bdf2.setRotation(fyj2.aYK());
        dqt2.oU(fyj2.aYM());
        int n2 = -1;
        if (fyj2.asO()) {
            n2 = hsj.bvJ().getType(fyj2.aYN());
            assert (n2 > 0);
        }
        if (n2 > 0) {
            dqt2.fz(true);
        } else {
            dqt2.fz(false);
        }
        dqt2.oz(n2);
        ArrayList arrayList = kvs.Il(fyj2.aYL().length);
        for (SFVector3 sFVector3 : fyj2.aYL()) {
            arrayList.add(sFVector3);
        }
        dqt2.Y(arrayList);
    }

    private void a(fyj fyj2, dqt dqt2, SFGUID sFGUID) {
        kem kem2 = (kem)this.MessageDelegator.a(23042, this.getGUID(), fyj2.cC());
        kem2.a(dqt2);
        kem2.fU(sFGUID);
        this.MessageDelegator.a(fyj2, kem2);
        this.MessageDelegator.w(kem2);
    }
}

