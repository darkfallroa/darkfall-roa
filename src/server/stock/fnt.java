// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class fnt
extends etv {
    private static final int fIT = 0;
    private static final int gHu = 1;
    private static final int gHv = 2;
    private static final int CONTINUE = 3;
    private static final int gHw = 4;
    private float fJf = 0.0f;
    private boolean iRr = false;
    private boolean iRs = false;
    private boolean fJd = false;
    private Map kwY = kvs.Im(hsj.cwo().size());
    private long lFT = 0L;
    private int M = -1;
    private String rH = null;

    public fnt() {
        super(SFPersistenceWorkerType.LOAD_PLAYER_DB_PERSISTENCE);
    }

    public void J(String string, int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadPlayerDBPersistence", "setCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.rH = string;
        this.M = n2;
    }

    @Override
    protected void x() {
        this.fJf = 0.0f;
        this.iRr = false;
        this.iRs = false;
        this.fJd = false;
        this.lFT = 0L;
        this.kwY.clear();
    }

    @Override
    protected void y() {
        if (this.M <= 0) {
            this.pI("CharacterID is invalid");
            return;
        }
        String string = "Call loadPlayerDBPersistence(" + hip.bba + ", " + hip.bbb + ", " + this.M + ")";
        this.a(string, null, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.rH);
            String string = "NULL Result for character " + this.M;
            this.pI(string);
            assert (false);
            return;
        }
        if (hsy2.getErrorCode() != 0) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.rH);
            String string = "Error code " + hsy2.getErrorCode() + " for character " + this.M;
            this.pI(string);
            assert (false);
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length != 1 || hiuArray[0] == null) {
            this.fJd = true;
            this.pI(null);
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Fields are null, Meditation will be disabled for player : " + this.rH);
            String string = "NULL Fields for character " + this.M;
            this.pI(string);
            assert (false);
            return;
        }
        int n2 = 0;
        while (true) {
            if (n2 >= cznArray.length) {
                this.fJd = true;
                this.pI(null);
                return;
            }
            try {
                switch (n2) {
                    case 0: {
                        if (!cznArray[n2].amF()) {
                            this.fJf = Float.valueOf(cznArray[n2].toString()).floatValue();
                        }
                        break;
                    }
                    case 1: {
                        if (!cznArray[n2].amF()) {
                            String string = cznArray[n2].toString();
                            if (string.length() <= 0) break;
                            StringTokenizer stringTokenizer = new StringTokenizer(string, "|");
                            while (stringTokenizer.hasMoreTokens()) {
                                String string2 = stringTokenizer.nextToken();
                                String[] stringArray = string2.split(":");
                                if (stringArray.length != 3 || stringArray[0] == null || stringArray[1] == null || stringArray[2] == null) continue;
                                String string3 = stringArray[0];
                                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)hsj.cwo().get(string3);
                                if (sFMeditationInfo == null) {
                                    assert (false);
                                    continue;
                                }
                                Float f2 = Float.valueOf(stringArray[1]);
                                Boolean bl2 = stringArray[2].equals("1");
                                this.kwY.put(string3, new gms(f2, bl2));
                            }
                        }
                        break;
                    }
                    case 2: {
                        if (!cznArray[n2].amF()) {
                            this.iRs = cznArray[n2].toString().equals("1");
                        }
                        break;
                    }
                    case 3: {
                        if (!cznArray[n2].amF()) {
                            this.iRr = cznArray[n2].toString().equals("1");
                        }
                        break;
                    }
                    case 4: {
                        if (cznArray[n2].amF()) {
                            assert (false);
                            break;
                        }
                        this.lFT = Long.valueOf(cznArray[n2].toString());
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage() NumberFormatException For Field : " + cznArray[n2]);
            }
            ++n2;
        }
    }

    public final float cvJ() {
        return this.fJf;
    }

    public final boolean cqf() {
        return this.iRr;
    }

    public final boolean cvT() {
        return this.iRs;
    }

    public final boolean cvY() {
        return this.fJd;
    }

    public final Map cvZ() {
        return this.kwY;
    }

    public final long cwa() {
        return this.lFT;
    }
}

