// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.text.BadLocationException;
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;

public abstract class iae {
    protected gmu cJg = null;
    protected dyx iHQ = null;
    private ht iHR = null;
    private StringBuilder ecs = new StringBuilder();
    private int csD = 1;
    protected boolean iHS = false;
    private iae iHT = null;
    private boolean cOA = false;

    public iae(gmu gmu2) {
        this.cJg = gmu2;
        this.init();
    }

    public final gmu bAg() {
        return this.cJg;
    }

    public final dyx bAh() {
        return this.iHQ;
    }

    public final int getLineNumber() {
        return this.csD;
    }

    public final boolean bAi() {
        return this.cOA;
    }

    public final void lK(boolean bl2) {
        this.cOA = bl2;
    }

    public final int Mj() {
        return this.cJg.bfV().iAC;
    }

    public abstract String zL();

    public final boolean bAj() {
        return this.cJg.bfV().iAy;
    }

    public final boolean bAk() {
        return this.cJg.bfV().iAB;
    }

    public final boolean bAl() {
        return this.cJg.bfV().iAz;
    }

    public final boolean bAm() {
        return this.cJg.bfV().iAA;
    }

    private void init() {
        this.iHQ = new dyx(this);
        this.iHR = new ht();
    }

    protected final void T(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        BufferedWriter bufferedWriter = null;
        try {
            jtz jtz2 = new jtz(string);
            bufferedWriter = new BufferedWriter(new FileWriter(jtz2));
            bufferedWriter.write(string2);
            bufferedWriter.close();
        }
        catch (Exception exception) {
            System.out.println("SFViewSession: saveContent() Exception caught: " + exception);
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

    public final void log(int n2, String string, String string2) {
        this.b("", "", n2, string, string2 + "\n");
    }

    public final void a(String string, String string2, int n2, String string3, String string4) {
        if (this.a(this.cJg.bfV().iAG, string, n2, string3, string4)) {
            return;
        }
        this.b(string, string2, n2, string3, string4);
    }

    public final void bAn() {
        this.iHR.clear();
        this.iHQ.axK();
        this.csD = 1;
        if (this.iHT != null) {
            this.iHT.bAn();
        }
    }

    protected final boolean a(eoe[] eoeArray, String string, int n2, String string2, String string3) {
        assert (eoeArray != null);
        block5: for (int i2 = 0; i2 < eoeArray.length; ++i2) {
            if (!eoeArray[i2].isEnabled()) continue;
            switch (eoeArray[i2].aFg()) {
                case FILTER_FACILITY: {
                    if (!this.a(eoeArray[i2].aFh(), string2, eoeArray[i2].getExpression()) || eoeArray[i2].aFi() <= n2) continue block5;
                    return true;
                }
                case FILTER_OUTSTRING: {
                    if (!this.a(eoeArray[i2].aFh(), string3, eoeArray[i2].getExpression()) || eoeArray[i2].aFi() <= n2) continue block5;
                    return true;
                }
                case FILTER_TIME: {
                    dkh.c(5, "SFLogfileViewSession", "filterLogItem() TimeFilter not implemented.");
                    return false;
                }
                default: {
                    dkh.c(5, "SFLogfileViewSession", "filterLogItem() Invalid FilterType provided: '" + eoeArray[i2].aFg().name() + "'");
                    return false;
                }
            }
        }
        return false;
    }

    protected final String nk(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        StringTokenizer stringTokenizer = new StringTokenizer(string, "\n", false);
        while (stringTokenizer.hasMoreTokens()) {
            String string2 = stringTokenizer.nextToken();
            int[] nArray = this.nl(string2);
            if (nArray == null) {
                stringBuilder.append(string2);
                stringBuilder.append("\n");
                continue;
            }
            String string3 = string2.substring(0, nArray[0]).trim();
            String string4 = string2.substring(nArray[1]);
            int n2 = string4.indexOf(": ");
            String string5 = string4.substring(0, n2);
            string4 = string4.substring(n2 + 1);
            if (!string3.startsWith("[")) {
                stringBuilder.append("[");
            }
            stringBuilder.append(string3.trim());
            if (!string3.endsWith("]")) {
                stringBuilder.append("]");
            }
            stringBuilder.append(" (");
            stringBuilder.append(dkh.etx[nArray[2]]);
            stringBuilder.append(") [");
            stringBuilder.append(string5.trim());
            stringBuilder.append("] ");
            stringBuilder.append(string4.trim());
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    protected final void bAo() {
        try {
            List list = this.iHR.fw();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                this.iHQ.b((bhp)list.get(i2));
            }
            this.iHQ.axL();
            this.iHS = false;
        }
        catch (BadLocationException badLocationException) {
            System.out.println("SFViewSession: flushLogViewCache() Exception caught: " + badLocationException);
            badLocationException.printStackTrace();
        }
        if (this.iHT != null) {
            this.iHT.bAo();
        }
    }

    private void a(bhp bhp2, boolean bl2) {
        this.iHR.a(bhp2);
        this.iHS = true;
    }

    private boolean a(SFLogViewFilter$CheckTypes sFLogViewFilter$CheckTypes, String string, String string2) {
        switch (sFLogViewFilter$CheckTypes) {
            case CONTAINS: {
                return string.contains(string2);
            }
            case STARTS_WITH: {
                return string.startsWith(string2);
            }
        }
        dkh.c(5, "SFLogfileViewSession", "checkText() Invalid CheckType provided: '" + sFLogViewFilter$CheckTypes.name() + "'");
        return false;
    }

    private int[] nl(String string) {
        assert (string != null);
        int n2 = (string = string.toLowerCase()).indexOf("(debug)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 7, 0};
        }
        n2 = string.indexOf("(verbose)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 9, 1};
        }
        n2 = string.indexOf("(info)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 6, 2};
        }
        n2 = string.indexOf("(notice)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 8, 3};
        }
        n2 = string.indexOf("(warning)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 9, 4};
        }
        n2 = string.indexOf("(error)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 7, 5};
        }
        n2 = string.indexOf("(fatal)");
        if (n2 >= 0) {
            return new int[]{n2, n2 + 7, 6};
        }
        this.log(5, "SFLogfileViewSession", "getLogLevelNameIndexes() Line does not contain loglevel: '" + string + "'");
        return null;
    }

    private void b(String string, String string2, int n2, String string3, String string4) {
        this.ecs.append(string3);
        this.ecs.append(": ");
        this.ecs.append(string4);
        bhp bhp2 = new bhp(this.csD, string, string2, (byte)n2, this.ecs.toString());
        this.a(bhp2, true);
        ++this.csD;
        this.ecs.delete(0, this.ecs.length());
        if (this.iHT != null) {
            this.iHT.b(string, string2, n2, string3, string4);
        }
    }

    public void bAp() {
        if (this.iHT != null) {
            this.log(5, "SFViewSession", "removeLinkedViewSession() A linked viewsession already exists.");
            return;
        }
        this.iHT = this.Yj();
        if (this.iHT instanceof fzq) {
            this.bAo();
        }
        this.iHT.csD = this.csD;
        if (this instanceof bwn) {
            ((bwn)this).Yh();
        }
    }

    public final iae bAq() {
        return this.iHT;
    }

    public void bAr() {
        if (this.iHT == null) {
            this.log(5, "SFViewSession", "removeLinkedViewSession() LinkedViewSession is null.");
            return;
        }
        this.iHT = null;
    }

    protected abstract iae Yj();
}

