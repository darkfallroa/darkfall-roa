// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class hhr
extends liu {
    private String cPo;
    private String hYD;
    private boolean hYE;
    private Map hYF;
    private kqx elj;
    private Map hYG;
    private gf ewk;
    private iyj ewl;
    private kro ewm;
    private jgq ewn;
    private String lFP;
    private float lFQ;
    private boolean lFR;
    private boolean lFS;

    public hhr() {
        super(SFPersistenceWorkerType.BUILD_STORABLES_FROM_SQL);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.elj = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.elj);
        super.cleanUp();
    }

    public void a(String string, Map map2, Map map3, boolean bl2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerBuildStorablesFromSQL", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.cPo = string;
        this.hYE = bl2;
        this.hYF = map3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameID=");
        stringBuilder.append(hip.bba);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(hip.bbb);
        for (String string2 : map2.keySet()) {
            stringBuilder.append(" AND ");
            stringBuilder.append(string2);
            stringBuilder.append("=");
            stringBuilder.append((String)map2.get(string2));
        }
        this.hYD = stringBuilder.toString();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Error querying " + this.cPo + ": " + this.elj.bTD());
            return;
        }
        hsy hsy2 = this.elj.ceJ();
        if (hsy2.getErrorCode() != 0) {
            this.pI("SQL Error " + hsy2.getErrorCode() + " building storables for " + this.hYD);
            return;
        }
        if (hsy2.bxb() == null || hsy2.bxb().length == 0) {
            this.pI("No historic data for " + this.hYD);
            return;
        }
        if (hsy2.bxb().length > 1) {
            this.pI("More than one row of data for " + this.hYD);
            return;
        }
        this.hYG = kvs.cgJ();
        for (int i2 = 0; i2 < hsy2.bxb()[0].bqM().length; ++i2) {
            Object object = hsy2.bxb()[0].bqM()[i2];
            lps lps2 = hsy2.bxa()[i2];
            String string = null;
            if (!((czn)object).amF()) {
                switch (((czn)object).getType()) {
                    case 5: {
                        string = "" + ((csw)object).getValue();
                        break;
                    }
                    case 4: {
                        string = "" + ((edj)object).getValue();
                        break;
                    }
                    case 0: 
                    case 1: {
                        string = "" + ((cwa)object).getValue();
                        break;
                    }
                    case 2: 
                    case 3: {
                        string = "" + ((kmb)object).getValue();
                        break;
                    }
                    case 6: {
                        string = ((bak)object).getValue();
                        break;
                    }
                    default: {
                        this.pI("Unhandled field type " + ((czn)object).getType());
                        return;
                    }
                }
            }
            this.hYG.put(lps2.getName(), string);
        }
        if (this.hYF != null) {
            for (Object object : this.hYF.keySet()) {
                this.hYG.put(object, this.hYF.get(object));
            }
        }
        this.ewk = new gf();
        if (!kda.b(this.ewk, this.hYG)) {
            this.pI("Could not fill in StorableCharacterData for " + this.hYD);
            return;
        }
        this.ewm = new kro();
        if (!kda.b(this.ewm, this.hYG)) {
            this.pI("Could not fill in StorablePSO for " + this.hYD);
            return;
        }
        this.ewl = new iyj();
        if (!kda.b(this.ewl, this.hYG)) {
            this.pI("Could not fill in StorableSkillExtensions for " + this.hYD);
            return;
        }
        this.ewn = new jgq();
        if (!kda.b(this.ewn, this.hYG)) {
            this.pI("Could not fill in StorableTitles for " + this.hYD);
            return;
        }
        if (!this.B(this.hYG)) {
            this.pI("Could not fill in Meditation info for " + this.hYD);
            return;
        }
        if (this.hYE) {
            if (this.ewk.kB != null) {
                this.ewk.kB.lAa = null;
            }
            if (this.ewk.kA != null) {
                this.ewk.kA.lAa = null;
            }
            this.ewk.kC = 0;
        }
        this.pI(null);
    }

    private boolean B(Map map2) {
        int n2;
        String string;
        this.lFP = (String)map2.remove("MeditationProgressList");
        if (this.lFP == null) {
            this.lFP = "";
        }
        if ((string = (String)map2.remove("MeditationPointsX100")) == null) {
            this.lFQ = 0.0f;
        } else {
            try {
                this.lFQ = (float)Integer.parseInt(string) / 100.0f;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPersistenceWorkerBuildStorablesFromSQL", "meditationFromSQL(): MeditationPointsX100 value '" + string + "' is not an integer");
                return false;
            }
        }
        string = (String)map2.remove("MeditationContinue");
        if (string == null) {
            this.lFR = false;
        } else {
            try {
                n2 = Integer.parseInt(string);
                this.lFR = n2 != 0;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPersistenceWorkerBuildStorablesFromSQL", "meditationFromSQL(): MeditationContinue value '" + string + "' is not an integer");
                return false;
            }
        }
        string = (String)map2.remove("MeditationEnabled");
        if (string == null) {
            this.lFS = false;
        } else {
            try {
                n2 = Integer.parseInt(string);
                this.lFS = n2 != 0;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPersistenceWorkerBuildStorablesFromSQL", "meditationFromSQL(): MeditationEnabled value '" + string + "' is not an integer");
                return false;
            }
        }
        return true;
    }

    @Override
    protected void x() {
        this.hYG = null;
        this.ewk = null;
        this.ewm = null;
        this.ewl = null;
        this.ewn = null;
    }

    @Override
    protected void y() {
        this.elj.a(false, false, "SELECT * FROM " + this.cPo + " WHERE " + this.hYD);
        this.d(this.elj);
    }

    public Map bpY() {
        return this.hYG;
    }

    public gf bjE() {
        return this.ewk;
    }

    public iyj bjF() {
        return this.ewl;
    }

    public kro bpZ() {
        return this.ewm;
    }

    public jgq bqa() {
        return this.ewn;
    }

    public final String cvP() {
        return this.lFP;
    }

    public final float cvQ() {
        return this.lFQ;
    }

    public final boolean cvR() {
        return this.lFR;
    }

    public final boolean cvS() {
        return this.lFS;
    }
}

