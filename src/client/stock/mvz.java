// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.text.BadLocationException;
import spenefett.tools.logviewer.SFLogViewFilter;
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogfileViewSession;

public abstract class mvz {
    protected mvq bnoo = null;
    protected mvy bnuc = null;
    private muw bnud = null;
    private StringBuilder bnqx = new StringBuilder();
    private int bnlc = 1;
    protected boolean bnue = false;
    private mvz bnuf = null;
    private boolean bnug = false;

    public mvz(mvq mvq2) {
        this.bnoo = mvq2;
        this.ack();
    }

    public final mvq rtn() {
        return this.bnoo;
    }

    public final mvy rto() {
        return this.bnuc;
    }

    public final int rtp() {
        return this.bnlc;
    }

    public final boolean rtq() {
        return this.bnug;
    }

    public final void bom(boolean bl) {
        this.bnug = bl;
    }

    public final int rtr() {
        return this.bnoo.rry().bnma;
    }

    public abstract String mth();

    public final boolean rts() {
        return this.bnoo.rry().bnlw;
    }

    public final boolean rtt() {
        return this.bnoo.rry().bnlz;
    }

    public final boolean rtu() {
        return this.bnoo.rry().bnlx;
    }

    public final boolean rtv() {
        return this.bnoo.rry().bnly;
    }

    private void ack() {
        this.bnuc = new mvy(this);
        this.bnud = new muw();
    }

    protected final void acl(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        BufferedWriter bufferedWriter = null;
        try {
            lqo lqo2 = new lqo(string);
            bufferedWriter = new BufferedWriter(new FileWriter(lqo2));
            bufferedWriter.write(string2);
            bufferedWriter.close();
        }
        catch (Exception exception) {
            System.out.println("SFViewSession: saveContent() Exception caught: " + String.valueOf(exception));
            exception.printStackTrace();
            try {
                if (bufferedWriter != null) {
                    bufferedWriter.close();
                }
            }
            catch (Exception exception2) {
                exception2.printStackTrace();
            }
        }
    }

    public final void log(int n, String string, String string2) {
        this.aab("", "", n, string, string2 + "\n");
    }

    public final void aaa(String string, String string2, int n, String string3, String string4) {
        if (this.aaa(this.bnoo.rry().bnme, string, n, string3, string4)) {
            return;
        }
        this.aab(string, string2, n, string3, string4);
    }

    public final void rtw() {
        this.bnud.clear();
        this.bnuc.rtk();
        this.bnlc = 1;
        if (this.bnuf != null) {
            this.bnuf.rtw();
        }
    }

    protected final boolean aaa(SFLogViewFilter[] sFLogViewFilterArray, String string, int n, String string2, String string3) {
        assert (sFLogViewFilterArray != null);
        block5: for (int i = 0; i < sFLogViewFilterArray.length; ++i) {
            if (!sFLogViewFilterArray[i].isEnabled()) continue;
            switch (sFLogViewFilterArray[i].rre()) {
                case FILTER_FACILITY: {
                    if (!this.aaa(sFLogViewFilterArray[i].rrf(), string2, sFLogViewFilterArray[i].rrh()) || sFLogViewFilterArray[i].rrg() <= n) continue block5;
                    return true;
                }
                case FILTER_OUTSTRING: {
                    if (!this.aaa(sFLogViewFilterArray[i].rrf(), string3, sFLogViewFilterArray[i].rrh()) || sFLogViewFilterArray[i].rrg() <= n) continue block5;
                    return true;
                }
                case FILTER_TIME: {
                    nhv.aav(5, "SFLogfileViewSession", "filterLogItem() TimeFilter not implemented.");
                    return false;
                }
                default: {
                    nhv.aav(5, "SFLogfileViewSession", "filterLogItem() Invalid FilterType provided: '" + sFLogViewFilterArray[i].rre().name() + "'");
                    return false;
                }
            }
        }
        return false;
    }

