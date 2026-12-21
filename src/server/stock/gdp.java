// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class gdp
extends dqj {
    private dsy dF;
    private gcu aDe;
    private Dimension dP = new Dimension(400, 350);
    private lke hfI = new lke("Value", 0.0f, 100.0f, 50.0f, 2, false);
    private lke hfJ = new lke("MaxValue", 0.0f, 100.0f, 50.0f, 2, false);
    private lke hfK = new lke("MaxMaxValue", 0.0f, 100.0f, 50.0f, 2, false);
    private lke hfL = new lke("MinValue", 0.0f, 100.0f, 50.0f, 2, false);
    private dwq hfM;
    private gzz hfN;

    public gdp(dsy dsy2, gcu gcu2) {
        this.dF = dsy2;
        this.aDe = gcu2;
        this.setTitle("Modify Attribute: " + this.dF.getName());
        this.setClosable(true);
        this.setResizable(false);
        this.setPreferredSize(this.dP);
        if (this.dF instanceof bka) {
            this.bcd();
        } else if (this.dF instanceof efr) {
            this.bcc();
        } else if (this.dF instanceof eme) {
            this.bce();
        } else if (this.dF instanceof exf) {
            this.bcf();
        }
        this.pack();
    }

    private void bcc() {
        if (this.dF instanceof efr) {
            efr efr2 = (efr)this.dF;
            this.hfI.jZ(((efr)this.dF).OX());
            this.hfI.a(new aqb(this, efr2));
            JPanel jPanel = new JPanel(new FlowLayout(2));
            jPanel.add(this.hfI);
            this.ezQ.add(jPanel);
        }
    }

    private void bcd() {
        if (this.dF instanceof bka) {
            bka bka2 = (bka)this.dF;
            int n2 = nc.k(this.dF.getType(), 0);
            int n3 = nc.k(n2, 2);
            int n4 = nc.k(n2, 4);
            int n5 = nc.k(n2, 1);
            JPanel jPanel = new JPanel(new FlowLayout(2));
            this.hfI.jZ(((efr)this.dF).OX());
            jPanel.add(this.hfI);
            this.hfI.jZ(bka2.OX());
            this.hfI.a(new aqa(this, bka2));
            jPanel.add(this.hfI);
            this.hfJ.jZ(this.aDe.aup().q(n3));
            this.hfJ.a(new apz(this, n3));
            jPanel.add(this.hfJ);
            this.hfK.jZ(this.aDe.aup().q(n4));
            this.hfK.a(new aqm(this, n4));
            jPanel.add(this.hfK);
            this.hfL.jZ(this.aDe.aup().q(n5));
            this.hfL.a(new aql(this, n5));
            jPanel.add(this.hfL);
            this.ezQ.add(jPanel);
        }
    }

    private void bce() {
        if (this.dF instanceof eme) {
            eme eme2 = (eme)this.dF;
            this.hfN = new gzz("String value", eme2.getStringValue());
            this.hfN.addKeyListener(new aqj(this, eme2));
            JPanel jPanel = new JPanel(new FlowLayout(2));
            jPanel.add(this.hfN);
            jPanel.add(new JLabel("You must press Enter to Commit String changes!"));
            this.ezQ.add(jPanel);
        }
    }

    private void bcf() {
        if (this.dF instanceof exf) {
            exf exf2 = (exf)this.dF;
            this.hfM = new dwq("Enabled", exf2.getBooleanValue());
            this.hfM.f(new aqg(this, exf2));
            JPanel jPanel = new JPanel(new FlowLayout(2));
            jPanel.add(this.hfM);
            this.ezQ.add(jPanel);
        }
    }

    @Override
    protected void qx() {
        if (this.dF instanceof efr) {
            efr efr2 = (efr)this.dF;
            efr2.cL(this.hfI.getValue());
        } else if (this.dF instanceof exf) {
            exf exf2 = (exf)this.dF;
            exf2.hL(this.hfM.awL());
        } else if (this.dF instanceof eme) {
            eme eme2 = (eme)this.dF;
            eme2.ib(this.hfN.ait());
        } else if (this.dF instanceof bka) {
            bka bka2 = (bka)this.dF;
            int n2 = nc.k(this.dF.getType(), 0);
            int n3 = nc.k(n2, 2);
            int n4 = nc.k(n2, 4);
            int n5 = nc.k(n2, 1);
            bka2.cL(this.hfI.getValue());
            efr efr3 = this.aDe.aup().jt(n3);
            if (efr3 != null) {
                efr3.cL(this.hfJ.getValue());
            }
            if ((efr3 = this.aDe.aup().jt(n4)) != null) {
                efr3.cL(this.hfK.getValue());
            }
            if ((efr3 = this.aDe.aup().jt(n5)) != null) {
                efr3.cL(this.hfL.getValue());
            }
        }
    }

    static /* synthetic */ lke a(gdp gdp2) {
        return gdp2.hfI;
    }

    static /* synthetic */ gcu b(gdp gdp2) {
        return gdp2.aDe;
    }

    static /* synthetic */ lke c(gdp gdp2) {
        return gdp2.hfJ;
    }

    static /* synthetic */ lke d(gdp gdp2) {
        return gdp2.hfK;
    }

    static /* synthetic */ lke e(gdp gdp2) {
        return gdp2.hfL;
    }

    static /* synthetic */ gzz f(gdp gdp2) {
        return gdp2.hfN;
    }

    static /* synthetic */ dwq g(gdp gdp2) {
        return gdp2.hfM;
    }
}

