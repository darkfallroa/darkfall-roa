// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.collections.MultiHashMap;
import org.w3c.dom.Document;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class hx {
    private static final String mZ = hip.igT + "xml-files/server/quests/" + "questtargets.xml";
    private final ktd na = new ktd();
    private final rq nb = new rq();
    private XStream nc;

    public void clear() {
        hsj.bwR().clear();
    }

    public void fC() {
        this.clear();
        this.fE();
        this.nc = new XStream(new DomDriver());
        this.nc.setMode(1001);
        this.nc.setClassLoader(igi.iQm);
        Annotations.configureAliases(this.nc, SFQuestTarget.class);
        String string = this.nc.toXML(hsj.bwR());
        Document document = jqv.pM(string);
        gbw.b(document, new jtz(mZ));
    }

    public void fD() {
        this.nc = new XStream(new DomDriver());
        this.nc.setClassLoader(igi.iQm);
        this.nc.setMode(1001);
        Annotations.configureAliases(this.nc, SFQuestTarget.class);
        String string = "";
        try {
            string = kqo.qH(mZ);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new iyg(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new iyg(iOException);
        }
        Object object = this.nc.fromXML(string);
        if (object != null) {
            assert (object instanceof SFQuestTarget);
            hsj.bwR().copyFrom((SFQuestTarget)object);
        }
    }

    private void fE() {
        String string;
        Object object;
        Object object2;
        jtz[] jtzArray = new jtz[]{new jtz(hip.igT + "xml-files/objectspace/built_tiles/"), new jtz(hip.igT + "xml-files/objectspace/dungeons/")};
        MultiHashMap multiHashMap = (MultiHashMap)kvs.cgE();
        Map map2 = kvs.cgz();
        for (jtz object3 : jtzArray) {
            object2 = new gsp(this);
            kqo.a(object3, (FileFilter)object2, map2, true);
        }
        for (Map.Entry entry : map2.entrySet()) {
            jtz jtz2 = (jtz)entry.getValue();
            String string2 = (String)entry.getKey();
            object2 = this.na.f(jtz2, false);
            if (object2 == null || object2.isEmpty()) continue;
            for (kof kof2 : object2.values()) {
                if (!(kof2 instanceof izh)) continue;
                object = ((izh)kof2).getPosition();
                string = kof2.getObjectDescriptionFilename();
                multiHashMap.put(string, new gms(string2, object));
            }
        }
        for (String string2 : multiHashMap.keySet()) {
            boolean bl2;
            String string3 = this.nb.s(new jtz(hip.igT + "xml/" + string2));
            int n2 = hsj.bvJ().getType(string3);
            if (!hsj.bvJ().isDescendant(n2, lft.lfv)) continue;
            object2 = multiHashMap.getCollection(string2);
            Iterator<Object> iterator = object2.iterator();
            boolean bl3 = bl2 = object2.size() > 1;
            while (iterator.hasNext()) {
                object = (gms)iterator.next();
                string = (String)((gms)object).getFirst();
                SFVector3 sFVector3 = (SFVector3)((gms)object).bfS();
                SFQuestTarget sFQuestTarget = new SFQuestTarget();
                if (bl2) {
                    sFQuestTarget.FileName = string2.substring(0, string2.indexOf(".xml")) + "_" + string + ".xml";
                    sFQuestTarget.DisplayName = string3 + "_" + string;
                } else {
                    sFQuestTarget.FileName = string2;
                    sFQuestTarget.DisplayName = string3;
                }
                sFQuestTarget.Position = sFVector3;
                sFQuestTarget.Tile = string;
                hsj.bwR().addChild(sFQuestTarget);
            }
        }
    }
}

