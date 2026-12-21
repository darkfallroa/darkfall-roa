// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.w3c.dom.Document;

public class atb {
    private rq bbq = new rq();
    private jqv JX = new jqv();
    private String bbr;
    private String bbs;
    private String bbt;
    private String bbu;
    private String bbv;
    private String bbw;
    private String bbx;
    private String bby;
    private String bbz;
    private String bbA;
    private String bbB;
    private String bbC = "engine-files.xml";
    private String bbD;
    private String bbE;
    private String bbF;
    private String bbG;
    private pu bbH = new pu();
    private List bbI = kvs.cgy();
    private String bbJ = ".\\dump\\dfdata";
    private String bbK = hip.igT;
    private ekp bbL = new ekp();
    private List bbM = kvs.cgy();
    private String av = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private String bbN = "terrain_";
    private ent bbO;

    public atb() {
        this.bbr = this.bbK + "mesh/";
        this.bbs = this.bbK + "texture/";
        this.bbB = this.bbK + "texture/dds/";
        this.bbt = this.bbK + "xml/shader/";
        this.bbu = this.bbK + "collision/";
        this.bbv = this.bbK + "shader" + "/";
        this.bbw = this.bbK + "xml-files/objectspace/";
        this.bbx = this.bbK + "xml-files/client/";
        this.bby = this.bbK + "xml-files/server/";
        this.bbz = this.bbK + "xml-files/gamelogicinfo/";
        this.bbA = this.bbK + "bitmap/";
        this.bbC = this.bbK + "worldbuilder/dump-lists/" + this.bbC;
        this.bbD = this.bbK + "veg/";
        this.bbE = this.bbK + "mesh/shf/";
        this.bbF = this.bbK + "xml/sfsh/";
        this.bbG = this.bbK + "xml/detailtexture/";
    }

    public void a(List list, String string, ekp ekp2, ent ent2) {
        this.bbO = ent2;
        this.bbL = ekp2;
        this.c(list, string);
    }

    public void a(List list, String string, ekp ekp2) {
        this.bbL = ekp2;
        this.c(list, string);
    }

    public void b(List list, String string) {
        this.c(list, string);
    }

    private void c(List list, String string) {
        this.bbJ = string;
        ArrayList arrayList = kvs.cgy();
        arrayList.addAll(list);
        for (jtz jtz2 : list) {
            String string2 = kqo.qO(jtz2.getAbsolutePath());
            if (!this.bbH.az(string2).equals("SFWorldData")) continue;
            this.bbI.clear();
            arrayList.addAll(this.w(jtz2));
            arrayList.add(jtz2);
            for (String string3 : this.bbI) {
                jtz jtz3 = new jtz(this.bbw + string3);
                arrayList.add(jtz3);
                dkh.c(0, this.getClass().getName(), "copyFilesToDump() : Adding OSFile: " + jtz3);
            }
        }
        this.y(arrayList);
    }

    private List w(jtz jtz2) {
        String string = this.bbK + "xml/";
        HashSet hashSet = null;
        ktd ktd2 = new ktd();
        cvn cvn2 = new cvn();
        Map map2 = cvn2.c(jtz2, false);
        ArrayList<jtz> arrayList = kvs.cgy();
        if (map2 != null) {
            this.bbI.addAll(cvn2.akc());
            String string2 = null;
            kof kof22 = null;
            Iterator iterator = map2.values().iterator();
            while (iterator.hasNext()) {
                for (kof kof22 : ((Map)iterator.next()).values()) {
                    string2 = kof22.getObjectDescriptionFilename();
                    if (string2 != null && !string2.equals("n/a") && !string2.equals("")) {
                        arrayList.add(new jtz(string + string2));
                    }
                    this.bbM.addAll(this.f(kof22));
                }
            }
            dkh.c(0, this.getClass().getName(), "getObjectsFromWorldDataFile() : \n\n\n ExtraDataFilenames Size = " + this.bbM.size());
            this.B(arrayList);
            hashSet = new HashSet(arrayList);
            arrayList = new ArrayList<jtz>(hashSet);
            Collections.sort(arrayList);
        } else {
            dkh.c(0, "spenefett.io.xml.SFUniqueFileFinder", "findUniqueObjectsInObjectSpace() : Could not load Worlddatafile");
        }
        return arrayList;
    }

