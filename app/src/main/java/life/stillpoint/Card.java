package life.stillpoint;
import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.widget.*;
import java.time.*;
import java.util.*;

public class Card extends AppWidgetProvider {
 static final String[][] words={
 {"Before I start the day","I sit quietly for a few minutes and ask, \"What is my next step?\"","I take the first answer seriously.","Then I picture one hard moment today and see myself handling it well."},
 {"What I want","I know what I really want, and it isn't money.","Money is only what helps me live the way I want.","I've decided my goal is coming, even though I don't know when or how.","An easy way there may exist, and I'm worthy of it."},
 {"What I do today","I don't need to see the whole path.","I ask myself what the simplest next step is, and I do it.","If I knew for certain this would work out, I'd be relaxed and enjoy the work, so that's how I'll work today.","If something fails, I go on to the next attempt."},
 {"How I hold it","I want it the way I want an iced latte: calmly, without gripping.","If I feel desperate, that's only doubt talking.","If something makes me nervous, I make a plan B, find something funny in it, and prepare well.","Then I let it go."},
 {"When a problem lands","I tell myself it will be solved easily, and I calmly start on it.","If my plan falls through, I look at where the new route leads.","I steer, but I don't fight the river."},
 {"When something pulls at me","Someone's bad mood, an argument or bad news may try to hook me.","I notice it before I react, and I ask: will reacting make this better or worse?","If I'm angry, I let myself feel it fully, and then I move on.","One bad moment doesn't get my whole day."},
 {"How I treat people","I'm not above anyone or below anyone.","I don't need to win arguments, control people or give advice nobody asked for.","When criticism stings, I check whether it's useful.","When I envy someone, it shows me what I want.","I can stay calm and still say no."},
 {"How I see myself","I find whatever I look for, so I look for what's going well.","I walk past what I don't like.","I can admit my weaknesses without drama and work on them.","I walk into every room as the person I want to be."},
 {"Daily reminder","Decide. Relax. Take the next step. Don't take the bait."}};
 static int art(int h){return h<5||h>=18?R.drawable.night:h<11?R.drawable.dawn:R.drawable.day;}
 public void onReceive(Context c,Intent intent){
 super.onReceive(c,intent);
 if(!AppWidgetManager.ACTION_APPWIDGET_UPDATE.equals(intent.getAction())){
 AppWidgetManager m=AppWidgetManager.getInstance(c);
 onUpdate(c,m,m.getAppWidgetIds(new ComponentName(c,Card.class)));}}
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){
 LocalTime now=LocalTime.now();
 int h=now.getHour(),slot=h<5?31:(h-5)*2+now.getMinute()/30;
 String[] row=words[8];String body=row[1];
 for(String[] r:words){
 if(slot<r.length-1){row=r;body=r[slot+1];break;}
 slot-=r.length-1;}
 RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.card);
 v.setImageViewResource(R.id.art,art(h));
 v.setTextViewText(R.id.phase,row[0].toUpperCase(Locale.ENGLISH));
 v.setTextViewText(R.id.prompt,body);
 v.setOnClickPendingIntent(R.id.root,PendingIntent.getActivity(c,0,new Intent(c,Home.class),PendingIntent.FLAG_IMMUTABLE));
 if(ids.length>0)m.updateAppWidget(ids,v);}
}
