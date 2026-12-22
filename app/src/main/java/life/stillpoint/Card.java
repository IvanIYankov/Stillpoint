package life.stillpoint;
import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.graphics.*;
import android.widget.*;
import java.time.*;
import java.util.Random;

public class Card extends AppWidgetProvider {
 static String[] labels={"INTENTION","AWARENESS","DIRECTION","LETTING GO","REFLECTION"};
 static String[] actions={"Set intention","Check in","Explore","Release","Reflect"};
 static String[][] prompts={
 {"What’s one step I’ll take today?","How do I want to respond under pressure?","What deserves five quiet minutes?","What would a calm start look like?","Which thought can I simply notice?","What matters most today?"},
 {"What’s in my control right now?","What happened, before I added a story?","How serious will this feel tomorrow?","What would help more than reacting?","Where am I holding tension?","What am I assuming?"},
 {"What other route could work?","Which fact would change my mind?","What small test could I try?","What does my intuition suggest?","Which constraint matters most?","Can I change the plan and keep the goal?"},
 {"What can wait until tomorrow?","Where am I forcing an outcome?","What can I leave at work?","What have I already done enough of?","Which worry can I set down?","What’s worth my attention tonight?"},
 {"When did I stay calm today?","When did fear steer my choices?","What will I try tomorrow?","Where did a change of plan help?","What did I learn about myself?","Which moment would I handle differently?"}};
 static int phase(){int h=LocalTime.now().getHour();return h<5?4:h<9?0:h<14?1:h<18?2:h<21?3:4;}
 static LocalDate day(){return LocalDateTime.now().minusHours(5).toLocalDate();}
 static SharedPreferences prefs(Context c){return c.getSharedPreferences("journal",0);}
 static String message(Context c,int p){
 int n=prefs(c).getInt("offset",0)+LocalTime.now().getHour()/2+day().getDayOfYear();
 String goal=prefs(c).getString("goal"+day(),"");
 if(p>0&&p<4&&!goal.isEmpty()&&n%7==0)return "Today · "+goal;
 return prompts[p][Math.floorMod(n,p>0&&p<4&&!goal.isEmpty()?7:6)%6];}
 public void onReceive(Context c,Intent i){
 if("life.stillpoint.NEXT".equals(i.getAction()))prefs(c).edit().putInt("offset",prefs(c).getInt("offset",0)+1).apply();
 super.onReceive(c,i);
 if(!AppWidgetManager.ACTION_APPWIDGET_UPDATE.equals(i.getAction())) refresh(c);}
 static void refresh(Context c){AppWidgetManager m=AppWidgetManager.getInstance(c);new Card().onUpdate(c,m,m.getAppWidgetIds(new ComponentName(c,Card.class)));}
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){
 if(ids.length==0)return;
 int p=phase(),flags=PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT;
 RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.card);
 v.setImageViewBitmap(R.id.art,scene(p));
 v.setTextViewText(R.id.phase,labels[p]);
 v.setTextViewText(R.id.prompt,message(c,p));
 v.setTextViewText(R.id.open,actions[p]);
 PendingIntent open=PendingIntent.getActivity(c,0,new Intent(c,Home.class),flags);
 v.setOnClickPendingIntent(R.id.open,open);v.setOnClickPendingIntent(R.id.root,open);
 v.setOnClickPendingIntent(R.id.pause,PendingIntent.getActivity(c,1,new Intent(c,Home.class).putExtra("pause",true),flags));
 v.setOnClickPendingIntent(R.id.next,PendingIntent.getBroadcast(c,2,new Intent(c,Card.class).setAction("life.stillpoint.NEXT"),flags));
 m.updateAppWidget(ids,v);}
 static Bitmap scene(int p){
 Bitmap b=Bitmap.createBitmap(800,320,Bitmap.Config.ARGB_8888);
 Canvas c=new Canvas(b);Paint a=new Paint(3);Path clip=new Path();clip.addRoundRect(0,0,800,320,45,45,Path.Direction.CW);c.clipPath(clip);
 int sky=new int[]{0xffa45850,0xff4278a0,0xff385e87,0xff654363,0xff0a1532}[p];
 a.setShader(new LinearGradient(0,0,0,210,sky,new int[]{0xffffd497,0xffd5efff,0xfff5e4bd,0xffff9965,0xff49628b}[p],Shader.TileMode.CLAMP));c.drawPaint(a);a.setShader(null);
 Random r=new Random(13);a.setColor(0xffffebbb);
 if(p==4)for(int j=0;j<110;j++)c.drawCircle(r.nextInt(800),r.nextInt(145),r.nextFloat()*1.7f,a);
 c.drawCircle(551, new int[]{111,53,68,124,57}[p],23,a);
 int season=LocalDate.now().getMonthValue()%12/3;
 for(int k=0;k<3;k++){
 a.setColor(new int[]{0xff586b82,0xff314958,0xff162f36}[k]);
 float last=200;
 for(int x=0;x<800;x+=4){
 float y=(float)(166+k*37-92*Math.exp(-Math.pow((x-681+k*93)/74.,2))+11*Math.sin(x*.056)+6*Math.cos(x*.099)+r.nextInt(6));
 c.drawRect(x,y,x+4,320,a);
 if(k==0&&y<(season==0?153:98)){a.setColor(p==4?0xff94a6c1:0xfff5eada);c.drawRect(x,y,x+4,y+r.nextInt(18)+4,a);a.setColor(0xff586b82);}
 last=y;}}
 a.setColor(new int[]{0xff9aaeb9,0xff496c59,0xff34534c,0xff885738}[season]);c.drawOval(310,233,940,470,a);
 for(int j=0;j<95;j++){int x=375+r.nextInt(425),y=222+r.nextInt(95);if(x>590&&x<729)continue;
 a.setColor(y<260?0xff203d40:0xff10282b);Path t=new Path();t.moveTo(x-14,y);t.lineTo(x,y-27-r.nextInt(65));t.lineTo(x+14,y);t.close();c.drawPath(t,a);}
 a.setColor(0xff432f2a);c.drawRect(635,222,704,259,a);Path roof=new Path();roof.moveTo(623,225);roof.lineTo(667,193);roof.lineTo(716,225);roof.close();a.setColor(season==0?0xffe6edf2:0xffaa5038);c.drawPath(roof,a);
 if(p==4)c.drawColor(0x55051838);
 a.setColor(0xffffcb75);c.drawRect(646,233,660,246,a);c.drawRect(679,233,692,246,a);
 a.setShader(new LinearGradient(0,0,800,0,new int[]{0xff10191f,0xee10191f,0x1010191f},new float[]{0,.44f,.83f},Shader.TileMode.CLAMP));c.drawPaint(a);return b;}
}