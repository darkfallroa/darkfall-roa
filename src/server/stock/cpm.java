// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class cpm {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(Map map2) {
        assert (map2 != null);
        assert (!map2.isEmpty());
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/tile_mesh_map.xml");
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "TileMeshMap", this.bA);
        document.appendChild(element);
        for (String string : map2.keySet()) {
            Object object2;
            Element element2 = document.createElement("SFTile");
            element2.setAttribute("name", string);
            element.appendChild(element2);
            jtz jtz3 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/" + string);
            if (!jtz3.exists()) continue;
            ArrayList arrayList = kvs.cgy();
            kqo.a(jtz3, (FileFilter)new fyp("xml"), arrayList, false);
            Element element3 = document.createElement("OSFile");
            element2.appendChild(element3);
            for (Object object2 : arrayList) {
                if (!((File)object2).isFile() || !((File)object2).exists()) continue;
                long l2 = dcw.a(new CRC32(), (jtz)object2);
                Element element4 = document.createElement("OSFile");
                element4.setAttribute("name", ((File)object2).getName());
                element4.setAttribute("checksum", Long.toString(l2));
                element3.appendChild(element4);
            }
            Set set = (Set)map2.get(string);
            object2 = set.iterator();
            while (object2.hasNext()) {
                String string2 = (String)object2.next();
                Element element5 = document.createElement("SFMesh");
                element5.setAttribute("name", string2);
                element2.appendChild(element5);
            }
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

