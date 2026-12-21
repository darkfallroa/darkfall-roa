// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.text.BadLocationException;

public class fzq
extends iae {
    private int cOy = 0;
    private boolean hbp = false;

    public fzq(gmu gmu2) {
        super(gmu2);
    }

    public int getPortNumber() {
        return this.cOy;
    }

    public void setPortNumber(int n2) {
        this.cOy = n2;
    }

    public boolean aZE() {
        return this.hbp;
    }

    public void aZF() {
        assert (!this.hbp);
        if (this.cJg.bfU().a(this)) {
            dkh.c(5, "SFLoggerViewSession", "createSocket() A loggerviewsession is already bound to port " + this.cOy);
            return;
        }
        if (this.cOy < 10000) {
            this.aZJ();
        } else {
            this.cJg.bfU().b(this);
            this.hbp = true;
            this.cJg.a(this);
        }
    }

    @Override
    public String zL() {
        String string = hmb.zJ(this.cOy);
        if (string == null) {
            return "Logger: " + this.cOy;
        }
        return "Logger: " + string;
    }

    public void aZG() {
        String string = "####################################################################################";
        this.log(6, "Separator", string);
        this.log(6, "Separator", string);
        this.log(6, "Separator", string);
    }

    public void jR(boolean bl2) {
        if (!this.iHS) {
            return;
        }
        if (bl2) {
            this.iHQ.repaint();
        } else {
            this.bAo();
        }
    }

    public void aZH() {
        assert (this.hbp);
        if (!this.cJg.bfU().a(this)) {
            dkh.c(5, "SFLoggerViewSession", "removeSocket() A loggerviewsession is not bound to port " + this.cOy);
            return;
        }
        this.cJg.bfU().iK(this.cOy);
        this.hbp = false;
        this.cJg.a(this);
    }

    public void aZI() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileSelectionMode(0);
        jFileChooser.setFileFilter(new cvx());
        jFileChooser.setApproveButtonText("Save");
        jFileChooser.setDialogTitle("Save Log");
        jFileChooser.setCurrentDirectory(new jtz(System.getProperty("user.dir")));
        jFileChooser.setSelectedFile(new jtz(daa.eji));
        int n2 = jFileChooser.showOpenDialog(this.iHQ);
        if (n2 == 0) {
            String string = jFileChooser.getSelectedFile().getParentFile().getAbsolutePath();
            String string2 = jFileChooser.getSelectedFile().getName();
            try {
                String string3 = this.iHQ.axJ().getText(0, this.iHQ.axJ().getLength());
                string3 = this.nk(string3);
                this.T(string + "/" + string2, string3);
            }
            catch (BadLocationException badLocationException) {
                badLocationException.printStackTrace();
            }
        }
    }

    public void aZJ() {
        try {
            String string = JOptionPane.showInputDialog(this.iHQ, "Select PortNumber", "" + this.cOy);
            if (string == null) {
                return;
            }
            int n2 = Integer.parseInt(string);
            if (n2 < 10000) {
                dkh.c(5, "SFLoggerViewSession", "selectPortNumber() PortNumber is invalid. Must be >= 10000");
                return;
            }
            this.uX(n2);
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFLoggerViewSession", "selectPortNumber() " + numberFormatException);
        }
    }

    public void aZK() {
        try {
            String string = "Select application to receive debug from";
            Object[] objectArray = hmb.bsy();
            String string2 = (String)JOptionPane.showInputDialog(this.iHQ, "Select Reserved PortNumber", string, 3, null, objectArray, objectArray[0]);
            if (string2 == null) {
                return;
            }
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                if (!((String)objectArray[i2]).equals(string2)) continue;
                int n2 = hmb.zK(i2);
                if (n2 < 10000) {
                    dkh.c(5, "SFLoggerViewSession", "selectReservedPortNumber() PortNumber is invalid. Must be >= 10000");
                    return;
                }
                this.uX(n2);
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFLoggerViewSession", "selectReservedPortNumber() " + numberFormatException);
        }
    }

    private void uX(int n2) {
        if (this.cJg.bfU().a(this)) {
            if (this.cOy != n2) {
                this.cJg.bfU().iK(this.cOy);
                this.bAn();
                this.cOy = n2;
                this.cJg.bfU().b(this);
                this.cJg.a(this);
            }
        } else {
            this.cOy = n2;
            this.cJg.bfU().b(this);
            this.hbp = true;
            this.cJg.a(this);
        }
    }

    @Override
    protected iae Yj() {
        fzq fzq2 = new fzq(this.cJg);
        fzq2.setPortNumber(this.cOy);
        return fzq2;
    }
}

