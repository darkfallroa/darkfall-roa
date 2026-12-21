// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.text.BadLocationException;
import spenefett.util.SFOutSocket;

public class mvu
extends mvz {
    private int bntk = 0;
    private boolean bntl = false;

    public mvu(mvq mvq2) {
        super(mvq2);
    }

    public int rsz() {
        return this.bntk;
    }

    public void dvi(int n) {
        this.bntk = n;
    }

    public boolean rta() {
        return this.bntl;
    }

    public void rtb() {
        assert (!this.bntl);
        if (this.bnoo.rrx().aaa(this)) {
            nhv.aav(5, "SFLoggerViewSession", "createSocket() A loggerviewsession is already bound to port " + this.bntk);
            return;
        }
        if (this.bntk < 10000) {
            this.rtf();
        } else {
            this.bnoo.rrx().aab(this);
            this.bntl = true;
            this.bnoo.aab(this);
        }
    }

    @Override
    public String mth() {
        String string = SFOutSocket.dxr(this.bntk);
        if (string == null) {
            return "Logger: " + this.bntk;
        }
        return "Logger: " + string;
    }

    public void rtc() {
        String string = "####################################################################################";
        this.log(6, "Separator", string);
        this.log(6, "Separator", string);
        this.log(6, "Separator", string);
    }

    public void boi(boolean bl) {
        if (!this.bnue) {
            return;
        }
        if (bl) {
            this.bnuc.repaint();
        } else {
            this.rtx();
        }
    }

    public void rtd() {
        assert (this.bntl);
        if (!this.bnoo.rrx().aaa(this)) {
            nhv.aav(5, "SFLoggerViewSession", "removeSocket() A loggerviewsession is not bound to port " + this.bntk);
            return;
        }
        this.bnoo.rrx().dvg(this.bntk);
        this.bntl = false;
        this.bnoo.aab(this);
    }

    public void rte() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileSelectionMode(0);
        jFileChooser.setFileFilter(new muu());
        jFileChooser.setApproveButtonText("Save");
        jFileChooser.setDialogTitle("Save Log");
        jFileChooser.setCurrentDirectory(new lqo(System.getProperty("user.dir")));
        jFileChooser.setSelectedFile(new lqo(muy.bnmk));
        int n = jFileChooser.showOpenDialog(this.bnuc);
        if (n == 0) {
            String string = jFileChooser.getSelectedFile().getParentFile().getAbsolutePath();
            String string2 = jFileChooser.getSelectedFile().getName();
            try {
                String string3 = this.bnuc.rtj().getText(0, this.bnuc.rtj().getLength());
                string3 = this.boa(string3);
                this.acl(string + "/" + string2, string3);
            }
            catch (BadLocationException badLocationException) {
                badLocationException.printStackTrace();
            }
        }
    }

    public void rtf() {
        try {
            String string = JOptionPane.showInputDialog(this.bnuc, "Select PortNumber", "" + this.bntk);
            if (string == null) {
                return;
            }
            int n = Integer.parseInt(string);
            if (n < 10000) {
                nhv.aav(5, "SFLoggerViewSession", "selectPortNumber() PortNumber is invalid. Must be >= 10000");
                return;
            }
            this.dvj(n);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFLoggerViewSession", "selectPortNumber() " + String.valueOf(numberFormatException));
        }
    }

    public void rtg() {
        try {
            String string = "Select application to receive debug from";
            Object[] objectArray = SFOutSocket.sgz();
            String string2 = (String)JOptionPane.showInputDialog(this.bnuc, "Select Reserved PortNumber", string, 3, null, objectArray, objectArray[0]);
            if (string2 == null) {
                return;
            }
            for (int i = 0; i < objectArray.length; ++i) {
                if (!((String)objectArray[i]).equals(string2)) continue;
                int n = SFOutSocket.dxs(i);
                if (n < 10000) {
                    nhv.aav(5, "SFLoggerViewSession", "selectReservedPortNumber() PortNumber is invalid. Must be >= 10000");
                    return;
                }
                this.dvj(n);
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFLoggerViewSession", "selectReservedPortNumber() " + String.valueOf(numberFormatException));
        }
    }

    private void dvj(int n) {
        if (this.bnoo.rrx().aaa(this)) {
            if (this.bntk != n) {
                this.bnoo.rrx().dvg(this.bntk);
                this.rtw();
                this.bntk = n;
                this.bnoo.rrx().aab(this);
                this.bnoo.aab(this);
            }
        } else {
            this.bntk = n;
            this.bnoo.rrx().aab(this);
            this.bntl = true;
            this.bnoo.aab(this);
        }
    }

    @Override
    protected mvz rsx() {
        mvu mvu2 = new mvu(this.bnoo);
        mvu2.dvi(this.bntk);
        return mvu2;
    }
}

