// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.kills.SFStatsDBOKills;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class eaa
extends cgf {
    private int oei = 0;
    private dzo aarx = null;
    private final Map aaua = ner.rzk();

    public eaa(dzo dzo2) {
        this.aarx = dzo2;
    }

    public boolean aao(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3588: 
            case 3589: 
            case 3590: 
            case 3591: 
            case 3592: 
            case 3606: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 3589: {
                this.aaa((gtr)sFMessageBase);
                break;
            }
            case 3590: {
                this.aaa((gtt)sFMessageBase);
                break;
            }
            case 3588: {
                this.aaa((gto)sFMessageBase);
                break;
            }
            case 3591: {
                this.aaa((gts)sFMessageBase);
                break;
            }
            case 3592: {
                this.aaa((gtw)sFMessageBase);
                break;
            }
            case 3606: {
                this.aaa((gtl)sFMessageBase);
                break;
            }
            case 11034: {
                if (((gxy)sFMessageBase).lpb() != 12812) break;
                gtp gtp2 = (gtp)this.aaua.remove(((gxy)sFMessageBase).lpc());
                nhv.aav(5, this.getClass().getName(), "receiveMessage() : " + String.valueOf(gtp2.getClass()) + " Failed");
                assert (false);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled Message Received!!!... Message = " + String.valueOf(sFMessageBase));
                super.receiveMessage(sFMessageBase);
                assert (false);
                return;
            }
        }
    }

    private void aay(SFGUID sFGUID, int n) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        ery2.blt(n);
        ery2.avf(true);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        gtp gtp2 = (gtp)this.aaua.remove(erz2.hqo());
        if (gtp2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleCharacterNamedPropertiesResponseMessage() : No requesting message found for received response message!!!... Response = " + String.valueOf(erz2));
            assert (false);
            return;
        }
        switch (gtp2.kor()) {
            case 3590: {
                this.aaa((gtt)gtp2, erz2);
                break;
            }
            case 3588: {
                this.aaa((gto)gtp2, erz2);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "handleCharacterNamedPropertiesResponseMessage() : Unhandled request message type encountered!!!... Message = " + String.valueOf(gtp2));
                assert (false);
                return;
            }
        }
    }

    private void aaa(gtr gtr2) {
        Object object;
        if (net.cjmc != null) {
            object = (qvn)this.MessageDelegator.aap(37126, gtr2.ess(), net.cjmc);
            ((qvn)object).afoe = gtr2.afoe;
            ((qvn)object).anq = gtr2.anq;
            ((qvn)object).ajvo = gtr2.ajvo;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        if ((object = SFStatsDBOKills.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtr2.afoe.getObjectSpaceGUID(), SFGamelogicInfo.sbz().dww(gtr2.ajvz), SFGamelogicInfo.sby().dww(gtr2.anq), gtr2.ajvo, SFResourceConstants.bry(gtr2.anq))) == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsMonsterKillMessage() : Failed to generate an SQL statement for monster kill message!!!... Message = " + String.valueOf(gtr2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx((String)object));
    }

    private void aaa(gtt gtt2) {
        this.brv(gtt2.afny);
        this.aaua.put(this.oei, gtt2);
        this.aay(gtt2.afny, this.oei++);
    }

    private void brv(SFGUID sFGUID) {
        if (sFGUID == null || net.cjmc == null) {
            return;
        }
        qvo qvo2 = (qvo)this.MessageDelegator.aap(37127, this.getGUID(), net.cjmc);
        qvo2.afny = sFGUID;
        this.MessageDelegator.abd(qvo2);
    }

    private void aaa(gtt gtt2, erz erz2) {
        if (gtt2.ajwf.getObjectSpaceGUID() == gtt2.afny.getObjectSpaceGUID()) {
            String string = SFStatsDBOKills.aaa(gtt2.ajwf.getObjectSpaceGUID(), new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtt2.ajvo);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsPlayerKillMessage() : Failed to generate an SQL statement for player suicide!!!... Message = " + String.valueOf(gtt2));
                assert (false);
                return;
            }
            this.aarx.aaa(new dzx(string));
        } else {
            String string = SFStatsDBOKills.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtt2.ajwf.getObjectSpaceGUID(), SFDarkfallConstants.aar(gtt2.ajwa), SFDarkfallConstants.aaq(gtt2.ajwa), gtt2.ajwi, SFGamelogicInfo.sbz().dww(gtt2.ajvz), gtt2.afny.getObjectSpaceGUID(), SFDarkfallConstants.aar(gtt2.anq), SFDarkfallConstants.aaq(gtt2.anq), erz2.awc(), gtt2.ajvo);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsPlayerKillMessage() : Failed to generate an SQL stored procedure call to update PvP tables!!!... Message = " + String.valueOf(gtt2));
                assert (false);
                return;
            }
            this.aarx.aaa(new dzx(string));
        }
    }

    private void aaa(gto gto2) {
        this.aaua.put(this.oei, gto2);
        this.aay(gto2.nsy, this.oei++);
    }

    private void aaa(gto gto2, erz erz2) {
        Object object;
        if (gto2.ajvt) {
            object = (ery)this.MessageDelegator.aap(12812, gto2.agej, gto2.nsy);
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        if ((object = SFStatsDBOKills.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gto2.agej.getObjectSpaceGUID(), gto2.ajvx, gto2.nsy.getObjectSpaceGUID(), erz2.awc(), gto2.TargetPosition, gto2.ajvt)) == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsGankReviveMessage() : Failed to generate an SQL stored procedure call to update player gank/revive tables!!!... Message = " + String.valueOf(gto2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx((String)object));
        if (gto2.ajvw == null || !gto2.ajvw.equals(gto2.aayw) || gto2.ajvt) {
            return;
        }
        object = SFStatsDBOKills.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gto2.ajvw, gto2.agej.getObjectSpaceGUID(), gto2.nsy.getObjectSpaceGUID());
        if (object == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsGankReviveMessage() : Failed to generate an SQL stored procedure call to update clan member revive tables!!!... Message = " + String.valueOf(gto2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx((String)object));
    }

    private void aaa(gts gts2) {
        this.brv(gts2.afny);
        if (gts2.afny.getObjectSpaceGUID() == gts2.afoe.getObjectSpaceGUID()) {
            String string = SFStatsDBOKills.aaa(gts2.afoe.getObjectSpaceGUID(), new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gts2.ajwb);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsPlayerDiedMessage() : Failed to generate an SQL statement for player suicide!!!... Message = " + String.valueOf(gts2));
                assert (false);
                return;
            }
            this.aarx.aaa(new dzx(string));
        } else {
            String string = SFStatsDBOKills.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gts2.afoe, SFGamelogicInfo.sby().dww(gts2.ajwa), SFGamelogicInfo.sbz().dww(gts2.ajvz), gts2.afny.getObjectSpaceGUID(), gts2.anr, gts2.ajwb);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsPlayerDiedMessage() : Failed to generate an SQL stored procedure call for monster killed player!!!... Message = " + String.valueOf(gts2));
                assert (false);
                return;
            }
            this.aarx.aaa(new dzx(string));
        }
    }

    private void aaa(gtl gtl2) {
        int n;
        this.brv(gtl2.afny);
        if (gtl2.ajvp == null || gtl2.ajvp.length == 0) {
            return;
        }
        if (gtl2.afny == null || gtl2.ajvo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsDeathDropMessage() : Missing required identifying fields; dropping log entry.");
            return;
        }
        Timestamp timestamp = new Timestamp(this.MessageDelegator.kbz().getTimeInMillis());
        String string = eab.aaa(timestamp, n = gtl2.afny.getObjectSpaceGUID(), gtl2.ajvn, gtl2.ajvo, gtl2.ajvp);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsDeathDropMessage() : Failed to generate an SQL stored procedure call for death drop kill!");
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gtw gtw2) {
        String string = null;
        string = SFGamelogicInfo.sby().adz(gtw2.anq, SFResourceConstants.uti) ? SFGamelogicInfo.sby().dww(SFResourceConstants.uti) : (SFGamelogicInfo.sby().adz(gtw2.anq, SFResourceConstants.uxx) ? SFGamelogicInfo.sby().dww(SFResourceConstants.uxx) : (SFGamelogicInfo.sby().adz(gtw2.anq, SFResourceConstants.uub) ? SFGamelogicInfo.sby().dww(SFResourceConstants.uub) : (SFGamelogicInfo.sby().adz(gtw2.anq, SFResourceConstants.utq) ? SFGamelogicInfo.sby().dww(SFResourceConstants.utq) : (SFGamelogicInfo.sby().adz(gtw2.anq, SFResourceConstants.vge) ? SFGamelogicInfo.sby().dww(SFResourceConstants.vge) : (SFGamelogicInfo.sby().adz(gtw2.anq, SFResourceConstants.vgd) ? SFGamelogicInfo.sby().dww(SFResourceConstants.vgd) : "NotInGroup")))));
        String string2 = SFStatsDBOKills.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtw2.afoe.getObjectSpaceGUID(), SFGamelogicInfo.sbz().dww(gtw2.ajvz), string, SFGamelogicInfo.sby().dww(gtw2.anq), SFResourceConstants.brx(gtw2.anq), gtw2.ajvo, dzn.cgv(gtw2.anq));
        if (string2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsResourceKillMessage() : Failed to generate an SQL stored procedure call for resource destroyed!!!... Message = " + String.valueOf(gtw2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string2));
    }
}

