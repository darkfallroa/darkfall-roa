// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.logviewer;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.StringTokenizer;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.text.BadLocationException;
import spenefett.tools.logviewer.SFLogfileViewSession$ParserStates;

public class SFLogfileViewSession
extends mvz {
    private String bntg = null;
    private String bnth = null;

    public SFLogfileViewSession(mvq mvq2) {
        super(mvq2);
    }

    public String rsq() {
        return this.bntg;
    }

    public void bnx(String string) {
        this.bntg = string;
    }

    public String rsr() {
        return this.bnth;
    }

    public void bny(String string) {
        this.bnth = string;
    }

    @Override
    public String mth() {
        return this.bntg + "/" + this.bnth;
    }

    public void rss() {
        this.rsv();
    }

    public void rst() {
        Object[] objectArray = this.bnoo.rry().bnmd;
        if (objectArray == null || objectArray.length == 0) {
            return;
        }
        String string = (String)JOptionPane.showInputDialog(this.bnoo, "Select Directory", "", -1, null, objectArray, this.bntg);
        if (string == null) {
            return;
        }
        this.ack(string, this.bnth);
    }

    public void rsu() {
        this.ack(this.bntg, this.bnth);
    }

    public void rsv() {
        if (this.bntg == null || this.bnth == null) {
            this.log(5, "SFLogfileViewSession", "refreshLogfile() A logfile has not yet been selected.");
            return;
        }
        String string = this.bntg + "/" + this.bnth;
        this.aae(new lqo(string));
    }

    public void rsw() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileSelectionMode(0);
        jFileChooser.setFileFilter(new muu());
        jFileChooser.setApproveButtonText("Save");
        jFileChooser.setDialogTitle("Save Logfile");
        if (this.bntg != null) {
            jFileChooser.setCurrentDirectory(new lqo(this.bntg));
            if (this.bnth != null) {
                jFileChooser.setSelectedFile(new lqo(this.bnth));
            } else {
                jFileChooser.setSelectedFile(new lqo(muy.bnmk));
            }
        } else {
            jFileChooser.setCurrentDirectory(new lqo(System.getProperty("user.dir")));
            jFileChooser.setSelectedFile(new lqo(muy.bnmk));
        }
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

    @Override
    public mvz rsx() {
        SFLogfileViewSession sFLogfileViewSession = new SFLogfileViewSession(this.bnoo);
        sFLogfileViewSession.bnx(this.bntg);
        sFLogfileViewSession.bny(this.bnth);
        return sFLogfileViewSession;
    }

    private void aae(File file) {
        BufferedReader bufferedReader = null;
        try {
            this.rtw();
            bufferedReader = new BufferedReader(new FileReader(file));
            String string = bufferedReader.readLine();
            while (string != null && string != "" && !string.startsWith("#")) {
                if (string.trim().equals("")) {
                    string = bufferedReader.readLine();
                    continue;
                }
                this.bnz(string);
                string = bufferedReader.readLine();
            }
            this.rtx();
            bufferedReader.close();
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.out.println("SFLogfileViewSession: openLogfile() Could not find file: '" + file.getAbsolutePath() + "'");
        }
        catch (Exception exception) {
            System.out.println("SFLogfileViewSession: openLogfile() Exception caught: " + String.valueOf(exception));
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
        this.bnoo.aab(this);
    }

    private void bnz(String string) {
        assert (string != null);
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[] ", true);
        assert (stringTokenizer.hasMoreTokens());
        SFLogfileViewSession$ParserStates sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.NEW_TOKEN;
        String string2 = null;
        Object object = null;
        int n = 0;
        Object object2 = null;
        Object object3 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String string3 = stringTokenizer.nextToken().trim();
            if (string3.equals("")) continue;
            switch (sFLogfileViewSession$ParserStates.ordinal()) {
                case 0: {
                    if (string3.equals("[")) {
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_TIME;
                        break;
                    }
                    this.log(0, "", string);
                    return;
                }
                case 1: {
                    if (string3.startsWith("(") && string3.endsWith(")")) {
                        if (string3.equalsIgnoreCase("(debug)")) {
                            n = 0;
                        } else if (string3.equalsIgnoreCase("(verbose)")) {
                            n = 1;
                        } else if (string3.equalsIgnoreCase("(info)")) {
                            n = 2;
                        } else if (string3.equalsIgnoreCase("(notice)")) {
                            n = 3;
                        } else if (string3.equalsIgnoreCase("(warning)")) {
                            n = 4;
                        } else if (string3.equalsIgnoreCase("(error)")) {
                            n = 5;
                        } else if (string3.equalsIgnoreCase("(fatal)")) {
                            n = 6;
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
                case 2: {
                    if (string3.equals("[")) break;
                    if (string3.equals("]")) {
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_OUTSTRING;
                        break;
                    }
                    if (object2 == null) {
                        object2 = string3;
                        break;
                    }
                    object2 = (String)object2 + string3;
                    break;
                }
                case 3: {
                    object3 = string3;
                    while (stringTokenizer.hasMoreTokens()) {
                        object3 = (String)object3 + stringTokenizer.nextToken();
                    }
                    break;
                }
                case 4: {
                    if (string3.equals("]")) {
                        sFLogfileViewSession$ParserStates = SFLogfileViewSession$ParserStates.PARSING_LOGLEVEL;
                        break;
                    }
                    if (string2 == null) {
                        string2 = string3;
                        object = "";
                        break;
                    }
                    object = object + " " + string3;
                }
            }
        }
        if (sFLogfileViewSession$ParserStates != SFLogfileViewSession$ParserStates.PARSING_OUTSTRING) {
            this.log(0, "", string);
            return;
        }
        this.aaa(string2, (String)object, n, (String)object2, (String)object3);
    }

    private void ack(String string, String string2) {
        int n;
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileSelectionMode(0);
        jFileChooser.setFileFilter(new muu());
        if (string != null) {
            jFileChooser.setCurrentDirectory(new lqo(string));
            if (string2 != null) {
                jFileChooser.setSelectedFile(new lqo(string2));
            }
        }
        if ((n = jFileChooser.showOpenDialog(this.bnuc)) == 0) {
            this.bntg = jFileChooser.getSelectedFile().getParentFile().getAbsolutePath();
            this.bnth = jFileChooser.getSelectedFile().getName();
            this.aae(jFileChooser.getSelectedFile());
        }
    }
}

