package dfhost.world;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;


public final class Hotfire {
    public static final int MIN=100, MAX=5000;
    private static final int[] WEIGHTS={29,22,16,12,8,6,3,4};
    private static final int[] PAYS={2,5,7,10,24,32,65,0};
    private static final int[][] LINES={{0,0,0},{1,1,1},{2,2,2},{0,1,2},{2,1,0}};
    private static final int[] JACKPOTS={0,0,0,25,50,150,1000,1000,1000,1000};

    public static int[] draw(String seed,String client,long nonce){
        int[] grid=new int[9];int i=0;
        for(int step=0;i<grid.length;step++){
            ByteBuffer words=ByteBuffer.wrap(Blackjack.hmac("HmacSHA256",seed.getBytes(StandardCharsets.UTF_8),
                client+":"+nonce+":hotfire:"+step));
            while(words.hasRemaining()&&i<grid.length){
                long word=Integer.toUnsignedLong(words.getInt());
                if(word>=4294967200L)continue;
                int n=(int)(word%100),symbol=0;
                while(n>=WEIGHTS[symbol])n-=WEIGHTS[symbol++];
                grid[i++]=symbol;
            }
        }
        return grid;
    }
    public static int lineMask(int[] grid){
        int mask=0;
        for(int i=0;i<LINES.length;i++){
            int[] line=LINES[i];int symbol=grid[line[0]];
            if(symbol!=7&&symbol==grid[3+line[1]]&&symbol==grid[6+line[2]])mask|=1<<i;
        }
        return mask;
    }
    public static int diamonds(int[] grid){
        int count=0;for(int s:grid)if(s==7)count++;return count;
    }
    public static int multiple(int[] grid){
        int mask=lineMask(grid),multiple=JACKPOTS[diamonds(grid)];
        for(int i=0;i<LINES.length;i++)if((mask&(1<<i))!=0)multiple+=PAYS[grid[LINES[i][0]]];
        return multiple;
    }
    private Hotfire(){}
}
