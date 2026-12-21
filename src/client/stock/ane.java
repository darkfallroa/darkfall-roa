// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;

public class ane
extends amn {
    private String fin;
    private String fio;
    private boolean fip;
    private Map fiq;
    private aqh fir;
    private Map fis;
    private mbe fit;
    private mcj fiu;
    private mcw fiv;
    private mcv fiw;
    private mcx fix;
    private String fiy;
    private float MeditationPoints;
    private boolean fiz;
    private boolean fja;

    public ane() {
        super(SFPersistenceWorkerType.BUILD_STORABLES_FROM_SQL);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fir = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fir);
        super.cleanUp();
    }

    public void aaa(String string, Map map2, Map map3, boolean bl) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerBuildStorablesFromSQL", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.fin = string;
        this.fip = bl;
        this.fiq = map3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameID=");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(SFDarkfallConfig.abkx);
        for (String string2 : map2.keySet()) {
            stringBuilder.append(" AND ");
            stringBuilder.append(string2);
            stringBuilder.append("=");
            stringBuilder.append((String)map2.get(string2));
        }
        this.fio = stringBuilder.toString();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Error querying " + this.fin + ": " + this.fir.bmf());
            return;
        }
        noo noo2 = this.fir.bta();
        if (noo2.lrj() != 0) {
            this.adx("SQL Error " + noo2.lrj() + " building storables for " + this.fio);
            return;
        }
        if (noo2.sql() == null || noo2.sql().length == 0) {
            this.adx("No historic data for " + this.fio);
            return;
        }
        if (noo2.sql().length > 1) {
            this.adx("More than one row of data for " + this.fio);
            return;
        }
        this.fis = ner.rzt();
        for (int i = 0; i < noo2.sql()[0].sqn().length; ++i) {
            Object object = noo2.sql()[0].sqn()[i];
            noh noh2 = noo2.sqk()[i];
            Object object2 = null;
            if (!((noj)object).sqi()) {
                switch (((noj)object).getType()) {
                    case 5: {
                        object2 = "" + ((noi)object).lak();
                        break;
                    }
                    case 4: {
                        object2 = "" + ((nol)object).cod();
                        break;
                    }
                    case 0: 
                    case 1: {
                        object2 = "" + ((nom)object).getValue();
                        break;
                    }
                    case 2: 
                    case 3: {
                        object2 = "" + ((non)object).sqj();
                        break;
                    }
                    case 6: {
                        object2 = ((noq)object).exk();
                        break;
                    }
                    default: {
                        this.adx("Unhandled field type " + ((noj)object).getType());
                        return;
                    }
                }
            }
            this.fis.put(noh2.getName(), object2);
        }
        if (this.fiq != null) {
            for (Object object : this.fiq.keySet()) {
                this.fis.put(object, (String)this.fiq.get(object));
            }
        }
        this.fit = new mbe();
        if (!and.aab(this.fit, this.fis)) {
            this.adx("Could not fill in StorableCharacterData for " + this.fio);
            return;
        }
        this.fiv = new mcw();
        if (!and.aab(this.fiv, this.fis)) {
            this.adx("Could not fill in StorablePSO for " + this.fio);
            return;
        }
        this.fiu = new mcj();
        if (!and.aab(this.fiu, this.fis)) {
            this.adx("Could not fill in StorableSkillExtensions for " + this.fio);
            return;
        }
        this.fiw = new mcv();
        if (!and.aab(this.fiw, this.fis)) {
            this.adx("Could not fill in StorableTitles for " + this.fio);
            return;
        }
        this.fix = new mcx();
        if (!and.aaa(this.fix, this.fis)) {
            this.adx("Could not fill in StorableTasks for " + this.fio);
            return;
        }
        if (!this.aaf(this.fis)) {
            this.adx("Could not fill in Meditation info for " + this.fio);
            return;
        }
        if (this.fip) {
            if (this.fit.bjbf != null) {
                this.fit.bjbf.bjda = null;
            }
            if (this.fit.bjbg != null) {
                this.fit.bjbg.bjda = null;
            }
            if (this.fit.bjbe != null) {
                this.fit.bjbe.bjda = null;
            }
            this.fit.bjbh = 0;
        }
        this.adx(null);
    }

    private boolean aaf(Map map2) {
        int n;
        String string;
        this.fiy = (String)map2.remove("MeditationProgressList");
        if (this.fiy == null) {
            this.fiy = "";
        }
        if ((string = (String)map2.remove("MeditationPointsX100")) == null) {
            this.MeditationPoints = 0.0f;
        } else {
            try {
                this.MeditationPoints = (float)Integer.parseInt(string) / 100.0f;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPersistenceWorkerBuildStorablesFromSQL", "meditationFromSQL(): MeditationPointsX100 value '" + string + "' is not an integer");
                return false;
            }
        }
        string = (String)map2.remove("MeditationContinue");
        if (string == null) {
            this.fiz = false;
        } else {
            try {
                n = Integer.parseInt(string);
                this.fiz = n != 0;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPersistenceWorkerBuildStorablesFromSQL", "meditationFromSQL(): MeditationContinue value '" + string + "' is not an integer");
                return false;
            }
        }
        string = (String)map2.remove("MeditationEnabled");
        if (string == null) {
            this.fja = false;
        } else {
            try {
                n = Integer.parseInt(string);
                this.fja = n != 0;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPersistenceWorkerBuildStorablesFromSQL", "meditationFromSQL(): MeditationEnabled value '" + string + "' is not an integer");
                return false;
            }
        }
        return true;
    }

    @Override
    protected void bmk() {
        this.fis = null;
        this.fit = null;
        this.fiv = null;
        this.fiu = null;
        this.fiw = null;
    }

    @Override
    protected void bmj() {
        this.fir.aaa(false, false, "SELECT * FROM " + this.fin + " WHERE " + this.fio);
        this.aaa(this.fir);
    }

    public Map bmo() {
        return this.fis;
    }

    public mbe bmp() {
        return this.fit;
    }

    public mcj bmq() {
        return this.fiu;
    }

    public mcw bmr() {
        return this.fiv;
    }

    public mcv bms() {
        return this.fiw;
    }

    public mcx bmt() {
        return this.fix;
    }

    public final String bmu() {
        return this.fiy;
    }

    public final float bmv() {
        return this.MeditationPoints;
    }

    public final boolean bmw() {
        return this.fiz;
    }

    public final boolean bmx() {
        return this.fja;
    }
}

