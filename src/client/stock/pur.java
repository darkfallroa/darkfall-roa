// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class pur {
    private static final String cboq = SFDarkfallConfig.bprh + "xml-files/server/quests/questtargets.xml";
    private final luo cbor = new luo();
    private final lul cbos = new lul();
    private XStream bhsw;

    public void clear() {
        SFGamelogicInfo.set().clear();
    }

    public void uex() {
        this.clear();
        this.uez();
        this.bhsw = new XStream(new DomDriver());
        this.bhsw.setMode(1001);
        this.bhsw.setClassLoader(NativeClassLoader.Instance);
        this.bhsw.allowTypes(new Class[]{SFQuestTarget.class});
        this.bhsw.processAnnotations(SFQuestTarget.class);
        String string = this.bhsw.toXML(SFGamelogicInfo.set());
        Document document = lrq.bfy(string);
        lrr.aaa(document, new lqo(cboq));
    }

    public void uey() {
        this.bhsw = new XStream(new DomDriver());
        this.bhsw.setClassLoader(NativeClassLoader.Instance);
        this.bhsw.setMode(1001);
        this.bhsw.allowTypes(new Class[]{SFQuestTarget.class});
        this.bhsw.processAnnotations(SFQuestTarget.class);
        String string = "";
        try {
            string = lqq.bez(cboq);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acf(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new acf(iOException);
        }
        Object object = this.bhsw.fromXML(string);
        if (object != null) {
            assert (object instanceof SFQuestTarget);
            SFGamelogicInfo.set().copyFrom((SFQuestTarget)object);
        }
    }

    private void uez() {
        String string;
        Object object;
        Object object2;
        lqo[] lqoArray = new lqo[]{new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/"), new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/dungeons/")};
        nea nea2 = ner.rzp();
        Map map2 = ner.rzk();
        for (lqo object3 : lqoArray) {
            object2 = new pus(this);
            lqq.aaa(object3, (FileFilter)object2, map2, true);
        }
        for (Map.Entry entry : map2.entrySet()) {
            lqo lqo2 = (lqo)entry.getValue();
            String string2 = (String)entry.getKey();
            object2 = this.cbor.aac(lqo2, false);
            if (object2 == null || object2.isEmpty()) continue;
            for (SFObject sFObject : object2.values()) {
                if (!(sFObject instanceof duw)) continue;
                object = ((duw)sFObject).getPosition();
                string = sFObject.getObjectDescriptionFilename();
                nea2.put(string, new nhz(string2, object));
            }
        }
        for (String string2 : nea2.keySet()) {
            boolean bl;
            String string3 = this.cbos.aay(new lqo(SFDarkfallConfig.bprh + "xml/" + string2));
            int n = SFGamelogicInfo.sby().arm(string3);
            if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vbt)) continue;
            object2 = nea2.abq(string2);
            Iterator<Object> iterator = object2.iterator();
            boolean bl2 = bl = object2.size() > 1;
            while (iterator.hasNext()) {
                object = (nhz)iterator.next();
                string = (String)((nhz)object).getFirst();
                SFVector3 sFVector3 = (SFVector3)((nhz)object).shb();
                SFQuestTarget sFQuestTarget = new SFQuestTarget();
                if (bl) {
                    sFQuestTarget.FileName = string2.substring(0, string2.indexOf(".xml")) + "_" + string + ".xml";
                    sFQuestTarget.DisplayName = string3 + "_" + string;
                } else {
                    sFQuestTarget.FileName = string2;
                    sFQuestTarget.DisplayName = string3;
                }
                sFQuestTarget.Position = sFVector3;
                sFQuestTarget.Tile = string;
                SFGamelogicInfo.set().addChild(sFQuestTarget);
            }
        }
    }
}

