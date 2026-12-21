package dfhost.services;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

import spenefett.util.SFGUID;
import spenefett.util.SFVector3;













final class ResourceService {
    private final NativeServices s;
    private int engineCounter = 0;
    private final Set<String> unresolvedLogged = new HashSet<String>();
    int unresolved = 0, resolved = 0;

    boolean strict = Boolean.getBoolean("dfhost.services.strictAssemble");

    ResourceService(NativeServices s) { this.s = s; }

    boolean handle(Object req, NativeServices.Stat st) {
        int type = Refl.getInt(req, "flA");
        switch (type) {
            case 1: assemble(req, st); return true;
            case 10: assembleSpawn(req, st); return true;
            case 16: level(req, st); return true;
            case 8: audio(req, st); return true;
            default:
                st.unknown++;
                s.unknown(req, "resource request type " + type + " has no server-side emulation");
                return true;
        }
    }








    private void assemble(Object req, NativeServices.Stat st) {
        String file = Refl.getStr(req, "aeI");
        int objectType = Refl.getInt(req, "ObjectType");
        int action = Refl.getInt(req, "ajs");
        SFGUID engine = (SFGUID) Refl.getOr(req, "bT", null);
        if (engine == null || (action & 0x80) != 0) engine = newEngineGuid(req);

        Object r = Refl.newInstance("exm");
        Refl.set(r, "ada", Refl.getOr(req, "ada", null));
        Refl.set(r, "bT", engine);
        int result = resolve(file);
        if (result == NativeServices.SF_OK) {
            Refl.set(r, "cW", NativeServices.SF_OK);
            Refl.set(r, "rX", "");
            Refl.set(r, "ResourceType", assembleType(req, objectType, file));

            s.sensors.objectCreated(engine, (SFGUID) Refl.getOr(req, "ada", null), (SFGUID) Refl.getOr(req, "eQ", null),
                    Refl.getInt(r, "ResourceType"), (SFVector3) Refl.getOr(req, "Position", null));
            if (RequestService.DISC_RAY_FAN) s.sensors.objectModel(engine, file);
        } else {
            Refl.set(r, "cW", result);
            Refl.set(r, "rX", "Could not assemble this object: " + file);
            Refl.set(r, "ResourceType", -1);
            st.failed++;
        }
        st.answered++;
        s.sendResource(r);
    }



    private void assembleSpawn(Object req, NativeServices.Stat st) {
        String file = Refl.getStr(req, "aeI");
        int objectType = Refl.getInt(req, "ObjectType");
        SFGUID engine = (SFGUID) Refl.getOr(req, "bT", null);
        if (engine == null) engine = newEngineGuid(req);
        Object r = Refl.newInstance("eyu");
        Refl.set(r, "ada", Refl.getOr(req, "ada", null));
        Refl.set(r, "bT", engine);


        Object move = Refl.getOr(req, "cvc", null);
        Object pos = move == null ? null : Refl.getOr(move, "Position", null);
        Object rot = move == null ? null : Refl.getOr(move, "Rotation", null);
        if (pos == null) pos = new SFVector3();
        if (rot == null) rot = Refl.newInstance("jei");
        Refl.set(r, "Position", pos);
        Refl.set(r, "Rotation", rot);
        int result = resolve(file);
        Refl.set(r, "cW", result);
        Refl.set(r, "rX", result == 0 ? "" : "Could not assemble this object: " + file);
        Refl.set(r, "ResourceType", result == 0 ? assembleType(req, objectType, file) : -1);
        if (result != 0) st.failed++;
        else { s.sensors.objectCreated(engine, (SFGUID) Refl.getOr(req, "ada", null), (SFGUID) Refl.getOr(req, "eQ", null),
                Refl.getInt(r, "ResourceType"), (SFVector3) pos);
            if (RequestService.DISC_RAY_FAN) {
                s.sensors.objectModel(engine, file);

                if (rot != null && Refl.cls("jei") != null && rot.getClass() == Refl.cls("jei")) {
                    float qx = Refl.getFloat(rot, "x"), qy = Refl.getFloat(rot, "y"), qz = Refl.getFloat(rot, "z"), qw = Refl.getFloat(rot, "jxk");
                    float n = qx * qx + qy * qy + qz * qz + qw * qw;
                    if (n > 0.5f && n < 1.5f) s.sensors.objectRotated(engine, qx, qy, qz, qw);
                }
            }
        }
        st.answered++;
        s.sendResource(r);
    }



