// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGamelogicInfo;

public class mxo
extends nhf {
    public static final String boai = "PD";
    public static final String boaj = ";";
    public static final String boak = "#";
    public static final int boal = 1;
    private int boam = 0;
    private SFObjectSpaceManager ekq = null;

    public mxo(int n, int n2) {
        super(n, n2);
    }

    public mxo(int n, int n2, SFObjectSpaceManager sFObjectSpaceManager) {
        super(n);
        this.boam = n2;
        this.ekq = sFObjectSpaceManager;
        assert (this.boam > 0);
        assert (this.ekq != null);
    }

    public final void rvv() {
        if (this.btic.isEmpty()) {
            return;
        }
        String string = null;
        String string2 = null;
        for (int i = 0; i < this.btic.size(); ++i) {
            string = ((String)this.btic.get(i)).trim();
            string2 = this.bpe(string);
            if (string2.equals(boai)) {
                this.bpf(string.substring(boai.length(), string.length()));
                continue;
            }
            this.acb(5, "checkReceivedMessages() Message has invalid messagetype: '" + string2 + "'");
        }
        this.btic.clear();
    }

    private String bpe(String string) {
        int n = string.indexOf(boak);
        if (n < 0) {
            return string;
        }
        return string.substring(0, n);
    }

    public final void abz(int n, String string) {
        StringBuilder stringBuilder = new StringBuilder(boai);
        stringBuilder.append(boak);
        stringBuilder.append(n);
        stringBuilder.append(boak);
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        this.brg("sendPaperdollMessage() Sending: " + string2);
        this.brh(string2);
    }

    private void bpf(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, boak, false);
        int n = Integer.parseInt(stringTokenizer.nextToken());
        String string2 = stringTokenizer.nextToken();
        if (n <= 0) {
            this.acb(5, "handlePaperdollMessage() ResourceType is invalid.");
            return;
        }
        if (string2 == null || string2.trim().equals("")) {
            this.acb(5, "handlePaperdollMessage() FileName is null.");
            return;
        }
        Map map2 = SFGamelogicInfo.dxa(n);
        if (map2 == null) {
            this.acb(5, "handlePaperdollMessage() No PaperdollItemMap is mapped to resourcetype '" + SFGamelogicInfo.sby().dww(n) + "'");
            return;
        }
        map2.clear();
        this.brg("handlePaperdollMessage() Reloading file '" + string2 + "' for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
        try {
            String string3 = "xml-files/common/paperdoll/" + string2;
            lxk lxk2 = new lxk();
            lxk2.aab(string3, map2);
        }
        catch (acf acf2) {
            // empty catch block
        }
    }
}

