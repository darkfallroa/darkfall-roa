// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class net {
    private static final boolean boqh = false;
    public static final int boqi = 10000;
    public static boolean boqj = false;
    private static int boqk = 0;
    private static int boql = 0;
    public static int boqm = 0;
    public static final int boqn = 0;
    public static final int boqo = 1023;
    public static final int boqp = 1024;
    public static final int boqq = 65500;
    public static final int boqr = 65534;
    public static final int boqs = 65533;
    public static final int boqt = 65532;
    public static final int boqu = 65531;
    public static final int boqv = 65530;
    public static final int boqw = 65529;
    public static final int boqx = 0x20000000;
    public static final int boqy = 0x40000000;
    public static final int boqz = 0;
    public static final int bora = 99;
    public static final int borb = 100;
    public static final int borc = 1123;
    public static final int bord = 1800;
    public static final int bore = 1999;
    public static final int borf = 2000;
    public static final int borg = 2999;
    public static final int borh = 3000;
    public static final int bori = 14999;
    public static final int borj = 15000;
    public static final int bork = 49999;
    public static final int borl = 15000;
    public static final int borm = 49999;
    private static final int born = 50000;
    private static final int boro = 1048575;
    public static final int borp = 1100000;
    public static final int borq = 19999999;
    public static final int borr = 20000000;
    public static final int bors = 39999999;
    public static final int bort = 100000;
    public static final int boru = 100;
    public static final int borv = 0;
    public static final int borw = 1;
    private static final int borx = 2;
    private static final int bory = 8;
    private static final int borz = 9;
    private static final int bosa = 11;
    private static final int bosb = 12;
    private static final int bosc = 13;
    public static final int bosd = 14;
    public static final int bose = 15;
    private static final int bosf = 16;
    private static final int bosg = 17;
    private static final int bosh = 18;
    private static final int bosi = 19;
    private static final int bosj = 20;
    private static final int bosk = 21;
    public static final int bosl = 22;
    private static final int bosm = 23;
    private static final int bosn = 24;
    private static final int boso = 25;
    private static final int bosp = 26;
    private static final int bosq = 27;
    private static final int bosr = 28;
    private static final int boss = 29;
    private static final int bost = 30;
    private static final int bosu = 31;
    private static final int bosv = 32;
    private static final int bosw = 33;
    private static final int bosx = 34;
    private static final int bosy = 35;
    private static final int bosz = 36;
    private static final int bota = 37;
    private static final int botb = 38;
    private static final int botc = 39;
    private static final int botd = 40;
    private static final int bote = 41;
    private static final int cdvl = 42;
    public static final int botf = 1800;
    private static int botg = 50;
    private static int both = 51;
    private static int boti = 52;
    private static int botj = 53;
    private static int botk = 54;
    private static int botl = 55;
    private static int botm = 56;
    private static int botn = 57;
    private static int boto = 58;
    private static int botp = 60;
    private static int botq = 61;
    public static int botr = 62;
    private static int bots = 63;
    private static int bott = 64;
    private static int botu = 65;
    private static int botv = 66;
    private static int botw = 67;
    private static int botx = 68;
    private static int boty = 69;
    private static int botz = 70;
    private static int boua = 71;
    private static int boub = 72;
    private static int bouc = 73;
    private static int boud = 74;
    private static int boue = 75;
    private static int bouf = 76;
    private static int boug = 77;
    private static int bouh = 78;
    private static int boui = 79;
    private static int bouj = 80;
    private static int bouk = 81;
    private static int boul = 82;
    private static int boum = 83;
    private static int boun = 84;
    private static int bouo = 85;
    private static int boup = 86;
    private static int cjma = 87;
    private static int cxht = 88;
    public static final int bouq = 50;
    public static final int bour = 99;
    public static final int bous = 0;
    public static final int bout = 300;
    public static final int bouu = 106;
    public static final int bouv = 134;
    public static final int bouw = 101;
    public static final int boux = 102;
    public static final int bouy = 102;
    public static final int bouz = 105;
    public static final int bova = 300;
    public static final int bovb = 399;
    public static final int bovc = 400;
    public static final int bovd = 499;
    public static final int bove = 1036601;
    public static final int bovf = 1036602;
    public static final int bovg = 51;
    public static final int bovh = 1;
    public static final int bovi = 2;
    public static final int bovj = 3;
    public static final int bovk = 4;
    public static final int bovl = 5;
    public static final int bovm = 6;
    public static final SFGUID bovn = new SFGUID(104, 1800, 1);
    public static final SFGUID bovo = new SFGUID(104, 1800, 1);
    public static final SFGUID bovp = new SFGUID(100, 666, 666);
    public static final SFGUID bovq = new SFGUID(65533, 1800, 2);
    public static final SFGUID bovr = new SFGUID(65533, 1800, 1);
    public static final SFGUID bovs = new SFGUID(65532, 1800, 2);
    public static final SFGUID bovt = new SFGUID(65530, 1800, 2);
    public static SFGUID bovu;
    public static SFGUID bovv;
    public static SFGUID bovw;
    public static SFGUID bovx;
    public static SFGUID bovy;
    public static SFGUID bovz;
    public static SFGUID bowa;
    public static SFGUID bowb;
    public static SFGUID bowc;
    public static SFGUID bowd;
    public static SFGUID bowe;
    public static SFGUID bowf;
    public static SFGUID bowg;
    public static SFGUID bowh;
    public static SFGUID bowi;
    public static SFGUID bowj;
    public static SFGUID bowk;
    public static SFGUID bowl;
    public static SFGUID bowm;
    public static SFGUID bown;
    public static SFGUID bowo;
    public static SFGUID bowp;
    public static SFGUID bowq;
    public static SFGUID bowr;
    public static SFGUID bows;
    public static SFGUID bowt;
    public static SFGUID bowu;
    public static SFGUID bowv;
    public static SFGUID boww;
    public static SFGUID bowx;
    public static SFGUID bowy;
    public static SFGUID bowz;
    public static SFGUID boxa;
    public static SFGUID boxb;
    public static SFGUID boxc;
    public static SFGUID boxd;
    public static SFGUID boxe;
    public static SFGUID boxf;
    public static SFGUID boxg;
    public static SFGUID boxh;
    public static SFGUID boxi;
    public static SFGUID boxj;
    public static SFGUID boxk;
    public static SFGUID boxl;
    public static SFGUID boxm;
    public static SFGUID boxn;
    public static SFGUID boxo;
    public static SFGUID boxp;
    public static SFGUID boxq;
    public static SFGUID boxr;
    public static SFGUID boxs;
    public static SFGUID boxt;
    public static SFGUID boxu;
    public static SFGUID boxv;
    public static SFGUID boxw;
    public static SFGUID boxx;
    public static SFGUID boxy;
    public static SFGUID boxz;
    public static SFGUID boya;
    public static SFGUID boyb;
    public static SFGUID boyc;
    public static SFGUID cjmb;
    public static SFGUID cxhu;
    public static SFGUID boyd;
    public static SFGUID boye;
    public static SFGUID boyf;
    public static SFGUID boyg;
    public static SFGUID boyh;
    public static SFGUID boyi;
    public static SFGUID boyj;
    public static SFGUID boyk;
    public static SFGUID boyl;
    public static SFGUID cdvm;
    public static SFGUID boym;
    public static SFGUID boyn;
    public static SFGUID boyo;
    public static SFGUID boyp;
    public static SFGUID boyq;
    public static SFGUID boyr;
    public static SFGUID boys;
    public static SFGUID boyt;
    public static SFGUID boyu;
    public static SFGUID boyv;
    public static SFGUID dlr;
    public static SFGUID boyw;
    public static SFGUID boyx;
    public static SFGUID boyy;
    public static SFGUID boyz;
    public static SFGUID boza;
    public static SFGUID bozb;
    public static SFGUID bozc;
    public static SFGUID cxhv;
    public static SFGUID bozd;
    public static SFGUID boze;
    public static SFGUID bozf;
    public static SFGUID dob;
    public static SFGUID aagg;
    public static SFGUID bozg;
    public static SFGUID bozh;
    public static SFGUID bozi;
    public static SFGUID bozj;
    public static SFGUID bozk;
    public static SFGUID bozl;
    public static SFGUID bozm;
    public static SFGUID bozn;
    public static SFGUID tzr;
    public static SFGUID bozo;
    public static SFGUID bozp;
    public static SFGUID bozq;
    public static SFGUID bozr;
    public static SFGUID bozs;
    public static SFGUID bozt;
    public static SFGUID bozu;
    public static SFGUID bozv;
    public static SFGUID bozw;
    public static SFGUID bozx;
    public static SFGUID bozy;
    public static SFGUID bozz;
    public static SFGUID bpaa;
    public static SFGUID bpab;
    public static SFGUID bpac;
    public static SFGUID bpad;
    public static SFGUID bpae;
    public static SFGUID bpaf;
    public static SFGUID bpag;
    public static SFGUID bpah;
    public static SFGUID bpai;
    public static SFGUID bpaj;
    public static SFGUID bpak;
    public static SFGUID bpal;
    public static SFGUID bpam;
    public static SFGUID bpan;
    public static SFGUID bpao;
    public static SFGUID bpap;
    public static SFGUID bpaq;
    public static SFGUID bpar;
    public static SFGUID bpas;
    public static SFGUID bpat;
    public static SFGUID ccta;
    public static SFGUID cdax;
    public static SFGUID cday;
    public static SFGUID bpau;
    public static Map bpav;
    public static Map bpaw;
    public static SFGUID bpax;
    public static SFGUID cjmc;
    public static SFGUID cxhw;
    public static SFGUID cjqd;
    public static SFGUID bpay;
    public static SFGUID bpaz;
    public static SFGUID bpba;
    public static SFGUID bpbb;
    public static SFGUID bpbc;
    public static SFGUID bpbd;
    public static SFGUID bpbe;
    public static SFGUID cdvn;
    public static SFGUID bpbf;
    public static SFGUID bpbg;
    public static SFGUID bpbh;
    public static SFGUID bbr;
    public static SFGUID bpbi;
    public static SFGUID CameraRelationGUID;
    public static SFGUID ozp;
    public static SFGUID bpbj;
    public static SFGUID bpbk;
    public static SFGUID bpbl;
    public static SFGUID nlu;
    public static SFGUID bpbm;
    public static SFGUID bpbn;
    public static SFGUID bpbo;
    public static SFGUID bpbp;
    public static SFGUID bpbq;
    public static SFGUID bpbr;
    public static SFGUID bpbs;
    public static SFGUID bpbt;
    public static SFGUID bpbu;
    public static SFGUID bpbv;
    public static SFGUID bpbw;
    public static SFGUID bpbx;
    public static SFGUID bpby;
    public static SFGUID bpbz;
    public static SFGUID bpca;
    public static SFGUID bpcb;
    public static SFGUID bpcc;
    public static SFGUID bpcd;
    public static SFGUID bpce;
    public static SFGUID bpcf;
    public static SFGUID bpcg;
    public static SFGUID bpch;
    public static SFGUID bpci;
    public static SFGUID bpcj;
    public static SFGUID bpck;
    public static SFGUID bpcl;
    public static SFGUID cxhx;
    public static SFGUID bpcm;
    public static SFGUID bpcn;
    public static SFGUID bpco;
    public static SFGUID bpcp;
    public static SFGUID bpcq;
    public static SFGUID bpcr;
    public static SFGUID bpcs;
    public static SFGUID bpct;
    public static SFGUID bpcu;
    public static SFGUID bpcv;
    public static SFGUID bpcw;
    public static SFGUID bpcx;
    public static SFGUID bpcy;
    public static SFGUID bpcz;
    public static SFGUID bpda;
    public static SFGUID bpdb;
    public static SFGUID bpdc;
    public static SFGUID bpdd;
    public static SFGUID bpde;
    public static SFGUID bpdf;
    public static SFGUID bpdg;
    public static SFGUID bpdh;
    public static SFGUID bpdi;
    public static SFGUID bpdj;
    public static SFGUID bpdk;
    public static SFGUID bpdl;
    public static SFGUID bpdm;
    public static SFGUID bpdn;
    public static SFGUID bpdo;
    public static SFGUID bpdp;
    public static SFGUID bpdq;
    public static SFGUID bpdr;
    public static SFGUID bpds;
    public static SFGUID bpdt;
    public static SFGUID bpdu;
    public static SFGUID bpdv;
    public static SFGUID bpdw;
    public static SFGUID bpdx;
    public static SFGUID bpdy;
    public static SFGUID bpdz;
    public static SFGUID bpea;
    public static SFGUID bpeb;
    public static SFGUID bpec;
    public static SFGUID bped;
    public static SFGUID bpee;
    public static SFGUID bpef;
    public static SFGUID bpeg;
    public static SFGUID bpeh;
    public static SFGUID bpei;
    public static SFGUID bpej;
    public static SFGUID bpek;
    public static SFGUID cxhy;
    public static SFGUID bpel;
    public static SFGUID bpem;
    public static SFGUID bpen;
    public static SFGUID bpeo;
    public static SFGUID bpep;
    public static SFGUID bpeq;
    public static SFGUID bper;
    public static SFGUID bpes;
    public static SFGUID bpet;
    public static SFGUID bpeu;
    public static SFGUID bpev;
    public static SFGUID bpew;
    public static SFGUID bpex;
    public static SFGUID bpey;
    public static SFGUID cesb;
    public static SFGUID cesc;
    public static SFGUID cesd;
    public static SFGUID bpez;
    public static SFGUID bpfa;
    public static SFGUID bpfb;
    public static SFGUID bpfc;
    public static SFGUID bpfd;
    public static SFGUID bpfe;
    public static SFGUID bpff;
    public static SFGUID bpfg;
    public static SFGUID bpfh;
    public static SFGUID bpfi;
    public static SFGUID bpfj;
    public static SFGUID bpfk;
    public static SFGUID bpfl;
    public static SFGUID bpfm;
    public static SFGUID bpfn;
    public static SFGUID bpfo;
    public static SFGUID bpfp;
    public static SFGUID bpfq;
    public static SFGUID ccgj;
    public static SFGUID ccgk;
    public static SFGUID bpfr;
    public static SFGUID bpfs;
    public static SFGUID bpft;
    public static SFGUID bpfu;
    public static SFGUID bpfv;
    public static SFGUID bpfw;
    public static SFGUID bpfx;
    public static SFGUID bpfy;
    public static SFGUID bpfz;
    public static SFGUID bpga;
    public static SFGUID bpgb;
    public static SFGUID avjk;
    public static SFGUID bpgc;
    public static SFGUID bpgd;
    public static SFGUID bpge;
    public static final String bpgf = "engineobjects";
    public static final String bpgg = "SERVER";
    public static SFGUID bpgh;
    public static SFGUID bpgi;
    public static SFGUID bpgj;
    public static SFGUID bpgk;
    public static SFGUID bpgl;
    public static SFGUID bpgm;
    public static SFGUID bpgn;
    public static SFGUID bpgo;
    public static SFGUID bpgp;
    public static SFGUID bpgq;
    public static SFGUID bpgr;
    public static SFGUID bpgs;
    public static SFGUID bpgt;
    public static SFGUID bpgu;
    public static SFGUID bpgv;
    private static final List bpgw;
    public static SFGUID bpgx;
    public static SFGUID dgh;
    private static volatile SFGUID cxhz;

    private static void dwe(int n) {
        int n2 = n % 10 + 106;
        if (n >= 106 && n <= 134) {
            n2 = n;
        } else if (nju.cjmh != 1) {
            if (nju.cjmh <= 0) {
                // empty if block
            }
        } else {
            n2 = 106;
        }
        bovu = new SFGUID(n2, 8, 1);
        nhv.aav(3, "SFComponentGUIDs", "initializeStorageServers() node " + n + " -> storage node " + n2 + " (StorageNodeCount=" + nju.cjmh + ", DEBUG=false, RELEASE_BRANCH=false)");
    }

    public static void eoz(int n) {
        net.dwe(n);
    }

    private static void dwf(int n) {
        if (boqj) {
            return;
        }
        boqj = true;
        int n2 = net.dwl(n);
        if (n2 == 0) {
            // empty if block
        }
        boql = SFDarkfallConfig.sah() ? 5000 : 1100000 + (n - 300) * 100000;
        boqk = n2;
        bpgw.add(botn);
        botn += boqk;
        bpgw.add(both);
        both += boqk;
        bpgw.add(botg);
        botg += boqk;
        bpgw.add(boti);
        boti += boqk;
        bpgw.add(botj);
        botj += boqk;
        bpgw.add(botp);
        botp += boqk;
        bpgw.add(botq);
        botq += boqk;
        bpgw.add(botr);
        botr += boqk;
        bpgw.add(bots);
        bots += boqk;
        bpgw.add(bott);
        bott += boqk;
        bpgw.add(bouk);
        bouk += boqk;
        bpgw.add(botu);
        botu += boqk;
        bpgw.add(botv);
        botv += boqk;
        bpgw.add(botm);
        botm += boqk;
        bpgw.add(boto);
        boto += boqk;
        bpgw.add(botw);
        botw += boqk;
        bpgw.add(botx);
        botx += boqk;
        bpgw.add(botl);
        botl += boqk;
        bpgw.add(boty);
        boty += boqk;
        bpgw.add(botk);
        botk += boqk;
        bpgw.add(botz);
        botz += boqk;
        bpgw.add(boua);
        boua += boqk;
        bpgw.add(boub);
        boub += boqk;
        bpgw.add(bouc);
        bouc += boqk;
        bpgw.add(boud);
        boud += boqk;
        bpgw.add(boue);
        boue += boqk;
        bpgw.add(bouf);
        bouf += boqk;
        bpgw.add(boug);
        boug += boqk;
        bpgw.add(bouh);
        bouh += boqk;
        bpgw.add(boui);
        boui += boqk;
        bpgw.add(bouj);
        bouj += boqk;
    }

    public static int dwg(int n) {
        int n2 = n;
        if (SFDarkfallConfig.sah()) {
            return 3;
        }
        if (n >= 15000 && n <= 49999) {
            n -= 15000;
            n = 400 + n / 100;
            return n;
        }
        if (n >= 1100000 && n <= 19999999) {
            n -= 1100000;
            n = 400 + n / 100000;
            return n;
        }
        assert (false);
        return 0;
    }

    public static int dwh(int n) {
        if (n < 50000 || n >= 0x100000) {
            return net.dwi(n);
        }
        return net.dwk(n);
    }

    public static int dwi(int n) {
        int n2 = n;
        if (SFDarkfallConfig.sah()) {
            return 3;
        }
        if (n >= 15000 && n <= 49999) {
            n -= 15000;
            n = 300 + n / 100;
            return n;
        }
        if (n >= 1100000 && n <= 19999999) {
            n -= 1100000;
            n = 300 + n / 100000;
            return n;
        }
        if (n >= 20000000 && n <= 39999999) {
            n = n - 20000000 - 50000;
            n = 300 + n / 100;
            return n;
        }
        if (n >= 50000 && n < 0x100000) {
            return net.dwk(n);
        }
        assert (false);
        return 0;
    }

    public static boolean dwj(int n) {
        if (n > 10000000) {
            return true;
        }
        if (n < 50000 || n >= 0x100000) {
            nhv.aav(5, "SFComponentGUIDs", "isValidCharacterID() : Someone is cheating ! CharacterID = " + n);
            return false;
        }
        return true;
    }

    public static boolean epa(int n) {
        if (!nju.cjmg) {
            return true;
        }
        return n >= 300 && n < 300 + nju.cjmi;
    }

    public static void byf(SFGUID sFGUID) {
        cxhz = sFGUID;
    }

    public static int dwk(int n) {
        SFGUID sFGUID = cxhz;
        if (sFGUID != null && sFGUID.getObjectSpaceGUID() == n) {
            return sFGUID.getNodeID();
        }
        return net.abo(n, true);
    }

    public static int epb(int n) {
        return net.abo(n, false);
    }

    private static int abo(int n, boolean bl) {
        if (SFDarkfallConfig.sah()) {
            return 3;
        }
        if (n < 50000 || n >= 0x100000) {
            if (n >= 20000000 && n <= 39999999) {
                return net.abo(n - 20000000, bl);
            }
            assert (false);
            return 0;
        }
        int n2 = n - 50000;
        n2 /= 10000;
        if (bl && nju.cjmg) {
            n2 %= nju.cjmi;
        }
        int n3 = 300 + n2;
        return n3;
    }

    public static SFGUID aak(SFGUID sFGUID, int n, int n2) {
        int n3 = sFGUID.getNodeID();
        int n4 = sFGUID.getObjectSpaceGUID();
        int n5 = sFGUID.getObjectGUID();
        if (!(n4 >= 15000 && n4 <= 49999 || n4 >= 50 && n4 <= 99)) {
            return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        }
        if (n4 < 50 || n4 > 99) {
            n4 -= net.dwl(n3);
        }
        if (n4 >= 50 && n4 <= 99 && n5 >= 0 && n5 <= 300) {
            int n6 = 0;
            n6 = n >= 400 && n <= 499 ? net.dwl(net.dwi(n2)) : net.dwl(net.epb(n2));
            SFGUID sFGUID2 = new SFGUID(n, n4 + n6, sFGUID.getObjectGUID());
            assert (n6 >= 0) : "ExternalOffset is 0 !";
            return sFGUID2;
        }
        return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }

    public static SFGUID aal(SFGUID sFGUID, int n, int n2) {
        int n3 = sFGUID.getNodeID();
        int n4 = sFGUID.getObjectSpaceGUID();
        int n5 = sFGUID.getObjectGUID();
        if (!(n4 >= 15000 && n4 <= 49999 || n4 >= 50 && n4 <= 99)) {
            return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        }
        if (n4 < 50 || n4 > 99) {
            n4 -= net.dwl(n3);
        }
        if (n4 >= 50 && n4 <= 99 && n5 >= 0 && n5 <= 300) {
            int n6 = 0;
            n6 = n >= 400 && n <= 499 ? net.dwl(net.dwi(n2)) : net.dwl(net.epb(n2));
            SFGUID sFGUID2 = new SFGUID(n, n4 + n6, sFGUID.getObjectGUID());
            assert (n6 >= 0) : "ExternalOffset is 0 !";
            return sFGUID2;
        }
        return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }

    public static SFGUID asb(int n, int n2) {
        int n3 = net.dwl(net.epb(n2));
        return new SFGUID(n, botg - boqk + n3, 74);
    }

    public static SFGUID acu(SFGUID sFGUID, int n) {
        assert (n != 0) : "ExternalNodeID = 0, InternalGUID = " + String.valueOf(sFGUID);
        assert (sFGUID != null);
        assert (boqj) : "Base Values not initialized!";
        int n2 = sFGUID.getNodeID();
        int n3 = sFGUID.getObjectSpaceGUID();
        int n4 = sFGUID.getObjectGUID();
        if (!(n3 >= 15000 && n3 <= 49999 || n3 >= 50 && n3 <= 99)) {
            return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        }
        assert ((n3 -= net.dwl(n2)) >= 0) : "InternalObjectSpaceID in invalid: " + n3;
        if (n3 >= 50 && n3 <= 99 && n4 >= 0 && n4 <= 300) {
            int n5 = net.dwl(n);
            SFGUID sFGUID2 = new SFGUID(n, n3 + n5, sFGUID.getObjectGUID());
            return sFGUID2;
        }
        return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }

    public static boolean bmq(SFGUID sFGUID) {
        if (sFGUID == null || bpfw == null) {
            return false;
        }
        if (sFGUID.getNodeID() < 1024) {
            return false;
        }
        int n = sFGUID.getObjectSpaceGUID();
        if (n < 15000 || n > 49999) {
            return false;
        }
        int n2 = bpfw.getObjectSpaceGUID() % 100;
        return n % 100 == n2;
    }

    public static SFGUID bmr(SFGUID sFGUID) {
        assert (boqj);
        if (sFGUID == null) {
            return null;
        }
        return new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 51);
    }

    public static SFGUID acv(SFGUID sFGUID, int n) {
        return new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }

    private static int dwl(int n) {
        if (n >= 300 && n <= 399) {
            int n2 = 15000 + (n - 300) * 100;
            return n2;
        }
        if (n >= 400 && n <= 499) {
            assert (false) : "AI NODE OFFSET NOT SUPPORTED! NodeID = " + n;
            int n3 = 15000 + (n - 400) * 100;
            return n3;
        }
        return 0;
    }

    public static SFGUID dwm(int n) {
        return new SFGUID(n, 1, 1);
    }

    public static SFGUID ajp(int n, int n2) {
        return new SFGUID(n, n2, 50);
    }

    public static SFGUID bms(SFGUID sFGUID) {
        return new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 49);
    }

    public static SFGUID rzx() {
        return new SFGUID(dgh.getNodeID(), dgh.getObjectSpaceGUID(), 49);
    }

    public static SFGUID dwn(int n) {
        assert (boqj);
        return new SFGUID(net.dwk(n), n, 50);
    }

    public static SFGUID bmt(SFGUID sFGUID) {
        assert (boqj);
        if (sFGUID == null) {
            return null;
        }
        return new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 50);
    }

    public static SFGUID acw(SFGUID sFGUID, int n) {
        assert (boqj);
        if (sFGUID == null) {
            return null;
        }
        if (n <= 0) {
            return null;
        }
        return new SFGUID(n, sFGUID.getObjectSpaceGUID(), 50);
    }

    public static SFGUID abd(int n, SFGUID sFGUID) {
        assert (boqj);
        assert (n != sFGUID.getNodeID()) : "ServerNodeID = ObjectGUID.getNodeID() ->" + n;
        int n2 = sFGUID.getObjectSpaceGUID();
        if (n2 >= 50000 && n2 < 0x100000) {
            n = net.dwk(n2);
        } else if (n2 >= 15000 && n2 <= 49999) {
            n = net.dwi(n2);
        } else if (n2 >= 1100000 && n2 <= 19999999) {
            n = net.dwi(n2);
        }
        return net.acu(sFGUID, n);
    }

    public static boolean bmu(SFGUID sFGUID) {
        int n = sFGUID.getObjectSpaceGUID();
        return n >= 50000 && n < 0x100000;
    }

    public static boolean bmv(SFGUID sFGUID) {
        if (sFGUID.getObjectSpaceGUID() >= 20000000 && sFGUID.getObjectSpaceGUID() <= 39999999) {
            return true;
        }
        return sFGUID.getObjectSpaceGUID() >= 1100000 && sFGUID.getObjectSpaceGUID() <= 19999999;
    }

    public static int bmw(SFGUID sFGUID) {
        if (net.bmv(sFGUID)) {
            return sFGUID.getObjectSpaceGUID() - 20000000;
        }
        return sFGUID.getObjectSpaceGUID();
    }

    public static void ajq(int n, int n2) {
        net.ajs(n, n2);
    }

    public static void ajr(int n, int n2) {
        net.dwf(n2);
        bovv = new SFGUID(n, 0, 0);
        bovw = new SFGUID(n, 1, 0);
        bovx = new SFGUID(n, 2, 0);
        bowd = new SFGUID(n, botg, 0);
        if (SFDarkfallConfig.sam()) {
            bowg = new SFGUID(n2, 9, 0);
        }
        if (SFDarkfallConfig.sah()) {
            bowc = new SFGUID(n2, both, 0);
            bowf = new SFGUID(n2, 11, 0);
            bowh = new SFGUID(n2, 12, 0);
            bowq = new SFGUID(n2, 18, 0);
        } else {
            bowc = new SFGUID(n, both, 0);
            bowf = new SFGUID(n, 11, 0);
            bowh = new SFGUID(n, 12, 0);
            bowq = new SFGUID(102, 18, 0);
        }
        bpgl = new SFGUID(bowq.getNodeID(), bowq.getObjectSpaceGUID(), 1);
        bowk = new SFGUID(n, boti, 0);
        bowm = new SFGUID(n, 14, 0);
        boyo = new SFGUID(n, 31, 0);
        boyp = new SFGUID(n, 40, 0);
        boyq = new SFGUID(n, 41, 0);
        boxb = new SFGUID(n, 24, 0);
        boyt = new SFGUID(n, 24, 1);
        boyu = new SFGUID(n2, 1, 79);
        boyv = new SFGUID(n2, 1, 81);
        bpbf = new SFGUID(n, botg, 51);
        bpbg = new SFGUID(n, botg, 52);
        bpbh = new SFGUID(n, botg, 53);
        bbr = new SFGUID(n, botg, 54);
        bpbi = new SFGUID(n, botg, 55);
        CameraRelationGUID = null;
        ozp = new SFGUID(n, botg, 57);
        bpbj = new SFGUID(n, botg, 58);
        bpbk = new SFGUID(n, botg, 59);
        bpfg = new SFGUID(n, botg, 60);
        bpbl = new SFGUID(n, botg, 61);
        nlu = new SFGUID(n, botg, 62);
        bpbm = new SFGUID(n, botg, 63);
        bpbn = new SFGUID(n, botg, 64);
        bpbq = new SFGUID(n, botg, 67);
        bpbt = new SFGUID(n, botg, 68);
        bpbu = new SFGUID(n, botg, 69);
        bpbv = new SFGUID(n, botg, 70);
        bpbw = new SFGUID(n, botg, 71);
        bpbx = new SFGUID(n, botg, 72);
        bpby = new SFGUID(n, botg, 73);
        bpbr = new SFGUID(n, botg, 74);
        bpbz = new SFGUID(n, botg, 75);
        bpca = new SFGUID(n, botg, 76);
        bpbs = new SFGUID(n, botg, 77);
        bpcb = new SFGUID(n, botg, 78);
        bpda = new SFGUID(n, 14, 101);
        bpdb = new SFGUID(n, 14, 102);
        bpdc = new SFGUID(n, 14, 103);
        bpdd = new SFGUID(n, 14, 104);
        bpdf = new SFGUID(n, 14, 105);
        bpdh = new SFGUID(n, 14, 106);
        bpdi = new SFGUID(n, 14, 107);
        bpdj = new SFGUID(n, 14, 108);
        bpdg = new SFGUID(n, 14, 109);
        bpdk = new SFGUID(n, 14, 110);
        bpdl = new SFGUID(n, 14, 111);
        bpdm = new SFGUID(n, 14, 112);
        bpdn = new SFGUID(n, 14, 113);
        bpdo = new SFGUID(n, 14, 114);
        bpdp = new SFGUID(n, 14, 115);
        bpdq = new SFGUID(n, 14, 116);
        bpdr = new SFGUID(n, 14, 117);
        bpds = new SFGUID(n, 14, 118);
        bpdt = new SFGUID(n, 14, 119);
        bpdu = new SFGUID(n, 14, 120);
        bpdv = new SFGUID(n, 14, 121);
        bpdw = new SFGUID(n, 14, 122);
        bpdx = new SFGUID(n, 14, 123);
        bpdy = new SFGUID(n, 14, 124);
        bpdz = new SFGUID(n, 14, 125);
        bpea = new SFGUID(n, 14, 126);
        bpeb = new SFGUID(n, 14, 127);
        bpec = new SFGUID(n, 14, 128);
        bped = new SFGUID(n, 14, 129);
        bpee = new SFGUID(n, 14, 130);
        bpde = new SFGUID(n, 14, 131);
        bpef = new SFGUID(n, 14, 132);
        bpeg = new SFGUID(n, 14, 133);
        bpeh = new SFGUID(n, 14, 134);
        bpei = new SFGUID(n, 14, 135);
        bpel = new SFGUID(n, 14, 136);
        bpem = new SFGUID(n, 14, 137);
        bpen = new SFGUID(n, 14, 138);
        bpeo = new SFGUID(n, 14, 139);
        bpep = new SFGUID(n, 14, 140);
        bpej = new SFGUID(n, 14, 141);
        bpeq = new SFGUID(n, 14, 142);
        bpek = new SFGUID(n, 14, 143);
        cxhy = new SFGUID(n, 14, 145);
        bozd = new SFGUID(n, 14, 144);
        bpcp = new SFGUID(n, 39, 0);
        bpcq = new SFGUID(n, 39, 1);
        bpcs = new SFGUID(n, 39, 2);
        bpcr = new SFGUID(n, 39, 3);
        bpct = new SFGUID(n, 2, 1);
        bpcu = new SFGUID(n, 2, 2);
        bpcv = new SFGUID(n, 2, 3);
        bpcw = new SFGUID(n, 2, 4);
        bpcy = new SFGUID(n, 2, 5);
        bpcz = new SFGUID(n, 2, 6);
        bpcx = new SFGUID(n, 2, 7);
        bowi = new SFGUID(n, 13, 0);
        bpfd = new SFGUID(n, 13, 1);
        bpfg = new SFGUID(n, 13, 202);
        bpfh = new SFGUID(n, 13, 203);
        bpfi = new SFGUID(n, 13, 204);
        bpfj = new SFGUID(n, 13, 205);
        bpfk = new SFGUID(n, 13, 206);
        bpfl = new SFGUID(n, 13, 207);
        bpfm = new SFGUID(n, 13, 208);
        bpfn = new SFGUID(n, 13, 209);
        bpfo = new SFGUID(n, 13, 210);
        bpfp = new SFGUID(n, 13, 211);
        bpfq = new SFGUID(n, 13, 212);
        ccgj = new SFGUID(n, 13, 218);
        ccgk = new SFGUID(n, 13, 219);
        bpfr = new SFGUID(n, 13, 213);
        bpfs = new SFGUID(n, 13, 214);
        bpft = new SFGUID(n, 13, 215);
        bpfu = new SFGUID(n, 13, 216);
        bpfv = new SFGUID(n, 13, 217);
        bpfw = new SFGUID(n, boti, 1);
        bpcl = new SFGUID(n, boti, 2);
        cxhx = new SFGUID(n, boti, 3);
        bowr = new SFGUID(n, 19, 0);
        bpgm = new SFGUID(n, 19, 3);
        boyw = new SFGUID(n, 19, 4);
        bowt = new SFGUID(n, 21, 0);
        bpgp = new SFGUID(n, 21, 3);
        bowy = new SFGUID(n2, botp, 0);
        bozt = new SFGUID(n2, botp, 2);
        bowz = new SFGUID(n2, botq, 0);
        bozv = new SFGUID(n2, botq, 2);
        boxa = new SFGUID(n2, botr, 0);
        boxd = new SFGUID(n2, bots, 0);
        bozx = new SFGUID(n2, bots, 2);
        boxg = new SFGUID(n2, boto, 0);
        bpaj = new SFGUID(n2, boto, 2);
        boxe = new SFGUID(n2, bott, 0);
        bpab = new SFGUID(n2, bott, 2);
        boxf = new SFGUID(n2, bouk, 0);
        bpad = new SFGUID(n2, bouk, 2);
        boxh = new SFGUID(n2, botu, 0);
        bpaf = new SFGUID(n2, botu, 2);
        boxi = new SFGUID(n2, botv, 0);
        bpah = new SFGUID(n2, botv, 2);
        boxj = new SFGUID(n2, botm, 0);
        bpcc = new SFGUID(n2, botm, 2);
        bpcd = new SFGUID(n2, botm, 3);
        bpce = new SFGUID(n2, botm, 4);
        boxk = new SFGUID(n2, botw, 0);
        bpal = new SFGUID(n2, botw, 2);
        boxn = new SFGUID(n2, boty, 0);
        bpan = new SFGUID(n2, boty, 2);
        boxo = new SFGUID(n2, botk, 0);
        boxv = new SFGUID(n2, botz, 0);
        boxw = new SFGUID(n2, boua, 0);
        boxy = new SFGUID(n2, boub, 0);
        boxz = new SFGUID(n2, bouc, 0);
        boya = new SFGUID(n2, boud, 0);
        boyd = new SFGUID(n2, boue, 0);
        boye = new SFGUID(n2, bouf, 0);
        boyf = new SFGUID(n2, boug, 0);
        boyg = new SFGUID(n2, bouh, 0);
        boyh = new SFGUID(n2, boui, 0);
        boyk = new SFGUID(n2, bouj, 0);
        boxm = new SFGUID(n, 26, 0);
        boxp = new SFGUID(n2, 27, 0);
        bpcm = new SFGUID(n2, 27, 1);
        boxr = new SFGUID(n, 29, 0);
        bper = new SFGUID(n, 29, 1);
        bpes = new SFGUID(n, 29, 2);
        bpet = new SFGUID(n, 29, 3);
        boxu = new SFGUID(n, 33, 0);
        bpbo = new SFGUID(n, 33, 1);
        bpbp = new SFGUID(n, 33, 2);
        bpev = new SFGUID(n, 33, 3);
        bpfc = new SFGUID(n, 33, 4);
        bpew = new SFGUID(n, 33, 5);
        bpfb = new SFGUID(n, 33, 6);
        bpex = new SFGUID(n, 33, 7);
        bpey = new SFGUID(n, 33, 8);
        cesb = new SFGUID(n, 33, 9);
        cesc = new SFGUID(n, 33, 10);
        cesd = new SFGUID(n, 33, 11);
        boyp = new SFGUID(n, 40, 0);
        bpez = new SFGUID(n, 40, 1);
        boyq = new SFGUID(n, 41, 0);
        bpfa = new SFGUID(n, 41, 1);
        boyo = new SFGUID(n, 31, 0);
        bpeu = new SFGUID(n, 31, 1);
        boxs = new SFGUID(n2, 30, 0);
        bpcn = new SFGUID(n2, 30, 1);
        boxt = new SFGUID(n2, 32, 0);
        bpco = new SFGUID(n2, 32, 1);
        if (SFDarkfallConfig.saf()) {
            bpcm = net.acu(bpcm, 101);
        }
        net.ajs(n, n2);
    }

    private static void ajs(int n, int n2) {
        net.dwf(n2);
        assert (SFDarkfallConfig.saf() || SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam());
        bowb = new SFGUID(n2, 8, 0);
        dlr = new SFGUID(n2, 8, 1);
        boyx = new SFGUID(n2, 8, 2);
        boyy = new SFGUID(n2, 8, 3);
        boyz = new SFGUID(n2, 8, 4);
        boza = new SFGUID(n2, 8, 5);
        dob = new SFGUID(n2, 8, 7);
        bozg = new SFGUID(n2, 8, 9);
        bozi = new SFGUID(n2, 8, 11);
        bozj = new SFGUID(n2, 8, 12);
        boze = new SFGUID(n2, 1800, 6);
        bozl = new SFGUID(n2, 8, 22);
        bozl = net.acu(bozl, 101);
        bozk = new SFGUID(n2, 8, 13);
        bozk = net.acu(bozk, 101);
        bozb = new SFGUID(n2, 8, 6);
        if (!SFDarkfallConfig.sah()) {
            bozb = net.acu(bozb, 101);
        }
        bozc = new SFGUID(n2, 8, 23);
        if (!SFDarkfallConfig.sah()) {
            bozc = net.acu(bozc, 101);
        }
        cxhv = new SFGUID(n2, 8, 24);
        if (!SFDarkfallConfig.sah()) {
            cxhv = net.acu(cxhv, 101);
        }
        aagg = new SFGUID(n2, 8, 8);
        aagg = net.acu(aagg, 101);
        bozh = new SFGUID(n2, 8, 18);
        if (!SFDarkfallConfig.sah()) {
            bozh = net.acu(bozh, 101);
        }
        bozf = new SFGUID(n2, 8, 19);
        if (!SFDarkfallConfig.sah()) {
            bozf = net.acu(bozf, 101);
        }
        bozm = new SFGUID(n2, 8, 14);
        bozn = new SFGUID(n2, 8, 15);
        bpff = new SFGUID(n2, 8, 16);
        tzr = new SFGUID(n2, 8, 20);
        bpfy = new SFGUID(n2, 8, 21);
        bowc = new SFGUID(n, both, 0);
        bpch = new SFGUID(n, both, 1);
        bpci = new SFGUID(n, both, 2);
        bpcj = new SFGUID(n, both, 3);
        bowj = new SFGUID(n2, 13, 0);
        bpfe = new SFGUID(n2, 13, 1);
        bown = new SFGUID(n2, botj, 0);
        bpgi = new SFGUID(n2, botj, 1);
        bowl = new SFGUID(n2, boti, 0);
        bpfx = new SFGUID(n2, boti, 1);
        bpck = new SFGUID(n2, boti, 2);
        bovy = new SFGUID(n2, botn, 0);
        bpfz = new SFGUID(n2, botn, 1);
        bpgb = new SFGUID(n2, botn, 2);
        bpga = new SFGUID(n2, botn, 3);
        bovz = new SFGUID(n2, botl, 0);
        avjk = new SFGUID(n2, botl, 1);
        bowo = new SFGUID(n2, 16, 0);
        bpgj = new SFGUID(n2, 16, 1);
        bowv = new SFGUID(n2, 23, 0);
        bozo = new SFGUID(n2, bowv.getObjectSpaceGUID(), 1);
        bozp = new SFGUID(n2, bowv.getObjectSpaceGUID(), 2);
        bozq = new SFGUID(n2, bowv.getObjectSpaceGUID(), 3);
        boyb = new SFGUID(n2, boum, 0);
        bpau = new SFGUID(n2, boyb.getObjectSpaceGUID(), 1);
        boyc = new SFGUID(n2, boup, 0);
        bpax = new SFGUID(n2, boyc.getObjectSpaceGUID(), 1);
        cjmb = new SFGUID(n2, cjma, 0);
        cjmc = new SFGUID(n2, cjmb.getObjectSpaceGUID(), 1);
        cjqd = new SFGUID(n2, cjmb.getObjectSpaceGUID(), 2);
        boww = new SFGUID(n2, 37, 0);
        bozr = new SFGUID(n2, boww.getObjectSpaceGUID(), 1);
        bowx = new SFGUID(n2, 38, 0);
        bozs = new SFGUID(n2, bowx.getObjectSpaceGUID(), 1);
        bowp = new SFGUID(n2, 17, 0);
        bpgk = new SFGUID(bowp.getNodeID(), bowp.getObjectSpaceGUID(), 1);
        bows = new SFGUID(n2, 20, 0);
        bpgn = new SFGUID(bows.getNodeID(), bows.getObjectSpaceGUID(), 1);
        bpgo = new SFGUID(bows.getNodeID(), bows.getObjectSpaceGUID(), 2);
        boxc = new SFGUID(n2, 25, 0);
        bpgq = new SFGUID(boxc.getNodeID(), boxc.getObjectSpaceGUID(), 1);
        boxq = new SFGUID(n2, 28, 0);
        bpgr = new SFGUID(boxq.getNodeID(), boxq.getObjectSpaceGUID(), 1);
        boyi = new SFGUID(n2, 34, 0);
        bpgs = new SFGUID(boyi.getNodeID(), boyi.getObjectSpaceGUID(), 1);
        boyj = new SFGUID(n2, 35, 0);
        bpgt = new SFGUID(boyj.getNodeID(), boyj.getObjectSpaceGUID(), 1);
        boyl = new SFGUID(n2, 36, 0);
        bpbe = new SFGUID(boyl.getNodeID(), boyl.getObjectSpaceGUID(), 1);
        cdvm = new SFGUID(n2, 42, 0);
        cdvn = new SFGUID(cdvm.getNodeID(), cdvm.getObjectSpaceGUID(), 1);
        bozu = new SFGUID(n2, botp, 1);
        bozw = new SFGUID(n2, botq, 1);
        bozz = new SFGUID(n2, botr, 1);
        bozy = new SFGUID(n2, bots, 1);
        bpaa = new SFGUID(n2, bott, 1);
        bpac = new SFGUID(n2, bouk, 1);
        bpae = new SFGUID(n2, botu, 1);
        bpag = new SFGUID(n2, botv, 1);
        bpai = new SFGUID(n2, boto, 1);
        bpak = new SFGUID(n2, botw, 1);
        bpam = new SFGUID(n2, boty, 1);
        bpao = new SFGUID(n2, botz, 1);
        bpap = new SFGUID(n2, boua, 1);
        bpaq = new SFGUID(n2, boul, 1);
        bpar = new SFGUID(n2, boub, 1);
        bpas = new SFGUID(n2, bouc, 1);
        bpat = new SFGUID(n2, boud, 1);
        ccta = new SFGUID(n2, boud, 2);
        cdax = new SFGUID(n2, boud, 3);
        cday = new SFGUID(n2, boud, 4);
        bpau = new SFGUID(n2, boum, 1);
        cjmc = new SFGUID(n2, cjma, 1);
        cjqd = new SFGUID(n2, cjma, 2);
        bpay = new SFGUID(n2, boue, 1);
        bpaz = new SFGUID(n2, bouf, 1);
        bpba = new SFGUID(n2, boug, 1);
        bpbb = new SFGUID(n2, bouh, 1);
        bpbc = new SFGUID(n2, boui, 1);
        bpbd = new SFGUID(n2, bouj, 1);
        boxl = new SFGUID(n2, botx, 0);
        boyr = new SFGUID(n2, bouo, 1);
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.saf()) {
            bowv = new SFGUID(102, 23, 0);
            bozo = new SFGUID(bowv.getNodeID(), bowv.getObjectSpaceGUID(), 1);
            bozp = new SFGUID(bowv.getNodeID(), bowv.getObjectSpaceGUID(), 2);
            bozq = new SFGUID(bowv.getNodeID(), bowv.getObjectSpaceGUID(), 3);
        }
    }

    public static void dwo(int n) {
        assert (SFDarkfallConfig.sal());
        assert (!SFDarkfallConfig.sah());
        net.dwf(n);
        net.dwe(n);
        bovv = new SFGUID(n, 0, 0);
        bowh = new SFGUID(n, 12, 0);
        bowb = new SFGUID(n, 8, 0);
        dlr = new SFGUID(n, 8, 1);
        boyx = new SFGUID(n, 8, 2);
        boyy = new SFGUID(n, 8, 3);
        boyz = new SFGUID(n, 8, 4);
        boza = new SFGUID(n, 8, 5);
        dob = new SFGUID(n, 8, 7);
        boze = new SFGUID(n, 1800, 6);
        bozb = new SFGUID(n, 8, 6);
        bozb = net.acu(bozb, 101);
        bozc = new SFGUID(n, 8, 23);
        bozc = net.acu(bozc, 101);
        cxhv = new SFGUID(n, 8, 24);
        cxhv = net.acu(cxhv, 101);
        aagg = new SFGUID(n, 8, 8);
        aagg = net.acu(aagg, 101);
        bozl = new SFGUID(n, 8, 22);
        bozl = net.acu(bozl, 101);
        bozk = new SFGUID(n, 8, 13);
        bozk = net.acu(bozk, 101);
        bpgu = new SFGUID(n, 8, 17);
        bpgu = net.acu(bpgu, 101);
        bozh = new SFGUID(n, 8, 18);
        bozh = net.acu(bozh, 101);
        bozf = new SFGUID(n, 8, 19);
        bozf = net.acu(bozf, 101);
        bozg = new SFGUID(n, 8, 9);
        bozi = new SFGUID(n, 8, 11);
        bozj = new SFGUID(n, 8, 12);
        bozm = new SFGUID(n, 8, 14);
        bozn = new SFGUID(n, 8, 15);
        bpff = new SFGUID(n, 8, 16);
        tzr = new SFGUID(n, 8, 20);
        bpfy = new SFGUID(n, 8, 21);
        bowc = new SFGUID(n, both, 0);
        bpch = new SFGUID(n, both, 1);
        bpci = new SFGUID(n, both, 2);
        bpcj = new SFGUID(n, both, 3);
        bowj = new SFGUID(n, 13, 0);
        bpfe = new SFGUID(n, 13, 1);
        bown = new SFGUID(n, botj, 0);
        bpgi = new SFGUID(n, botj, 1);
        bowl = new SFGUID(n, boti, 0);
        bpfw = new SFGUID(n, boti, 1);
        bpfx = new SFGUID(n, boti, 1);
        bpck = new SFGUID(n, boti, 2);
        bovy = new SFGUID(n, botn, 0);
        bpfz = new SFGUID(n, botn, 1);
        bpgb = new SFGUID(n, botn, 2);
        bpga = new SFGUID(n, botn, 3);
        bovz = new SFGUID(n, botl, 0);
        avjk = new SFGUID(n, botl, 1);
        bowo = new SFGUID(n, 16, 0);
        bpgj = new SFGUID(n, 16, 1);
        bowd = new SFGUID(n, botg, 0);
        ozp = new SFGUID(n, botg, 57);
        nlu = new SFGUID(n, botg, 62);
        bpbn = new SFGUID(n, botg, 64);
        bovx = new SFGUID(n, 2, 0);
        bowm = new SFGUID(n, 14, 0);
        bpct = new SFGUID(n, 2, 1);
        bpda = new SFGUID(n, 14, 101);
        bpdb = new SFGUID(n, 14, 102);
        bpdc = new SFGUID(n, 14, 103);
        bpdd = new SFGUID(n, 14, 104);
        bpdf = new SFGUID(n, 14, 105);
        bpdh = new SFGUID(n, 14, 106);
        bpdi = new SFGUID(n, 14, 107);
        bpdj = new SFGUID(n, 14, 108);
        bpdg = new SFGUID(n, 14, 109);
        bpdk = new SFGUID(n, 14, 110);
        bpdl = new SFGUID(n, 14, 111);
        bpdm = new SFGUID(n, 14, 112);
        bpde = new SFGUID(n, 14, 113);
        bozd = new SFGUID(n, 14, 142);
        bowp = new SFGUID(102, 17, 0);
        bowv = new SFGUID(102, 23, 0);
        boyb = new SFGUID(102, boum, 0);
        boym = new SFGUID(102, boun, 0);
        boyc = new SFGUID(102, boup, 0);
        cjmb = new SFGUID(102, cjma, 0);
        boww = new SFGUID(102, 37, 0);
        bowx = new SFGUID(102, 38, 0);
        bowq = new SFGUID(102, 18, 0);
        bows = new SFGUID(105, 20, 0);
        boxc = new SFGUID(102, 25, 0);
        boxq = new SFGUID(102, 28, 0);
        boyi = new SFGUID(102, 34, 0);
        boyj = new SFGUID(102, 35, 0);
        boyl = new SFGUID(102, 36, 0);
        cdvm = new SFGUID(102, 42, 0);
        bowr = new SFGUID(n, 19, 0);
        bpgm = new SFGUID(n, 19, 3);
        boyw = new SFGUID(n, 19, 4);
        bpcl = new SFGUID(n, boti, 2);
        cxhx = new SFGUID(n, boti, 3);
        bpgk = new SFGUID(bowp.getNodeID(), bowp.getObjectSpaceGUID(), 1);
        bozo = new SFGUID(bowv.getNodeID(), bowv.getObjectSpaceGUID(), 1);
        bozp = new SFGUID(bowv.getNodeID(), bowv.getObjectSpaceGUID(), 2);
        bozq = new SFGUID(bowv.getNodeID(), bowv.getObjectSpaceGUID(), 3);
        bpau = new SFGUID(boyb.getNodeID(), boyb.getObjectSpaceGUID(), 1);
        for (SFRaceAlliance sFRaceAlliance : SFRaceAlliance.values()) {
            if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) continue;
            bpav.put(sFRaceAlliance, new SFGUID(boym.getNodeID(), boym.getObjectSpaceGUID(), sFRaceAlliance.ordinal()));
        }
        bpax = new SFGUID(boyc.getNodeID(), boyc.getObjectSpaceGUID(), 1);
        cjmc = new SFGUID(cjmb.getNodeID(), cjmb.getObjectSpaceGUID(), 1);
        cjqd = new SFGUID(cjmb.getNodeID(), cjmb.getObjectSpaceGUID(), 2);
        bozr = new SFGUID(boww.getNodeID(), boww.getObjectSpaceGUID(), 1);
        bozs = new SFGUID(bowx.getNodeID(), bowx.getObjectSpaceGUID(), 1);
        bpgl = new SFGUID(bowq.getNodeID(), bowq.getObjectSpaceGUID(), 1);
        bpgn = new SFGUID(bows.getNodeID(), bows.getObjectSpaceGUID(), 1);
        bpgo = new SFGUID(bows.getNodeID(), bows.getObjectSpaceGUID(), 2);
        bpgq = new SFGUID(boxc.getNodeID(), boxc.getObjectSpaceGUID(), 1);
        bpgr = new SFGUID(boxq.getNodeID(), boxq.getObjectSpaceGUID(), 1);
        bpgs = new SFGUID(boyi.getNodeID(), boyi.getObjectSpaceGUID(), 1);
        bpgt = new SFGUID(boyj.getNodeID(), boyj.getObjectSpaceGUID(), 1);
        bpbe = new SFGUID(boyl.getNodeID(), boyl.getObjectSpaceGUID(), 1);
        cdvn = new SFGUID(cdvm.getNodeID(), cdvm.getObjectSpaceGUID(), 1);
        bowy = new SFGUID(n, botp, 0);
        bozu = new SFGUID(n, botp, 1);
        bowz = new SFGUID(n, botq, 0);
        bozw = new SFGUID(n, botq, 1);
        boxa = new SFGUID(n, botr, 0);
        bozz = new SFGUID(n, botr, 1);
        boxd = new SFGUID(n, bots, 0);
        bozy = new SFGUID(n, bots, 1);
        boxg = new SFGUID(n, boto, 0);
        bpai = new SFGUID(n, boto, 1);
        cxhu = new SFGUID(n, cxht, 0);
        cxhw = new SFGUID(n, cxht, 1);
        boxe = new SFGUID(n, bott, 0);
        bpaa = new SFGUID(n, bott, 1);
        boxf = new SFGUID(n, bouk, 0);
        bpac = new SFGUID(n, bouk, 1);
        boxh = new SFGUID(n, botu, 0);
        bpae = new SFGUID(n, botu, 1);
        boxi = new SFGUID(n, botv, 0);
        bpag = new SFGUID(n, botv, 1);
        boxj = new SFGUID(n, botm, 0);
        bpcc = new SFGUID(n, botm, 2);
        bpcd = new SFGUID(n, botm, 3);
        bpce = new SFGUID(n, botm, 4);
        boxk = new SFGUID(n, botw, 0);
        bpak = new SFGUID(n, botw, 1);
        boxn = new SFGUID(n, boty, 0);
        bpam = new SFGUID(n, boty, 1);
        boxo = new SFGUID(n, botk, 0);
        boxl = new SFGUID(n, botx, 0);
        boxv = new SFGUID(n, botz, 0);
        bpao = new SFGUID(n, botz, 1);
        boxw = new SFGUID(n, boua, 0);
        bpap = new SFGUID(n, boua, 1);
        boxx = new SFGUID(n, boul, 0);
        bpaq = new SFGUID(n, boul, 1);
        boxy = new SFGUID(n, boub, 0);
        bpar = new SFGUID(n, boub, 1);
        boxz = new SFGUID(n, bouc, 0);
        bpas = new SFGUID(n, bouc, 1);
        boya = new SFGUID(n, boud, 0);
        bpat = new SFGUID(n, boud, 1);
        ccta = new SFGUID(n, boud, 2);
        cdax = new SFGUID(n, boud, 3);
        cday = new SFGUID(n, boud, 4);
        boyd = new SFGUID(n, boue, 0);
        bpay = new SFGUID(n, boue, 1);
        boye = new SFGUID(n, bouf, 0);
        bpaz = new SFGUID(n, bouf, 1);
        boyf = new SFGUID(n, boug, 0);
        bpba = new SFGUID(n, boug, 1);
        boyg = new SFGUID(n, bouh, 0);
        bpbb = new SFGUID(n, bouh, 1);
        boyh = new SFGUID(n, boui, 0);
        bpbc = new SFGUID(n, boui, 1);
        boyk = new SFGUID(n, bouj, 0);
        bpbd = new SFGUID(n, bouj, 1);
        boyn = new SFGUID(n, boun, 0);
        for (SFRaceAlliance sFRaceAlliance : SFRaceAlliance.values()) {
            if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) continue;
            bpaw.put(sFRaceAlliance, new SFGUID(n, boyn.getObjectSpaceGUID(), sFRaceAlliance.ordinal()));
        }
        boxm = new SFGUID(n, 26, 0);
        boxp = new SFGUID(101, 27, 0);
        bpcm = new SFGUID(101, 27, 1);
        boxr = new SFGUID(n, 29, 0);
        bper = new SFGUID(n, 29, 1);
        bpes = new SFGUID(n, 29, 2);
        bpet = new SFGUID(n, 29, 3);
        boxu = new SFGUID(n, 33, 0);
        bpbo = new SFGUID(n, 33, 1);
        bpbp = new SFGUID(n, 33, 2);
        bpev = new SFGUID(n, 33, 3);
        bpfc = new SFGUID(n, 33, 4);
        bpew = new SFGUID(n, 33, 5);
        bpfb = new SFGUID(n, 33, 6);
        bpex = new SFGUID(n, 33, 7);
        bpey = new SFGUID(n, 33, 8);
        cesb = new SFGUID(n, 33, 9);
        cesc = new SFGUID(n, 33, 10);
        cesd = new SFGUID(n, 33, 11);
        boyp = new SFGUID(n, 40, 0);
        bpez = new SFGUID(n, 40, 1);
        boyq = new SFGUID(n, 41, 0);
        bpfa = new SFGUID(n, 41, 1);
        boyo = new SFGUID(n, 31, 0);
        bpeu = new SFGUID(n, 31, 1);
        boyr = new SFGUID(n, bouo, 0);
        bpgv = new SFGUID(n, bouo, 1);
        boxs = new SFGUID(n, 30, 0);
        bpcn = new SFGUID(n, 30, 1);
        boxt = new SFGUID(n, 32, 0);
        bpco = new SFGUID(n, 32, 1);
        bpfg = new SFGUID(n, 13, 202);
        bpfh = new SFGUID(n, 13, 203);
        bpfi = new SFGUID(n, 13, 204);
        bpfj = new SFGUID(n, 13, 205);
        bpfk = new SFGUID(n, 13, 206);
        bpfl = new SFGUID(n, 13, 207);
        bpfm = new SFGUID(n, 13, 208);
        bpfn = new SFGUID(n, 13, 209);
        bpfo = new SFGUID(n, 13, 210);
        bpfp = new SFGUID(n, 13, 211);
        bpfq = new SFGUID(n, 13, 212);
        ccgj = new SFGUID(n, 13, 218);
        ccgk = new SFGUID(n, 13, 219);
        bpfr = new SFGUID(n, 13, 213);
        bpfs = new SFGUID(n, 13, 214);
        bpft = new SFGUID(n, 13, 215);
    }

    public static int rzy() {
        return boqk;
    }

    public static int rzz() {
        return boql;
    }

    static {
        boys = SFGUID.RESERVED_GUID;
        bpav = ner.rzk();
        bpaw = ner.rzk();
        bpgh = SFGUID.DUMMY_GUID;
        bpgw = ner.rzj();
        cxhz = null;
    }
}

