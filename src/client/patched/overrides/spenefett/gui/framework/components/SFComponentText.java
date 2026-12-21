// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentText
extends kuo {
    private final boolean bapu;
    private boolean Initialized;
    private kwy bapv;
    private String gnq;
    private List atye;

    public SFComponentText(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2) {
        this(kbr2, string, sFPoint, sFSize, kwy2, string2, true);
    }

    public SFComponentText(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, boolean bl) {
        super(kbr2, string, sFPoint, sFSize, kbr2.ozh().oue());
        assert (kwy2 != null);
        assert (string2 != null);
        this.bapv = kwy2;
        this.gnq = string2;
        this.bapu = bl;
        this.pql().aaa(this.bapv);
        this.atye = new ArrayList();
        this.atye.add("");
        this.pqr();
    }

    public int pqk() {
        SFSize sFSize = this.axfv.aaa(this.bapv.bapz, this.gnq);
        int n = sFSize.W;
        return n;
    }

    public final kaf pql() {
        return (kaf)this.poe();
    }

    public final boolean pqm() {
        return this.bapv instanceof kwz;
    }

    public final int pqn() {
        return this.atye.size();
    }

    public final String dht(int n) {
        return (String)this.atye.get(n);
    }

    public final int dhu(int n) {
        int n2 = ((String)this.atye.get(n)).length();
        if (n < this.atye.size() - 1) {
            --n2;
        }
        return n2;
    }

    public final String pqo() {
        return this.gnq;
    }

    public final boolean bdx(String string) {
        assert (string != null);
        if (string.equals(this.gnq)) {
            return false;
        }
        this.gnq = string;
        this.pqr();
        return true;
    }

    public final kwy pqp() {
        assert (this.Initialized);
        return this.bapv;
    }

    public int pqq() {
        return this.axfv.aaa((kbp)this.bapv.bapz, (String)"Gg").H;
    }

    public SFPoint dhv(int n) {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < this.atye.size(); ++n2) {
            int n4 = n3 + ((String)this.atye.get(n2)).length();
            if (n2 == this.atye.size() - 1 ? n <= n4 : n < n4) break;
            n3 = n4;
        }
        if (n2 >= this.atye.size()) {
            n2 = this.atye.size() - 1;
        }
        return new SFPoint(n - n3, n2);
    }

    public int acd(SFPoint sFPoint) {
        int n = 0;
        for (int i = 0; i < sFPoint.Y && i < this.atye.size(); ++i) {
            int n2 = ((String)this.atye.get(i)).length();
            n += n2;
        }
        return n += sFPoint.X;
    }

    public SFPoint ace(SFPoint sFPoint) {
        int n = sFPoint.Y;
        if (n >= this.atye.size()) {
            n = this.atye.size() - 1;
        }
        int n2 = this.aaz((String)this.atye.get(n), sFPoint.X);
        n *= this.pqq();
        kxa kxa2 = (kxa)this.bapv;
        switch (kxa2.baqe.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                n += this.ovu() - n;
                break;
            }
            case 2: {
                n += (this.ovu() - n) / 2;
                break;
            }
            default: {
                assert (false) : kxa2.baqe;
                break;
            }
        }
        return new SFPoint(n2, n);
    }

    public SFPoint acf(SFPoint sFPoint) {
        int n = sFPoint.Y / this.pqq();
        if (n >= this.atye.size()) {
            n = this.atye.size() - 1;
        }
        String string = (String)this.atye.get(n);
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = this.dhu(n);
        while (n4 < n5) {
            n3 = this.aaz(string, n2);
            if (n3 >= sFPoint.X) {
                n5 = n2;
            } else {
                n4 = n2 + 1;
            }
            n2 = (n4 + n5) / 2;
        }
        if (n2 > 0 && (n3 = this.aaz(string, n2)) > sFPoint.X) {
            n4 = n3 - sFPoint.X;
            assert (n4 > 0);
            n5 = this.aaz(string, n2 - 1);
            assert (n5 <= sFPoint.X);
            if (sFPoint.X - n5 < n4) {
                --n2;
            }
        }
        return new SFPoint(n2, n);
    }

    public SFPoint dhw(int n) {
        SFPoint sFPoint = this.dhv(n);
        SFPoint sFPoint2 = this.ace(sFPoint);
        return sFPoint2;
    }

    public final int acg(SFPoint sFPoint) {
        SFPoint sFPoint2 = this.acf(sFPoint);
        int n = this.acd(sFPoint2);
        return n;
    }

    public final void aab(kwy kwy2) {
        if (LocalRenderReuse.same(this.bapv, kwy2, this.pof())) {
            this.bapv = kwy2;
            return;
        }
        assert (this.Initialized);
        assert (kwy2 != null);
        this.bapv = kwy2;
        this.pql().aaa(this.bapv);
        this.abw(this.bapv.baqa);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.abw(this.bapv.baqa);
        this.bal(true);
        if (this.pqm()) {
            this.pqr();
        }
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        if (this.pqm()) {
            this.pqr();
        }
    }

    @Override
    public void aei(List list) {
    }

    public String toString() {
        return super.toString();
    }

    private void pqr() {
        if (this.pqm()) {
            this.atye = this.axfv.aab(this.bapv.bapz, this.gnq, ((kwz)this.bapv).baqc, this.ovt(), this.bapu);
            this.pql().bcs(this.axfv.aab(this.atye, this.bapu));
        } else {
            this.atye.set(0, this.gnq);
            this.pql().bcs(this.gnq);
        }
    }

    private int aaz(String string, int n) {
        String string2 = string.substring(0, n > string.length() ? string.length() : n);
        SFSize sFSize = this.axfv.aaa(this.bapv.bapz, string2);
        int n2 = sFSize.W;
        kxa kxa2 = (kxa)this.bapv;
        switch (kxa2.baqd.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                int n3 = this.axfv.aaa((kbp)this.bapv.bapz, (String)string).W;
                n2 = this.ovt() - n3 + n2;
                break;
            }
            case 2: {
                int n4 = this.axfv.aaa((kbp)this.bapv.bapz, (String)string).W;
                n2 = (this.ovt() - n4) / 2 + n2;
                break;
            }
            default: {
                assert (false) : kxa2.baqd;
                break;
            }
        }
        return n2;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc((boolean)bl));
    }
}

