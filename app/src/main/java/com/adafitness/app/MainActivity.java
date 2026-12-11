package com.adafitness.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    final int BG=Color.rgb(15,17,15), PANEL=Color.rgb(27,30,26), MUTED=Color.rgb(157,164,150), LIME=Color.rgb(190,242,75), WHITE=Color.WHITE;
    LinearLayout root, body; android.content.SharedPreferences prefs;
    String[] names={"Goblet Squat","Dumbbell Floor Press","Tek Kol Dumbbell Row","Romanian Deadlift","Shoulder Press","Dumbbell Curl","Plank"};
    String[] details={"Bacak ve kalça","Göğüs ve arka kol","Sırt ve ön kol","Arka bacak ve kalça","Omuz","Biceps","Karın"};
    String[] reps={"10 tekrar","8–10 tekrar","10 tekrar / kol","10 tekrar","8 tekrar","10 tekrar","20 saniye"};
    int[] weights={4,4,4,4,2,2,0};
    int workoutDay=0, completed=0;
    @Override public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("ada",MODE_PRIVATE); showHome();}
    GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    void base(String title,String sub){root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(BG);root.setPadding(22,20,22,16);setContentView(root); TextView brand=text("ADA FITNESS  /  PERSONAL COACH",12,LIME,true);root.addView(brand);TextView h=text(title,29,WHITE,true);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.topMargin=18;root.addView(h,hp);TextView st=text(sub,14,MUTED,false);LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=5;root.addView(st,sp); ScrollView sc=new ScrollView(this);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,0,1);cp.topMargin=20;root.addView(sc,cp);body=new LinearLayout(this);body.setOrientation(1);sc.addView(body);}
    void card(LinearLayout into,View v){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=12;v.setPadding(16,15,16,15);v.setBackground(shape(PANEL,22));into.addView(v,p);}
    void gap(LinearLayout l,int h){View v=new View(this);l.addView(v,new LinearLayout.LayoutParams(1,h));}
    Button button(String label){Button b=new Button(this);b.setText(label);b.setTextColor(BG);b.setTextSize(14);b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);b.setAllCaps(false);b.setBackground(shape(LIME,18));return b;}
    void showHome(){base("Bugün kendin için\nbir şey yap.","Sert koçun burada. Bahane yok; doğru form, düzenli tekrar.");
        LinearLayout hero=new LinearLayout(this);hero.setOrientation(1);TextView tag=text("BUGÜNÜN HEDEFİ",11,LIME,true);hero.addView(tag);TextView big=text("20 DAKİKA",30,WHITE,true);hero.addView(big);TextView info=text("Haftada 3 gün  •  Evde  •  Başlangıç seviyesi",13,MUTED,false);hero.addView(info);Button start=button("ANTRENMANA BAŞLA  →");LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,54);bp.topMargin=18;hero.addView(start,bp);start.setOnClickListener(v->showWorkout());card(body,hero);
        LinearLayout stats=new LinearLayout(this);stats.setOrientation(0);stats.setWeightSum(2);TextView a=text(""+prefs.getInt("sessions",0)+"\nTAMAMLANAN ANTRENMAN",14,WHITE,true);TextView c=text("3 GÜN\nHAFTALIK HEDEF",14,WHITE,true);stats.addView(a,new LinearLayout.LayoutParams(0,-2,1));stats.addView(c,new LinearLayout.LayoutParams(0,-2,1));card(body,stats);
        TextView title=text("HAFTALIK PLAN",17,WHITE,true);body.addView(title);gap(body,10);String[] plan={"PAZARTESİ  ·  TAM VÜCUT A","ÇARŞAMBA  ·  TAM VÜCUT B","CUMA  ·  TAM VÜCUT A"};for(String s:plan){TextView t=text("●   "+s,14,MUTED,true);card(body,t);}
        TextView note=text("KOÇUN NOTU\nAğırlığı egonu değil, tekniğin belirlesin. İlk hafta hareketleri öğreniyoruz. Setleri temiz çıkar; gerekirse hafif başla.",14,WHITE,false);card(body,note);
        Button progress=button("GELİŞİMİMİ GÖR");body.addView(progress,new LinearLayout.LayoutParams(-1,52));progress.setOnClickListener(v->showProgress());
    }
    void showWorkout(){base("Tam vücut antrenmanı","20 dakikalık başlangıç seansı • 2 set • Kontrollü tempo");String[] ex={"Goblet Squat","Dumbbell Floor Press","Tek Kol Dumbbell Row","Romanian Deadlift","Shoulder Press","Plank"};String[] sub={"Bacak / kalça  ·  2 × 10","Göğüs  ·  2 × 8","Sırt  ·  2 × 10 / kol","Arka bacak  ·  2 × 10","Omuz  ·  2 × 8","Karın  ·  2 × 20 sn"};for(int i=0;i<ex.length;i++){final int idx=i;LinearLayout row=new LinearLayout(this);row.setOrientation(1);row.addView(text(String.format(Locale.US,"%02d   %s",i+1,ex[i]),17,WHITE,true));row.addView(text(sub[i],13,MUTED,false));if(i==0)row.addView(text("Başlangıç yükü: hafif dambıl veya tek dambıl",12,LIME,false));card(body,row);}
        TextView warning=text("GÜVENLİK: Hareket sırasında keskin ağrı, baş dönmesi veya olağandışı nefes darlığı olursa dur. Setler arasında 60–90 sn dinlen. İlk hafta tükenişe gitme.",13,MUTED,false);card(body,warning);Button done=button("ANTRENMANI TAMAMLADIM");body.addView(done,new LinearLayout.LayoutParams(-1,54));done.setOnClickListener(v->{prefs.edit().putInt("sessions",prefs.getInt("sessions",0)+1).putString("last",new SimpleDateFormat("dd.MM.yyyy",Locale.getDefault()).format(new Date())).apply();new AlertDialog.Builder(this).setTitle("İş tamam.").setMessage("Bugün sözünü tuttun. Yarın toparlanma, su ve uykuya odaklan.").setPositiveButton("Devam",(d,w)->showHome()).show();});Button back=button("ANA EKRAN");LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,50);p.topMargin=10;body.addView(back,p);back.setOnClickListener(v->showHome());}
    void showProgress(){base("Gelişim takibi","Kayıtların bu telefonda saklanır.");TextView n=text(""+prefs.getInt("sessions",0),42,LIME,true);body.addView(n);body.addView(text("TAMAMLANAN ANTRENMAN",12,MUTED,true));gap(body,18);EditText weight=new EditText(this);weight.setSingleLine(true);weight.setHint("Bugünkü kilon (kg)");weight.setHintTextColor(MUTED);weight.setTextColor(WHITE);weight.setInputType(8194);card(body,weight);Button save=button("KİLOYU KAYDET");body.addView(save,new LinearLayout.LayoutParams(-1,52));TextView saved=text("Son kayıt: "+prefs.getString("weight","Henüz kayıt yok"),14,MUTED,false);gap(body,12);body.addView(saved);save.setOnClickListener(v->{String x=weight.getText().toString().trim();if(!x.isEmpty()){prefs.edit().putString("weight",x+" kg  ·  "+new SimpleDateFormat("dd.MM.yyyy",Locale.getDefault()).format(new Date())).apply();saved.setText("Son kayıt: "+prefs.getString("weight",""));Toast.makeText(this,"Kaydedildi",Toast.LENGTH_SHORT).show();}});Button back=button("ANA EKRAN");LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,52);p.topMargin=18;body.addView(back,p);back.setOnClickListener(v->showHome());}
}
