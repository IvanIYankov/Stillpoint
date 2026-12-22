package life.stillpoint;
import android.app.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.time.*;
import java.util.*;

public class Home extends Activity {
 LinearLayout box;
 void line(String s,int size,int color){
 TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
 t.setLineSpacing(0,1.15f);t.setPadding(0,size==13?52:16,0,6);
 if(size!=13)t.setTypeface(Typeface.SERIF,size==20?Typeface.ITALIC:Typeface.NORMAL);
 else t.setLetterSpacing(.1f);
 box.addView(t);}
 public void onCreate(Bundle b){
 super.onCreate(b);
 ScrollView scroll=new ScrollView(this);scroll.setFitsSystemWindows(true);scroll.setBackgroundColor(0xff11191e);
 box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
 int pad=(int)(24*getResources().getDisplayMetrics().density); box.setPadding(pad,pad,pad,pad*3);
 scroll.addView(box);setContentView(scroll);
 ImageView art=new ImageView(this);art.setAdjustViewBounds(true);art.setImageResource(Card.art(LocalTime.now().getHour()));box.addView(art);
 line(Card.words[8][0],32,0xfffff6e5);
 for(int i:new int[]{1,3,2,5,4,6,7,0}){
 String[] r=Card.words[i];line(r[0].toUpperCase(Locale.ENGLISH),13,0xffffbf91);
 line(String.join(" ",Arrays.copyOfRange(r,1,r.length)),18,0xfffff6e5);}
 line(Card.words[8][1],20,0xffffbf91);}
}
