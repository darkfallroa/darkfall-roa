// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ifd
extends kvo {
    public hry apyr;
    final /* synthetic */ iem apys;

    public ifd(iem iem2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2) {
        this.apys = iem2;
        super(kbr2, string, sFPoint, sFSize, nkh2);
    }

    @Override
    public void lzu() {
        if (this.apyr != null) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            nhz nhz2 = null;
            this.apys.mya().aaa(null, this.apyr, linkedList);
            List list = this.apys.aae(this.apyr);
            LinkedList linkedList2 = ner.rzo();
            if (SFGamelogicInfo.sby().adz(this.apyr.Type, SFResourceConstants.ukq) || SFGamelogicInfo.sby().adz(this.apyr.Type, SFResourceConstants.ukr)) {
                boolean bl = false;
                boolean bl2 = false;
                boolean bl3 = false;
                for (nhz nhz3 : list) {
                    boolean bl4;
                    if (nhz3.bszv == null || nhz3.bszv == null) continue;
                    boolean bl5 = ((String)nhz3.bszv).equals("Weight");
                    if (bl5) {
                        linkedList.add(new kdu(this.apys.mya().axba, nfb.bqec.fjh() + ": " + (String)nhz3.bszw));
                        linkedList2.add(nhz3);
                    }
                    if (bl4 = ((String)nhz3.bszv).equals("Nourishment Duration")) {
                        linkedList.add(new kdu(this.apys.mya().axba, nfb.bqfl.fjh() + ": " + (String)nhz3.bszw));
                        linkedList2.add(nhz3);
                    }
                    if (((String)nhz3.bszv).contains(nfb.bqfs.fjh())) {
                        linkedList.add(new kdu(this.apys.mya().axba, (String)nhz3.bszv + " " + (String)nhz3.bszw));
                        linkedList2.add(nhz3);
                    }
                    if (((String)nhz3.bszv).contains(nfb.bqft.fjh())) {
                        linkedList.add(new kdu(this.apys.mya().axba, (String)nhz3.bszv + " " + (String)nhz3.bszw));
                        linkedList2.add(nhz3);
                    }
                    if (!((String)nhz3.bszv).contains(nfb.bqfu.fjh())) continue;
                    linkedList.add(new kdu(this.apys.mya().axba, (String)nhz3.bszv + " " + (String)nhz3.bszw));
                    linkedList2.add(nhz3);
                }
            }
            list.removeAll(linkedList2);
            list.add(new nhz("", ""));
            nhz2 = new nhz("Requirements:", "");
            list.add(nhz2);
            list.addAll(this.apys.aaj(this.apyr));
            for (nhz nhz4 : list) {
                linkedList.add(new kdu(this.apys.mya().axbu, (String)nhz4.bszv + "  " + (String)nhz4.bszw));
            }
            this.axfv.aaa(this.apyr.fja(), linkedList);
            return;
        }
        super.lzu();
    }
}

