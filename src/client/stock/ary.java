// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ary
extends cgf
implements cgi,
cgj {
    private cxz gij;
    private cxz gik;
    private List gil = ner.rzj();
    private Map gim = ner.rzk();
    private List gin = ner.rzj();
    private boolean gio = false;
    private boolean gip = false;
    private boolean giq = false;
    private int gir = 0;
    private SFVector3 gis;
    private nir git;
    private static final SFVector3 giu = new SFVector3(0.0, -1.0, 0.0);
    private static final float giv = 0.5f;
    private static final float giw = 1.0f;
    private static final float gix = 0.75f;
    private static final float giy = 10.0f;
    private double giz;
    private double gja;
    private double gjb;
    private double gjc;
    private double gjd;
    private static final double gje = 7200.0;
    private static final int gjf = 98;
    private static final double gjg = 180.0;
    private static final double gjh = 5.0;
    private static final float gji = 200.0f;
    private final aiq gjj;

    public ary(aiq aiq2) {
        this.gjj = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.gij == null) {
            return;
        }
        if (this.gio) {
            return;
        }
        if (this.giq) {
            double d = 5.0 - (sFGameTime.TotalTime - this.gjd);
            if (d > 0.0) {
                return;
            }
            this.giq = false;
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RACE_STARTED, this.gij.gdz().gav(), this.gjj.awa());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RACE_STARTED);
            this.gip = true;
            return;
        }
        if (!this.gin.isEmpty()) {
            double d = 180.0 - (sFGameTime.TotalTime - this.gjc);
            if (d > 0.0) {
                return;
            }
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RACE_OVER, this.gij.gdz().gav(), this.gjj.awa());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RACE_OVER);
            int n = 1;
            for (nlg nlg2 : this.gin) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RESULT_LIST, this.gij.gdz().gav(), nlg2, new nmc(Integer.toString(n)));
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RESULT_LIST, nlg2, new nmc(Integer.toString(n)));
                ++n;
            }
            this.gip = false;
            this.gin.clear();
            this.gim.clear();
            return;
        }
        double d = 7200.0 - (sFGameTime.TotalTime - this.giz);
        if (d < 0.0) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_REMOVING_TIME_OUT, this.gij.gdz().gav(), this.gjj.avx(), this.gjj.avz());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_REMOVING_TIME_OUT);
            this.byl();
            this.gip = false;
            this.gim.clear();
            this.gin.clear();
            return;
        }
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFVector3 sFVector3, nlg ... nlgArray) {
        eud eud2 = (eud)this.MessageDelegator.aap(2347, this.getGUID(), net.bozb);
        eud2.aaf(sFChatConstants$ChatNotificationType);
        eud2.agbe = nlgArray;
        eud2.agbk = sFVector3;
        eud2.SphereRadius = 200.0f;
        this.MessageDelegator.abd(eud2);
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            case 27141: {
                this.aaa((hcb)sFMessageBase, cgf2);
                return true;
            }
            case 27142: {
                this.aaa((hbu)sFMessageBase, cgf2);
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26370: {
                this.aaa((fjj)sFMessageBase);
                break;
            }
            case 27138: {
                this.aaa((hbx)sFMessageBase);
                break;
            }
            case 27140: {
                this.aaa((hbv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hcb hcb2, cgf cgf2) {
        assert (hcb2.akgg != null);
        assert (hcb2.dqz != null);
        assert (hcb2.dra != null);
        if (!this.gip) {
            return;
        }
        if (this.gij == null) {
            assert (false);
            return;
        }
        assert (cgf2 != null);
        if (!(cgf2 instanceof cxz)) {
            assert (false);
            return;
        }
        cxz cxz2 = (cxz)cgf2;
        int n = this.aaa(cxz2);
        if (n < 0) {
            assert (false);
            return;
        }
        ngj ngj2 = (ngj)this.gim.get(hcb2.akgg);
        if (ngj2 == null) {
            if (n != 0) {
                return;
            }
            this.gim.put(hcb2.akgg, new ngj(0));
            cxz2.bhq(SFSpecialEffectConstants.ygx);
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PLAYER_PASSED_FIRST_GATE, cxz2.gdz().gav(), hcb2.awa(), this.gjj.awa());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PLAYER_PASSED_FIRST_GATE, hcb2.awa());
            return;
        }
        if (ngj2 != null && ngj2.sfm() != n - 1) {
            return;
        }
        ngj2.setValue(n);
        if (cxz2 != this.gik) {
            cxz2.bhq(SFSpecialEffectConstants.ygx);
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PLAYER_PASSED_MIDDLE_GATE, cxz2.gdz().gav(), hcb2.awa(), new nmc(Integer.toString(n + 1)), this.gjj.awa());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PLAYER_PASSED_MIDDLE_GATE, hcb2.awa(), new nmc(Integer.toString(n + 1)));
            return;
        }
        assert (cxz2 == this.gik);
        if (this.gin.isEmpty()) {
            cxz2.bhq(SFSpecialEffectConstants.ygz);
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_WINNER_PASSED_END_GATE, cxz2.gdz().gav(), hcb2.awa(), this.gjj.awa());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_WINNER_PASSED_END_GATE, hcb2.awa());
            this.gjc = this.MessageDelegator.fcs().TotalTime;
        } else {
            cxz2.bhq(SFSpecialEffectConstants.ygx);
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PLAYER_PASSED_END_GATE, cxz2.gdz().gav(), hcb2.awa(), this.gjj.awa());
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PLAYER_PASSED_END_GATE, hcb2.awa());
        }
        this.gin.add(hcb2.awa());
    }

    private void aaa(hbu hbu2, cgf cgf2) {
        assert (hbu2.mvx != null);
        if (!this.gjj.getGUID().equals(hbu2.mvx)) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), hbu2.mvx);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CAN_NOT_ACTIVATE_NOT_OWNER);
            this.MessageDelegator.abd(euj2);
            return;
        }
        if (this.gio || this.giq || this.gip || this.gik == null) {
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CAN_NOT_ACTIVATE_AT_THIS_POINT);
            return;
        }
        this.giq = true;
        this.gjd = this.MessageDelegator.fcs().TotalTime;
        this.gij.bhq(SFSpecialEffectConstants.ygy);
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_RACE_STARTING_SOON, this.gij.gdz().gav(), this.gjj.awa(), new nmc(Integer.toString(5)));
        this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_RACE_STARTING_SOON, new nmc(Integer.toString(5)));
    }

    private int byk() {
        int n = 0;
        if (this.gij != null) {
            ++n;
        }
        if (this.gik != null) {
            ++n;
        }
        return n + this.gil.size();
    }

    private int aaa(cxz cxz2) {
        int n = 0;
        if (cxz2 == this.gij) {
            return n;
        }
        n = 1;
        for (cxz cxz3 : this.gil) {
            if (cxz3 == cxz2) {
                return n;
            }
            ++n;
        }
        if (cxz2 == this.gik) {
            return n;
        }
        return -1;
    }

    public void akt(int n) {
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfn)) {
            assert (false);
            return;
        }
        if (!this.gjj.awu()) {
            return;
        }
        if (this.gjj.axi() == null) {
            return;
        }
        if (this.gjj.axi().gdz() == null) {
            return;
        }
        if (this.gjj.axi().gdz().gaw() == null) {
            return;
        }
        if (this.gjj.axi().hfk() == null) {
            return;
        }
        if (this.gjj.axi().hfk().goy() == null) {
            return;
        }
        if (this.gjj.axi().hfk().goy().gnm() != 6) {
            return;
        }
        if (this.gjj.axi().hfk().goy().gnl() != 1) {
            return;
        }
        if (this.gjj.axi().hfk().goy().gnn() != 1) {
            return;
        }
        if (this.gjj.axi().hfk().goy().gni() != 3) {
            return;
        }
        if (this.gio) {
            return;
        }
        if (this.gjj.axi().gdz().gaw().y < -1000.0f) {
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_IN_DUNGEON);
            return;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfp)) {
            if (this.gij != null) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_ALREADY_HAVE_A_START_FLAG_PLACED);
                return;
            }
            this.aku(n);
        } else if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfr)) {
            if (this.gij == null) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_NEED_START_FLAG_BEFORE_MIDDLE_FLAG);
                return;
            }
            if (this.gik != null) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_MIDDLE_FLAG_AFTER_END_FLAG);
                return;
            }
            if (this.gil.size() >= 98) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_MAXIMUM_NUMBER_OF_FLAGS_REACHED);
                return;
            }
            this.aku(n);
        } else if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfq)) {
            if (this.gij == null) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_END_FLAG_BEFORE_START_FLAG);
                return;
            }
            if (this.gik != null) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_ALREADY_HAVE_END_FLAG);
                return;
            }
            if (this.gil.isEmpty()) {
                this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_CANT_PLACE_END_FLAG_WITHOUT_MIDDLE_FLAGS);
                return;
            }
            this.aku(n);
        } else {
            assert (false);
            return;
        }
    }

    private boolean abn(SFVector3 sFVector3) {
        if (this.gij != null) {
            if (this.gij.gdz() == null || this.gij.gdz().gaw() == null) {
                return false;
            }
            SFVector3 sFVector32 = this.gij.gdz().gav();
            sFVector32.subtract(sFVector3);
            if (sFVector32.length() < 10.0f) {
                return false;
            }
        }
        for (cxz cxz2 : this.gil) {
            if (cxz2.gdz() == null || cxz2.gdz().gaw() == null) {
                return false;
            }
            SFVector3 sFVector33 = cxz2.gdz().gav();
            sFVector33.subtract(sFVector3);
            if (!(sFVector33.length() < 10.0f)) continue;
            return false;
        }
        return true;
    }

    private void aku(int n) {
        this.gir = n;
        if (this.byn() <= 0) {
            assert (false);
            return;
        }
        this.gio = true;
        SFVector3 sFVector3 = this.gjj.axi().gdz().gav();
        this.git = this.gjj.axi().gdz().gax();
        sFVector3.y += 0.5f;
        this.abm(sFVector3);
    }

    private void byl() {
        if (this.gij != null) {
            fjk fjk2 = (fjk)this.MessageDelegator.aap(26371, this.getGUID(), net.bpgt);
            fjk2.ahne = this.gij.gdz().gav();
            fjk2.gdu = this.akv(this.gij.getResourceType());
            this.MessageDelegator.abd(fjk2);
            this.aab(this.gij);
            this.gij = null;
        }
        for (cxz cxz2 : this.gil) {
            this.aab(cxz2);
        }
        this.gil.clear();
        if (this.gik != null) {
            this.aab(this.gik);
            this.gik = null;
        }
    }

    private void aab(cxz cxz2) {
        assert (cxz2 != null);
        hca hca2 = (hca)this.MessageDelegator.aap(27139, this.getGUID(), net.bpbd);
        hca2.ahmv = false;
        hca2.eer = cxz2.getGUID();
        this.MessageDelegator.abd(hca2);
    }

    private void abm(SFVector3 sFVector3) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(giu);
        mhp2.setLength(0.75f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.ResourceTypes == null) {
            this.gio = false;
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            this.gio = false;
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        int n = -1;
        float f = Float.MAX_VALUE;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk || !(mrn2.bldl[i] < f)) continue;
            f = mrn2.bldl[i];
            n = i;
        }
        if (n < 0) {
            this.gio = false;
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        this.gis = mrn2.aghs[n];
        if (!this.abn(this.gis)) {
            this.gio = false;
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_TOO_CLOSE_TO_OTHER_FLAGS);
            return;
        }
        if (SFGamelogicInfo.sby().adz(this.gir, SFResourceConstants.vfp)) {
            fji fji2 = (fji)this.MessageDelegator.aap(26369, this.getGUID(), net.bpgt);
            fji2.ahne = this.gis;
            fji2.gdu = this.gir;
            this.MessageDelegator.abd(fji2);
            return;
        }
        this.bym();
    }

    private void aaa(fjj fjj2) {
        assert (fjj2.agn != 0);
        assert (this.gio);
        assert (this.gir > 0);
        if (fjj2.agn != 3) {
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_TOO_MANY_STARTING_FLAGS_IN_AREA);
            this.gio = false;
            return;
        }
        assert (fjj2.agn == 3);
        this.bym();
    }

    private void bym() {
        if (!this.gjj.axi().hag().fgb().fmk().acv(this.gir, 1)) {
            this.gio = false;
            return;
        }
        hbw hbw2 = (hbw)this.MessageDelegator.aap(27137, this.getGUID(), net.bpbd);
        hbw2.Position = this.gis;
        hbw2.Rotation = this.git;
        hbw2.ResourceType = this.byn();
        hbw2.azi(true);
        hbw2.bji(null);
        this.MessageDelegator.abd(hbw2);
    }

    private int byn() {
        String string = SFGamelogicInfo.sby().dww(this.gir);
        if (string == null) {
            assert (false);
            return -1;
        }
        return SFGamelogicInfo.sby().arm(string.replace(" Item", ""));
    }

    private int akv(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            assert (false);
            return -1;
        }
        return SFGamelogicInfo.sby().arm(string + " Item");
    }

    private void aaa(hbv hbv2) {
        hcb hcb2 = (hcb)this.MessageDelegator.aap(27141, this.getGUID(), hbv2.akgd);
        hcb2.akgg = this.gjj.getGUID();
        hcb2.dqz = this.gjj.avw();
        hcb2.dra = this.gjj.avy();
        this.MessageDelegator.abd(hcb2);
    }

    private void aaa(hbx hbx2) {
        if (hbx2.akge == null) {
            assert (false);
            return;
        }
        if (SFGamelogicInfo.sby().adz(this.gir, SFResourceConstants.vfp)) {
            this.gij = hbx2.akge;
            this.giz = this.MessageDelegator.fcs().TotalTime;
            this.gjb = this.MessageDelegator.fcs().TotalTime;
        } else if (SFGamelogicInfo.sby().adz(this.gir, SFResourceConstants.vfr)) {
            this.gil.add(hbx2.akge);
            this.gjb = this.MessageDelegator.fcs().TotalTime;
        } else if (SFGamelogicInfo.sby().adz(this.gir, SFResourceConstants.vfq)) {
            this.gik = hbx2.akge;
            this.gja = this.MessageDelegator.fcs().TotalTime;
            this.gjb = this.MessageDelegator.fcs().TotalTime;
            this.gjj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRACK_FLAG_PERSONAL_PRESS_USE_TO_START_RACE);
        } else assert (false);
        this.aac(hbx2.akge);
    }

    private void aac(cxz cxz2) {
        this.gio = false;
        cxz2.aab(this);
        cxz2.hkr();
        int n = this.aaa(cxz2);
        cxz2.ape(Integer.toString(++n));
        cxz2.aoh(Integer.toString(n) + " " + this.gjj.awb());
    }
}

