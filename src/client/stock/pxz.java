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
import spenefett.util.SFDarkfallConfig;

public class pxz {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void abd(Map map2) {
        assert (map2 != null);
        assert (!map2.isEmpty());
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/tile_mesh_map.xml");
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "TileMeshMap", this.abms);
        document.appendChild(element);
        for (String string : map2.keySet()) {
            Object object2;
            Element element2 = document.createElement("SFTile");
            element2.setAttribute("name", string);
            element.appendChild(element2);
            lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + string);
            if (!lqo3.exists()) continue;
            ArrayList arrayList = ner.rzj();
            lqq.aaa(lqo3, (FileFilter)new lrb("xml"), arrayList, false);
            Element element3 = document.createElement("OSFile");
            element2.appendChild(element3);
            for (Object object2 : arrayList) {
                if (!((File)object2).isFile() || !((File)object2).exists()) continue;
                long l = nnt.aaa(new CRC32(), (lqo)object2);
                Element element4 = document.createElement("OSFile");
                element4.setAttribute("name", ((File)object2).getName());
                element4.setAttribute("checksum", Long.toString(l));
                element3.appendChild(element4);
            }
            Set set2 = (Set)map2.get(string);
            object2 = set2.iterator();
            while (object2.hasNext()) {
                String string2 = (String)object2.next();
                Element element5 = document.createElement("SFMesh");
                element5.setAttribute("name", string2);
                element2.appendChild(element5);
            }
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

