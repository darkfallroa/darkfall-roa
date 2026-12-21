


































import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfQuestTargets {
    static final String FILE = System.getProperty("dfhost.questTargets.file", "xml-files/zones/dynamic_objects_questtargets.xml");
    static final String TEMPLATE_DIR = "xml-files/server/resource";
    static final String TEMPLATE = System.getProperty("dfhost.questTargets.template", "r_sea fortress invulnerable.xml");
    static final int ATTR_DISPLAY_NAME = 1328;

    static final class Entry {
        String resource, description, display, level;
        int type;
        SFVector3 pos;
        SFVector3 rot;
        SFGUID guid, mesh;
        int created;
        boolean renderConfirmed;
    }

    static final List entries = new ArrayList();
    static boolean loaded = false;
    static hdl factory;
    static int createdTotal = 0, recreated = 0, failed = 0;
    static String lastError = "";
    static String skippedNames = "";

    static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.questTargets", "true"))
            && Integer.getInteger("dfhost.mode", 9).intValue() == 9;
    static final double DELAY = Double.parseDouble(System.getProperty("dfhost.questTargets.delaySeconds", "20"));
    static final double CHECK = 30.0;
    static boolean bootstrapped = false;
    static Ticker ticker;

    private DfQuestTargets() {
    }


    public static final class Ticker extends eyg {
        double clock = 0, nextCheck = 0;
        boolean started = false, gaveUp = false;
        int attempts = 0;

        public void doTick(spenefett.util.SFGameTime t) {
            if (gaveUp) return;
            clock += t.FrameTime;
            try {
                if (!started) {
                    if (clock < DELAY + attempts * 5.0) return;
                    attempts++;
                    String r = start();
                    if (r == null) {
                        if (attempts > 60) { gaveUp = true; log("quest targets: objectspaces never became ready - nothing placed"); }
                        return;
                    }
                    started = true;
                    nextCheck = clock + CHECK;
                    log(r);
                    return;
                }
                if (clock >= nextCheck) {
                    nextCheck = clock + CHECK;
                    String r = tick();
                    if (r != null) log(r);
                }
            } catch (Throwable e) {
                gaveUp = true;
                log("quest targets: switched off after an error: " + e);
            }
        }
    }


    public static void bootstrap() {
        if (bootstrapped || !ENABLED) return;
        bootstrapped = true;
        try {
            SFObjectSpaceManager osm = jej.gcl;
            if (osm == null || bvd.cWR == null) { log("quest targets: no objectspace manager at bootstrap - nothing placed"); return; }
            SFGUID osg = bvd.cWR.getOSGUID();
            guv os = osm.bx(osg);
            fro ids = osm.bt(osg);
            if (os == null || ids == null) { log("quest targets: objectspace " + osg + " not found at bootstrap - nothing placed"); return; }
            Ticker tk = new Ticker();
            SFGUID g = ids.DT();
            ids.ho(g);
            tk.setGUID(g);
            os.a(tk);
            ticker = tk;
            log("quest targets: ticker " + g + " added to objectspace " + osg + "; placing in " + DELAY + " s");
            Runtime.getRuntime().addShutdownHook(new Thread("quest-targets-report") {
                public void run() { log(report()); }
            });
        } catch (Throwable t) {
            log("quest targets: bootstrap failed: " + t);
        }
    }

    static void log(String m) {
        dfhost.HostBridge.hostLog(m);
    }


    public static String start() {
        SFObjectSpaceManager osm = jej.gcl;
        if (osm == null || bvd.cWR == null) return null;
        SFGUID osg = bvd.cWR.getOSGUID();
        if (osm.bx(osg) == null || osm.bt(osg) == null) return null;
        if (!loaded) {
            String r = load();
            loaded = true;
            if (r != null) return r;
        }
        int ok = 0;
        StringBuilder bad = new StringBuilder();
        for (int i = 0; i < entries.size(); i++) {
            Entry e = (Entry) entries.get(i);
            String err = create(e, osm, osg);
            if (err == null) ok++;
            else if (bad.length() < 600) bad.append(" | ").append(e.resource).append(": ").append(err);
        }
        if (Boolean.getBoolean("dfhost.questTargets.list")) {
            for (int i = 0; i < entries.size(); i++) {
                Entry e = (Entry) entries.get(i);
                log("quest-target: res=" + e.type + " guid=" + (e.guid == null ? "-" : Long.toString(e.guid.getGUID())) + " mesh="
                        + (e.mesh == null ? "-" : Long.toString(e.mesh.getGUID())) + " at=" + e.pos.x + "," + e.pos.y + "," + e.pos.z + " name='" + e.resource + "'");
            }
        }
        return "quest targets: " + ok + " of " + entries.size() + " objects placed from " + FILE + " (objectspace " + osg + ")"
                + (skippedNames.length() > 0 ? "; skipped (unknown resource / no position / no description):" + skippedNames : "") + bad;
    }


    public static String tick() {
        SFObjectSpaceManager osm = jej.gcl;
        if (osm == null || !loaded) return null;
        SFGUID osg = bvd.cWR.getOSGUID();
        StringBuilder sb = null;
        for (int i = 0; i < entries.size(); i++) {
            Entry e = (Entry) entries.get(i);
            if (e.guid != null && osm.br(e.guid) != null) continue;
            String err = create(e, osm, osg);
            recreated++;
            if (sb == null) sb = new StringBuilder("quest targets: re-created");
            sb.append(' ').append(e.resource).append(err == null ? "" : " FAILED " + err);
        }
        return sb == null ? null : sb.toString();
    }

    public static String report() {
        return "quest targets: " + entries.size() + " entries, " + createdTotal + " creations (" + recreated + " re-created), " + failed + " failed"
                + (lastError.length() > 0 ? ", last error: " + lastError : "");
    }



    static String load() {
        if (!kqo.qG(FILE)) return "quest targets: " + FILE + " not found - nothing placed";
        Document doc;
        try {
            doc = jqv.pK(FILE);
        } catch (Throwable t) {
            return "quest targets: " + FILE + " unreadable: " + t;
        }
        dux tree = hsj.bvJ();
        NodeList levels = doc.getElementsByTagName("Level");
        StringBuilder skipped = new StringBuilder();
        for (int i = 0; i < levels.getLength(); i++) {
            Element lv = (Element) levels.item(i);
            String level = attr(first(lv, "Guid"), "SFInteger");
            NodeList objs = lv.getElementsByTagName("SFLevelObjectQuestTarget");
            for (int j = 0; j < objs.getLength(); j++) {
                Element o = (Element) objs.item(j);
                Entry e = new Entry();
                e.level = level;
                e.resource = attr(first(o, "ResourceName"), "SFString");
                e.description = attr(first(o, "DescriptionFilename"), "SFString");
                e.display = attr(first(o, "DisplayName"), "SFString");
                e.pos = vec(first(o, "Position"));
                e.rot = vec(first(o, "Rotation"));
                e.type = e.resource == null ? -1 : tree.getType(e.resource);
                if (e.type <= 0 || e.pos == null || e.description == null) {
                    skipped.append(' ').append(e.resource);
                    continue;
                }
                if (e.rot == null) e.rot = new SFVector3(0f, 0f, 0f);
                entries.add(e);
            }
        }
        skippedNames = skipped.toString();
        return null;
    }

    static String create(Entry e, SFObjectSpaceManager osm, SFGUID osg) {
        try {
            if (factory == null) factory = new hdl(true);
            gcu o = factory.boU().h(TEMPLATE_DIR, TEMPLATE, true);
            if (o == null || o.baX() == null) {
                failed++;
                return lastError = "template " + TEMPLATE + " gave no object with a mesh info";
            }
            o.S(e.type);
            fro ids = osm.bt(osg);
            SFGUID g = ids.DT();
            ids.ho(g);
            SFGUID mg = ids.DT();
            ids.ho(mg);
            o.setGUID(g);
            ljh info = o.baX();
            info.setGUID(mg);
            info.setFileName(e.description);
            info.setPosition(e.pos.createCopy());
            info.setRotation(new jei(e.rot.x, e.rot.y, e.rot.z));
            bdf mesh = o.bbb();
            if (mesh == null) {
                failed++;
                return lastError = "no mesh object for " + info.Jq();
            }
            mesh.setPosition(e.pos.createCopy());
            mesh.setRotation(new jei(e.rot.x, e.rot.y, e.rot.z));
            o.b(mesh);
            if (e.display != null && e.display.length() > 0) {
                eme name = o.aup().lE(ATTR_DISPLAY_NAME);
                if (name == null) { name = new eme(); name.setType(ATTR_DISPLAY_NAME); o.aup().d(name); }
                name.ib(e.display);
            }
            guv os = osm.bx(osg);
            os.a(o);
            if (osm.br(g) == null) {
                failed++;
                return lastError = "objectspace refused " + g;
            }
            e.guid = g;
            e.mesh = mg;
            e.created++;
            createdTotal++;
            return null;
        } catch (Throwable t) {
            failed++;
            lastError = e.resource + ": " + t;
            return t.toString();
        }
    }

    static String createProp(Entry e, SFObjectSpaceManager osm, SFGUID osg, boolean animated) {
        try {
            fro ids=osm.bt(osg);guv space=osm.bx(osg);
            if(ids==null||space==null)return "mesh objectspace not ready";

            spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes kind=animated
                ? spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH
                : spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE;
            bdf mesh=jqf.a(kind);SFGUID guid=ids.DT();ids.ho(guid);


            String file=animated?e.description.substring(e.description.lastIndexOf('/')+1):e.description;
            mesh.setGUID(guid);mesh.setFileName(file);mesh.setPosition(e.pos.createCopy());
            mesh.S(hsj.bvJ().getType("r_Generic Prop"));
            if(animated) {
                ((fr)mesh).B(file);
            }
            mesh.setRotation(new jei(e.rot.x,e.rot.y,e.rot.z));space.a(mesh);
            if(osm.br(guid)!=mesh)return "objectspace refused standalone mesh";
            e.guid=guid;e.mesh=guid;e.renderConfirmed=false;
            return null;
        }catch(Throwable error){return error.toString();}
    }

    static SFGUID assembledProp(Entry e, SFObjectSpaceManager osm) {
        Object object=osm.br(e.guid);
        return object instanceof bdf && ((bdf)object).isReadyToRun() ? ((bdf)object).Jr() : null;
    }


    public static String list() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < entries.size(); i++) {
            Entry e = (Entry) entries.get(i);
            sb.append(e.resource).append(" type=").append(e.type).append(" guid=").append(e.guid).append(" mesh=").append(e.mesh)
              .append(" at ").append(e.pos).append(" level ").append(e.level).append('\n');
        }
        return sb.toString();
    }

    static Element first(Element p, String tag) {
        NodeList l = p.getElementsByTagName(tag);
        return l.getLength() == 0 ? null : (Element) l.item(0);
    }

    static String attr(Element p, String tag) {
        if (p == null) return null;
        Element c = first(p, tag);
        return c == null ? null : c.getAttribute("Value");
    }

    static SFVector3 vec(Element p) {
        if (p == null) return null;
        Element v = first(p, "SFVector3");
        if (v == null) return null;
        try {
            return new SFVector3(Float.parseFloat(v.getAttribute("X")), Float.parseFloat(v.getAttribute("Y")), Float.parseFloat(v.getAttribute("Z")));
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
