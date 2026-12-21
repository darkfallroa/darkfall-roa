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
import spenefett.tools.logviewer.SFLogViewFilter;

public class mvf {
    private static final String bnpc = "DebugColor";
    private static final String bnpd = "VerboseColor";
    private static final String bnpe = "InfoColor";
    private static final String bnpf = "NoticeColor";
    private static final String bnpg = "WarningColor";
    private static final String bnph = "ErrorColor";
    private static final String bnpi = "FatalColor";
    private static final String bnpj = "BackgroundColor";
    private static final String bnpk = "LineNumberColor";
    private static final String bnpl = "TextPaneBackgroundColor";
    private static final String bnpm = "LogLevel";
    private static final String bnpn = "AutoScroll";
    private static final String bnpo = "ShowLineNumbers";
    private static final String bnpp = "ShowTime";
    private static final String bnpq = "ShowExtraTime";
    private static final String bnpr = "SleepLength";
    private static final String bnps = "MaxSleepCount";
    private static final String bnpt = "Directory_Begin";
    private static final String bnpu = "Directory_End";
    private static final String bnpv = "Filter_Begin";
    private static final String bnpw = "FilterType";
    private static final String bnpx = "CheckType";
    private static final String bnpy = "Min_LogLevel";
    private static final String bnpz = "Expression";
    private static final String bnqa = "Enabled";
    private static final String bnqb = "Filter_End";
    private static final String bnqc = "ViewSession_Begin";
    private static final String bnqd = "Logfile";
    private static final String bnqe = "PortNumber";
    private static final String bnqf = "Directory";
    private static final String bnqg = "FileName";
    private static final String bnqh = "ContainsLinkedViewSession";
    private static final String bnqi = "SplitViewPaneA";
    private static final String bnqj = "ViewSession_End";
    private static final String bnqk = "WindowInfo_Begin";
    private static final String bnql = "TabView";
    private static final String bnqm = "WindowX";
    private static final String bnqn = "WindowY";
    private static final String bnqo = "WindowHeight";
    private static final String bnqp = "WindowWidth";
    private static final String bnqq = "WindowInfo_End";
    private static final int bnqr = 1;
    private static final int bnqs = 2;
    private static final int bnqt = 3;
    private static final int bnqu = 4;
    private static final int bnqv = 5;
    private int bnqw = 0;
    private StringBuilder bnqx = null;

    public void aci(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        lqo lqo2 = new lqo(string);
        if (lqo2.exists()) {
            try {
                FileChannel fileChannel = new FileInputStream(string).getChannel();
                FileChannel fileChannel2 = new FileOutputStream(string2).getChannel();
                fileChannel2.transferFrom(fileChannel, 0L, fileChannel.size());
                fileChannel.close();
                fileChannel2.close();
            }
            catch (IOException iOException) {
                nhv.aav(5, "SFLogViewPersistenceHandler", "createBackupFile() Creating backupfile failed: " + String.valueOf(iOException));
            }
        }
    }