    private void level(Object req, NativeServices.Stat st) {
        String file = Refl.getStr(req, "dYt");
        File f = s.data.level(file);
        Object r = Refl.newInstance("csa");
        Refl.set(r, "ada", Refl.getOr(req, "ada", null));
        Refl.set(r, "dYt", file);
        Refl.set(r, "cW", f != null ? NativeServices.SF_OK : NativeServices.SF_ERROR);
        if (f == null) st.failed++;
        st.answered++;
        s.sendResource(r);
    }








    private void audio(Object req, NativeServices.Stat st) {
        Object r = Refl.newInstance("ll");
        Refl.set(r, "ada", Refl.getOr(req, "ada", null));
        Refl.set(r, "bT", Refl.getOr(req, "bT", null));
        Refl.set(r, "cW", NativeServices.SF_NOT_SUPPORTED);
        Refl.set(r, "rX", "audio resources are not emulated on the server host: " + Refl.getStr(req, "aeI"));
        st.failed++;
        st.answered++;
        s.sendResource(r);
    }


    private int resolve(String file) {
        if (file == null || file.length() == 0) return NativeServices.SF_NOT_FOUND;
        if (s.data.resource(file) != null || s.data.treeEntry(file) != null) { resolved++; return NativeServices.SF_OK; }
        unresolved++;
        if (unresolvedLogged.size() < 20 && unresolvedLogged.add(file.toLowerCase())) {
            NativeServices.log("services: assemble: resource '" + file + "' not found under " + s.data.root
                    + (strict ? " -> SF_NOT_FOUND" : " (answering OK; -Ddfhost.services.strictAssemble=true fails it)"));
        }
        return strict ? NativeServices.SF_NOT_FOUND : NativeServices.SF_OK;
    }

    private final java.util.Map<String, Integer> typeByFile = new java.util.HashMap<String, Integer>();

    static int selectedType(int requested, int owner, int model) {
        return requested > 0 ? requested : owner > 0 ? owner : model;
    }

    private int assembleType(Object request, int requested, String file) {
        if (requested > 0) return requested;
        if ("roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            try {
                Object mesh = SensorService.lookup((SFGUID)Refl.getOr(request, "ada", null));


                if (Refl.isA(mesh, "bdf")) {
                    Object physical = mesh.getClass().getMethod("Jv").invoke(mesh);
                    if (Refl.isA(physical, "gcu")) {
                        int actual = ((Number)physical.getClass().getMethod("br").invoke(physical)).intValue();
                        if (actual > 0) return actual;
                    }
                }
            } catch (Exception ignored) {   }
        }
        return selectedType(requested, 0, resourceType(file));
    }







    private int resourceType(String file) {
        if (file == null) return 0;
        DataFiles.TreeEntry e = s.data.treeEntry(file);
        if (e != null) return e.type;
        synchronized (typeByFile) {
            Integer cached = typeByFile.get(file);
            if (cached != null) return cached;
        }
        int type = 0;
        try {
            java.io.File f = s.data.resource(file);
            if (f != null && f.isFile()) {
                byte[] buf = new byte[(int) Math.min(f.length(), 256 * 1024)];
                java.io.FileInputStream in = new java.io.FileInputStream(f);
                try { int off = 0, r; while (off < buf.length && (r = in.read(buf, off, buf.length - off)) > 0) off += r; } finally { in.close(); }
                String text = new String(buf, "UTF-8");
                java.util.regex.Matcher m = java.util.regex.Pattern.compile("<ResourceType\\s+Value=\"([^\"]+)\"").matcher(text);
                if (m.find()) {
                    DataFiles.TreeEntry t = s.data.treeEntry(m.group(1));
                    if (t != null) type = t.type;
                    else NativeServices.log("resource: " + file + " names resource '" + m.group(1) + "' which is not in the tree");
                }
            }
        } catch (Throwable ex) {
            NativeServices.log("resource: type lookup failed for " + file + ": " + ex);
        }
        synchronized (typeByFile) { typeByFile.put(file, type); }
        return type;
    }

    private SFGUID newEngineGuid(Object req) {
        SFGUID ada = (SFGUID) Refl.getOr(req, "ada", null);
        int node = ada != null ? ada.getNodeID() : 0;

        return new SFGUID(node, 0xFFFFFF0, (++engineCounter) & SFGUID.BITFILTER_OBJECT_ID);
    }
}
