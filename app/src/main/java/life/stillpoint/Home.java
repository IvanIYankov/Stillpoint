package life.stillpoint;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.text.*;
import java.util.*;

public class Home extends Activity {
 LinearLayout box;
 TextView line(String s,int size){
 TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(0xffffecd1);v.setPadding(0,20,0,20);
 if(size>22)v.setTypeface(Typeface.SERIF);box.addView(v);return v;}
 void button(String s,View.OnClickListener l){Button b=new Button(this);b.setText(s);b.setAllCaps(false);b.setOnClickListener(l);box.addView(b);}
 public void onCreate(Bundle state){
 super.onCreate(state);
 ScrollView scroll=new ScrollView(this);scroll.setBackgroundColor(0xff10191f);scroll.setFitsSystemWindows(true);
 box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(42,65,42,90);scroll.addView(box);setContentView(scroll);
 int p=Card.phase();String date=Card.day().toString();
 ImageView scene=new ImageView(this);scene.setAdjustViewBounds(true);scene.setImageBitmap(Card.scene(p));box.addView(scene);
 if(getIntent().getBooleanExtra("pause",false)){
 line("Pause",32);line("Take one slow breath. Let your shoulders drop.",20);
 line("What actually happened?\n\nHow serious is it?\n\nWhat can I control?\n\nWhich response would help?",22);
 button("Return",v->finish());return;}
 line(Card.labels[p]+"   /   "+date,13);line(Card.message(this,p),28);
 line(new String[]{"Sit quietly for five minutes. Notice your thoughts and picture yourself taking one step.","Pause before reacting. What can you influence?","Consider another route. Check your instinct against the facts and constraints.","What can you leave unfinished for tonight?","Where did fear take over? When did you stay calm? Choose one step for tomorrow."}[p],17);
 SharedPreferences db=Card.prefs(this);
 line("Today’s intention · visible on widget",16);
 EditText goal=new EditText(this);goal.setId(101);goal.setSingleLine(true);goal.setFilters(new InputFilter[]{new InputFilter.LengthFilter(56)});goal.setText(db.getString("goal"+date,""));box.addView(goal);
 line("Private reflection",16);EditText note=new EditText(this);note.setId(102);note.setMinLines(3);note.setText(db.getString("note"+date,""));box.addView(note);
 button("Save today",v->{db.edit().putString("goal"+date,goal.getText().toString().trim()).putString("note"+date,note.getText().toString()).apply();Card.refresh(this);Toast.makeText(this,"Saved on this phone",Toast.LENGTH_SHORT).show();finish();});
 button("Export saved journal · Markdown",v->startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("text/markdown").putExtra(Intent.EXTRA_TITLE,"Stillpoint.md"),9));
 line("Add Stillpoint from your home screen’s Widgets menu. Tap Next for another question or Pause for a reset. Your day starts at 05:00.",15);}
 protected void onActivityResult(int request,int result,Intent data){
 super.onActivityResult(request,result,data);
 if(request!=9||result!=RESULT_OK||data==null)return;
 SharedPreferences db=Card.prefs(this);
 try(java.io.OutputStream out=getContentResolver().openOutputStream(data.getData())){
 for(String key:new TreeSet<>(db.getAll().keySet()))if(key.startsWith("goal")){
 String d=key.substring(4);
 out.write(("## "+d+"\n\n"+db.getString(key,"")+"\n\n"+db.getString("note"+d,"")+"\n\n").getBytes("UTF-8"));}
 Toast.makeText(this,"Journal exported",Toast.LENGTH_SHORT).show();
 }catch(Exception e){Toast.makeText(this,"Could not export. Try another folder.",Toast.LENGTH_LONG).show();}}
}