    protected final String boa(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        StringTokenizer stringTokenizer = new StringTokenizer(string, "\n", false);
        while (stringTokenizer.hasMoreTokens()) {
            String string2 = stringTokenizer.nextToken();
            int[] nArray = this.bob(string2);
            if (nArray == null) {
                stringBuilder.append(string2);
                stringBuilder.append("\n");
                continue;
            }
            String string3 = string2.substring(0, nArray[0]).trim();
            String string4 = string2.substring(nArray[1]);
            int n = string4.indexOf(": ");
            String string5 = string4.substring(0, n);
            string4 = string4.substring(n + 1);
            if (!string3.startsWith("[")) {
                stringBuilder.append("[");
            }
            stringBuilder.append(string3.trim());
            if (!string3.endsWith("]")) {
                stringBuilder.append("]");
            }
            stringBuilder.append(" (");
            stringBuilder.append(nhv.btjb[nArray[2]]);
            stringBuilder.append(") [");
            stringBuilder.append(string5.trim());
            stringBuilder.append("] ");
            stringBuilder.append(string4.trim());
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    protected final void rtx() {
        try {
            List list = this.bnud.rrd();
            for (int i = 0; i < list.size(); ++i) {
                this.bnuc.aab((muv)list.get(i));
            }
            this.bnuc.rtl();
            this.bnue = false;
        }
        catch (BadLocationException badLocationException) {
            System.out.println("SFViewSession: flushLogViewCache() Exception caught: " + String.valueOf(badLocationException));
            badLocationException.printStackTrace();
        }
        if (this.bnuf != null) {
            this.bnuf.rtx();
        }
    }

    private void aaa(muv muv2, boolean bl) {
        this.bnud.aaa(muv2);
        this.bnue = true;
    }

    private boolean aaa(SFLogViewFilter$CheckTypes sFLogViewFilter$CheckTypes, String string, String string2) {
        switch (sFLogViewFilter$CheckTypes) {
            case CONTAINS: {
                return string.contains(string2);
            }
            case STARTS_WITH: {
                return string.startsWith(string2);
            }
        }
        nhv.aav(5, "SFLogfileViewSession", "checkText() Invalid CheckType provided: '" + sFLogViewFilter$CheckTypes.name() + "'");
        return false;
    }

    private int[] bob(String string) {
        assert (string != null);
        int n = (string = string.toLowerCase()).indexOf("(debug)");
        if (n >= 0) {
            return new int[]{n, n + 7, 0};
        }
        n = string.indexOf("(verbose)");
        if (n >= 0) {
            return new int[]{n, n + 9, 1};
        }
        n = string.indexOf("(info)");
        if (n >= 0) {
            return new int[]{n, n + 6, 2};
        }
        n = string.indexOf("(notice)");
        if (n >= 0) {
            return new int[]{n, n + 8, 3};
        }
        n = string.indexOf("(warning)");
        if (n >= 0) {
            return new int[]{n, n + 9, 4};
        }
        n = string.indexOf("(error)");
        if (n >= 0) {
            return new int[]{n, n + 7, 5};
        }
        n = string.indexOf("(fatal)");
        if (n >= 0) {
            return new int[]{n, n + 7, 6};
        }
        this.log(5, "SFLogfileViewSession", "getLogLevelNameIndexes() Line does not contain loglevel: '" + string + "'");
        return null;
    }

    private void aab(String string, String string2, int n, String string3, String string4) {
        this.bnqx.append(string3);
        this.bnqx.append(": ");
        this.bnqx.append(string4);
        muv muv2 = new muv(this.bnlc, string, string2, (byte)n, this.bnqx.toString());
        this.aaa(muv2, true);
        ++this.bnlc;
        this.bnqx.delete(0, this.bnqx.length());
        if (this.bnuf != null) {
            this.bnuf.aab(string, string2, n, string3, string4);
        }
    }

    public void rty() {
        if (this.bnuf != null) {
            this.log(5, "SFViewSession", "removeLinkedViewSession() A linked viewsession already exists.");
            return;
        }
        this.bnuf = this.rsx();
        if (this.bnuf instanceof mvu) {
            this.rtx();
        }
        this.bnuf.bnlc = this.bnlc;
        if (this instanceof SFLogfileViewSession) {
            ((SFLogfileViewSession)this).rsv();
        }
    }

    public final mvz rtz() {
        return this.bnuf;
    }

    public void rua() {
        if (this.bnuf == null) {
            this.log(5, "SFViewSession", "removeLinkedViewSession() LinkedViewSession is null.");
            return;
        }
        this.bnuf = null;
    }

    protected abstract mvz rsx();
}

