// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class cvk {
    private static final String ebx = "DebugColor";
    private static final String eby = "VerboseColor";
    private static final String ebz = "InfoColor";
    private static final String ebA = "NoticeColor";
    private static final String ebB = "WarningColor";
    private static final String ebC = "ErrorColor";
    private static final String ebD = "FatalColor";
    private static final String ebE = "BackgroundColor";
    private static final String ebF = "LineNumberColor";
    private static final String ebG = "TextPaneBackgroundColor";
    private static final String ebH = "LogLevel";
    private static final String ebI = "AutoScroll";
    private static final String ebJ = "ShowLineNumbers";
    private static final String ebK = "ShowTime";
    private static final String ebL = "ShowExtraTime";
    private static final String ebM = "SleepLength";
    private static final String ebN = "MaxSleepCount";
    private static final String ebO = "Directory_Begin";
    private static final String ebP = "Directory_End";
    private static final String ebQ = "Filter_Begin";
    private static final String ebR = "FilterType";
    private static final String ebS = "CheckType";
    private static final String ebT = "Min_LogLevel";
    private static final String ebU = "Expression";
    private static final String ebV = "Enabled";
    private static final String ebW = "Filter_End";
    private static final String ebX = "ViewSession_Begin";
    private static final String ebY = "Logfile";
    private static final String ebZ = "PortNumber";
    private static final String eca = "Directory";
    private static final String ecb = "FileName";
    private static final String ecc = "ContainsLinkedViewSession";
    private static final String ecd = "SplitViewPaneA";
    private static final String ece = "ViewSession_End";
    private static final String ecf = "WindowInfo_Begin";
    private static final String ecg = "TabView";
    private static final String ech = "WindowX";
    private static final String eci = "WindowY";
    private static final String ecj = "WindowHeight";
    private static final String eck = "WindowWidth";
    private static final String ecl = "WindowInfo_End";
    private static final int ecm = 1;
    private static final int ecn = 2;
    private static final int eco = 3;
    private static final int ecp = 4;
    private static final int ecq = 5;
    private int ecr = 0;
    private StringBuilder ecs = null;

    public void o(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        jtz jtz2 = new jtz(string);
        if (jtz2.exists()) {
            try {
                FileChannel fileChannel = new FileInputStream(string).getChannel();
                FileChannel fileChannel2 = new FileOutputStream(string2).getChannel();
                fileChannel2.transferFrom(fileChannel, 0L, fileChannel.size());
                fileChannel.close();
                fileChannel2.close();
            }
            catch (IOException iOException) {
                dkh.c(5, "SFLogViewPersistenceHandler", "createBackupFile() Creating backupfile failed: " + iOException);
            }
        }
    }

    public huv fN(String string) {
        assert (string != null);
        huv huv2 = new huv();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new jtz(string)));
            String string2 = bufferedReader.readLine();
            ArrayList arrayList = kvs.Il(2);
            ArrayList arrayList2 = kvs.Il(2);
            ArrayList arrayList3 = kvs.Il(2);
            this.ecr = 3;
            eoe eoe2 = null;
            bsi bsi2 = null;
            gmx gmx2 = null;
            while (string2 != null && string2 != "") {
                if ((string2 = string2.trim()).equals("") || string2.startsWith("#")) {
                    string2 = bufferedReader.readLine();
                    continue;
                }
                switch (this.ecr) {
                    case 1: {
                        if (string2.equals(ebP)) {
                            this.ecr = 3;
                            break;
                        }
                        if (arrayList.contains(string2)) break;
                        arrayList.add(string2);
                        break;
                    }
                    case 2: {
                        assert (eoe2 != null);
                        if (string2.equals(ebW)) {
                            this.ecr = 3;
                            if (eoe2.validate()) {
                                arrayList2.add(eoe2);
                                break;
                            }
                            System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() Filter is invalid.");
                            break;
                        }
                        this.a(eoe2, string2);
                        break;
                    }
                    case 3: {
                        if (string2.equals(ebO)) {
                            this.ecr = 1;
                            break;
                        }
                        if (string2.equals(ebQ)) {
                            this.ecr = 2;
                            eoe2 = new eoe();
                            break;
                        }
                        if (string2.equals(ebX)) {
                            this.ecr = 4;
                            bsi2 = new bsi();
                            break;
                        }
                        if (string2.equals(ecf)) {
                            this.ecr = 5;
                            gmx2 = new gmx();
                            break;
                        }
                        this.a(huv2, string2);
                        break;
                    }
                    case 4: {
                        assert (bsi2 != null);
                        if (string2.equals(ece)) {
                            this.ecr = 3;
                            if (bsi2.validate()) {
                                arrayList3.add(bsi2);
                                break;
                            }
                            System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() ViewSessionInfo is invalid.");
                            break;
                        }
                        this.a(bsi2, string2);
                        break;
                    }
                    case 5: {
                        assert (gmx2 != null);
                        if (string2.equals(ecl)) {
                            this.ecr = 3;
                            if (gmx2.huj) {
                                huv2.iAm = gmx2;
                                break;
                            }
                            huv2.iAn = gmx2;
                            break;
                        }
                        this.a(gmx2, string2);
                        break;
                    }
                    default: {
                        System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() Invalid LoadState provided: " + this.ecr);
                        assert (false);
                        break;
                    }
                }
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList);
                    huv2.iAF = arrayList.toArray(new String[arrayList.size()]);
                }
                if (arrayList2.size() > 0) {
                    huv2.iAG = arrayList2.toArray(new eoe[arrayList2.size()]);
                }
                if (arrayList3.size() > 0) {
                    huv2.iAH = arrayList3.toArray(new bsi[arrayList3.size()]);
                }
                string2 = bufferedReader.readLine();
            }
        }
        catch (Exception exception) {
            System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() Exception caught: " + exception);
            exception.printStackTrace();
        }
        return huv2;
    }

    public void a(String string, huv huv2) {
        assert (string != null);
        assert (huv2 != null);
        try {
            int n2;
            jtz jtz2 = new jtz(string);
            this.ecs = new StringBuilder();
            this.fO("### Configuration of SFLogViewer version 2 ###");
            this.ecs.append("\n");
            this.fO(ecf);
            this.h(ecg, true);
            this.l(ech, huv2.iAm.dpP);
            this.l(eci, huv2.iAm.dpQ);
            this.l(ecj, huv2.iAm.dpS);
            this.l(eck, huv2.iAm.dpR);
            this.fO(ecl);
            this.ecs.append("\n");
            this.fO(ecf);
            this.h(ecg, false);
            this.l(ech, huv2.iAn.dpP);
            this.l(eci, huv2.iAn.dpQ);
            this.l(ecj, huv2.iAn.dpS);
            this.l(eck, huv2.iAn.dpR);
            this.fO(ecl);
            this.ecs.append("\n");
            this.a(ebx, huv2.iAo);
            this.a(eby, huv2.iAp);
            this.a(ebz, huv2.iAq);
            this.a(ebA, huv2.iAr);
            this.a(ebB, huv2.iAs);
            this.a(ebC, huv2.iAt);
            this.a(ebD, huv2.iAu);
            this.a(ebE, huv2.iAv);
            this.a(ebF, huv2.iAw);
            this.a(ebG, huv2.iAx);
            this.ecs.append("\n");
            this.l(ebH, huv2.iAC);
            this.h(ebI, huv2.iAy);
            this.h(ebJ, huv2.iAz);
            this.h(ebK, huv2.iAA);
            this.h(ebL, huv2.iAB);
            this.a(ebM, huv2.iAD);
            this.l(ebN, huv2.iAE);
            if (huv2.iAF != null) {
                this.ecs.append("\n");
                this.fO(ebO);
                for (int i2 = 0; i2 < huv2.iAF.length; ++i2) {
                    this.fO(huv2.iAF[i2]);
                }
                this.fO(ebP);
            }
            if (huv2.iAG != null) {
                this.ecs.append("\n");
                eoe eoe2 = null;
                for (n2 = 0; n2 < huv2.iAG.length; ++n2) {
                    eoe2 = huv2.iAG[n2];
                    if (n2 > 0) {
                        this.ecs.append("\n");
                    }
                    this.fO(ebQ);
                    this.p(ebR, eoe2.aFg().name());
                    this.p(ebS, eoe2.aFh().name());
                    this.p(ebT, dkh.etx[eoe2.aFi()]);
                    this.p(ebU, eoe2.getExpression());
                    this.h(ebV, eoe2.isEnabled());
                    this.fO(ebW);
                }
            }
            if (huv2.iAH != null) {
                this.ecs.append("\n");
                bsi bsi2 = null;
                for (n2 = 0; n2 < huv2.iAH.length; ++n2) {
                    bsi2 = huv2.iAH[n2];
                    if (n2 > 0) {
                        this.ecs.append("\n");
                    }
                    this.fO(ebX);
                    this.h(ebY, bsi2.cOx);
                    if (bsi2.cOx) {
                        this.p(eca, bsi2.aIW);
                        this.p(ecb, bsi2.FileName);
                    } else {
                        this.l(ebZ, bsi2.cOy);
                    }
                    if (bsi2.cOz) {
                        this.h(ecc, bsi2.cOz);
                        this.h(ecd, bsi2.cOA);
                    }
                    this.fO(ece);
                }
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(jtz2));
            bufferedWriter.write(this.ecs.toString());
            bufferedWriter.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void a(eoe eoe2, String string) {
        assert (eoe2 != null);
        assert (string != null);
        int n2 = string.indexOf(61);
        if (n2 <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkFilterToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n2);
        String string3 = string.substring(n2 + 1, string.length());
        if (string2.equals(ebR)) {
            eoe2.a(eoe.ig(string3));
            if (eoe2.aFg() == null) {
                System.out.println("SFLogViewPersistenceHandler: checkFilterToken() FilterType is invalid.");
                assert (false);
            }
        } else if (string2.equals(ebS)) {
            eoe2.a(eoe.if(string3));
            if (eoe2.aFh() == null) {
                System.out.println("SFLogViewPersistenceHandler: checkFilterToken() CheckType is invalid.");
                assert (false);
            }
        } else if (string2.equals(ebT)) {
            eoe2.qX(eoe.ih(string3));
            if (eoe2.aFi() < 0) {
                System.out.println("SFLogViewPersistenceHandler: checkFilterToken() MinLogLevel is invalid.");
                assert (false);
            }
        } else if (string2.equals(ebU)) {
            eoe2.setExpression(string3);
        } else if (string2.equals(ebV)) {
            eoe2.setEnabled(Boolean.parseBoolean(string3));
        }
    }

    private void a(huv huv2, String string) {
        assert (huv2 != null);
        assert (string != null);
        int n2 = string.indexOf(61);
        if (n2 <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n2);
        String string3 = string.substring(n2 + 1, string.length());
        if (string2.equals(ebx)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAo = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() DebugColor is invalid.");
            }
        } else if (string2.equals(eby)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAp = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() VerboseColor is invalid.");
            }
        } else if (string2.equals(ebz)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAq = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() InfoColor is invalid.");
            }
        } else if (string2.equals(ebA)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAr = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() NoticeColor is invalid.");
            }
        } else if (string2.equals(ebB)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAs = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() WarningColor is invalid.");
            }
        } else if (string2.equals(ebC)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAt = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() ErrorColor is invalid.");
            }
        } else if (string2.equals(ebD)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAu = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() FatalColor is invalid.");
            }
        } else if (string2.equals(ebE)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAv = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() BackgroundColor is invalid.");
            }
        } else if (string2.equals(ebF)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAw = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() LineNumberColor is invalid.");
            }
        } else if (string2.equals(ebG)) {
            Color color = this.fP(string3);
            if (color != null) {
                huv2.iAx = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() TextPaneBackgroundColor is invalid.");
            }
        } else if (string2.equals(ebH)) {
            int n3 = Integer.parseInt(string3);
            if (n3 < 0 || n3 > 6) {
                n3 = 0;
            }
            huv2.iAC = n3;
        } else if (string2.equals(ebI)) {
            huv2.iAy = Boolean.parseBoolean(string3);
        } else if (string2.equals(ebJ)) {
            huv2.iAz = Boolean.parseBoolean(string3);
        } else if (string2.equals(ebK)) {
            huv2.iAA = Boolean.parseBoolean(string3);
        } else if (string2.equals(ebL)) {
            huv2.iAB = Boolean.parseBoolean(string3);
        } else if (string2.equals(ebM)) {
            huv2.iAD = Long.parseLong(string3);
        } else if (string2.equals(ebN)) {
            huv2.iAE = Integer.parseInt(string3);
        } else {
            System.out.println("SFLogViewPersistenceHandler: checkToken() Invalid name provided: '" + string2 + ". Token='" + string + "'");
        }
    }

    private void a(bsi bsi2, String string) {
        assert (bsi2 != null);
        assert (string != null);
        int n2 = string.indexOf(61);
        if (n2 <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkViewSessionToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n2);
        String string3 = string.substring(n2 + 1, string.length());
        if (string2.equals(ebY)) {
            bsi2.cOx = Boolean.parseBoolean(string3);
        } else if (string2.equals(ebZ)) {
            bsi2.cOy = Integer.parseInt(string3);
        } else if (string2.equals(eca)) {
            bsi2.aIW = string3;
        } else if (string2.equals(ecb)) {
            bsi2.FileName = string3;
        } else if (string2.equals(ecc)) {
            bsi2.cOz = Boolean.parseBoolean(string3);
        } else if (string2.equals(ecd)) {
            bsi2.cOA = Boolean.parseBoolean(string3);
        }
    }

    private void a(gmx gmx2, String string) {
        assert (gmx2 != null);
        assert (string != null);
        int n2 = string.indexOf(61);
        if (n2 <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkWindowInfoToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n2);
        String string3 = string.substring(n2 + 1, string.length());
        if (string2.equals(ecg)) {
            gmx2.huj = Boolean.parseBoolean(string3);
        } else if (string2.equals(ech)) {
            gmx2.dpP = Integer.parseInt(string3);
        } else if (string2.equals(eci)) {
            gmx2.dpQ = Integer.parseInt(string3);
        } else if (string2.equals(ecj)) {
            gmx2.dpS = Integer.parseInt(string3);
        } else if (string2.equals(eck)) {
            gmx2.dpR = Integer.parseInt(string3);
        }
    }

    private String e(Color color) {
        return "[" + color.getRed() + "," + color.getGreen() + "," + color.getBlue() + "]";
    }

    private void fO(String string) {
        assert (string != null);
        this.ecs.append(string);
        this.ecs.append("\n");
    }

    private void h(String string, boolean bl2) {
        this.p(string, "" + bl2);
    }

    private void a(String string, Color color) {
        assert (color != null);
        this.p(string, this.e(color));
    }

    private void l(String string, int n2) {
        this.p(string, "" + n2);
    }

    private void a(String string, long l2) {
        this.p(string, "" + l2);
    }

    private void p(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        this.ecs.append(string);
        this.ecs.append("=");
        this.ecs.append(string2);
        this.ecs.append("\n");
    }

    private Color fP(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[,]", false);
        if (stringTokenizer.countTokens() != 3) {
            return null;
        }
        String string2 = null;
        int[] nArray = new int[3];
        int n2 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            string2 = stringTokenizer.nextToken();
            nArray[n2] = new Integer(string2);
            ++n2;
        }
        return new Color(nArray[0], nArray[1], nArray[2]);
    }
}

