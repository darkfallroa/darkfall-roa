// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class axc
extends esw
implements cuf,
lct {
    private jft bnD;
    private jft bnE;
    private List bnF = kvs.cgy();
    private Map bnG = kvs.cgz();
    private List bnH = kvs.cgy();
    private boolean bnI = false;
    private boolean bnJ = false;
    private boolean bnK = false;
    private int bnL = 0;
    private SFVector3 bnM;
    private jei bnN;
    private static final SFVector3 bnO = new SFVector3(0.0, -1.0, 0.0);
    private static final float bnP = 0.5f;
    private static final float bnQ = 1.0f;
    private static final float eS = 0.75f;
    private static final float bnR = 10.0f;
    private double bnS;
    private double bnT;
    private double bnU;
    private double bnV;
    private double bnW;
    private static final double bnX = 7200.0;
    private static final int bnY = 98;
    private static final double bnZ = 180.0;
    private static final double boa = 5.0;
    private static final float bob = 200.0f;
    private final jis gT;

    public axc(jis jis2) {
        this.gT = jis2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bnD == null) {
            return;
        }
        if (this.bnI) {
            return;
        }
        if (this.bnK) {
            double d2 = 5.0 - (sFGameTime.TotalTime - this.bnW);
            if (d2 > 0.0) {
                return;
            }
            this.bnK = false;
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RACE_STARTED, this.bnD.bu().getPosition(), this.gT.aiS());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RACE_STARTED);
            this.bnJ = true;
            return;
        }
        if (!this.bnH.isEmpty()) {
            double d3 = 180.0 - (sFGameTime.TotalTime - this.bnV);
            if (d3 > 0.0) {
                return;
            }
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RACE_OVER, this.bnD.bu().getPosition(), this.gT.aiS());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RACE_OVER);
            int n2 = 1;
            for (hbe hbe2 : this.bnH) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RESULT_LIST, this.bnD.bu().getPosition(), hbe2, new fsj(Integer.toString(n2)));
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RESULT_LIST, hbe2, new fsj(Integer.toString(n2)));
                ++n2;
            }
            this.bnJ = false;
            this.bnH.clear();
            this.bnG.clear();
            return;
        }
        double d4 = 7200.0 - (sFGameTime.TotalTime - this.bnS);
        if (d4 < 0.0) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_REMOVING_TIME_OUT, this.bnD.bu().getPosition(), this.gT.bQH(), this.gT.bQI());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_REMOVING_TIME_OUT);
            this.Gb();
            this.bnJ = false;
            this.bnG.clear();
            this.bnH.clear();
            return;
        }
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFVector3 sFVector3, hbe ... hbeArray) {
        fcb fcb2 = (fcb)this.MessageDelegator.a(2347, this.getGUID(), bvd.cWb);
        fcb2.a(sFChatConstants$ChatNotificationType);
        fcb2.aKO = hbeArray;
        fcb2.eiH = sFVector3;
        fcb2.SphereRadius = 200.0f;
        this.MessageDelegator.w(fcb2);
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            case 27141: {
                this.a((cqz)sFMessageBase, esw2);
                return true;
            }
            case 27142: {
                this.a((abz)sFMessageBase, esw2);
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26370: {
                this.a((gmo)sFMessageBase);
                break;
            }
            case 27138: {
                this.a((hwd)sFMessageBase);
                break;
            }
            case 27140: {
                this.a((eao)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(cqz cqz2, esw esw2) {
        assert (cqz2.dTJ != null);
        assert (cqz2.kV != null);
        assert (cqz2.kW != null);
        if (!this.bnJ) {
            return;
        }
        if (this.bnD == null) {
            assert (false);
            return;
        }
        assert (esw2 != null);
        if (!(esw2 instanceof jft)) {
            assert (false);
            return;
        }
        jft jft2 = (jft)esw2;
        int n2 = this.a(jft2);
        if (n2 < 0) {
            assert (false);
            return;
        }
        lth lth2 = (lth)this.bnG.get(cqz2.dTJ);
        if (lth2 == null) {
            if (n2 != 0) {
                return;
            }
            this.bnG.put(cqz2.dTJ, new lth(0));
            jft2.vx(lut.lyD);
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PLAYER_PASSED_FIRST_GATE, jft2.bu().getPosition(), cqz2.aiS(), this.gT.aiS());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PLAYER_PASSED_FIRST_GATE, cqz2.aiS());
            return;
        }
        if (lth2 != null && lth2.intValue() != n2 - 1) {
            return;
        }
        lth2.setValue(n2);
        if (jft2 != this.bnE) {
            jft2.vx(lut.lyD);
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PLAYER_PASSED_MIDDLE_GATE, jft2.bu().getPosition(), cqz2.aiS(), new fsj(Integer.toString(n2 + 1)), this.gT.aiS());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PLAYER_PASSED_MIDDLE_GATE, cqz2.aiS(), new fsj(Integer.toString(n2 + 1)));
            return;
        }
        assert (jft2 == this.bnE);
        if (this.bnH.isEmpty()) {
            jft2.vx(lut.lyF);
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_WINNER_PASSED_END_GATE, jft2.bu().getPosition(), cqz2.aiS(), this.gT.aiS());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_WINNER_PASSED_END_GATE, cqz2.aiS());
            this.bnV = this.MessageDelegator.yx().TotalTime;
        } else {
            jft2.vx(lut.lyD);
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PLAYER_PASSED_END_GATE, jft2.bu().getPosition(), cqz2.aiS(), this.gT.aiS());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PLAYER_PASSED_END_GATE, cqz2.aiS());
        }
        this.bnH.add(cqz2.aiS());
    }

    private void a(abz abz2, esw esw2) {
        assert (abz2.mD != null);
        if (!this.gT.getGUID().equals(abz2.mD)) {
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), abz2.mD);
            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CAN_NOT_ACTIVATE_NOT_OWNER);
            this.MessageDelegator.w(heu2);
            return;
        }
        if (this.bnI || this.bnK || this.bnJ || this.bnE == null) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CAN_NOT_ACTIVATE_AT_THIS_POINT);
            return;
        }
        this.bnK = true;
        this.bnW = this.MessageDelegator.yx().TotalTime;
        this.bnD.vx(lut.lyE);
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RACE_STARTING_SOON, this.bnD.bu().getPosition(), this.gT.aiS(), new fsj(Integer.toString(5)));
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RACE_STARTING_SOON, new fsj(Integer.toString(5)));
    }

    private int Ga() {
        int n2 = 0;
        if (this.bnD != null) {
            ++n2;
        }
        if (this.bnE != null) {
            ++n2;
        }
        return n2 + this.bnF.size();
    }

    private int a(jft jft2) {
        int n2 = 0;
        if (jft2 == this.bnD) {
            return n2;
        }
        n2 = 1;
        for (jft jft3 : this.bnF) {
            if (jft3 == jft2) {
                return n2;
            }
            ++n2;
        }
        if (jft2 == this.bnE) {
            return n2;
        }
        return -1;
    }

    public void gr(int n2) {
        if (!hsj.bvJ().isDescendant(n2, lft.lgA)) {
            assert (false);
            return;
        }
        if (!this.gT.bQJ()) {
            return;
        }
        if (this.gT.bQR() == null) {
            return;
        }
        if (this.gT.bQR().bu() == null) {
            return;
        }
        if (this.gT.bQR().bu().Js() == null) {
            return;
        }
        if (this.gT.bQR().cdd() == null) {
            return;
        }
        if (this.gT.bQR().cdd().LI() == null) {
            return;
        }
        if (this.gT.bQR().cdd().LI().aYH() != 6) {
            return;
        }
        if (this.gT.bQR().cdd().LI().aYG() != 1) {
            return;
        }
        if (this.gT.bQR().cdd().LI().bXJ() != 1) {
            return;
        }
        if (this.gT.bQR().cdd().LI().bXH() != 3) {
            return;
        }
        if (this.bnI) {
            return;
        }
        if (this.gT.bQR().bu().Js().y < -1000.0f) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_IN_DUNGEON);
            return;
        }
        if (hsj.bvJ().isDescendant(n2, lft.lgC)) {
            if (this.bnD != null) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_ALREADY_HAVE_A_START_FLAG_PLACED);
                return;
            }
            this.gs(n2);
        } else if (hsj.bvJ().isDescendant(n2, lft.lgE)) {
            if (this.bnD == null) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_NEED_START_FLAG_BEFORE_MIDDLE_FLAG);
                return;
            }
            if (this.bnE != null) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_MIDDLE_FLAG_AFTER_END_FLAG);
                return;
            }
            if (this.bnF.size() >= 98) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_MAXIMUM_NUMBER_OF_FLAGS_REACHED);
                return;
            }
            this.gs(n2);
        } else if (hsj.bvJ().isDescendant(n2, lft.lgD)) {
            if (this.bnD == null) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_END_FLAG_BEFORE_START_FLAG);
                return;
            }
            if (this.bnE != null) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_ALREADY_HAVE_END_FLAG);
                return;
            }
            if (this.bnF.isEmpty()) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_END_FLAG_WITHOUT_MIDDLE_FLAGS);
                return;
            }
            this.gs(n2);
        } else {
            assert (false);
            return;
        }
    }

    private boolean N(SFVector3 sFVector3) {
        if (this.bnD != null) {
            if (this.bnD.bu() == null || this.bnD.bu().Js() == null) {
                return false;
            }
            SFVector3 sFVector32 = this.bnD.bu().getPosition();
            sFVector32.subtract(sFVector3);
            if (sFVector32.length() < 10.0f) {
                return false;
            }
        }
        for (jft jft2 : this.bnF) {
            if (jft2.bu() == null || jft2.bu().Js() == null) {
                return false;
            }
            SFVector3 sFVector33 = jft2.bu().getPosition();
            sFVector33.subtract(sFVector3);
            if (!(sFVector33.length() < 10.0f)) continue;
            return false;
        }
        return true;
    }

    private void gs(int n2) {
        this.bnL = n2;
        if (this.Gd() <= 0) {
            assert (false);
            return;
        }
        this.bnI = true;
        SFVector3 sFVector3 = this.gT.bQR().bu().getPosition();
        this.bnN = this.gT.bQR().bu().getRotation();
        sFVector3.y += 0.5f;
        this.O(sFVector3);
    }

    private void Gb() {
        if (this.bnD != null) {
            lwj lwj2 = (lwj)this.MessageDelegator.a(26371, this.getGUID(), bvd.cZu);
            lwj2.kOx = this.bnD.bu().getPosition();
            lwj2.ahJ = this.gt(this.bnD.br());
            this.MessageDelegator.w(lwj2);
            this.b(this.bnD);
            this.bnD = null;
        }
        for (jft jft2 : this.bnF) {
            this.b(jft2);
        }
        this.bnF.clear();
        if (this.bnE != null) {
            this.b(this.bnE);
            this.bnE = null;
        }
    }

    private void b(jft jft2) {
        assert (jft2 != null);
        hjf hjf2 = (hjf)this.MessageDelegator.a(27139, this.getGUID(), bvd.cWT);
        hjf2.apc = false;
        hjf2.bT = jft2.getGUID();
        this.MessageDelegator.w(hjf2);
    }

    private void O(SFVector3 sFVector3) {
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(bnO);
        dho2.setLength(0.75f);
        this.MessageDelegator.a(dho2);
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.ResourceTypes == null) {
            this.bnI = false;
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        if (bpi2.ResourceTypes.length <= 0) {
            this.bnI = false;
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        int n2 = -1;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < bpi2.ResourceTypes.length; ++i2) {
            if (bpi2.ResourceTypes[i2] != lft.laC || !(bpi2.cKr[i2] < f2)) continue;
            f2 = bpi2.cKr[i2];
            n2 = i2;
        }
        if (n2 < 0) {
            this.bnI = false;
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        this.bnM = bpi2.cKs[n2];
        if (!this.N(this.bnM)) {
            this.bnI = false;
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_TOO_CLOSE_TO_OTHER_FLAGS);
            return;
        }
        if (hsj.bvJ().isDescendant(this.bnL, lft.lgC)) {
            kwu kwu2 = (kwu)this.MessageDelegator.a(26369, this.getGUID(), bvd.cZu);
            kwu2.kOx = this.bnM;
            kwu2.ahJ = this.bnL;
            this.MessageDelegator.w(kwu2);
            return;
        }
        this.Gc();
    }

    private void a(gmo gmo2) {
        assert (gmo2.cW != 0);
        assert (this.bnI);
        assert (this.bnL > 0);
        if (gmo2.cW != 3) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_TOO_MANY_STARTING_FLAGS_IN_AREA);
            this.bnI = false;
            return;
        }
        assert (gmo2.cW == 3);
        this.Gc();
    }

    private void Gc() {
        if (!this.gT.bQR().eR().rK().ccY().aU(this.bnL, 1)) {
            this.bnI = false;
            return;
        }
        dfn dfn2 = (dfn)this.MessageDelegator.a(27137, this.getGUID(), bvd.cWT);
        dfn2.Position = this.bnM;
        dfn2.Rotation = this.bnN;
        dfn2.ResourceType = this.Gd();
        dfn2.ep(true);
        dfn2.eu(null);
        this.MessageDelegator.w(dfn2);
    }

    private int Gd() {
        String string = hsj.bvJ().getName(this.bnL);
        if (string == null) {
            assert (false);
            return -1;
        }
        return hsj.bvJ().getType(string.replace(" Item", ""));
    }

    private int gt(int n2) {
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            assert (false);
            return -1;
        }
        return hsj.bvJ().getType(string + " Item");
    }

    private void a(eao eao2) {
        cqz cqz2 = (cqz)this.MessageDelegator.a(27141, this.getGUID(), eao2.fcb);
        cqz2.dTJ = this.gT.getGUID();
        cqz2.kV = this.gT.us();
        cqz2.kW = this.gT.ut();
        this.MessageDelegator.w(cqz2);
    }

    private void a(hwd hwd2) {
        if (hwd2.iCK == null) {
            assert (false);
            return;
        }
        if (hsj.bvJ().isDescendant(this.bnL, lft.lgC)) {
            this.bnD = hwd2.iCK;
            this.bnS = this.MessageDelegator.yx().TotalTime;
            this.bnU = this.MessageDelegator.yx().TotalTime;
        } else if (hsj.bvJ().isDescendant(this.bnL, lft.lgE)) {
            this.bnF.add(hwd2.iCK);
            this.bnU = this.MessageDelegator.yx().TotalTime;
        } else if (hsj.bvJ().isDescendant(this.bnL, lft.lgD)) {
            this.bnE = hwd2.iCK;
            this.bnT = this.MessageDelegator.yx().TotalTime;
            this.bnU = this.MessageDelegator.yx().TotalTime;
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PRESS_USE_TO_START_RACE);
        } else assert (false);
        this.c(hwd2.iCK);
    }

    private void c(jft jft2) {
        this.bnI = false;
        jft2.a(this);
        jft2.lD();
        int n2 = this.a(jft2);
        jft2.ps(Integer.toString(++n2));
        jft2.kg(Integer.toString(n2) + " " + this.gT.kQ());
    }
}

