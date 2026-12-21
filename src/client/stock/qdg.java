// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;

public class qdg {
    private static final String cdvk = "SFTerritoryMapConfigParser";

    public SFTerritoryMapConfig ute() {
        String string = "xml-files/gamelogicinfo/territory_map.xml";
        return this.cbk("xml-files/gamelogicinfo/territory_map.xml");
    }

    public SFTerritoryMapConfig cbk(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFTerritoryMapConfig.class, SFTerritoryGlyphDef.class, SFTerritoryHoldingDef.class, qcd.class, qcf.class, SFTerritoryMapConfig.RawRow.class, qcc.class, SFTerritoryMapConfig.RawLink.class, qce.class});
        xStream.processAnnotations(new Class[]{SFTerritoryMapConfig.class, SFTerritoryGlyphDef.class, SFTerritoryHoldingDef.class, qcd.class, qcf.class, SFTerritoryMapConfig.RawRow.class, qcc.class, SFTerritoryMapConfig.RawLink.class, qce.class});
        try {
            Document document = lrq.bfw(string);
            if (document == null) {
                nhv.acz(cdvk, "(error) territory map document is null: " + string);
                return null;
            }
            String string2 = lrr.aac(document);
            if (string2 == null) {
                nhv.acz(cdvk, "(error) failed to serialize territory map document: " + string);
                return null;
            }
            Object object = xStream.fromXML(string2);
            if (!(object instanceof SFTerritoryMapConfig)) {
                nhv.acz(cdvk, "(error) territory map root is not a TerritoryMap: " + string);
                return null;
            }
            SFTerritoryMapConfig sFTerritoryMapConfig = (SFTerritoryMapConfig)object;
            sFTerritoryMapConfig.build();
            List list = sFTerritoryMapConfig.validate();
            if (!list.isEmpty()) {
                nhv.acz(cdvk, "(error) territory map failed boot validation, disabling territory system:");
                for (int i = 0; i < list.size(); ++i) {
                    nhv.acz(cdvk, "(error)   " + (String)list.get(i));
                }
                return null;
            }
            nhv.aav(2, cdvk, "TerritoryMap: " + sFTerritoryMapConfig.getGlyphCount() + " glyphs, " + sFTerritoryMapConfig.getOwnedTileCount() + " tiles, " + sFTerritoryMapConfig.getHoldingCount() + " holdings loaded");
            return sFTerritoryMapConfig;
        }
        catch (acn acn2) {
            nhv.acz(cdvk, "(error) SFParseDocumentException loading territory map: " + string + " -- " + String.valueOf(acn2));
            return null;
        }
        catch (Exception exception) {
            nhv.acz(cdvk, "(error) unexpected exception loading territory map: " + string + " -- " + String.valueOf(exception));
            return null;
        }
    }
}