    private void y(List list) {
        jtz jtz2;
        Object object2;
        ArrayList arrayList = kvs.cgy();
        for (Object object2 : list) {
            if (object2 instanceof jtz) {
                arrayList.add(((jtz)object2).getAbsolutePath());
                continue;
            }
            arrayList.add(object2);
        }
        dkh.c(0, this.getClass().getName(), "XMLFileStrings.size() = " + arrayList.size());
        List list2 = this.z(arrayList);
        dkh.c(0, this.getClass().getName(), "------------ Found These Files ----------");
        object2 = list2.iterator();
        while (object2.hasNext()) {
            jtz2 = (jtz)object2.next();
            if (!jtz2.exists()) continue;
            dkh.c(0, this.getClass().getName(), "XXX Found file: " + jtz2);
        }
        dkh.c(0, this.getClass().getName(), "------------ Did not Find these Files ----------");
        object2 = list2.iterator();
        while (object2.hasNext()) {
            jtz2 = (jtz)object2.next();
            if (jtz2.exists()) continue;
            dkh.c(4, this.getClass().getName(), "NOT Found file: " + jtz2 + "...");
            object2.remove();
        }
        dkh.c(0, this.getClass().getName(), "------ COPY COPY -----");
        object2 = null;
        jtz2 = new jtz(this.bbJ);
        if (!jtz2.exists()) {
            jtz2.mkdir();
        }
        int n2 = 0;
        int n3 = list2.size();
        Iterator iterator = list2.iterator();
        while (iterator.hasNext()) {
            ++n2;
            jtz jtz3 = (jtz)iterator.next();
            String string = jtz3.toString();
            String string2 = string.substring(0, this.bbK.length());
            string = string.substring(this.bbK.length() - 1);
            if (string2.equalsIgnoreCase(this.bbK)) {
                string = this.bbJ + string;
                object2 = new jtz(string);
                kqo.c((jtz)object2, jtz3);
                if (this.bbO != null) {
                    this.bbO.a(n2, n3, ((File)object2).getName());
                    continue;
                }
                float f2 = (float)n2 * 100.0f / (float)n3;
                dkh.c(0, "SFFileDumpUtility", "copyObjectFilesToDump() : Copying (" + f2 + "%).. ");
                continue;
            }
            dkh.c(5, this.getClass().getName(), "Something is Wrong with this SFFile: " + jtz3);
        }
    }

