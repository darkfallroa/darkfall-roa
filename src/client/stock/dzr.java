// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class dzr
extends cgf {
    private dzo aarx = null;
    private dzp aasa = null;

    public dzr(dzo dzo2) {
        this.aarx = dzo2;
    }

    public boolean aao(SFMessageBase sFMessageBase) {
        if (this.aasa.aao(sFMessageBase)) {
            return true;
        }
        switch (sFMessageBase.kor()) {
            case 3585: 
            case 3586: 
            case 3587: 
            case 3599: 
            case 3600: 
            case 3601: 
            case 3602: 
            case 3604: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aasa = new dzp(this.aarx);
        this.aasa.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.aasa);
    }

    @Override
    public void cleanUp() {
        if (this.aasa != null) {
            this.MessageDelegator.aoi(this.aasa.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        boolean bl = false;
        if (this.aasa.aao(sFMessageBase)) {
            this.aasa.receiveMessage(sFMessageBase);
            bl = true;
        }
        switch (sFMessageBase.kor()) {
            case 3585: {
                this.aaa((gta)sFMessageBase);
                bl = true;
                break;
            }
            case 3586: {
                this.aaa((gth)sFMessageBase);
                bl = true;
                break;
            }
            case 3587: {
                this.aaa((gti)sFMessageBase);
                bl = true;
                break;
            }
            case 3601: {
                this.aaa((gtf)sFMessageBase);
                bl = true;
                break;
            }
            case 3602: {
                this.aaa((gtg)sFMessageBase);
                bl = true;
                break;
            }
            case 3604: {
                this.aaa((gtn)sFMessageBase);
                bl = true;
                break;
            }
            case 3599: {
                this.aaa((gsz)sFMessageBase);
                bl = true;
            }
        }
        if (!bl) {
            nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled Message Received!!!... Message = " + String.valueOf(sFMessageBase));
            super.receiveMessage(sFMessageBase);
            assert (false);
        }
    }

    private void aaa(gta gta2) {
        if (gta2.zdi == null || gta2.esz == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanBankLogMessage() : Invalid Message Parameters!!!... ItemsForLogging = " + String.valueOf(gta2.zdi) + "... ClanGUID = " + String.valueOf(gta2.esz));
            assert (false);
            return;
        }
        for (cei cei2 : gta2.zdi) {
            String string = SFGamelogicInfo.sby().dww(cei2.oqx);
            String string2 = dzs.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gta2.esz, gta2.aej().getObjectSpaceGUID(), string, (cei2.oqz ? 1 : -1) * cei2.oqy, gta2.ahx, gta2.ObjectType, gta2.aayw);
            if (string2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanBankLogMessage() : Failed to generate an SQL statement for clan bank log message!!!... Message = " + String.valueOf(gta2));
                assert (false);
                return;
            }
            this.aarx.aaa(new dzx(string2));
        }
    }

    private void aaa(gth gth2) {
        String string = dzs.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gth2.esz, gth2.ajvf.getObjectSpaceGUID(), gth2.ljp.getObjectSpaceGUID(), gth2.ajvg, gth2.ajvh);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanMemberMessage() : Failed to generate an SQL statement to insert a clan membership transaction!!!... Message = " + String.valueOf(gth2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gti gti2) {
        String string = dzs.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gti2.ajvi, gti2.ajvj, gti2.ajvk.getObjectSpaceGUID(), gti2.agqj);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanPoliticsMessage() : Failed to generate an SQL statement to insert a clan politics transaction!!!... Message = " + String.valueOf(gti2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gtf gtf2) {
        String string = null;
        if (gtf2.ajvc) {
            string = dzs.aaa((int)gtf2.ldq, gtf2.ahev, gtf2.eer, gtf2.ahx, gtf2.ObjectType, gtf2.ajvb);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanCityHamletMessage() : Failed to generate an SQL statement to insert a holding ownership transaction!!!... Message = " + String.valueOf(gtf2));
                assert (false);
                return;
            }
        } else {
            string = dzs.aab(gtf2.ahev, gtf2.ahew, gtf2.eer, gtf2.ahx, gtf2.ObjectType);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanCityHamletMessage() : Failed to generate an SQL statement to insert a holding founding!!!... Message = " + String.valueOf(gtf2));
                assert (false);
                return;
            }
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gtg gtg2) {
        String string = dzs.aaa(gtg2.ajvd, gtg2.eer, gtg2.ahx, gtg2.ObjectType, SFGamelogicInfo.sby().dww(gtg2.kwr), SFResourceConstants.brx(gtg2.kwr), gtg2.ajve, new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()));
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanElementMessage() : Failed to generate an SQL statement to insert a clan holding structure history entry!!!... Message = " + String.valueOf(gtg2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gtn gtn2) {
        String string = dzs.aaa(gtn2.esz, gtn2.fjk, gtn2.lzm, gtn2.lzo, gtn2.ljp.getObjectSpaceGUID(), gtn2.lzn, new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtn2.agoz);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanElementMessage() : Failed to generate an SQL statement to insert a clan fortress history entry!!!... Message = " + String.valueOf(gtn2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gsz gsz2) {
        if (gsz2.ajud.agbe == null || gsz2.ajud.agbe.length == 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsChatNotificationMessage() : Chat parameters are missing!!!... Message = " + String.valueOf(gsz2));
            assert (false);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("");
        for (int i = 1; i < gsz2.ajud.agbe.length; ++i) {
            stringBuffer.append(gsz2.ajud.agbe[i].fjh() + (i < gsz2.ajud.agbe.length - 1 ? ":::" : ""));
        }
        String string = dzs.aaa(gsz2.esz, new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gsz2.ajud.ehp().ordinal(), gsz2.ajud.agbe[0].fjh(), stringBuffer.toString());
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsChatNotificationMessage() : Failed to generate an SQL statement to insert an entry into all clan events!!!... Message = " + String.valueOf(gsz2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }
}

