// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class bi
extends dqd {
    private Map cn = kvs.cgz();
    private Map co = kvs.cgz();
    private Map cp = kvs.cgz();
    private int C = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17411: {
                this.a((jjb)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 17414: {
                this.a((fpp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jjb jjb2) {
        assert (jjb2.br() > 0);
        if (jjb2.getOSGUID() != null) assert (jjb2.acP());
        this.cp.put(new Integer(this.C), jjb2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.C);
        gzg2.UG = jjb2.getOSGUID() == null ? this.GUID : jjb2.getOSGUID();
        gzg2.ResourceType = jjb2.br();
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        ++this.C;
    }

    private void a(ejw ejw2) {
        jjb jjb2 = (jjb)this.cp.remove(new Integer(ejw2.ac()));
        assert (jjb2 != null);
        if (ejw2.aDe == null) {
            if (jjb2.acP()) {
                this.a(jjb2, null);
            }
            return;
        }
        assert (ejw2.aDe instanceof jxq);
        jxq jxq2 = (jxq)ejw2.aDe;
        jxq2.ca(jjb2.wC());
        this.a(jxq2, jjb2);
        if (jjb2.acP()) {
            this.a(jjb2, jxq2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = true;
        dct2.ResourceType = jxq2.br();
        this.MessageDelegator.w(dct2);
    }

    private void a(jjb jjb2, jxq jxq2) {
        ddr ddr2 = (ddr)this.MessageDelegator.a(17412, this.getGUID(), jjb2.cC());
        this.MessageDelegator.a(jjb2, ddr2);
        if (jxq2 != null) {
            ddr2.bB(jxq2.getGUID());
            ddr2.e(jxq2);
        } else {
            ddr2.e(null);
            ddr2.bB(null);
        }
        this.MessageDelegator.w(ddr2);
    }

    private void a(jxq jxq2, jjb jjb2) {
        bdf bdf2 = jxq2.bbb();
        jxq2.b(bdf2);
        bdf2.e(jxq2);
        jxq2.v(jjb2.getPosition());
        jxq2.bu().setPosition(jjb2.getPosition());
        jxq2.bu().setRotation(jjb2.getRotation());
        if (jjb2.getOSGUID() == null) {
            this.MessageDelegator.a(jxq2);
            this.cn.put(jxq2.getGUID(), jxq2);
        } else {
            this.co.put(jxq2.getGUID(), jxq2);
        }
        jxq2.ti();
        this.c(jxq2);
    }

    private boolean a(jxq jxq2) {
        return jxq2.ta() == 2 || jxq2.ta() == 1;
    }

    private void b(jxq jxq2) {
    }

    private void c(jxq jxq2) {
        if (!this.a(jxq2)) {
            return;
        }
        ati ati2 = (ati)this.MessageDelegator.a(17413, this.getGUID(), bvd.cZr);
        ati2.aA(true);
        ati2.bB(jxq2.getGUID());
        ati2.dP(jxq2.ta());
        ati2.ca(jxq2.wC());
        ati2.fO(jxq2.br());
        ati2.v(jxq2.tg());
        this.MessageDelegator.w(ati2);
    }

    private void d(jxq jxq2) {
        if (!this.a(jxq2)) {
            return;
        }
        ati ati2 = (ati)this.MessageDelegator.a(17413, this.getGUID(), bvd.cZr);
        ati2.aA(false);
        ati2.bB(jxq2.getGUID());
        ati2.dP(jxq2.ta());
        ati2.ca(jxq2.wC());
        this.MessageDelegator.w(ati2);
    }

    private void a(fpp fpp2) {
        assert (fpp2.AY() != null);
        jxq jxq2 = null;
        if (fpp2.aSI()) {
            jxq2 = (jxq)this.co.remove(fpp2.AY());
            if (jxq2 == null) {
                return;
            }
        } else {
            jxq2 = (jxq)this.cn.remove(fpp2.AY());
            if (jxq2 == null) {
                return;
            }
            this.MessageDelegator.bv(jxq2.getGUID());
        }
        if (this.a(jxq2)) {
            this.d(jxq2);
        }
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = jxq2.br();
        this.MessageDelegator.w(dct2);
    }
}