    private List z(List list) {
        int n2;
        Object object;
        List<Object> list2 = kvs.cgy();
        Object object2 = null;
        for (String string : list) {
            jtz jtz2 = new jtz(string);
            if (jtz2.exists()) {
                dkh.c(0, this.getClass().getName(), "findFilesForObject() : SFFile [" + jtz2 + "] Being processed!");
                Document document = null;
                try {
                    Object object3;
                    Object object4;
                    Object object5;
                    document = jqv.al(jtz2);
                    if (this.cI(jtz2.getName())) {
                        this.bbL.hc(true);
                        object2 = this.bbq.d(document);
                        if (object2 != null) {
                            dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Is Terrain XML, so terrain-specific stuff");
                            object2 = ((String)object2).substring(0, ((String)object2).lastIndexOf("."));
                            object5 = (String)object2 + "_detail_textures.xml";
                            object4 = new jtz(this.bbG + (String)object5);
                            if (((File)object4).exists()) {
                                dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Copying DetailTextuee file: " + (String)object5);
                                list2.add(object4);
                            }
                            if (((File)(object3 = new jtz(this.bbD + (String)object2 + ".sfv"))).exists()) {
                                dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Copying DetailTextuee file: " + object3);
                                list2.add(object3);
                            }
                        }
                        dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Copying Terrain tile material xml file");
                        object5 = new jtz(this.bbK + "worldbuilder/vegetation/" + jtz2.getName());
                        if (((File)object5).exists()) {
                            dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Found TileMatFile = " + ((File)object5).getAbsolutePath());
                            list2.add(object5);
                        }
                        dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Did not Find TileMatFile = " + ((File)object5).getAbsolutePath());
                    }
                    if (this.bbL.aDU()) {
                        list2.add(jtz2);
                    }
                    if ((object5 = jqv.f("SFObject", document)) == null) continue;
                    if (this.bbL.aDS()) {
                        object2 = this.bbq.d(document);
                        if (object2 != null) {
                            list2.add(new jtz(this.bbr + (String)object2));
                        } else {
                            object4 = this.bbq.f(document);
                            object3 = object4.iterator();
                            while (object3.hasNext()) {
                                String string2 = (String)object3.next();
                                list2.add(new jtz(this.bbr + string2));
                            }
                        }
                    }
                    if (this.bbL.aDW() && (object2 = this.bbq.b(document)) != null) {
                        object4 = new jtz(this.bbt + (String)object2);
                        list2.add(object4);
                        object2 = this.bbq.l(jtz2);
                        if (object2 != null) {
                            list2.add(new jtz(this.bbv + (String)object2));
                        }
                    }
                    if (this.bbL.aDT()) {
                        object4 = null;
                        object4 = this.bbq.g(document);
                        if (object4 != null) {
                            for (int i2 = 0; i2 < ((Object)object4).length; ++i2) {
                                object2 = object4[i2];
                                if (object2 == null || ((String)object2).equals("")) continue;
                                list2.add(new jtz(this.bbs + (String)object2));
                                object2 = ((String)object2).substring(0, ((String)object2).lastIndexOf("."));
                                list2.add(new jtz(this.bbs + (String)object2 + ".dds"));
                                list2.add(new jtz(this.bbs + "dds" + "/" + (String)object2 + ".dds"));
                            }
                        }
                    }
                    if (this.bbL.aDQ() && !(object4 = this.bbq.h(document)).isEmpty()) {
                        Iterator iterator = object4.iterator();
                        while (iterator.hasNext()) {
                            list2.add(new jtz(this.bbu + (String)iterator.next()));
                        }
                    }
                    if ((object4 = this.bbq.e(document)) == null) continue;
                    list2.add(new jtz(this.bbK + "xml/" + (String)object4));
                    dkh.c(0, this.getClass().getSimpleName(), "findFilesForObject() : Adding HitConfig to dump: " + (String)object4);
                    continue;
                }
                catch (kfc kfc2) {
                    dkh.c(5, "spenefett.io.xml.objectdescparser.SFMeshFileparser", "getActiveMeshFilename() : Exception: " + kfc2);
                    return null;
                }
            }
            dkh.c(4, this.getClass().getName(), "findFilesForObject() : The SFFile [" + jtz2 + "] Does not exist!");
        }
        if (this.bbL.aDV()) {
            object = kvs.cgy();
            kqo.a(new jtz(this.bbt), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = kvs.cgy();
            kqo.a(new jtz(this.bbv), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.bbL.aDX()) {
            object = kvs.cgy();
            kqo.a(new jtz(this.bbx), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = kvs.cgy();
            kqo.a(new jtz(this.bby), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = kvs.cgy();
            kqo.a(new jtz(this.bbz), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.bbL.aDZ()) {
            object = kvs.cgy();
            kqo.a(new jtz(this.bbA), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = kvs.cgy();
            kqo.a(new jtz(this.bbs), (FileFilter)new kyr("gui_"), (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.bbL.aEa()) {
            list2.addAll(this.DB());
        }
        if (this.bbL.aEc()) {
            object = kvs.cgy();
            kqo.a(new jtz(this.bbD), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = kvs.cgy();
            kqo.a(new jtz(this.bbB), (FileFilter)new kyr("veg_"), (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.bbL.aEb()) {
            object = kvs.cgy();
            kqo.a(new jtz(this.bbE), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = kvs.cgy();
            kqo.a(new jtz(this.bbF), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        object2 = null;
        for (n2 = 0; n2 < this.bbM.size(); ++n2) {
            object2 = (String)this.bbM.get(n2);
            if (object2 == null) continue;
            list2.add(new jtz((String)object2));
        }
        list2 = this.A(list2);
        n2 = list2.size();
        ++n2;
        dkh.c(0, "spenefett.io.xml.SFUniqueFileFinder", "creatfindFilesForObject() : **DONE** Found [" + list2.size() + "] files!");
        return list2;
    }

    private List A(List arrayList) {
        HashSet hashSet = new HashSet(arrayList);
        arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        return arrayList;
    }

    private List f(kof kof2) {
        ArrayList arrayList = kvs.cgy();
        if (kof2 != null) {
            int n2 = kof2.getObjectType();
            switch (n2) {
                case 51: {
                    String[] stringArray = ((drw)kof2).kE();
                    for (int i2 = 0; i2 < stringArray.length; ++i2) {
                        arrayList.add(this.bbs + stringArray[i2]);
                    }
                    dkh.c(0, this.getClass().getName(), "getExtraObjectData() : GOT [" + stringArray.length + "] CLOUDs !!\n\n\n");
                    break;
                }
                case 60: {
                    dkh.c(0, "spenefett.io.xml.SFUniqueFileFinder", "getExtraObjectData() : \n\n\nGOT LOGICOBJECT_DESCRIPTION\n\n\n");
                    String string = kof2.getObjectDescriptionFilename();
                    if (string == null || string.equals("") || string.equals("n/a")) break;
                    string = this.bbK + "xml-files/object/logicobject/" + string;
                    arrayList.add(string);
                    break;
                }
            }
        }
        return arrayList;
    }

    private List DB() {
        tf tf2 = new tf();
        List list = tf2.t(new jtz(this.bbC));
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                dkh.c(0, this.getClass().getName(), "copyEngineFiles() : Engine SFFile =" + list.get(i2));
            }
        } else {
            dkh.c(4, this.getClass().getName(), "copyEngineFiles() : FileList for Dump was null!");
        }
        return list;
    }

    private boolean cI(String string) {
        String string2 = kqo.qR(string);
        if (!(string2 = string2.toLowerCase()).startsWith(this.bbN)) {
            return false;
        }
        return Pattern.matches(this.av, string2 = string2.substring(this.bbN.length()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void B(List list) {
        if (list instanceof ArrayList) {
            ArrayList arrayList = (ArrayList)((ArrayList)list).clone();
            if (arrayList.isEmpty()) return;
            Iterator iterator = arrayList.iterator();
            Object e2 = iterator.next();
            iterator.remove();
            Object object = null;
            int n2 = 1;
            while (iterator.hasNext()) {
                object = iterator.next();
                if (!object.equals(e2)) continue;
                iterator.remove();
                ++n2;
            }
            dkh.c(0, "spenefett.io.xml.SFUniqueFileFinder", "findDuplicateObjectCount() : Found [" + n2 + "] references to [" + e2 + "]");
            if (arrayList.isEmpty()) return;
            this.B(arrayList);
            return;
        } else {
            dkh.c(5, "spenefett.io.xml.SFUniqueFileFinder", "findDuplicateObjectCount() : Cannot fint DUPE-COUNT. Only ArrayList objects supported!");
        }
    }
}

