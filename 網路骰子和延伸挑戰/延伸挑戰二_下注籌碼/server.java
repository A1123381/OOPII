package 網路骰子和延伸挑戰.延伸挑戰二_下注籌碼;
import java.io.*;
import java.net.*;
import java.util.Random;

public class server {
    public static void main(String[] args) throws IOException {
        ServerSocket svs = new ServerSocket(2525);
        System.out.println("骰子伺服器啟動，等候玩家連線...");
        while (true) {
            Socket s = svs.accept();                  // 等候玩家連線
            System.out.println("玩家加入: " + s.getInetAddress());
            new Thread(() -> serve(s)).start();   // 一位玩家一條執行緒
        }
    }

    static void serve(Socket s) {
        Random rnd = new Random();
        int chips=100;
        try (BufferedReader in = new BufferedReader(
                 new InputStreamReader(s.getInputStream(), "UTF-8"));
             PrintWriter out = new PrintWriter(new OutputStreamWriter(
                 s.getOutputStream(), "UTF-8"), true)) {
            String cmd;
            while ((cmd = in.readLine()) != null) {   // 讀取玩家指令
                String[] parts=cmd.split(" ");
                String msg;
                int bet;
                if (parts[0].equals("ROLL")) {
                    if (parts.length!=2){
                        msg="ERROR,請輸入籌碼";
                        out.println(msg);
                        continue;
                    }
                    try{
                        bet=Integer.parseInt(parts[1]);
                    }
                    catch(NumberFormatException e){
                    msg="ERROR,不是數字";
                    out.println(msg);
                    continue;
                    }
                    if (bet<=0 || bet>chips){
                        msg="ERROR,下注籌碼不合法或不夠";
                        out.println(msg);
                        continue;
                    }
                    
                    int p1 = roll(rnd), p2 = roll(rnd);   // 玩家兩顆
                    int d1 = roll(rnd), d2 = roll(rnd);   // 莊家兩顆
                    int p = p1 + p2, d = d1 + d2;
                    String result = (p > d) ? "WIN" : (p < d) ? "LOSE" : "TIE";
                    chips=updateChips(result,bet,chips);
                    out.println(p1 + "," + p2 + "," + d1 + "," + d2
                                + "," + result + ","+chips);       // 例: 3,5,2,4,WIN,chips
                } else if (parts[0].equals("BYE")) {
                    break;
                }
                else{
                    msg="ERROR,未知指令";
                    out.println(msg);
                }
            }
        } catch (IOException e) {
            System.out.println("連線中斷: " + e.getMessage());
        }
        System.out.println("玩家離開");
    }

    static int roll(Random rnd) { return rnd.nextInt(6) + 1; }   // 1~6 點
    private static int updateChips(String result,int bet,int chips){
        if(result.equals("WIN")){
            chips+=bet;
        }
        else if(result.equals("LOSE")){
            chips-=bet;
        }
        return chips;
    }
}