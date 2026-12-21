// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class bvm
extends cgf
implements cgj {
    private final bvt ney;
    private cvk nez;
    private List nfa = ner.rzj();
    private int nfb = 0;
    private Set nfc = ner.rzl();
    private LinkedList jpn = ner.rzo();
    private static int nfd = 0;
    private static int nfe = 1;
    cys nff = new cys(true);

    public bvm(bvt bvt2) {
        this.ney = bvt2;
    }

    public void aad(String string, SFGUID sFGUID) {
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8451: {
                this.aaa((fqm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fao();
    }

    private void fao() {
        if (this.jpn.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpn.iterator();
        while (iterator.hasNext()) {
            cyl cyl2 = (cyl)iterator.next();
            if (!cyl2.gdz().isReadyToRun() || !this.nez.gdz().isReadyToRun()) continue;
            cyl2.axp(this.nez.getGUID());
            cyl2.axr(this.nez.gdz().gau());
            cyl2.axq(this.nez.gdz().getGUID());
            iterator.remove();
            cyl2.hkz();
            cyl2.hlb();
            this.nfc.add(cyl2);
        }
    }

    public final void aaa(cvk cvk2) {
        this.nez = cvk2;
    }

    public void fap() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = string.replace(" Base", " Cannon");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        Map map2 = afl.acb(this.nez.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n2 = afl.aca("AttachPoint Fortress Gun 01");
        if (n2 >= 0) {
            afk afk2;
            for (int i = 0; i < 4 && (afk2 = (afk)map2.get(stringArray[n2 + i])) != null; ++i) {
                this.nfb = i + 1;
            }
        } else assert (false);
        assert (this.nfb > 0);
        fql fql2 = (fql)this.MessageDelegator.aap(8449, this.getGUID(), net.bozw);
        fql2.aai(n);
        fql2.coq(this.nfb);
        fql2.axa(false);
        fql2.avn(true);
        fql2.bgj(this.getGUID());
        this.MessageDelegator.abd(fql2);
    }

    private void aaa(fqm fqm2) {
        assert (fqm2.lda() != null);
        assert (fqm2.lda().length > 0);
        for (int i = 0; i < fqm2.lda().length; ++i) {
            assert (fqm2.lda()[i] != null);
            assert (fqm2.lda()[i] instanceof cyl);
            cyl cyl2 = (cyl)fqm2.lda()[i];
            cjc cjc2 = cyl2.gwc();
            cyl2.axp(this.nez.getGUID());
            cyl2.axr(this.nez.gdz().gau());
            cyl2.axq(this.nez.gdz().getGUID());
            cjc2.ado(this.nez.gdz().gav());
            cjc2.aag(this.nez.gdz().gax());
            cyl2.aae(cjc2);
            this.MessageDelegator.aaa(cyl2);
            this.jpn.add(cyl2);
        }
        if (fqm2.lda().length == 3) {
            this.aab(fqm2.lda());
        } else {
            this.aaa(fqm2.lda());
        }
    }

    public void faq() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = string.replace(" Base", " Cannon");
        string = string.replace("Sea", "Land");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        Map map2 = afl.acb(this.nez.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n2 = afl.aca("AttachPoint Fortress Gun 05");
        if (n2 >= 0) {
            for (int i = 0; i < 3; ++i) {
                afk afk2 = (afk)map2.get(stringArray[n2 + i]);
                if (afk2 == null) continue;
                this.nfb = i + 1;
            }
        } else assert (false);
        assert (this.nfb > 0);
        fql fql2 = (fql)this.MessageDelegator.aap(8449, this.getGUID(), net.bozw);
        fql2.aai(n);
        fql2.coq(this.nfb);
        fql2.axa(false);
        fql2.avn(true);
        fql2.bgj(this.getGUID());
        this.MessageDelegator.abd(fql2);
    }

    private void aaa(cyj[] cyjArray) {
        assert (this.nez.gdz() != null);
        Map map2 = afl.acb(this.nez.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n = afl.aca("AttachPoint Fortress Gun 01");
        int n2 = afl.aca("AttachPoint Fortress Gun 01 Player");
        assert (n2 >= 0);
        for (int i = 0; i < cyjArray.length; ++i) {
            afk afk2 = (afk)map2.get(stringArray[n + i]);
            afk afk3 = (afk)map2.get(stringArray[n2 + i]);
            assert (afk2 != null);
            assert (afk3 != null);
            cyj cyj2 = cyjArray[i];
            cyj2.aer(afk2.amy());
            nir nir2 = new nir(afk2.getRotation());
            cyj2.aat(nir2);
            cyj2.aex(afk3.amy());
            cyj2.aaz(new nir(afk3.getRotation()));
        }
    }

    private void aab(cyj[] cyjArray) {
        assert (this.nez.gdz() != null);
        Map map2 = afl.acb(this.nez.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n = afl.aca("AttachPoint Fortress Gun 05");
        int n2 = afl.aca("AttachPoint Fortress Gun 05 Player");
        assert (n2 >= 0);
        for (int i = 0; i < cyjArray.length; ++i) {
            afk afk2 = (afk)map2.get(stringArray[n + i]);
            afk afk3 = (afk)map2.get(stringArray[n2 + i]);
            assert (afk2 != null);
            assert (afk3 != null);
            cyj cyj2 = cyjArray[i];
            cyj2.aer(afk2.amy());
            nir nir2 = new nir(afk2.getRotation());
            cyj2.aat(nir2);
            cyj2.aex(afk3.amy());
            cyj2.aaz(new nir(afk3.getRotation()));
        }
    }
}

