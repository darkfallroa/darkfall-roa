// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;

public class kml
extends byh {
    public static final String kAA = "PD";
    public static final String kAB = ";";
    public static final String kAC = "#";
    public static final int kAD = 1;
    private int kAE = 0;
    private SFObjectSpaceManager epH = null;

    public kml(int n2, int n3) {
        super(n2, n3);
    }

    public kml(int n2, int n3, SFObjectSpaceManager sFObjectSpaceManager) {
        super(n2);
        this.kAE = n3;
        this.epH = sFObjectSpaceManager;
        assert (this.kAE > 0);
        assert (this.epH != null);
    }

    public final void ccM() {
        if (this.dpb.isEmpty()) {
            return;
        }
        String string = null;
        String string2 = null;
        for (int i2 = 0; i2 < this.dpb.size(); ++i2) {
            string = ((String)this.dpb.get(i2)).trim();
            string2 = this.qu(string);
            if (string2.equals(kAA)) {
                this.qv(string.substring(kAA.length(), string.length()));
                continue;
            }
            this.n(5, "checkReceivedMessages() Message has invalid messagetype: '" + string2 + "'");
        }
        this.dpb.clear();
    }

    private String qu(String string) {
        int n2 = string.indexOf(kAC);
        if (n2 < 0) {
            return string;
        }
        return string.substring(0, n2);
    }

    public final void w(int n2, String string) {
        StringBuilder stringBuilder = new StringBuilder(kAA);
        stringBuilder.append(kAC);
        stringBuilder.append(n2);
        stringBuilder.append(kAC);
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        this.debug("sendPaperdollMessage() Sending: " + string2);
        this.eM(string2);
    }

    private void qv(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, kAC, false);
        int n2 = Integer.parseInt(stringTokenizer.nextToken());
        String string2 = stringTokenizer.nextToken();
        if (n2 <= 0) {
            this.n(5, "handlePaperdollMessage() ResourceType is invalid.");
            return;
        }
        if (string2 == null || string2.trim().equals("")) {
            this.n(5, "handlePaperdollMessage() FileName is null.");
            return;
        }
        Map map2 = hsj.AL(n2);
        if (map2 == null) {
            this.n(5, "handlePaperdollMessage() No PaperdollItemMap is mapped to resourcetype '" + hsj.bvJ().getName(n2) + "'");
            return;
        }
        map2.clear();
        this.debug("handlePaperdollMessage() Reloading file '" + string2 + "' for resource '" + hsj.bvJ().getName(n2) + "'");
        try {
            String string3 = "xml-files/common/paperdoll/" + string2;
            jtj jtj2 = new jtj();
            jtj2.f(string3, map2);
        }
        catch (iyg iyg2) {
            // empty catch block
        }
    }
}

