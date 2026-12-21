package dfhost.quests;

import java.util.*;


public final class TownProjects {
    public static final long DAY_MS=86400000L;
    public static final String BOARD_NAME="Sanguine Town Projects Board";
    public static final float BOARD_X=4480.51f,BOARD_Y=243.62f,BOARD_Z=-2587.41f;
    public static boolean atBoard(float x,float y,float z){
        return DEFAULT_BOARD.distanceSquared(x,y,z)<=64f;
    }
    public static final class Board {
        public final String id,name;
        public final float x,y,z,yaw;
        Board(String id,String name,float x,float y,float z,float yaw){
            this.id=id;this.name=name;this.x=x;this.y=y;this.z=z;this.yaw=yaw;
        }
        public float distanceSquared(float x,float y,float z){
            float dx=x-this.x,dy=y-this.y,dz=z-this.z;
            return dx*dx+dy*dy+dz*dz;
        }
    }
    public static final class Task {
        public final String id,section,title,description,kind,resource,reward,requires;
        public final int goal,gold,rewardCount,standing;
        public final boolean daily;
        public int xp;
        public float x,y,z;
        Task(String id,String section,String title,String description,String kind,String resource,
                int goal,int gold,String reward,int rewardCount,int standing,boolean daily,String requires){
            this.id=id;this.section=section;this.title=title;this.description=description;this.kind=kind;
            this.resource=resource;this.goal=goal;this.gold=gold;this.reward=reward;
            this.rewardCount=rewardCount;this.standing=standing;this.daily=daily;this.requires=requires;
            x=4750.5063f;y=232.82812f;z=-2628.8965f;
        }
    }
    private static final List<Task> DEFAULT_TASKS=Collections.unmodifiableList(Arrays.asList(
        new Task("first_watch","Slayer Assignments","A Threat at the Gates","The goblins outside Sanguine have grown bold. Kill six near the city, then return to the board.","kill","r_Goblins",6,750,"r_Loot Box",1,20,false,""),
        new Task("scout_patrol","Slayer Assignments","Break Their Advance","The first patrol bought us time. Defeat four Goblin Scouts near Sanguine and stop their advance.","kill","r_Goblin Scout",4,1250,"r_Loot Box",2,30,false,"first_watch"),
        new Task("iron","Upgrade the Forge","Weaponsmithing","Acquire and deliver 20 Iron Ingots.","deliver","r_Iron Ingot",20,900,"r_Loot Box",1,20,true,""),
        new Task("timber","Upgrade the Forge","Lumberjacks Needed","Acquire and deliver 40 Timber.","deliver","r_Timber",40,650,"r_Loot Box",1,15,true,""),
        new Task("ore","Fortify the Gates","Miners Needed","Acquire and deliver 30 Iron Ore.","deliver","r_Iron Ore",30,700,"r_Loot Box",1,20,true,""),
        new Task("goblins","Fortify the Gates","Hunt Goblins","Hunt 10 Goblins outside Sanguine.","kill","r_Goblins",10,1000,"r_Loot Box",1,25,true,""),
        new Task("reagents","Town Upkeep","Alchemists Needed","Acquire and deliver 15 Mandrake.","deliver","r_Mandrake",15,500,"r_Loot Box",1,10,true,""),
        new Task("scouts","Town Upkeep","Hunters Needed","Hunt 5 Goblin Scouts near Sanguine.","kill","r_Goblin Scout",5,850,"r_Loot Box",1,20,true,"")
    ));
    private static final Board DEFAULT_BOARD=new Board("sanguine_board",BOARD_NAME,BOARD_X,BOARD_Y,BOARD_Z,(float)Math.toRadians(131));
    private static List<Task> tasks=DEFAULT_TASKS;
    private static List<Board> boards=Collections.singletonList(DEFAULT_BOARD);
    private static long interval=DAY_MS;
    private static int maximum=6;
    public static List<Task> tasks(){return tasks;}
    public static List<Board> boards(){return boards;}
    public static int maximum(){return maximum;}
    public static long resetInterval(){return interval;}
    private static int integer(Properties p,String key,int min,int max){
        int n=Integer.parseInt(p.getProperty(key,""));if(n<min||n>max)throw new IllegalArgumentException("Invalid "+key);return n;
    }
    private static float decimal(Properties p,String key,float limit){
        float n=Float.parseFloat(p.getProperty(key,""));if(!Float.isFinite(n)||Math.abs(n)>limit)throw new IllegalArgumentException("Invalid "+key);return n;
    }
    private static String value(Properties p,String key){return p.getProperty(key,"");}
    public static void configure(Properties p){
        int minutes=integer(p,"resetMinutes",1,43200),max=integer(p,"maxProjects",1,96);
        List<Task> next=new ArrayList<Task>();
        List<Board> nextBoards=new ArrayList<Board>();
        Set<String> ids=new HashSet<String>();
        for(Task t:DEFAULT_TASKS)if(!t.daily){next.add(t);ids.add(t.id);}
        for(int i=0,n=integer(p,"projects",0,96);i<n;i++){
            String k="project."+i+".",id=value(p,k+"id"),kind=value(p,k+"kind"),section=value(p,k+"section");
            if(!id.matches("[a-z][a-z0-9_]{0,31}")||!ids.add(id)||!Arrays.asList("kill","pvp","deliver","gather","craft").contains(kind)
                ||!Arrays.asList("Upgrade the Forge","Fortify the Gates","Improve Lifestyle","Town Upkeep","Gathering","Crafting","PvP").contains(section))
                throw new IllegalArgumentException("Invalid project "+id);
            Task task=new Task(id,section,value(p,k+"title"),value(p,k+"description"),kind,value(p,k+"resource"),
                integer(p,k+"goal",1,1000000),integer(p,k+"gold",0,800000),value(p,k+"reward"),
                integer(p,k+"rewardCount",0,99),integer(p,k+"standing",0,7500),true,"");
            task.xp=p.containsKey(k+"xp")?integer(p,k+"xp",0,1000000):0;
            next.add(task);
        }
        ids.clear();
        for(int i=0,n=integer(p,"boards",0,16);i<n;i++){
            String k="board."+i+".",id=value(p,k+"id"),name=value(p,k+"name");
            if(!id.matches("[a-z][a-z0-9_]{0,31}")||!ids.add(id)||name.isEmpty()||name.length()>64)
                throw new IllegalArgumentException("Invalid town board "+id);
            float yaw=decimal(p,k+"facing",360);
            if(yaw<0)throw new IllegalArgumentException("Invalid board rotation");
            nextBoards.add(new Board(id,name,decimal(p,k+"x",100000),decimal(p,k+"y",100000),
                decimal(p,k+"z",100000),(float)Math.toRadians(yaw>180?yaw-360:yaw)));
        }
        tasks=Collections.unmodifiableList(next);boards=Collections.unmodifiableList(nextBoards);
        interval=minutes*60000L;maximum=max;
    }
    public static Task task(String id){for(Task task:tasks)if(task.id.equals(id))return task;throw new IllegalArgumentException("Unknown town task");}
    public static long day(long now){return Math.floorDiv(now,interval);}
    public static long refreshAt(long now){return (day(now)+1)*interval;}
    public static int level(int standing){
        int level=0;long threshold=0;
        while(level<30){threshold+=100+50*level;if(standing<threshold)break;level++;}
        return level;
    }
    public static int threshold(int level){return 100*level+25*level*(level-1);}
    public static final class State {
        public long day;
        public int standing;
        public final int[] bonuses=new int[6];
        private int offerEpoch=-1;
        private int[] offers=new int[0];
        public String tracked="";
        public final Map<String,Integer> progress=new LinkedHashMap<String,Integer>();
        public final Map<String,String> statuses=new LinkedHashMap<String,String>();
        public State(long now){day=TownProjects.day(now);}
        public int points(){return TownProjects.level(standing)-Arrays.stream(bonuses).sum();}
        public void choose(int index){
            if(index<0||index>=bonuses.length||bonuses[index]>=10||points()<=0)throw new IllegalArgumentException("No standing reward available");
            bonuses[index]++;
        }
        public boolean prepareOffers(){
            int epoch=Arrays.stream(bonuses).sum();
            if(offerEpoch==epoch&&offers.length==3&&Arrays.stream(offers).distinct().count()==3
                &&Arrays.stream(offers).allMatch(i->i>=0&&i<bonuses.length&&bonuses[i]<10))return false;
            List<Integer> pool=new ArrayList<Integer>();
            for(int i=0;i<bonuses.length;i++)if(bonuses[i]<10)pool.add(i);
            Collections.shuffle(pool);
            offers=new int[Math.min(3,pool.size())];for(int i=0;i<offers.length;i++)offers[i]=pool.get(i);
            offerEpoch=epoch;return true;
        }
        public int[] offers(){prepareOffers();return offers.clone();}
        public void chooseOffered(int index){
            prepareOffers();if(Arrays.stream(offers).noneMatch(i->i==index))throw new IllegalArgumentException("Choose one of your offered rewards");
            choose(index);
        }
        public long marketTax(long fee){
            if(fee<0)throw new IllegalArgumentException("Negative market tax");
            int discount=2*bonuses[5];return fee-(fee/100*discount+fee%100*discount/100);
        }
        public int gold(Task t){return Math.toIntExact((long)t.gold*(100+2*bonuses[0])/100);}
        public int renown(Task t){return Math.toIntExact((long)t.standing*(100+3*bonuses[1])/100);}
        public int extraCasePercent(){return 2*bonuses[2];}
        public long experienceUnits(int amount){return (long)amount*(100+2*bonuses[3]);}
        public int gathered(int amount,double roll){
            if(amount<=0)return amount;
            long extra=(long)amount*5*bonuses[4];
            return (int)Math.min(Integer.MAX_VALUE,(long)amount+extra/100+(roll<extra%100/100.0?1:0));
        }
        public int used(){
            int n=0;
            for(Task t:tasks)if(t.daily&&statuses.containsKey(t.id))n++;
            return n;
        }
        public String status(Task t){
            if(!t.requires.isEmpty()&&!"claimed".equals(statuses.get(t.requires)))return "locked";
            String v=statuses.get(t.id);return v==null?"available":v;
        }
        public void refresh(long now){
            long today=TownProjects.day(now);
            if(today<=day)return;
            clearCycle();
            day=today;
        }
        private void clearCycle(){
            for(Task t:tasks)if(t.daily&&!"claiming".equals(statuses.get(t.id))){
                statuses.remove(t.id);progress.remove(t.id);
                if(tracked.equals(t.id))tracked="";
            }
        }
        public void accept(Task t){
            if(!"available".equals(status(t)))throw new IllegalArgumentException("This task is not available");
            if(t.daily&&used()>=maximum)throw new IllegalArgumentException("Project limit reached for this reset.");
            statuses.put(t.id,"active");progress.put(t.id,0);tracked=t.id;
        }
        public void abandon(Task t){
            if(!"active".equals(status(t)))throw new IllegalArgumentException("Cannot abandon this task");
            statuses.remove(t.id);progress.remove(t.id);if(tracked.equals(t.id))tracked="";
        }
        public boolean kill(String id){
            Task t=task(id);
            if(!"kill".equals(t.kind)||!"active".equals(status(t)))return false;
            int n=progress.containsKey(id)?progress.get(id):0;
            if(n>=t.goal)return false;
            progress.put(id,n+1);return true;
        }
        public boolean killMatching(java.util.function.Predicate<Task> matches){
            boolean changed=false;
            for(Task t:tasks)if("kill".equals(t.kind)&&"active".equals(status(t))&&matches.test(t))changed|=kill(t.id);
            return changed;
        }
        public boolean playerKill(){
            boolean changed=false;
            for(Task t:tasks)if(t.kind.equals("pvp")&&status(t).equals("active")){
                int before=progress.containsKey(t.id)?progress.get(t.id):0;
                if(before<t.goal){progress.put(t.id,before+1);changed=true;}
            }
            return changed;
        }
        public boolean action(String kind,String target,int amount){
            if(amount<=0||!(kind.equals("gather")||kind.equals("craft")))return false;
            boolean changed=false;
            for(Task t:tasks)if(t.kind.equals(kind)&&t.resource.equals(target)&&status(t).equals("active")){
                int before=progress.containsKey(t.id)?progress.get(t.id):0;
                int after=(int)Math.min(t.goal,(long)before+amount);
                if(after!=before){progress.put(t.id,after);changed=true;}
            }
            return changed;
        }
        public int count(Task t,int onHand){return "deliver".equals(t.kind)?Math.max(0,onHand):progress.containsKey(t.id)?progress.get(t.id):0;}
        public boolean ready(Task t,int onHand){return "active".equals(status(t))&&count(t,onHand)>=t.goal;}
        public void reserve(Task t,int onHand){
            if(!ready(t,onHand))throw new IllegalArgumentException("Complete the objective first");
            statuses.put(t.id,"claiming");
        }
        public void finish(Task t){
            if(!"claiming".equals(status(t)))throw new IllegalArgumentException("No pending reward");
            int total=Math.addExact(standing,renown(t));
            statuses.put(t.id,"claimed");standing=total;
            if(tracked.equals(t.id))tracked="";
        }
        public Properties encode(){
            Properties p=new Properties();p.setProperty("version","1");p.setProperty("day",Long.toString(day));p.setProperty("interval",Long.toString(interval));
            p.setProperty("standing",Integer.toString(standing));p.setProperty("tracked",tracked);
            for(int i=0;i<bonuses.length;i++)p.setProperty("bonus."+i,Integer.toString(bonuses[i]));
            p.setProperty("offer.epoch",Integer.toString(offerEpoch));
            for(int i=0;i<offers.length;i++)p.setProperty("offer."+i,Integer.toString(offers[i]));
            for(Task t:tasks){String s=statuses.get(t.id);if(s!=null)p.setProperty("status."+t.id,s);
                if(progress.containsKey(t.id))p.setProperty("progress."+t.id,Integer.toString(progress.get(t.id)));}
            return p;
        }
        public static State decode(Properties p,long now){
            if(!"1".equals(p.getProperty("version")))throw new IllegalArgumentException("Unsupported town state");
            State s=new State(now);s.day=Long.parseLong(p.getProperty("day"));s.standing=Integer.parseInt(p.getProperty("standing","0"));
            if(s.standing<0)throw new IllegalArgumentException("Invalid town standing");
            for(int i=0;i<s.bonuses.length;i++){
                s.bonuses[i]=Integer.parseInt(p.getProperty("bonus."+i,"0"));
                if(s.bonuses[i]<0||s.bonuses[i]>10)throw new IllegalArgumentException("Invalid standing reward");
            }
            if(s.points()<0)throw new IllegalArgumentException("Standing rewards exceed earned points");
            s.offerEpoch=Integer.parseInt(p.getProperty("offer.epoch","-1"));
            if(p.containsKey("offer.0")&&p.containsKey("offer.1")&&p.containsKey("offer.2"))
                s.offers=new int[]{Integer.parseInt(p.getProperty("offer.0")),Integer.parseInt(p.getProperty("offer.1")),Integer.parseInt(p.getProperty("offer.2"))};
            s.tracked=p.getProperty("tracked","");
            if(!s.tracked.isEmpty()&&tasks.stream().noneMatch(t->t.id.equals(p.getProperty("tracked",""))))s.tracked="";
            for(Task t:tasks){
                String status=p.getProperty("status."+t.id);
                if(status!=null){if(!Arrays.asList("active","claiming","claimed").contains(status))throw new IllegalArgumentException("Invalid status");s.statuses.put(t.id,status);}
                int n=Integer.parseInt(p.getProperty("progress."+t.id,"0"));
                if(n<0)throw new IllegalArgumentException("Invalid progress");
                s.progress.put(t.id,Math.min(n,t.goal));
            }
            long previous=Long.parseLong(p.getProperty("interval",Long.toString(DAY_MS)));
            if(previous<60000||previous>2592000000L)throw new IllegalArgumentException("Invalid reset interval");
            if(previous!=interval){
                if(Math.floorDiv(now,previous)>s.day)s.clearCycle();
                s.day=day(now);
            }
            s.refresh(now);return s;
        }
    }
    public static boolean enemyPlayer(int killer,int victim,boolean party,boolean clan){return killer>0&&victim>0&&killer!=victim&&!party&&!clan;}
    private TownProjects(){}
}
