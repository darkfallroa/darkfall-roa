// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class lsv {
    private final nmk bhte = new nmk(0, 1, 0);

    public void bgy(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhte);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFGamelogicFunctionRule", node);
            if (list.isEmpty()) {
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    cqt cqt2 = this.acs((Node)list.get(i));
                    if (cqq.bhk(cqt2.que)) {
                        throw new acf("Gamelogicfunctionrule has already been added: " + String.valueOf(cqt2));
                    }
                    cqq.aaa(cqt2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of gamelogicfunctionrule node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void bgz(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhte);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFSkillFunctionRule", node);
            if (list.isEmpty()) {
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    dng dng2 = this.act((Node)list.get(i));
                    if (dho.aei(dng2.SkillType, dng2.hbj)) {
                        throw new acf("Skillfunctionrule has already been added: " + String.valueOf(dng2));
                    }
                    dho.aaa(dng2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of skillfunctionrule node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private cqt acs(Node node) {
        Node node2 = lrq.aad("SFGamelogicFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("GamelogicFunctionName is invalid.");
        }
        int n = cqs.aog(string);
        if (n <= 0) {
            throw new aci("GamelogicFunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFShowDebug", node);
        boolean bl = lrq.abf(node2);
        cqt cqt2 = new cqt();
        cqt2.que = n;
        cqt2.quf = bl;
        return cqt2;
    }

    private dng act(Node node) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n < 0) {
            throw new aci("SkillType is invalid.");
        }
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("SkillFunctionName is invalid.");
        }
        int n2 = SFSkillFunctionConstants.aqz(string);
        if (n2 <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFShowDebug", node);
        boolean bl = lrq.abf(node2);
        dng dng2 = new dng();
        dng2.SkillType = n;
        dng2.hbj = n2;
        dng2.quf = bl;
        return dng2;
    }
}

