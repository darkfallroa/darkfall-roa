// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class dlv
extends hcg {
    private Map evz = kvs.cgz();
    private Map evA = kvs.cgz();
    private Map evB = kvs.cgz();
    private int C = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25089: {
                this.a((ceq)sFMessageBase);
                break;
            }
            case 25091: {
                this.a((afk)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ceq ceq2) {
        assert (ceq2.br() > 0);
        if (ceq2.acQ() != null) assert (ceq2.acP());
        this.evB.put(new Integer(this.C), ceq2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = ceq2.acQ() == null ? this.GUID : ceq2.acQ();
        gzg2.ResourceType = ceq2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ejw ejw2) {
        ceq ceq2 = (ceq)this.evB.remove(ejw2.ac());
        if (ceq2 == null) {
            dkh.c(5, "SFStationManagerServer", "handleResourceCreateResponse() Could not find StationCreateMessage");
            assert (false);
            return;
        }
        if (ejw2.aDe == null) {
            dkh.c(5, "SFStationManagerServer", "handleResourceCreateResponse() Could not create station");
            if (ceq2.acP()) {
                this.a(ceq2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof gmk);
        gmk gmk2 = (gmk)ejw2.aDe;
        this.a(gmk2, ceq2);
        if (ceq2.acP()) {
            this.a(ceq2, gmk2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = gmk2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(gmk gmk2, ceq ceq2) {
        bdf bdf2 = gmk2.bbb();
        gmk2.b(bdf2);
        bdf2.setPosition(ceq2.getPosition());
        bdf2.setRotation(ceq2.getRotation());
        gmk2.bu().setPosition(ceq2.getPosition());
        gmk2.bu().setRotation(ceq2.getRotation());
        if (ceq2.acQ() == null) {
            this.MessageDelegator.a(gmk2);
            this.evz.put(gmk2.getGUID(), gmk2);
        } else {
            this.evA.put(gmk2.getGUID(), gmk2);
        }
    }

    private void a(ceq ceq2, gmk gmk2) {
        eqq eqq2 = (eqq)this.MessageDelegator.a(25090, this.getGUID(), ceq2.cC());
        this.MessageDelegator.a(ceq2, eqq2);
        if (gmk2 != null) {
            eqq2.bg(gmk2.getGUID());
            eqq2.a(gmk2);
        } else {
            eqq2.bg(null);
            eqq2.a(null);
        }
        this.MessageDelegator.w(eqq2);
    }

    private void a(afk afk2) {
        assert (afk2.apd != null);
        gmk gmk2 = null;
        if (afk2.isExternal()) {
            gmk2 = (gmk)this.evA.remove(afk2.vg());
            if (gmk2 == null) {
                return;
            }
        } else {
            gmk2 = (gmk)this.evz.remove(afk2.vg());
            if (gmk2 == null) {
                return;
            }
            this.MessageDelegator.bv(gmk2.getGUID());
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = gmk2.br();
        this.MessageDelegator.w(dct2);
    }
}

