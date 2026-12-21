// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.io;

import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFIOManager
extends iex {
    private tb aFr = new tb();
    private lov fVQ = null;
    private hhq kyC = null;
    private cod kyD = null;
    private jyf kyE = null;
    private lja kyF = null;
    private boolean vJ = true;
    private boolean kyG = false;

    public lov ccg() {
        return this.fVQ;
    }

    @Override
    protected void Me() {
        this.iNC = new jcb();
        this.iNC.setVersion(0, 1);
        this.iNC.setName(this.getClass().getName());
        this.iNC.EM(1);
        this.iNC.bK(1, 14);
        this.iNC.bK(1, 7);
        this.iNC.bK(1, 27);
        this.iNC.bK(1, 30);
        this.iNC.bK(1, 12);
    }

    @Override
    public void a(List list, int n2) {
        this.iND.addAll(list);
        this.iNC.setLevel(n2);
        this.fVQ = new lov();
        this.fVQ.a(this);
        this.fVQ.initialize();
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        if (this.vJ) {
            if (hip.ieO == 3) {
                this.cch();
            }
            this.vJ = false;
        }
        this.fVQ.doTick(sFGameTime);
    }

    public void fQ(String string) {
        this.cch();
        this.fVQ.fQ(string);
    }

    public void cch() {
        if (this.kyG) {
            return;
        }
        if (!hip.idX) {
            return;
        }
        if (!hip.bqz()) {
            mc.ij();
            mc.ik();
        }
        if (hip.ieO == 15 || hip.ieO == 12) {
            return;
        }
        try {
            Object object;
            bva bva2 = new bva();
            bva2.aX();
            if (!hip.ieq) {
                object = new lob();
                this.I((kof)object);
            }
            object = new as();
            ((as)object).R();
            mc.ii();
        }
        catch (kfc kfc2) {
            return;
        }
        this.kyG = true;
    }

    @Override
    public int a(ajo ajo2, ajo ajo3) {
        return this.fVQ.a(ajo2, ajo3);
    }

    @Override
    public void a(kot kot2, int n2) {
        if (kot2.fa() == 30 && !kot2.cdG().equals(jtq.jQt)) {
            this.fVQ.b(kot2);
        }
        if (kot2.fa() == 30 && kot2.cdG().equals(jtq.jQt)) {
            this.fVQ.c(kot2);
        }
        if (kot2.fa() == 7 && kot2.cdG().equals(jtq.jQt)) {
            this.kyC = (hhq)kot2;
        }
        if (kot2.fa() == 27 && kot2.cdG().equals(jtq.jQt)) {
            this.kyE = (jyf)kot2;
        }
        if (kot2.fa() == 12 && kot2.cdG().equals(jtq.jQt)) {
            this.kyD = (cod)kot2;
        }
        if (kot2.fa() == 14 && kot2.cdG().equals(jtq.jQt)) {
            this.kyF = (lja)kot2;
        }
        super.a(kot2, n2);
    }

    public void a(SFMessageBase sFMessageBase) {
        if (this.kyD != null) {
            this.kyD.ac(sFMessageBase);
        }
    }

    public void I(kof kof2) {
        this.kyC.ac(kof2);
    }

    public void g(guv guv2) {
        this.kyE.ac(guv2);
    }

    public SFMessageBase g(int n2) {
        return this.aFr.bV(n2);
    }

    public void qq(String string) {
        if (this.kyF != null) {
            dst dst2 = (dst)this.g(11020);
            dst2.gX(this.iNC.getName());
            dst2.gY(string);
            this.kyF.c(dst2);
        }
    }

    public hdl cci() {
        return this.fVQ.cci();
    }

    public SFGUID bk(SFGUID sFGUID) {
        return lp.hR().aO(sFGUID.getObjectSpaceGUID()).bk(sFGUID);
    }

    public void ho(SFGUID sFGUID) {
        lp.hR().aO(sFGUID.getObjectSpaceGUID()).ho(sFGUID);
    }
}

