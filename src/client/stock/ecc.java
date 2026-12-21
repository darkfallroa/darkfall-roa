// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ecc
extends cgf {
    private static final int abnj = 0;
    private static final int abnk = 1;
    private int ese;
    private final Map abnl = ner.rzk();
    private final eby abnm;

    public ecc(eby eby2) {
        this.abnm = eby2;
    }

    public boolean aab(Map map2, SFGUID sFGUID) {
        String string;
        ebx ebx2 = null;
        String string2 = (String)map2.get("RemoteHost");
        if (string2 == null) {
            nhv.aav(5, "SFWebGateClanManager", "handleClanRequests() Remote Host is missing!!");
            assert (false);
            return false;
        }
        if (map2.containsKey("CharacterKey")) {
            string = (String)map2.get("CharacterKey");
            if (string != null) {
                ebx2 = this.abnm.aty(string);
            }
            if (ebx2 == null) {
                ebx2 = this.abnm.abd(string, string2);
            }
        } else if (map2.containsKey("SessionKey")) {
            string = (String)map2.get("SessionKey");
            ebx2 = this.abnm.atx(string);
        }
        if (ebx2 != null) {
            string = ebx2.kkz();
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial remote host is missing!");
                assert (false);
                return false;
            }
            if (!string2.equals(string)) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial Remote host and Remote Host Not Matching!");
                this.abnm.atz(ebx2.klf());
                return false;
            }
            this.aaa(ebx2, map2, sFGUID);
            return true;
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13828: 
            case 13830: {
                if (!(sFMessageBase instanceof ekp)) {
                    assert (false);
                    break;
                }
                this.aaa((ekp)((Object)sFMessageBase));
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ekp ekp2) {
        ecf ecf2 = (ecf)this.abnl.get(ekp2.hqo());
        if (ecf2 == null) {
            assert (false);
            return;
        }
        switch (((SFMessageBase)((Object)ekp2)).kor()) {
            case 13828: {
                ecf2.abny = ((ezv)ekp2).auz();
                ecf2.dqc = ((ezv)ekp2).awc();
                ecf2.fyk = ((ezv)ekp2).btf();
                ecf2.drr = ((ezv)ekp2).kuk();
                break;
            }
            case 13830: {
                ecf2.abnz = ((fdp)ekp2).kwp();
                break;
            }
            default: {
                assert (false) : "WTF!";
                break;
            }
        }
        switch (ecf2.aboa) {
            case 0: {
                ecf2.aboa = 1;
                break;
            }
            case 1: {
                this.abnl.remove(ekp2.hqo());
                this.aaa(ecf2);
                break;
            }
            default: {
                assert (false) : "WTF!";
                break;
            }
        }
    }

    private void aaa(ecf ecf2) {
        ece ece2 = eea.aab(ecf2);
        if (ece2 == null) {
            return;
        }
        ece2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ece2);
        ece2.eck();
    }

    private void aaa(ebx ebx2, Map map2, SFGUID sFGUID) {
        ecf ecf2 = new ecf();
        ecf2.abob = ebx2;
        ecf2.ablf = map2;
        ecf2.aok = sFGUID;
        ecf2.abnz = -1;
        ecf2.abny = null;
        ecf2.dqc = null;
        ecf2.aboa = 0;
        this.abnl.put(++this.ese, ecf2);
        ezu ezu2 = (ezu)this.MessageDelegator.aap(13827, this.GUID, ebx2.kle());
        ezu2.blt(this.ese);
        this.MessageDelegator.abd(ezu2);
        fdo fdo2 = (fdo)this.MessageDelegator.aap(13829, this.GUID, ebx2.kle());
        fdo2.blt(this.ese);
        this.MessageDelegator.abd(fdo2);
    }
}

