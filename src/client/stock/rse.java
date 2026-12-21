// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class rse
extends cgf
implements cgj {
    private static final double cqob = 10.0;
    private static final double cqoc = 120.0;
    private static final double cqod = 30.0;
    private static final double cqoe = 600.0;
    private static final int cqof = 1;
    private static final int cqog = 2;
    private static final int cqoh = 3;
    private static final int cqoi = 4;
    private static double cqoj;
    private static final double cqok = 300.0;
    private static double cqol;
    private static final Set cqom;
    private final aiq cqon;
    private int def = 1;
    private int cljr;
    private int cljs;
    private double chwy;
    private double clju = -1.0;
    private int cqoo;
    private int cqop;
    private int cqoq;
    private double cqor;
    private int cqos;
    private boolean cqot;
    private String cqou = "";
    private SFGUID cqov;
    private SFGUID cqow;

    public rse(aiq aiq2) {
        this.cqon = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cqop != 0 && sFGameTime.TotalTime >= this.cqor) {
            this.cqop = 0;
            this.cnv("The database did not answer within 30 seconds; survey " + this.cqos + " may or may not have changed. Check darkfall.survey before trying again.");
        }
        if (this.cljr != 0) {
            if (sFGameTime.TotalTime >= this.chwy) {
                this.cljr = 0;
                this.cqoo = 0;
                this.clju = sFGameTime.TotalTime + 120.0;
            }
            return;
        }
        if (!this.cqon.awu() || this.cqon.axt() <= 0 || this.cqon.aei() <= 0) {
            this.clju = -1.0;
            return;
        }
        if (this.clju < 0.0) {
            this.clju = sFGameTime.TotalTime + 10.0;
        }
        if (sFGameTime.TotalTime < this.clju) {
            return;
        }
        if (sFGameTime.TotalTime < cqoj) {
            this.clju = cqoj;
            return;
        }
        this.gix();
    }

    @Override
    public void cleanUp() {
        this.cljr = 0;
        this.cqop = 0;
        this.setActive(false);
        super.cleanUp();
    }

    private void gix() {
        int n = this.cqon.aei();
        this.clju = this.MessageDelegator.fcs().TotalTime + 120.0;
        this.ade("SELECT s.SurveyID,IF(c.AccountID IS NULL,0,1),CONVERT(COALESCE(l.Url,'') USING utf8) AS Url FROM darkfall.survey s LEFT JOIN darkfall.survey_completion c ON c.SurveyID=s.SurveyID AND c.AccountID=" + n + " LEFT JOIN darkfall.survey_link l ON l.SurveyID=s.SurveyID AND l.AccountID=" + n + " WHERE s.Active=1 AND (s.StartsAt IS NULL OR s.StartsAt<=NOW()) AND (s.EndsAt IS NULL OR s.EndsAt>NOW()) ORDER BY s.SurveyID DESC LIMIT 1", 1);
    }

    private void fko(int n) {
        this.cqoo = n;
        this.ade("UPDATE darkfall.survey_link SET AccountID=" + this.cqon.aei() + ",AssignedAt=NOW() WHERE SurveyID=" + n + " AND AccountID IS NULL ORDER BY LinkID LIMIT 1", 2);
    }

    public void aaa(int n, boolean bl, SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.cqop != 0) {
            this.cnv("Still working on survey " + this.cqos + "; try again in a moment.");
            return;
        }
        this.cqos = n;
        this.cqot = bl;
        this.cqou = "";
        this.cqov = sFGUID;
        this.cqow = sFGUID2;
        this.add("SELECT IF(s.Active=1 AND (s.EndsAt IS NULL OR s.EndsAt>NOW()),1,0),s.Active,CONVERT(COALESCE(s.Announcement,'') USING utf8) AS Announcement,(SELECT COUNT(*) FROM darkfall.survey_link l WHERE l.SurveyID=s.SurveyID AND l.AccountID IS NULL) FROM darkfall.survey s WHERE s.SurveyID=" + n, 3);
    }

    private void abc(noo noo2) {
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.cnv("There is no survey " + this.cqos + " in darkfall.survey.");
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        boolean bl = rse.aaj(nojArray[0]) != 0;
        boolean bl2 = rse.aaj(nojArray[1]) != 0;
        this.cqou = rse.aak(nojArray[2]).trim();
        int n = rse.aaj(nojArray[3]);
        if (this.cqot && bl) {
            this.cnv("Survey " + this.cqos + " is already on; nothing was announced.");
            return;
        }
        if (!this.cqot && !bl2) {
            this.cnv("Survey " + this.cqos + " is already off.");
            return;
        }
        if (this.cqot && n <= 0) {
            this.cnv("Survey " + this.cqos + " has no single-use links yet. Run survey_reward.py to fill its pool, then /gm_survey " + this.cqos + " true again.");
            return;
        }
        this.add(this.cqot ? "UPDATE darkfall.survey SET Active=1,StartsAt=NULL,EndsAt=IF(EndsAt IS NOT NULL AND EndsAt<=NOW(),NULL,EndsAt) WHERE SurveyID=" + this.cqos : "UPDATE darkfall.survey SET Active=0,EndsAt=IFNULL(EndsAt,NOW()) WHERE SurveyID=" + this.cqos, 4);
    }

    private void xrf() {
        if (this.cljr == 0) {
            this.clju = 0.0;
        }
        if (!this.cqot) {
            this.cnv("Survey " + this.cqos + " is off. Its button disappears for everyone within 120 seconds; survey_reward.py still rewards players who finish it in the next few days.");
            return;
        }
        this.cnv("Survey " + this.cqos + " is on. Players get the Survey button on the top bar within 120 seconds.");
        if (this.cqou.length() == 0) {
            this.cnv("Nothing was announced: the survey's Announcement is empty.");
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.cqov, this.cqow);
        feg2.rjq = 52;
        feg2.agzy = this.cqou;
        this.MessageDelegator.abd(feg2);
    }

    private void cnv(String string) {
        this.cqon.aaa("[Survey] " + string, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    private void add(String string, int n) {
        this.setActive(true);
        this.cqop = this.def++;
        if (this.def <= 0) {
            this.def = 1;
        }
        this.cqoq = n;
        this.cqor = this.MessageDelegator.fcs().TotalTime + 30.0;
        this.adf(string, this.cqop);
    }

    private void ade(String string, int n) {
        this.setActive(true);
        this.cljr = this.def++;
        if (this.def <= 0) {
            this.def = 1;
        }
        this.cljs = n;
        this.chwy = this.MessageDelegator.fcs().TotalTime + 30.0;
        this.adf(string, this.cljr);
    }

    private void adf(String string, int n) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (!(sFMiddlewareMessage instanceof man)) {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
            return;
        }
        man man2 = (man)sFMiddlewareMessage;
        if (this.cqop != 0 && man2.qqw() == this.cqop) {
            this.cqop = 0;
            noo noo2 = man2.qrc();
            if (noo2 == null || noo2.lrj() != 0) {
                this.cnv("The database refused the change to survey " + this.cqos + " (error " + (noo2 == null ? "none" : String.valueOf(noo2.lrj())) + "); are the survey tables installed, with the Announcement column?");
                return;
            }
            try {
                if (this.cqoq == 3) {
                    this.abc(noo2);
                } else {
                    this.xrf();
                }
            }
            catch (RuntimeException runtimeException) {
                this.cnv("Survey " + this.cqos + " could not be read: " + String.valueOf(runtimeException));
            }
            return;
        }
        if (this.cljr == 0 || man2.qqw() != this.cljr) {
            return;
        }
        this.cljr = 0;
        noo noo3 = man2.qrc();
        if (this.cljs == 2) {
            if ((noo3 == null || noo3.lrj() != 0) && cqom.add("claim")) {
                nhv.aav(5, "SFSurveyManagerServer", "Survey link claim failed (error " + (noo3 == null ? "none" : String.valueOf(noo3.lrj())) + ") for account " + this.cqon.aei() + "; does the game's DB user have UPDATE on darkfall.survey_link? Reported once per node.");
            }
            this.gix();
            return;
        }
        if (noo3 == null || noo3.lrj() != 0) {
            this.cqoo = 0;
            cqoj = this.MessageDelegator.fcs().TotalTime + 600.0;
            if (cqom.add("query")) {
                nhv.aav(5, "SFSurveyManagerServer", "Survey query failed (error " + (noo3 == null ? "none" : String.valueOf(noo3.lrj())) + "); are darkfall.survey, survey_link and survey_completion installed? Retrying every 600s. Reported once per node.");
            }
            return;
        }
        try {
            this.abd(noo3);
        }
        catch (RuntimeException runtimeException) {
            this.cqoo = 0;
            if (cqom.add("row")) {
                nhv.aav(5, "SFSurveyManagerServer", "Survey row could not be read: " + String.valueOf(runtimeException) + ". Reported once per node.");
            }
            this.adg(0, "");
        }
    }

    private void abd(noo noo2) {
        int n = this.cqoo;
        this.cqoo = 0;
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.adg(0, "");
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        int n2 = rse.aaj(nojArray[0]);
        boolean bl = rse.aaj(nojArray[1]) != 0;
        String string = rse.aak(nojArray[2]).trim();
        if (bl) {
            this.adg(0, "");
            return;
        }
        if (string.length() == 0) {
            if (n != n2 && this.MessageDelegator.fcs().TotalTime >= cqol) {
                this.fko(n2);
                return;
            }
            if (n == n2) {
                cqol = this.MessageDelegator.fcs().TotalTime + 300.0;
            }
            if (cqom.add("empty|" + n2)) {
                nhv.aav(5, "SFSurveyManagerServer", "Survey " + n2 + " has no unused link left in darkfall.survey_link; is survey_reward.py running? Reported once per node.");
            }
            this.adg(0, "");
            return;
        }
        if (!string.startsWith("https://") && !string.startsWith("http://")) {
            if (cqom.add("url|" + n2)) {
                nhv.aav(5, "SFSurveyManagerServer", "Survey " + n2 + " is not shown: a survey_link Url is not an http(s) link. Reported once per node.");
            }
            this.adg(0, "");
            return;
        }
        String string2 = this.cqon.awb();
        this.adg(n2, string + (string.indexOf(63) >= 0 ? "&" : "?") + "account_id=" + this.cqon.aei() + "&character_id=" + this.cqon.getGUID().getObjectSpaceGUID() + (String)(string2 == null || string2.length() == 0 ? "" : "&character_name=" + rse.cnw(string2)));
    }

    private static String cnw(String string) {
        return URLEncoder.encode((String)string, (Charset)StandardCharsets.UTF_8);
    }

    private void adg(int n, String string) {
        if (this.cqon.axt() <= 0) {
            return;
        }
        rsj rsj2 = (rsj)this.MessageDelegator.aap(12862, this.GUID, net.aal(net.bpct, this.cqon.axt(), this.cqon.getGUID().getObjectSpaceGUID()));
        rsj2.cqqv = n;
        rsj2.cqqw = string;
        this.MessageDelegator.abd(rsj2);
    }

    private static int aaj(noj noj2) {
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof non) {
            return (int)((non)noj2).sqj();
        }
        return Integer.parseInt(rse.aak(noj2).trim());
    }

    private static String aak(noj noj2) {
        if (noj2 == null || noj2.sqi()) {
            return "";
        }
        return ((noq)noj2).exk();
    }

    static {
        cqom = Collections.synchronizedSet(new HashSet());
    }
}

