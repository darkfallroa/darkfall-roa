// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.StringTokenizer;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.text.BadLocationException;
import spenefett.tools.logviewer.SFLogfileViewSession$ParserStates;

public class bwn
extends iae {
    private String eM = null;
    private String dcU = null;

    public bwn(gmu gmu2) {
        super(gmu2);
    }

    public String bE() {
        return this.eM;
    }

    public void eI(String string) {
        this.eM = string;
    }

    public String Yd() {
        return this.dcU;
    }

    public void eJ(String string) {
        this.dcU = string;
    }

    @Override
    public String zL() {
        return this.eM + "/" + this.dcU;
    }

    public void Ye() {
        this.Yh();
    }

    public void Yf() {
        Object[] objectArray = this.cJg.bfV().iAF;
        if (objectArray == null || objectArray.length == 0) {
            return;
        }
        String string = (String)JOptionPane.showInputDialog(this.cJg, "Select Directory", "", -1, null, objectArray, this.eM);
        if (string == null) {
            return;
        }
        this.l(string, this.dcU);
    }

    public void Yg() {
        this.l(this.eM, this.dcU);
    }

    public void Yh() {
        if (this.eM == null || this.dcU == null) {
            this.log(5, "SFLogfileViewSession", "refreshLogfile() A logfile has not yet been selected.");
            return;
        }
        String string = this.eM + "/" + this.dcU;
        this.c(new jtz(string));
    }

    public void Yi() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileSelectionMode(0);
        jFileChooser.setFileFilter(new cvx());
        jFileChooser.setApproveButtonText("Save");
        jFileChooser.setDialogTitle("Save Logfile");
        if (this.eM != null) {
            jFileChooser.setCurrentDirectory(new jtz(this.eM));
            if (this.dcU != null) {
                jFileChooser.setSelectedFile(new jtz(this.dcU));
            } else {
                jFileChooser.setSelectedFile(new jtz(daa.eji));
            }
        } else {
            jFileChooser.setCurrentDirectory(new jtz(System.getProperty("user.dir")));
            jFileChooser.setSelectedFile(new jtz(daa.eji));
        }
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

    @Override
    protected iae Yj() {
        bwn bwn2 = new bwn(this.cJg);
        bwn2.eI(this.eM);
        bwn2.eJ(this.dcU);
        return bwn2;
    }

    private void c(File file) {
        BufferedReader bufferedReader = null;
        try {
            this.bAn();
            bufferedReader = new BufferedReader(new FileReader(file));
            String string = bufferedReader.readLine();
            while (string != null && string != "" && !string.startsWith("#")) {
                if (string.trim().equals("")) {
                    string = bufferedReader.readLine();
                    continue;
                }
                this.parseLine(string);
                string = bufferedReader.readLine();
            }
            this.bAo();
            bufferedReader.close();
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.out.println("SFLogfileViewSession: openLogfile() Could not find file: '" + file.getAbsolutePath() + "'");
        }
        catch (Exception exception) {
            System.out.println("SFLogfileViewSession: openLogfile() Exception caught: " + exception);
            exception.printStackTrace();
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            }
            catch (Exception exception2) {
                exception2.printStackTrace();
            }
        }
        this.cJg.a(this);
    }

    private void parseLine(String string) {
        assert (string != null);
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[] ", true);
        assert (stringTokenizer.hasMoreTokens());
        SFLogfileViewSession$ParserStates sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.NEW_TOKEN;
        String string2 = null;
        String string3 = null;
        int n2 = 0;
        String string4 = null;
        String string5 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String string6 = stringTokenizer.nextToken().trim();
            if (string6.equals("")) continue;
            switch (sFLogfileViewSession$ParserStates) {
                case NEW_TOKEN: {
                    if (string6.equals("[")) {
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_TIME;
                        break;
                    }
                    this.log(0, "", string);
                    return;
                }
                case PARSING_LOGLEVEL: {
                    if (string6.startsWith("(") && string6.endsWith(")")) {
                        if (string6.equalsIgnoreCase("(debug)")) {
                            n2 = 0;
                        } else if (string6.equalsIgnoreCase("(verbose)")) {
                            n2 = 1;
                        } else if (string6.equalsIgnoreCase("(info)")) {
                            n2 = 2;
                        } else if (string6.equalsIgnoreCase("(notice)")) {
                            n2 = 3;
                        } else if (string6.equalsIgnoreCase("(warning)")) {
                            n2 = 4;
                        } else if (string6.equalsIgnoreCase("(error)")) {
                            n2 = 5;
                        } else if (string6.equalsIgnoreCase("(fatal)")) {
                            n2 = 6;
                        } else {
                            this.log(5, "SFLogfileViewSession", "parseLine() Failed to parse loglevel: '" + string + "'");
                            return;
                        }
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_FACILITY;
                        break;
                    }
                    this.log(5, "SFLogfileViewSession", "parseLine() Failed to parse loglevel: '" + string + "'");
                    return;
                }
                case PARSING_FACILITY: {
                    if (string6.equals("[")) break;
                    if (string6.equals("]")) {
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_OUTSTRING;
                        break;
                    }
                    if (string4 == null) {
                        string4 = string6;
                        break;
                    }
                    string4 = string4 + string6;
                    break;
                }
                case PARSING_OUTSTRING: {
                    string5 = string6;
                    while (stringTokenizer.hasMoreTokens()) {
                        string5 = string5 + stringTokenizer.nextToken();
                    }
                    break;
                }
                case PARSING_TIME: {
                    if (string6.equals("]")) {
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_LOGLEVEL;
                        break;
                    }
                    if (string2 == null) {
                        string2 = string6;
                        string3 = "";
                        break;
                    }
                    string3 = string3 + " " + string6;
                }
            }
        }
        if (sFLogfileViewSession$ParserStates != SFLogfileViewSession$ParserStates.PARSING_OUTSTRING) {
            this.log(0, "", string);
            return;
        }
        this.a(string2, string3, n2, string4, string5);
    }

    private void l(String string, String string2) {
        int n2;
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileSelectionMode(0);
        jFileChooser.setFileFilter(new cvx());
        if (string != null) {
            jFileChooser.setCurrentDirectory(new jtz(string));
            if (string2 != null) {
                jFileChooser.setSelectedFile(new jtz(string2));
            }
        }
        if ((n2 = jFileChooser.showOpenDialog(this.iHQ)) == 0) {
            this.eM = jFileChooser.getSelectedFile().getParentFile().getAbsolutePath();
            this.dcU = jFileChooser.getSelectedFile().getName();
            this.c(jFileChooser.getSelectedFile());
        }
    }
}

