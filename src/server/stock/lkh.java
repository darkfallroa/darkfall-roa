// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler$LocationTransition;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lkh {
    public static final int lLv = 1;
    public static final int lLw = 2;
    public static final int lLy = 3;
    public static final int lLz = 4;
    public static final int lLA = 5;
    public static final int lLG = 6;
    public static final int lLH = 7;
    public static final int lLI = 8;
    public static final int lLJ = 9;
    public static final int lLK = 10;
    public static final int lLL = 11;
    public static final int lLM = 12;
    private static double lLN = 10.0;
    private static double lLO = 120.0;
    private static double lLP = 120.0;
    private static double lLQ = 7.0;
    private static double lLR = 5.0;
    private static double lLS = 20.0;
    private static float lLT = -0.001f;
    private static boolean lLU = true;
    private int jV = 0;
    private final jis gT;
    private double lLV = 0.0;
    private double lLW = 0.0;
    private double lLX = 0.0;
    private int kS = 10;
    private boolean lLY = false;
    private boolean lLZ = false;
    private boolean lMa = false;
    private int lMb = 0;
    private SFGUID lKC = null;
    private final List lMc;
    private boolean lMd = true;
    private boolean lMe = false;
    private final mcv lMf;
    private final mcv lMg;
    private final Map lMh;
    private final Map lMi;
    private final Map lMj;
    private final Map lMk;

    public lkh(jis jis2) {
        this.gT = jis2;
        this.lMf = new mcv(this, null);
        this.lMg = new mcv(this, null);
        this.lMc = kvs.cgD();
        this.lMh = kvs.cgz();
        this.lMi = kvs.cgz();
        this.lMj = kvs.cgz();
        this.lMk = kvs.cgz();
    }

    public int getAlignment() {
        return this.kS;
    }

    private boolean cmO() {
        return this.kS < 0;
    }

    private boolean cmP() {
        return !this.cmO();
    }

    public boolean bRk() {
        return this.lLY;
    }

    public boolean cwK() {
        return this.lLZ;
    }

    @Deprecated
    public void cmL() {
    }

    @Deprecated
    public void cmM() {
    }

    public void a(double d2, float f2, int n2, SFGUID sFGUID) {
        assert (d2 > 0.0);
        assert (f2 < 0.0f);
        if (sFGUID == null) {
            assert (false);
            return;
        }
        if (this.cmO()) {
            return;
        }
        if (this.lMb == n2 && sFGUID.equals(this.lKC)) {
            return;
        }
        this.lMb = n2;
        this.lKC = sFGUID;
        this.lMc.add(new mcx(this, f2, d2));
        if (this.lMc.isEmpty()) {
            return;
        }
        double d3 = this.gT.getMessageDelegator().yx().TotalTime - lLQ;
        float f3 = 0.0f;
        for (mcx mcx2 : this.lMc) {
            if (!(mcx.a(mcx2) >= d3)) continue;
            f3 += mcx.b(mcx2);
        }
        if (f3 < lLT) {
            this.oW(true);
        }
    }

    public void cwM() {
        this.lMg.etZ = true;
        if (this.lLX <= 0.0) {
            this.cwV();
        }
    }

    public void cwN() {
        this.lMg.etZ = false;
        if (this.lLX <= 0.0) {
            this.cwV();
        }
    }

    public void qd(boolean bl2) {
        this.lMg.exK = true;
        this.lMg.etY = bl2;
        this.cwV();
    }

    public void cwP() {
        this.lMg.exK = false;
        if (!this.lMd && !this.lMe) {
            this.cwV();
        }
    }

    public void cwQ() {
        this.lMf.a(this.lMg);
        this.lMd = true;
    }

    public void cwR() {
        this.lMd = false;
        this.lMg.lmC = true;
        if (this.lLX <= 0.0) {
            this.lLX = lLR;
        }
    }

    public void cwS() {
        this.lMf.a(this.lMg);
        this.lMe = true;
    }

    public void cwT() {
        this.lMe = false;
        this.lMg.lmB = true;
        if (this.lLX <= 0.0) {
            this.lLX = lLR;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.lMd || this.lMe) {
            return;
        }
        if (this.lLX > 0.0) {
            this.lLX -= sFGameTime.FrameTime;
            if (this.lLX <= 0.0) {
                this.cwV();
            }
        }
        if (this.lLW > 0.0) {
            this.lLW -= sFGameTime.FrameTime;
            if (this.lLW <= 0.0) {
                this.qe(true);
            }
        }
        if (this.lLY && !this.lLZ) {
            this.lLV -= sFGameTime.FrameTime;
            this.cwU();
        }
        if (!this.lMc.isEmpty()) {
            Iterator iterator = this.lMc.iterator();
            while (iterator.hasNext()) {
                if (!(mcx.a((mcx)iterator.next()) + lLQ < sFGameTime.TotalTime)) continue;
                iterator.remove();
            }
        }
    }

    public void Lp(int n2) {
        if (n2 > 10) {
            dkh.c(5, this.getClass().getSimpleName(), "setInitialAlignment() : Alignment for '" + this.gT.kQ() + "' " + this.gT.getGUID() + " is too high!... Alignment = " + n2);
            n2 = 10;
        } else if (n2 < -100) {
            dkh.c(5, this.getClass().getSimpleName(), "setInitialAlignment() : Alignment for '" + this.gT.kQ() + "' " + this.gT.getGUID() + " is too low!... Alignment = " + n2);
            n2 = -100;
        }
        this.kS = n2;
        if (this.gT.nu() == null || this.gT.nu().equals(bvd.cVR)) {
            return;
        }
        fgm fgm2 = (fgm)this.gT.getMessageDelegator().a(13900, this.gT.getGUID(), this.gT.nu());
        fgm2.kS = this.kS;
        this.gT.getMessageDelegator().w(fgm2);
    }

    public void cwx() {
        boolean bl2 = this.cmO();
        this.lMa = true;
        this.MJ(2);
        if (bl2 && this.cmP() && this.lMg.etZ) {
            if (this.gT.bRw().isGM() && lLU) {
                return;
            }
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA_AFTER_PRAYING, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA_AFTER_PRAYING_FLUFF, (int)this.lLW);
        }
        this.lMa = false;
    }

    private void MJ(int n2) {
        if (n2 >= 0 && !this.lMa) {
            dkh.c(5, this.getClass().getSimpleName(), "modifyAlignment() : Positive alignment modification message received for '" + this.gT.kQ() + "' " + this.gT.getGUID() + ", but it is not from a temple!");
            assert (false);
            return;
        }
        if (n2 == 0) {
            return;
        }
        int n3 = this.kS + n2;
        if (n3 > 10) {
            n3 = 10;
        } else if (n3 < -100) {
            n3 = -100;
        }
        this.setAlignment(n3);
    }

    private void setAlignment(int n2) {
        if (this.kS == n2) {
            return;
        }
        boolean bl2 = this.cmP();
        boolean bl3 = n2 < this.kS;
        this.kS = n2;
        if (bl2 && this.cmO()) {
            this.lMc.clear();
            this.qe(false);
            this.oW(false);
        } else if (!bl2 && this.cmP()) {
            this.lMc.clear();
            this.lMg.lmC = true;
            this.cwV();
        } else if (this.cmP() && bl3) {
            this.lMc.clear();
            this.oW(true);
        }
        if (this.gT.bQR() != null) {
            this.gT.bQR().aup().az(1296, this.kS);
        }
        this.gT.bRd().cdN();
        if (this.gT.nu() == null || this.gT.nu().equals(bvd.cVR)) {
            return;
        }
        fgm fgm2 = (fgm)this.gT.getMessageDelegator().a(13900, this.gT.getGUID(), this.gT.nu());
        fgm2.kS = n2;
        this.gT.getMessageDelegator().w(fgm2);
    }

    private void cwU() {
        if (this.lLY) {
            if (this.lLZ) {
                return;
            }
            if (this.lLV <= 0.0) {
                this.oW(false);
                return;
            }
        }
    }

    private void oW(boolean bl2) {
        if (this.gT.bRw().isGM() && lLU && bl2) {
            return;
        }
        if (this.lLZ) {
            return;
        }
        boolean bl3 = this.lLY;
        this.lLY = bl2;
        if (bl3 != this.lLY) {
            // empty if block
        }
        if (this.lLY) {
            double d2 = this.lLV = bl3 ? lLO : lLN;
        }
        if (bl3 != this.lLY && this.gT.bQR() != null) {
            this.gT.bQR().aup().o(1312, this.lLY);
        }
    }

    private void qe(boolean bl2) {
        if (this.gT.bRw().isGM() && lLU && bl2) {
            return;
        }
        if (this.lLZ == bl2) {
            return;
        }
        if (this.lLZ) {
            this.lLZ = false;
            this.lLY = true;
            this.lLV = lLP;
        } else {
            this.lLZ = true;
            if (!this.lLY) {
                this.lLY = true;
                if (this.gT.bQR() != null) {
                    this.gT.bQR().aup().o(1312, this.lLY);
                }
            }
        }
    }

    public void cmN() {
        if (this.lLZ) {
            this.qe(false);
        }
        this.oW(false);
    }

    private void cwV() {
        if (this.lMg.equals(this.lMf)) {
            return;
        }
        if (this.cmO()) {
            this.cwW();
        } else if (this.lLZ) {
            this.cwX();
        } else if (this.lLY) {
            this.cwY();
        } else {
            this.cwZ();
        }
        this.lMf.a(this.lMg);
    }

    private void cwW() {
        if (this.lMg.lmC || this.lMg.lmB) {
            if (this.lMg.exK) {
                this.h(this.lMg.etY ? SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME : SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME);
            } else {
                this.h(this.lMg.etZ ? SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA : SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
            }
        } else {
            SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.lMf.b(this.lMg);
            if (sFAlignmentHandler$LocationTransition == null) {
                return;
            }
            switch (sFAlignmentHandler$LocationTransition) {
                case FromLawfulAreaToLawfulArea: 
                case FromLawlessAreaToLawlessArea: 
                case FromLawfulAreaOwnedByPlayersToLawfulAreaOwnedByPlayers: {
                    break;
                }
                case FromLawfulAreaToLawlessArea: 
                case FromLawfulAreaOwnedByPlayersToLawlessArea: {
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWLESS_AREA_FLUFF);
                    break;
                }
                case FromLawlessAreaToLawfulArea: 
                case FromLawfulAreaOwnedByPlayersToLawfulArea: {
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_FLUFF);
                    break;
                }
                case FromLawfulAreaToLawfulAreaOwnedByPlayers: 
                case FromLawlessAreaToLawfulAreaOwnedByPlayers: {
                    if (this.lMg.etY) {
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF);
                        break;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                }
            }
        }
    }

    private void cwX() {
        if (this.lMg.lmC || this.lMg.lmB) {
            if (this.lMg.exK) {
                if (this.lMg.etY) {
                    this.qe(false);
                    this.oW(false);
                    this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                } else {
                    this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME);
                }
            } else if (this.lMg.etZ) {
                this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA);
            } else {
                this.qe(false);
                this.oW(false);
                this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
            }
        } else {
            SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.lMf.b(this.lMg);
            if (sFAlignmentHandler$LocationTransition == null) {
                return;
            }
            switch (sFAlignmentHandler$LocationTransition) {
                case FromLawfulAreaToLawfulArea: 
                case FromLawlessAreaToLawlessArea: {
                    break;
                }
                case FromLawlessAreaToLawfulArea: 
                case FromLawfulAreaOwnedByPlayersToLawfulArea: {
                    this.qe(false);
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_FLUFF, (int)(lLO / 60.0));
                    break;
                }
                case FromLawfulAreaToLawlessArea: 
                case FromLawfulAreaOwnedByPlayersToLawlessArea: {
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_AREA_FLUFF);
                    break;
                }
                case FromLawfulAreaToLawfulAreaOwnedByPlayers: 
                case FromLawlessAreaToLawfulAreaOwnedByPlayers: {
                    if (this.lMg.etY) {
                        this.qe(false);
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF, (int)(lLO / 60.0));
                        break;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                    break;
                }
                case FromLawfulAreaOwnedByPlayersToLawfulAreaOwnedByPlayers: {
                    if (!this.lMg.etY) break;
                    this.qe(false);
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF, (int)(lLO / 60.0));
                }
            }
        }
    }

    private void cwY() {
        if (this.lMg.lmC || this.lMg.lmB) {
            if (this.lMg.exK) {
                if (this.lMg.etY) {
                    this.oW(false);
                    this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                } else {
                    this.lLW = lLS;
                    if (this.lLV < this.lLW) {
                        this.lLV = this.lLW + 1.0;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                }
            } else if (this.lMg.etZ) {
                this.lLW = lLS;
                if (this.lLV < this.lLW) {
                    this.lLV = this.lLW + 1.0;
                }
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_AREA_FLUFF);
            } else {
                this.oW(false);
                this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
            }
        } else {
            SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.lMf.b(this.lMg);
            if (sFAlignmentHandler$LocationTransition == null) {
                return;
            }
            switch (sFAlignmentHandler$LocationTransition) {
                case FromLawfulAreaToLawfulArea: 
                case FromLawlessAreaToLawlessArea: {
                    break;
                }
                case FromLawfulAreaToLawlessArea: {
                    this.lLW = lLS;
                    if (this.lLV < this.lLW) {
                        this.lLV = this.lLW + 1.0;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_AREA_FLUFF);
                    break;
                }
                case FromLawlessAreaToLawfulArea: 
                case FromLawfulAreaOwnedByPlayersToLawfulArea: {
                    this.lLW = -1.0;
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_FLUFF, (int)(lLO / 60.0));
                    break;
                }
                case FromLawfulAreaOwnedByPlayersToLawlessArea: {
                    if (this.lLW <= 0.0) {
                        this.lLW = lLS;
                    }
                    if (this.lLV < this.lLW) {
                        this.lLV = this.lLW + 1.0;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_AREA_FLUFF);
                    break;
                }
                case FromLawfulAreaToLawfulAreaOwnedByPlayers: 
                case FromLawlessAreaToLawfulAreaOwnedByPlayers: {
                    if (this.lMg.etY) {
                        this.lLW = -1.0;
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF, (int)(lLO / 60.0));
                        break;
                    }
                    if (this.lLW <= 0.0) {
                        this.lLW = lLS;
                    }
                    if (this.lLV < this.lLW) {
                        this.lLV = this.lLW + 1.0;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                    break;
                }
                case FromLawfulAreaOwnedByPlayersToLawfulAreaOwnedByPlayers: {
                    if (this.lMf.etY == this.lMg.etY) break;
                    if (this.lMg.etY) {
                        this.lLW = -1.0;
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF, (int)(lLO / 60.0));
                        break;
                    }
                    if (this.lLW <= 0.0) {
                        this.lLW = lLS;
                    }
                    if (this.lLV < this.lLW) {
                        this.lLV = this.lLW + 1.0;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                }
            }
        }
    }

    private void cwZ() {
        if (this.lMg.lmC || this.lMg.lmB) {
            if (this.lMg.exK) {
                if (this.lMg.etY) {
                    this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                } else {
                    this.lLW = lLS;
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF, (int)this.lLW);
                }
            } else if (this.lMg.etZ) {
                this.lLW = lLS;
                if (!this.lMa) {
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWLESS_AREA_FLUFF, (int)this.lLW);
                }
            } else {
                this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
            }
        } else {
            SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.lMf.b(this.lMg);
            if (sFAlignmentHandler$LocationTransition == null) {
                return;
            }
            switch (sFAlignmentHandler$LocationTransition) {
                case FromLawfulAreaToLawfulArea: 
                case FromLawlessAreaToLawlessArea: {
                    break;
                }
                case FromLawfulAreaToLawlessArea: 
                case FromLawfulAreaOwnedByPlayersToLawlessArea: {
                    if (this.lLW <= 0.0) {
                        this.lLW = lLS;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWLESS_AREA_FLUFF, (int)this.lLW);
                    break;
                }
                case FromLawlessAreaToLawfulArea: {
                    this.lLW = -1.0;
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_FLUFF);
                    break;
                }
                case FromLawfulAreaOwnedByPlayersToLawfulArea: {
                    if (this.lMf.etY) {
                        this.h(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA);
                        break;
                    }
                    this.lLW = -1.0;
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_FLUFF);
                    break;
                }
                case FromLawfulAreaToLawfulAreaOwnedByPlayers: 
                case FromLawlessAreaToLawfulAreaOwnedByPlayers: {
                    if (this.lMg.etY) {
                        this.lLW = -1.0;
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF);
                        break;
                    }
                    if (this.lLW <= 0.0) {
                        this.lLW = lLS;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF, (int)this.lLW);
                    break;
                }
                case FromLawfulAreaOwnedByPlayersToLawfulAreaOwnedByPlayers: {
                    if (this.lMf.etY == this.lMg.etY) break;
                    if (this.lMg.etY) {
                        this.lLW = -1.0;
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF);
                        break;
                    }
                    if (this.lLW <= 0.0) {
                        this.lLW = lLS;
                    }
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF, (int)this.lLW);
                }
            }
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23298: {
                this.a((ezw)sFMessageBase);
                break;
            }
            case 23299: {
                this.a((bnv)sFMessageBase);
                break;
            }
            case 23301: {
                this.a((dkv)sFMessageBase);
                break;
            }
            case 23302: {
                this.a((huo)sFMessageBase);
                break;
            }
            case 23303: {
                this.a((dpm)sFMessageBase);
                break;
            }
            case 23305: {
                this.a((mct)sFMessageBase);
                break;
            }
            case 23306: {
                this.a((mcs)sFMessageBase);
                break;
            }
            case 23307: {
                this.a((mcu)sFMessageBase);
                break;
            }
            case 23308: {
                this.a((fpm)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled message received!... Message = " + sFMessageBase);
                return;
            }
        }
    }

    private void a(ezw ezw2) {
        this.MJ(ezw2.fTh);
    }

    private void a(bnv bnv2) {
        izn izn2 = (izn)this.gT.getMessageDelegator().a(23300, this.gT.getGUID(), bnv2.cC());
        this.gT.getMessageDelegator().a(bnv2, izn2);
        izn2.iAe = this.lLY;
        izn2.ano = this.gT.kP().getNodeID();
        izn2.kS = this.getAlignment();
        this.gT.getMessageDelegator().w(izn2);
    }

    private void a(dpm dpm2) {
        if (dpm2.Magnitude >= 0.0f) {
            dkh.c(5, this.getClass().getSimpleName(), "handleAlignmentDamageEventOccuredMessage() : Magnitude is invalid!... Magnitude = " + dpm2.Magnitude);
            assert (false);
            return;
        }
        this.a(this.gT.getMessageDelegator().yx().TotalTime, dpm2.Magnitude, -1, dpm2.TargetObjectGUID);
    }

    private void a(dkv dkv2) {
        if (!this.gT.bRw().hasAlignmentPropertyPrintAccess(dkv2)) {
            dkh.c(4, this.getClass().getSimpleName(), "handleAlignmentPropertySetMessage() : Alignment print request received from an unauthorised player! Message = " + dkv2);
            this.sA("You do not have a high-enough access level to print the value of alignment properties!");
            return;
        }
        if (dkv2.efk == 12) {
            if (dkv2.cV == null || dkv2.cV.length() == 0) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new fsj("Invalid Tile Names!"));
                return;
            }
            String[] stringArray = dkv2.cV.split(",");
            if (stringArray.length == 0) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new fsj("Invalid Tile Names!"));
                return;
            }
            for (String string : stringArray) {
                if (hip.sy(string.toLowerCase()) == null) {
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new fsj(string + " is not a valid tile ID!"));
                    continue;
                }
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new fsj("Tile " + string + " is " + (hsj.cwG().getLawLessTiles().contains(string) ? "lawless!" : "lawful")));
            }
            return;
        }
        if (dkv2.cV != null) {
            if (this.lMh.containsKey(dkv2.cV.toLowerCase())) {
                return;
            }
            this.lMh.put(dkv2.cV.toLowerCase(), dkv2);
            this.sz(dkv2.cV);
            return;
        }
        this.W(dkv2.efk, false);
    }

    private void a(huo huo2) {
        if (!this.gT.bRw().hasAlignmentPropertySetAccess(huo2)) {
            dkh.c(4, this.getClass().getSimpleName(), "handleAlignmentPropertySetMessage() : Alignment set request received from an unauthorised player! Message = " + huo2);
            this.sA("You don't have a high-enough access level to set the value of alignment properties!");
            return;
        }
        if (huo2.efk == 12) {
            this.sA("Cannot set a global alignment property on the live game!... Commands are for DEBUG builds only!");
            return;
        }
        if (huo2.cV != null) {
            if (this.lMj.containsKey(huo2.cV.toLowerCase())) {
                return;
            }
            this.lMj.put(huo2.cV.toLowerCase(), huo2);
            this.sz(huo2.cV);
            return;
        }
        switch (huo2.efk) {
            case 1: {
                if (huo2.lJT > 10) {
                    this.sA("Alignment cannot be set to " + huo2.lJT + ", that value is too high!... Maximum value is " + 10 + "!");
                    return;
                }
                if (huo2.lJT < -100) {
                    this.sA("Alignment cannot be set to " + huo2.lJT + ", that value is too low!... Minimum value is " + -100 + "!");
                    return;
                }
                if (this.kS == huo2.lJT) {
                    this.sA("Alignment cannot be set to " + huo2.lJT + ", it already is " + huo2.lJT + "!");
                    return;
                }
                this.setAlignment(huo2.lJT);
                break;
            }
            case 2: {
                if (this.lLZ && !huo2.lKA) {
                    this.sA("Cannot clear non-permanent alignment-suspicious status while permanent alignment-suspicious is true!");
                }
                this.oW(huo2.lKA);
                break;
            }
            case 3: {
                this.qe(huo2.lKA);
                break;
            }
            case 4: {
                if (huo2.hrF <= 0.0) {
                    this.sA("Cannot set a timer length to a negative value!");
                    return;
                }
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 5: {
                if (huo2.hrF <= 0.0) {
                    this.sA("Cannot set a timer length to a negative value!");
                    return;
                }
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 6: {
                if (huo2.hrF <= 0.0) {
                    this.sA("Cannot set a timer length to a negative value!");
                    return;
                }
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 7: {
                if (huo2.hrF <= 0.0) {
                    return;
                }
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 8: {
                if (huo2.hrF <= 0.0) {
                    return;
                }
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 9: {
                if (huo2.hrF <= 0.0) {
                    return;
                }
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 10: {
                this.sA("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 11: {
                lLU = huo2.lKA;
                break;
            }
            default: {
                this.sA("Unrecognised property type received, cannot process property set request!");
                return;
            }
        }
        this.W(huo2.efk, true);
    }

    private void a(fgk fgk2) {
        String string;
        dkv dkv2 = (dkv)this.lMh.remove(fgk2.dzq.gYO.toLowerCase());
        huo huo2 = (huo)this.lMj.remove(fgk2.dzq.gYO.toLowerCase());
        if (dkv2 == null && huo2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleObjectInfoManagerLookupPlayerResponseMessage() : Player look-up response received, but no request could be found! Response Key = " + fgk2.dzq);
            assert (false);
            return;
        }
        String string2 = string = huo2 == null ? dkv2.cV : huo2.cV;
        if (fgk2.gbP == null || fgk2.gbP.length == 0) {
            this.sA("No player could be found with the name '" + string + "'!");
            return;
        }
        if (fgk2.gbP.length > 1) {
            this.sA("Multiple players found matching the name '" + string + "'!... Re-issue the command with using the player's FULL name!");
            return;
        }
        if (dkv2 != null) {
            this.a(fgk2.gbP[0].kT, dkv2);
        }
        if (huo2 != null) {
            this.a(fgk2.gbP[0].kT, huo2);
        }
    }

    private void a(mcu mcu2) {
        if (!mcu2.cwO().hasAlignmentPropertyPrintAccess(null)) {
            dkh.c(4, this.getClass().getSimpleName(), "handleAlignmentPrintRequestMessage() : Alignment print request received from an unauthorised player! Message = " + mcu2);
            this.a(mcu2, false);
            return;
        }
        this.a(mcu2, true);
    }

    private void a(fpm fpm2) {
        dkv dkv2 = (dkv)this.lMi.remove(fpm2.ac());
        if (dkv2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleAlignmentPrintResponseMessage() : Alignment print response received, but no matching request could be found!... Received Response = " + fpm2);
            assert (false);
            return;
        }
        this.a(dkv2, fpm2);
    }

    private void a(mct mct2) {
        if (!mct2.cwO().hasAlignmentPropertySetAccess(null)) {
            dkh.c(4, this.getClass().getSimpleName(), "handleAlignmentSetRequestMessage() : Alignment set request received from an unauthorised player! Message = " + mct2);
            this.a(mct2, false);
            return;
        }
        switch (mct2.hb()) {
            case 1: {
                if (mct2.getAlignment() < -100 || mct2.getAlignment() > 10) {
                    this.a(mct2, false);
                    return;
                }
                this.setAlignment(mct2.getAlignment());
                break;
            }
            case 2: {
                if (this.lLZ) {
                    this.a(mct2, false);
                    return;
                }
                this.oW(mct2.gZ());
                break;
            }
            case 3: {
                this.qe(mct2.gZ());
                break;
            }
            default: {
                this.a(mct2, false);
                return;
            }
        }
        this.a(mct2, true);
    }

    private void a(mcs mcs2) {
        huo huo2 = (huo)this.lMk.remove(mcs2.ac());
        if (huo2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleAlignmentSetResponseMessage() : Alignment set response received, but no matching request could be found! Response Message = " + mcs2);
            assert (false);
            return;
        }
        this.a(huo2, mcs2.gY());
    }

    private void sz(String string) {
        fxo fxo2 = new fxo();
        fxo2.gYN = 3;
        fxo2.gYO = string;
        icx icx2 = (icx)this.gT.getMessageDelegator().a(26884, this.gT.getGUID(), bvd.cWd);
        icx2.j(0x7FFFFFFE);
        icx2.dzq = fxo2;
        this.gT.getMessageDelegator().w(icx2);
    }

    private void a(SFGUID sFGUID, dkv dkv2) {
        mcu mcu2 = (mcu)this.gT.getMessageDelegator().a(23307, this.gT.getGUID(), sFGUID);
        mcu2.j(this.jV++);
        mcu2.e(this.gT.bRw());
        mcu2.MI(dkv2.efk);
        this.gT.getMessageDelegator().w(mcu2);
        this.lMi.put(mcu2.ac(), dkv2);
    }

    private void a(mcu mcu2, boolean bl2) {
        fpm fpm2 = (fpm)this.gT.getMessageDelegator().a(23308, this.gT.getGUID(), mcu2.cC());
        this.gT.getMessageDelegator().a(mcu2, fpm2);
        fpm2.oV(bl2);
        if (bl2) {
            switch (mcu2.hb()) {
                case 1: {
                    fpm2.setAlignment(this.kS);
                    break;
                }
                case 2: {
                    fpm2.qb(this.lLY);
                    break;
                }
                case 3: {
                    fpm2.qb(this.lLZ);
                    break;
                }
                default: {
                    fpm2.oV(false);
                }
            }
        }
        this.gT.getMessageDelegator().w(fpm2);
    }

    private void a(SFGUID sFGUID, huo huo2) {
        mct mct2 = (mct)this.gT.getMessageDelegator().a(23305, this.gT.getGUID(), sFGUID);
        mct2.j(this.jV++);
        mct2.e(this.gT.bRw());
        mct2.MI(huo2.efk);
        mct2.setAlignment(huo2.lJT);
        mct2.qb(huo2.lKA);
        this.gT.getMessageDelegator().w(mct2);
        this.lMk.put(mct2.ac(), huo2);
    }

    private void a(mct mct2, boolean bl2) {
        mcs mcs2 = (mcs)this.gT.getMessageDelegator().a(23306, this.gT.getGUID(), mct2.cC());
        this.gT.getMessageDelegator().a(mct2, mcs2);
        mcs2.oV(bl2);
        this.gT.getMessageDelegator().w(mcs2);
    }

    private void h(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.gT.g(sFChatConstants$ChatNotificationType);
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2) {
        boolean bl2 = !this.gT.bRw().isGM() || !lLU;
        this.gT.g(sFChatConstants$ChatNotificationType);
        if (bl2) {
            this.gT.g(sFChatConstants$ChatNotificationType2);
        }
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2, int n2) {
        boolean bl2 = !this.gT.bRw().isGM() || !lLU;
        this.gT.g(sFChatConstants$ChatNotificationType);
        if (bl2) {
            this.gT.g(sFChatConstants$ChatNotificationType2, new fsj(Integer.toString(n2)));
        }
    }

    private void W(int n2, boolean bl2) {
        fsj fsj2 = null;
        switch (n2) {
            case 1: {
                fsj2 = new fsj("Your alignment value " + (bl2 ? "has been set to " : "is ") + Integer.toString(this.kS) + " (" + (this.cmO() ? "Evil)" : "Good)"));
                break;
            }
            case 2: {
                fsj2 = new fsj("Your alignment-suspicious status " + (bl2 ? "has been set to " : "is ") + Boolean.toString(this.lLY));
                break;
            }
            case 3: {
                fsj2 = new fsj("Your permanent alignment-suspicious status " + (bl2 ? "has been set to " : "is ") + Boolean.toString(this.lLZ));
                break;
            }
            case 4: {
                fsj2 = new fsj("The server-node-global alignment-suspicious initial timer length " + (bl2 ? "has been set to " : "is ") + Double.toString(lLN) + " seconds" + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 5: {
                fsj2 = new fsj("The server-node-global alignment-suspicious timer length " + (bl2 ? "has been set to " : "is ") + Double.toString(lLO) + " seconds" + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 6: {
                fsj2 = new fsj("The server-node-global alignment-suspicious out-of-area timer length " + (bl2 ? "has been set to " : "is ") + Double.toString(lLP) + " seconds" + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 7: {
                fsj2 = new fsj("The server-node-global damage information expiration timer length " + (bl2 ? "has been set to " : "is ") + Double.toString(lLQ) + " seconds" + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 8: {
                fsj2 = new fsj("The server-node-global in lawless area grace period timer length " + (bl2 ? "has been set to " : "is ") + Double.toString(lLS) + " seconds" + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 9: {
                fsj2 = new fsj("The server-node-global action-to-response delay timer length " + (bl2 ? "has been set to " : "is ") + Double.toString(lLR) + " seconds" + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 10: {
                fsj2 = new fsj("The server-node-global maximum damage before rogue thrshold " + (bl2 ? "has been set to " : "is ") + Float.toString(lLT) + (bl2 ? "... This setting affects all players on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 11: {
                fsj2 = new fsj("The server-node-global game-master rogue exemption status " + (bl2 ? "has been set to " : "is ") + Boolean.toString(lLU) + (bl2 ? "... This setting affects all game-masters on server-node: " + this.gT.getGUID().getNodeID() + "!" : ""));
                break;
            }
            default: {
                return;
            }
        }
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, fsj2);
    }

    private void a(dkv dkv2, fpm fpm2) {
        if (!fpm2.gY()) {
            this.sA("Your request to print an alignment property of " + dkv2.cV + " failed to be completed successfully!");
            return;
        }
        fsj fsj2 = null;
        switch (dkv2.efk) {
            case 1: {
                fsj2 = new fsj("The alignment value, of '" + dkv2.cV + "', is " + Integer.toString(fpm2.getAlignment()));
                break;
            }
            case 2: {
                fsj2 = new fsj("The alignment suspicious status, of '" + dkv2.cV + "', is " + Boolean.toString(fpm2.gZ()));
                break;
            }
            case 3: {
                fsj2 = new fsj("The permanent alignment suspicious status, of '" + dkv2.cV + "', is " + Boolean.toString(fpm2.gZ()));
                break;
            }
            default: {
                return;
            }
        }
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, fsj2);
    }

    private void a(huo huo2, boolean bl2) {
        if (bl2) {
            this.sA("Your request to set an alignment property of " + huo2.cV + " failed to be completed successfully!");
            return;
        }
        fsj fsj2 = null;
        switch (huo2.efk) {
            case 1: {
                fsj2 = new fsj("The alignment value, of '" + huo2.cV + "', has been set to " + Integer.toString(huo2.lJT));
                break;
            }
            case 2: {
                fsj2 = new fsj("The alignment suspicious status, of '" + huo2.cV + "', has been set to " + Boolean.toString(huo2.lKA));
                break;
            }
            case 3: {
                fsj2 = new fsj("The permanent alignment suspicious status, of '" + huo2.cV + "', has been set to " + Boolean.toString(huo2.lKA));
                break;
            }
            default: {
                return;
            }
        }
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, fsj2);
    }

    private void sA(String string) {
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new fsj(string));
    }
}

