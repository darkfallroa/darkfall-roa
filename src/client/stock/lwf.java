// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class lwf {
    private final String biia = SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/";
    private final nmk biib = new nmk(0, 1);
    private final lwk biic = new lwk();

    public boolean aaa(SFAISpawnpoint sFAISpawnpoint) {
        Document document = this.biic.qnj();
        Element element = this.biic.aaa(document, "SFSpawnPoint", this.biib);
        document.appendChild(element);
        this.aaa(document, element, sFAISpawnpoint);
        String string = sFAISpawnpoint.getName() + ".xml";
        lqo lqo2 = new lqo(this.biia + string);
        return lrr.aaa(document, lqo2);
    }

    private void aaa(Document document, Element element, SFAISpawnpoint sFAISpawnpoint) {
        Element element2;
        SFGUID sFGUID = sFAISpawnpoint.dil();
        if (sFGUID == null) {
            sFGUID = new luy().biq(sFAISpawnpoint.getName());
        }
        Element element3 = this.biic.aab(document, sFGUID, "Guid");
        element.appendChild(element3);
        element3 = this.biic.aaa(document, sFAISpawnpoint.getName(), "SpawnPointName");
        element.appendChild(element3);
        element3 = this.biic.aaa(document, sFAISpawnpoint.dij(), "Radius");
        element.appendChild(element3);
        if (sFAISpawnpoint.dia().size() > 0) {
            Iterator iterator = sFAISpawnpoint.dia().keySet().iterator();
            element2 = document.createElement("ResourceSpawnList");
            element.appendChild(element2);
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                Integer n = (Integer)sFAISpawnpoint.dia().get(string);
                Element element4 = document.createElement("ResourceSpawn");
                element3 = this.biic.aaa(document, string, "SFResourceName");
                element4.appendChild(element3);
                element3 = this.biic.aaa(document, n, "SpawnPointResourceSpawnProbability");
                element4.appendChild(element3);
                element2.appendChild(element4);
            }
        }
        this.aab(document, element, sFAISpawnpoint);
        element2 = document.createElement("RespawnIndividualDelay");
        element.appendChild(element2);
        element3 = this.biic.aaa(document, sFAISpawnpoint.dhx(), "SpawnPointRespawnIndividualDelayMin");
        element2.appendChild(element3);
        element3 = this.biic.aaa(document, sFAISpawnpoint.dhw(), "SpawnPointRespawnIndividualDelayMax");
        element2.appendChild(element3);
        element3 = this.biic.aaa(document, sFAISpawnpoint.dik(), "SpawnPointRevengeMemory");
        element.appendChild(element3);
        if (sFAISpawnpoint.dib() != null && !sFAISpawnpoint.dib().equals("")) {
            element2 = document.createElement("SFNavMesh");
            element.appendChild(element2);
            element3 = this.biic.aaa(document, sFAISpawnpoint.dib(), "SpawnPointNavMeshName");
            element2.appendChild(element3);
            element3 = this.biic.aaa(document, sFAISpawnpoint.dic().name(), "SpawnPointNavMeshType");
            element2.appendChild(element3);
        }
        if (sFAISpawnpoint.wou()) {
            element2 = document.createElement("SpawnScaling");
            element.appendChild(element2);
            element3 = this.biic.aaa(document, false, "Active");
            element2.appendChild(element3);
        }
    }

    private void aab(Document document, Element element, SFAISpawnpoint sFAISpawnpoint) {
        Element element2 = document.createElement("SpawnPointMOBSNumber");
        element.appendChild(element2);
        Element element3 = this.biic.aaa(document, sFAISpawnpoint.dhz(), "SpawnPointMOBSNumberMin");
        element2.appendChild(element3);
        element3 = this.biic.aaa(document, sFAISpawnpoint.dhy(), "SpawnPointMOBSNumberMax");
        element2.appendChild(element3);
    }
}

