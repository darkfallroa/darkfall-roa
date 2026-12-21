// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFGUID;

public class jew {
    private final String aca = hip.igT + "xml-files/object/spawnpoint/";
    private final hhc bA = new hhc(0, 1);
    private final krm aD = new krm();

    public boolean c(eal eal2) {
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFSpawnPoint", this.bA);
        document.appendChild(element);
        this.a(document, element, eal2);
        String string = eal2.getName() + ".xml";
        jtz jtz2 = new jtz(this.aca + string);
        return gbw.b(document, jtz2);
    }

    private void a(Document document, Element element, eal eal2) {
        Element element2;
        SFGUID sFGUID = eal2.ayM();
        if (sFGUID == null) {
            sFGUID = new auy().cL(eal2.getName());
        }
        Element element3 = this.aD.b(document, sFGUID, "Guid");
        element.appendChild(element3);
        element3 = this.aD.a(document, eal2.getName(), "SpawnPointName");
        element.appendChild(element3);
        element3 = this.aD.a(document, eal2.getRadius(), "Radius");
        element.appendChild(element3);
        if (eal2.ayG().size() > 0) {
            Iterator iterator = eal2.ayG().keySet().iterator();
            element2 = document.createElement("ResourceSpawnList");
            element.appendChild(element2);
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                Integer n2 = (Integer)eal2.ayG().get(string);
                Element element4 = document.createElement("ResourceSpawn");
                element3 = this.aD.a(document, string, "SFResourceName");
                element4.appendChild(element3);
                element3 = this.aD.c(document, n2, "SpawnPointResourceSpawnProbability");
                element4.appendChild(element3);
                element2.appendChild(element4);
            }
        }
        this.b(document, element, eal2);
        element2 = document.createElement("RespawnIndividualDelay");
        element.appendChild(element2);
        element3 = this.aD.a(document, eal2.ayD(), "SpawnPointRespawnIndividualDelayMin");
        element2.appendChild(element3);
        element3 = this.aD.a(document, eal2.ayC(), "SpawnPointRespawnIndividualDelayMax");
        element2.appendChild(element3);
        element3 = this.aD.a(document, eal2.ayL(), "SpawnPointRevengeMemory");
        element.appendChild(element3);
        if (eal2.ayH() != null && !eal2.ayH().equals("")) {
            element2 = document.createElement("SFNavMesh");
            element.appendChild(element2);
            element3 = this.aD.a(document, eal2.ayH(), "SpawnPointNavMeshName");
            element2.appendChild(element3);
            element3 = this.aD.a(document, eal2.ayI().name(), "SpawnPointNavMeshType");
            element2.appendChild(element3);
        }
    }

    private void b(Document document, Element element, eal eal2) {
        Element element2 = document.createElement("SpawnPointMOBSNumber");
        element.appendChild(element2);
        Element element3 = this.aD.c(document, eal2.ayF(), "SpawnPointMOBSNumberMin");
        element2.appendChild(element3);
        element3 = this.aD.c(document, eal2.ayE(), "SpawnPointMOBSNumberMax");
        element2.appendChild(element3);
    }
}

