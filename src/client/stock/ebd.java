// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ebd
extends ebj {
    public ebd(fcr fcr2) {
        super(fcr2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.abad.kpy();
        this.abac = this.abad.getRequestType();
        if (this.abad.kpy() == null) {
            this.ecm();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.abad.auz())) {
            this.ecm();
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.abad.aej());
        ery2.acom = true;
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        EnumSet enumSet = SFClanRole.decode(erz2.krt(), SFClanRole.class);
        if (!enumSet.contains((Object)SFClanRole.AUDITOR)) {
            this.ecm();
            return;
        }
        String string = "SELECT AcceptMembers,AllowedAlignments,AllowedRaces FROM clan_info WHERE ClanGUID=" + this.abad.kpy().getGUID() + " AND WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray.length == 1) {
            noj[] nojArray = nopArray[0].sqn();
            assert (nohArray.length == nojArray.length);
            if (nojArray.length == 3) {
                try {
                    Object object;
                    this.abao = Integer.parseInt(nojArray[0].toString());
                    String string = nojArray[1].toString();
                    if (string != null && !string.equals("null")) {
                        object = new StringTokenizer(string, ":", false);
                        int n = 0;
                        this.abam = new int[((StringTokenizer)object).countTokens()];
                        while (((StringTokenizer)object).hasMoreTokens()) {
                            int n2;
                            String string2 = ((StringTokenizer)object).nextToken();
                            this.abam[n] = n2 = Integer.parseInt(string2);
                            ++n;
                        }
                    }
                    if ((object = nojArray[2].toString()) != null && !((String)object).equals("null")) {
                        StringTokenizer stringTokenizer = new StringTokenizer((String)object, ":", false);
                        int n = 0;
                        this.aban = new int[stringTokenizer.countTokens()];
                        while (stringTokenizer.hasMoreTokens()) {
                            int n3;
                            String string3 = stringTokenizer.nextToken();
                            this.aban[n] = n3 = Integer.parseInt(string3);
                            ++n;
                        }
                    }
                }
                catch (NumberFormatException numberFormatException) {
                }
                catch (NullPointerException nullPointerException) {
                    // empty catch block
                }
            }
        }
        this.kjc();
        this.ecm();
    }

    @Override
    protected void ecm() {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.ecm();
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

