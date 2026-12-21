// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class aqc
extends amu {
    private static final int fvv = 0;
    private static final int fvw = 1;
    private static final int fvx = 2;
    private static final int fvy = 3;
    private static final int fvz = 4;
    private static final int fwa = 5;
    private static final int fwb = 6;
    private static final int fwc = 7;
    private static final int fwd = 8;
    private float dzm = 0.0f;
    private boolean dzn = false;
    private boolean dzo = false;
    private boolean dzp = false;
    private Map dzq = ner.dwc(SFGamelogicInfo.seo().size());
    private long drt = 0L;
    private int dfe = -1;
    private String aai = null;
    private int dru = 0;
    private long drg = 0L;
    private long drv = 0L;
    private long drw = 0L;

    public aqc() {
        super(SFPersistenceWorkerType.LOAD_PLAYER_DB_PERSISTENCE);
    }

    public void aae(String string, int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadPlayerDBPersistence", "setCharacterID: Can't set while working");
            assert (false);
            return;
        }
        this.aai = string;
        this.dfe = n;
    }

    @Override
    protected void bmk() {
        this.dzm = 0.0f;
        this.dzn = false;
        this.dzo = false;
        this.dzp = false;
        this.drt = 0L;
        this.dzq.clear();
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("CharacterID is invalid");
            return;
        }
        String string = "Call loadPlayerDBPersistence(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.dfe + ")";
        this.aaa(string, null, false);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected void aaa(amw var1_1, noo var2_2) {
        if (var2_2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.aai);
            var3_3 = "NULL Result for character " + this.dfe;
            this.adx(var3_3);
            if (!aqc.fwe) {
                throw new AssertionError();
            }
            return;
        }
        if (var2_2.lrj() != 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.aai);
            var3_4 = "Error code " + var2_2.lrj() + " for character " + this.dfe;
            this.adx(var3_4);
            if (!aqc.fwe) {
                throw new AssertionError();
            }
            return;
        }
        var3_5 = var2_2.sql();
        if (var3_5 == null || var3_5.length != 1 || var3_5[0] == null) {
            this.dzp = true;
            this.adx(null);
            return;
        }
        var4_6 = var3_5[0].sqn();
        if (var4_6 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Fields are null, Meditation will be disabled for player : " + this.aai);
            var5_7 = "NULL Fields for character " + this.dfe;
            this.adx(var5_7);
            if (!aqc.fwe) {
                throw new AssertionError();
            }
            return;
        }
lbl28:
        // 7 sources

        block13: for (var5_8 = 0; var5_8 < var4_6.length; ++var5_8) {
            try {
                switch (var5_8) {
                    case 0: {
                        if (var4_6[var5_8].sqi()) break;
                        this.dzm = Float.valueOf(var4_6[var5_8].toString()).floatValue();
                        break;
                    }
                    case 1: {
                        if (var4_6[var5_8].sqi()) break;
                        var6_9 = var4_6[var5_8].toString();
                        if (var6_9.length() > 0) {
                            var7_11 = new StringTokenizer(var6_9, "|");
                            while (var7_11.hasMoreTokens()) {
                                var8_12 = var7_11.nextToken();
                                var9_13 = var8_12.split(":");
                                if (var9_13.length != 3 || var9_13[0] == null || var9_13[1] == null || var9_13[2] == null) continue;
                                var10_14 = var9_13[0];
                                var11_15 = (SFMeditationInfo)SFGamelogicInfo.seo().get(var10_14);
                                if (var11_15 == null) {
                                    if (!aqc.fwe) {
                                        throw new AssertionError();
                                    }
                                    continue;
                                }
                                var12_16 = Float.valueOf(var9_13[1]);
                                var13_17 = var9_13[2].equals("1");
                                this.dzq.put(var10_14, new nhz(var12_16, var13_17));
                            }
                            continue block13;
                        }
                        ** GOTO lbl28
                    }
                    case 2: {
                        if (var4_6[var5_8].sqi()) break;
                        this.dzo = var4_6[var5_8].toString().equals("1");
                        break;
                    }
                    case 3: {
                        if (var4_6[var5_8].sqi()) break;
                        this.dzn = var4_6[var5_8].toString().equals("1");
                        break;
                    }
                    case 4: {
                        if (var4_6[var5_8].sqi()) {
                            if (!aqc.fwe) {
                                throw new AssertionError();
                            }
                            continue block13;
                        }
                        this.drt = Long.valueOf(var4_6[var5_8].toString());
                        break;
                    }
                    case 5: {
                        if (var4_6[var5_8].sqi()) break;
                        this.dru = Integer.valueOf(var4_6[var5_8].toString());
                        break;
                    }
                    case 6: {
                        if (var4_6[var5_8].sqi()) break;
                        this.drg = Long.valueOf(var4_6[var5_8].toString());
                        break;
                    }
                    case 7: {
                        if (var4_6[var5_8].sqi()) break;
                        this.drv = Long.valueOf(var4_6[var5_8].toString());
                        break;
                    }
                    case 8: {
                        if (var4_6[var5_8].sqi()) break;
                        this.drw = Long.valueOf(var4_6[var5_8].toString());
                    }
                }
                continue;
            }
            catch (NumberFormatException var6_10) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage() NumberFormatException For Field : " + String.valueOf(var4_6[var5_8]));
            }
        }
        this.dzp = true;
        this.adx(null);
    }

    public final float bsn() {
        return this.dzm;
    }

    public final boolean bso() {
        return this.dzn;
    }

    public final boolean bsp() {
        return this.dzo;
    }

    public final boolean bsq() {
        return this.dzp;
    }

    public final Map bsr() {
        return this.dzq;
    }

    public final long bss() {
        return this.drt;
    }

    public final int bst() {
        return this.dru;
    }

    public final long bsu() {
        return this.drg;
    }

    public final long bsv() {
        return this.drv;
    }

    public final long bsw() {
        return this.drw;
    }
}