    public mux bnt(String string) {
        assert (string != null);
        mux mux2 = new mux();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new lqo(string)));
            String string2 = bufferedReader.readLine();
            ArrayList arrayList = ner.dwb(2);
            ArrayList arrayList2 = ner.dwb(2);
            ArrayList arrayList3 = ner.dwb(2);
            this.bnqw = 3;
            SFLogViewFilter sFLogViewFilter = null;
            mwb mwb2 = null;
            mwc mwc2 = null;
            while (string2 != null && string2 != "") {
                if ((string2 = string2.trim()).equals("") || string2.startsWith("#")) {
                    string2 = bufferedReader.readLine();
                    continue;
                }
                switch (this.bnqw) {
                    case 1: {
                        if (string2.equals(bnpu)) {
                            this.bnqw = 3;
                            break;
                        }
                        if (arrayList.contains(string2)) break;
                        arrayList.add(string2);
                        break;
                    }
                    case 2: {
                        assert (sFLogViewFilter != null);
                        if (string2.equals(bnqb)) {
                            this.bnqw = 3;
                            if (sFLogViewFilter.dwj()) {
                                arrayList2.add(sFLogViewFilter);
                                break;
                            }
                            System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() Filter is invalid.");
                            break;
                        }
                        this.aaa(sFLogViewFilter, string2);
                        break;
                    }
                    case 3: {
                        if (string2.equals(bnpt)) {
                            this.bnqw = 1;
                            break;
                        }
                        if (string2.equals(bnpv)) {
                            this.bnqw = 2;
                            sFLogViewFilter = new SFLogViewFilter();
                            break;
                        }
                        if (string2.equals(bnqc)) {
                            this.bnqw = 4;
                            mwb2 = new mwb();
                            break;
                        }
                        if (string2.equals(bnqk)) {
                            this.bnqw = 5;
                            mwc2 = new mwc();
                            break;
                        }
                        this.aaa(mux2, string2);
                        break;
                    }
                    case 4: {
                        assert (mwb2 != null);
                        if (string2.equals(bnqj)) {
                            this.bnqw = 3;
                            if (mwb2.dwj()) {
                                arrayList3.add(mwb2);
                                break;
                            }
                            System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() ViewSessionInfo is invalid.");
                            break;
                        }
                        this.aaa(mwb2, string2);
                        break;
                    }
                    case 5: {
                        assert (mwc2 != null);
                        if (string2.equals(bnqq)) {
                            this.bnqw = 3;
                            if (mwc2.bnum) {
                                mux2.bnlk = mwc2;
                                break;
                            }
                            mux2.bnll = mwc2;
                            break;
                        }
                        this.aaa(mwc2, string2);
                        break;
                    }
                    default: {
                        System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() Invalid LoadState provided: " + this.bnqw);
                        assert (false);
                        break;
                    }
                }
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList);
                    mux2.bnmd = arrayList.toArray(new String[arrayList.size()]);
                }
                if (arrayList2.size() > 0) {
                    mux2.bnme = arrayList2.toArray(new SFLogViewFilter[arrayList2.size()]);
                }
                if (arrayList3.size() > 0) {
                    mux2.bnmf = arrayList3.toArray(new mwb[arrayList3.size()]);
                }
                string2 = bufferedReader.readLine();
            }
        }
        catch (Exception exception) {
            System.out.println("SFLogViewPersistenceHandler: loadLogViewConfig() Exception caught: " + String.valueOf(exception));
            exception.printStackTrace();
        }
        return mux2;
    }

    public void aaa(String string, mux mux2) {
        assert (string != null);
        assert (mux2 != null);
        try {
            int n;
            lqo lqo2 = new lqo(string);
            this.bnqx = new StringBuilder();
            this.bnu("### Configuration of SFLogViewer version 2 ###");
            this.bnqx.append("\n");
            this.bnu(bnqk);
            this.aaz(bnql, true);
            this.abi(bnqm, mux2.bnlk.bnun);
            this.abi(bnqn, mux2.bnlk.bnuo);
            this.abi(bnqo, mux2.bnlk.bmdx);
            this.abi(bnqp, mux2.bnlk.bmdy);
            this.bnu(bnqq);
            this.bnqx.append("\n");
            this.bnu(bnqk);
            this.aaz(bnql, false);
            this.abi(bnqm, mux2.bnll.bnun);
            this.abi(bnqn, mux2.bnll.bnuo);
            this.abi(bnqo, mux2.bnll.bmdx);
            this.abi(bnqp, mux2.bnll.bmdy);
            this.bnu(bnqq);
            this.bnqx.append("\n");
            this.aaa(bnpc, mux2.bnlm);
            this.aaa(bnpd, mux2.bnln);
            this.aaa(bnpe, mux2.bnlo);
            this.aaa(bnpf, mux2.bnlp);
            this.aaa(bnpg, mux2.bnlq);
            this.aaa(bnph, mux2.bnlr);
            this.aaa(bnpi, mux2.bnls);
            this.aaa(bnpj, mux2.bnlt);
            this.aaa(bnpk, mux2.bnlu);
            this.aaa(bnpl, mux2.bnlv);
            this.bnqx.append("\n");
            this.abi(bnpm, mux2.bnma);
            this.aaz(bnpn, mux2.bnlw);
            this.aaz(bnpo, mux2.bnlx);
            this.aaz(bnpp, mux2.bnly);
            this.aaz(bnpq, mux2.bnlz);
            this.aab(bnpr, mux2.bnmb);
            this.abi(bnps, mux2.bnmc);
            if (mux2.bnmd != null) {
                this.bnqx.append("\n");
                this.bnu(bnpt);
                for (int i = 0; i < mux2.bnmd.length; ++i) {
                    this.bnu(mux2.bnmd[i]);
                }
                this.bnu(bnpu);
            }
            if (mux2.bnme != null) {
                this.bnqx.append("\n");
                SFLogViewFilter sFLogViewFilter = null;
                for (n = 0; n < mux2.bnme.length; ++n) {
                    sFLogViewFilter = mux2.bnme[n];
                    if (n > 0) {
                        this.bnqx.append("\n");
                    }
                    this.bnu(bnpv);
                    this.acj(bnpw, sFLogViewFilter.rre().name());
                    this.acj(bnpx, sFLogViewFilter.rrf().name());
                    this.acj(bnpy, nhv.btjb[sFLogViewFilter.rrg()]);
                    this.acj(bnpz, sFLogViewFilter.rrh());
                    this.aaz(bnqa, sFLogViewFilter.isEnabled());
                    this.bnu(bnqb);
                }
            }
            if (mux2.bnmf != null) {
                this.bnqx.append("\n");
                mwb mwb2 = null;
                for (n = 0; n < mux2.bnmf.length; ++n) {
                    mwb2 = mux2.bnmf[n];
                    if (n > 0) {
                        this.bnqx.append("\n");
                    }
                    this.bnu(bnqc);
                    this.aaz(bnqd, mwb2.bnuk);
                    if (mwb2.bnuk) {
                        this.acj(bnqf, mwb2.bjno);
                        this.acj(bnqg, mwb2.FileName);
                    } else {
                        this.abi(bnqe, mwb2.bntk);
                    }
                    if (mwb2.bnul) {
                        this.aaz(bnqh, mwb2.bnul);
                        this.aaz(bnqi, mwb2.bnug);
                    }
                    this.bnu(bnqj);
                }
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(lqo2));
            bufferedWriter.write(this.bnqx.toString());
            bufferedWriter.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void aaa(SFLogViewFilter sFLogViewFilter, String string) {
        assert (sFLogViewFilter != null);
        assert (string != null);
        int n = string.indexOf(61);
        if (n <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkFilterToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n);
        String string3 = string.substring(n + 1, string.length());
        if (string2.equals(bnpw)) {
            sFLogViewFilter.aaa(SFLogViewFilter.bnr(string3));
            if (sFLogViewFilter.rre() == null) {
                System.out.println("SFLogViewPersistenceHandler: checkFilterToken() FilterType is invalid.");
                assert (false);
            }
        } else if (string2.equals(bnpx)) {
            sFLogViewFilter.aaa(SFLogViewFilter.bnq(string3));
            if (sFLogViewFilter.rrf() == null) {
                System.out.println("SFLogViewPersistenceHandler: checkFilterToken() CheckType is invalid.");
                assert (false);
            }
        } else if (string2.equals(bnpy)) {
            sFLogViewFilter.dvf(SFLogViewFilter.bns(string3));
            if (sFLogViewFilter.rrg() < 0) {
                System.out.println("SFLogViewPersistenceHandler: checkFilterToken() MinLogLevel is invalid.");
                assert (false);
            }
        } else if (string2.equals(bnpz)) {
            sFLogViewFilter.bnp(string3);
        } else if (string2.equals(bnqa)) {
            sFLogViewFilter.setEnabled(Boolean.parseBoolean(string3));
        }
    }

    private void aaa(mux mux2, String string) {
        assert (mux2 != null);
        assert (string != null);
        int n = string.indexOf(61);
        if (n <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n);
        String string3 = string.substring(n + 1, string.length());
        if (string2.equals(bnpc)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlm = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() DebugColor is invalid.");
            }
        } else if (string2.equals(bnpd)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnln = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() VerboseColor is invalid.");
            }
        } else if (string2.equals(bnpe)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlo = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() InfoColor is invalid.");
            }
        } else if (string2.equals(bnpf)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlp = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() NoticeColor is invalid.");
            }
        } else if (string2.equals(bnpg)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlq = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() WarningColor is invalid.");
            }
        } else if (string2.equals(bnph)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlr = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() ErrorColor is invalid.");
            }
        } else if (string2.equals(bnpi)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnls = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() FatalColor is invalid.");
            }
        } else if (string2.equals(bnpj)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlt = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() BackgroundColor is invalid.");
            }
        } else if (string2.equals(bnpk)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlu = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() LineNumberColor is invalid.");
            }
        } else if (string2.equals(bnpl)) {
            Color color = this.bnv(string3);
            if (color != null) {
                mux2.bnlv = color;
            } else {
                System.out.println("SFLogViewPersistenceHandler: checkToken() TextPaneBackgroundColor is invalid.");
            }
        } else if (string2.equals(bnpm)) {
            int n2 = Integer.parseInt(string3);
            if (n2 < 0 || n2 > 6) {
                n2 = 0;
            }
            mux2.bnma = n2;
        } else if (string2.equals(bnpn)) {
            mux2.bnlw = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnpo)) {
            mux2.bnlx = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnpp)) {
            mux2.bnly = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnpq)) {
            mux2.bnlz = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnpr)) {
            mux2.bnmb = Long.parseLong(string3);
        } else if (string2.equals(bnps)) {
            mux2.bnmc = Integer.parseInt(string3);
        } else {
            System.out.println("SFLogViewPersistenceHandler: checkToken() Invalid name provided: '" + string2 + ". Token='" + string + "'");
        }
    }

    private void aaa(mwb mwb2, String string) {
        assert (mwb2 != null);
        assert (string != null);
        int n = string.indexOf(61);
        if (n <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkViewSessionToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n);
        String string3 = string.substring(n + 1, string.length());
        if (string2.equals(bnqd)) {
            mwb2.bnuk = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnqe)) {
            mwb2.bntk = Integer.parseInt(string3);
        } else if (string2.equals(bnqf)) {
            mwb2.bjno = string3;
        } else if (string2.equals(bnqg)) {
            mwb2.FileName = string3;
        } else if (string2.equals(bnqh)) {
            mwb2.bnul = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnqi)) {
            mwb2.bnug = Boolean.parseBoolean(string3);
        }
    }

    private void aaa(mwc mwc2, String string) {
        assert (mwc2 != null);
        assert (string != null);
        int n = string.indexOf(61);
        if (n <= 0) {
            System.out.println("SFLogViewPersistenceHandler: checkWindowInfoToken() Invalid token: '" + string + "'");
            return;
        }
        String string2 = string.substring(0, n);
        String string3 = string.substring(n + 1, string.length());
        if (string2.equals(bnql)) {
            mwc2.bnum = Boolean.parseBoolean(string3);
        } else if (string2.equals(bnqm)) {
            mwc2.bnun = Integer.parseInt(string3);
        } else if (string2.equals(bnqn)) {
            mwc2.bnuo = Integer.parseInt(string3);
        } else if (string2.equals(bnqo)) {
            mwc2.bmdx = Integer.parseInt(string3);
        } else if (string2.equals(bnqp)) {
            mwc2.bmdy = Integer.parseInt(string3);
        }
    }

    private String aaa(Color color) {
        return "[" + color.getRed() + "," + color.getGreen() + "," + color.getBlue() + "]";
    }

    private void bnu(String string) {
        assert (string != null);
        this.bnqx.append(string);
        this.bnqx.append("\n");
    }

    private void aaz(String string, boolean bl) {
        this.acj(string, "" + bl);
    }

    private void aaa(String string, Color color) {
        assert (color != null);
        this.acj(string, this.aaa(color));
    }

    private void abi(String string, int n) {
        this.acj(string, "" + n);
    }

    private void aab(String string, long l) {
        this.acj(string, "" + l);
    }

    private void acj(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        this.bnqx.append(string);
        this.bnqx.append("=");
        this.bnqx.append(string2);
        this.bnqx.append("\n");
    }

    private Color bnv(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, "[,]", false);
        if (stringTokenizer.countTokens() != 3) {
            return null;
        }
        String string2 = null;
        int[] nArray = new int[3];
        int n = 0;
        while (stringTokenizer.hasMoreTokens()) {
            string2 = stringTokenizer.nextToken();
            nArray[n] = new Integer(string2);
            ++n;
        }
        return new Color(nArray[0], nArray[1], nArray[2]);
    }
}

