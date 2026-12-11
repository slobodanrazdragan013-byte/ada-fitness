package com.adafitness.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private final int BG=Color.rgb(13,16,13), PANEL=Color.rgb(29,33,28), PANEL2=Color.rgb(39,44,37), MUTED=Color.rgb(174,181,166), LIME=Color.rgb(190,242,75), WHITE=Color.WHITE, DARK=Color.rgb(20,24,17);
    private LinearLayout root, body;
    private android.content.SharedPreferences prefs;
    private int[] setDone = new int[6];
    private int finishedSets = 0;
    private CountDownTimer restTimer;
    private TextView timerLabel;
    private boolean workoutSaved=false;
    private final String[] aNames={"Goblet Squat","Dumbbell Floor Press","Tek Kol Dumbbell Row","Romanian Deadlift","Shoulder Press","Plank"};
    private final String[] aInfo={"Bacak ve kalça · 2 × 10 tekrar","Göğüs ve arka kol · 2 × 8 tekrar","Sırt ve biceps · 2 × 10 / kol","Arka bacak ve kalça · 2 × 10 tekrar","Omuz · 2 × 8 tekrar","Karın · 2 × 20 saniye"};
    private final String[] bNames={"Dumbbell Romanian Deadlift","Dumbbell Floor Press","Bent-over Dumbbell Row","Split Squat","Dumbbell Curl","Dead Bug"};
    private final String[] bInfo={"Arka bacak ve kalça · 2 × 10","Göğüs · 2 × 8","Sırt · 2 × 10","Bacak · 2 × 8 / bacak","Biceps · 2 × 10","Karın · 2 × 8 / taraf"};
    private String workoutType="A";

    @Override public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("ada_fitness",MODE_PRIVATE); getWindow().setStatusBarColor(BG); getWindow().setNavigationBarColor(BG); getWindow().getDecorView().setSystemUiVisibility(0); showHome();}
    private GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
    private TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);t.setIncludeFontPadding(true);return t;}
    private TextView action(String label, boolean primary){TextView t=text(label,15,primary?DARK:WHITE,true);t.setGravity(Gravity.CENTER);t.setPadding(dp(14),dp(13),dp(14),dp(13));t.setBackground(shape(primary?LIME:PANEL2,14));t.setClickable(true);t.setFocusable(true);return t;}
    private void base(String title,String subtitle){
        root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(BG);root.setPadding(dp(18),dp(14),dp(18),dp(12));setContentView(root);
        TextView brand=text("ADA FITNESS  /  PERSONAL COACH",12,LIME,true);root.addView(brand);
        TextView h=text(title,28,WHITE,true);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.topMargin=dp(14);root.addView(h,hp);
        TextView st=text(subtitle,14,MUTED,false);LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=dp(4);root.addView(st,sp);
        ScrollView sc=new ScrollView(this);sc.setFillViewport(false);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,0,1);cp.topMargin=dp(16);root.addView(sc,cp);
        body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);sc.addView(body);
        addBottomNav();
    }
    private void addBottomNav(){LinearLayout nav=new LinearLayout(this);nav.setOrientation(LinearLayout.HORIZONTAL);nav.setPadding(0,dp(8),0,0);String[] labels={"⌂  Ana Sayfa","▶  Antrenman","▥  Gelişim"};Runnable[] acts={()->showHome(),()->startWorkout("A"),()->showProgress()};for(int i=0;i<labels.length;i++){final int k=i;TextView v=text(labels[i],12,i==0?LIME:MUTED,true);v.setGravity(Gravity.CENTER);v.setPadding(dp(3),dp(12),dp(3),dp(12));nav.addView(v,new LinearLayout.LayoutParams(0,-2,1));v.setOnClickListener(w->acts[k].run());}root.addView(nav);}
    private void card(View v){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(10);v.setPadding(dp(15),dp(14),dp(15),dp(14));v.setBackground(shape(PANEL,16));body.addView(v,p);}
    private void gap(int h){View v=new View(this);body.addView(v,new LinearLayout.LayoutParams(1,dp(h)));}
    private void addAction(String label,boolean primary,Runnable r){TextView b=action(label,primary);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(10);body.addView(b,p);b.setOnClickListener(v->r.run());}
    private String date(){return new SimpleDateFormat("dd.MM.yyyy",Locale.getDefault()).format(new Date());}

    private void showHome(){
        base("Bugün kendin için\nbir şey yap.","Sert koçun burada. Bahane yok; doğru form, düzenli tekrar.");
        LinearLayout hero=new LinearLayout(this);hero.setOrientation(1);hero.addView(text("BUGÜNÜN HEDEFİ",12,LIME,true));TextView big=text("20 DAKİKA",32,WHITE,true);LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,-2);bp.topMargin=dp(5);hero.addView(big,bp);hero.addView(text("Haftada 3 gün  ·  Evde  ·  Başlangıç seviyesi",14,MUTED,false));card(hero);
        addAction("ANTRENMANA BAŞLA  →",true,()->startWorkout("A"));
        LinearLayout stats=new LinearLayout(this);stats.setOrientation(LinearLayout.HORIZONTAL);TextView left=text(prefs.getInt("sessions",0)+"\nTAMAMLANAN ANTRENMAN",15,WHITE,true);TextView right=text("3 GÜN\nHAFTALIK HEDEF",15,WHITE,true);stats.addView(left,new LinearLayout.LayoutParams(0,-2,1));stats.addView(right,new LinearLayout.LayoutParams(0,-2,1));card(stats);
        TextView week=text("HAFTALIK PLAN",18,WHITE,true);body.addView(week);gap(8);
        String[] days={"PAZARTESİ  ·  TAM VÜCUT A","ÇARŞAMBA  ·  TAM VÜCUT B","CUMA  ·  TAM VÜCUT A"};for(int i=0;i<days.length;i++){final String type=(i==1?"B":"A");TextView d=text("●   "+days[i]+"     ›",14,WHITE,true);card(d);d.setOnClickListener(v->startWorkout(type));}
        TextView note=text("KOÇUN NOTU\nAğırlığı egon değil, tekniğin belirlesin. İlk hafta hareketleri öğreniyoruz. Setleri temiz çıkar; gerekirse hafif başla.",14,WHITE,false);card(note);
        addAction("GELİŞİMİMİ GÖR  →",false,()->showProgress());
    }

    private void startWorkout(String type){workoutType=type;setDone=new int[6];finishedSets=0;workoutSaved=false;showWorkout();}
    private void showWorkout(){
        base("Tam vücut "+workoutType,"20 dakikalık seans · 6 hareket · Her hareket 2 set");
        TextView intro=text("Her sette tamamladığın düğmeye dokun. İkinci setten sonra 60 saniye dinlen.",14,MUTED,false);card(intro);
        String[] names=workoutType.equals("A")?aNames:bNames;String[] infos=workoutType.equals("A")?aInfo:bInfo;
        for(int i=0;i<names.length;i++){
            final int idx=i;LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.VERTICAL);
            item.addView(text(String.format(Locale.getDefault(),"%02d  %s",i+1,names[i]),17,WHITE,true));TextView inf=text(infos[i],13,MUTED,false);LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(-1,-2);ip.topMargin=dp(4);item.addView(inf,ip);
            if(i==0)item.addView(text("İlk hafta hafif yük seç. Tekniğin bozuluyorsa ağırlığı azalt.",12,LIME,false));
            TextView progress=text("Set durumu: "+setDone[i]+" / 2",13,LIME,true);LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,-2);pp.topMargin=dp(9);item.addView(progress,pp);
            TextView setButton=action(setDone[i]==0?"SET 1'İ TAMAMLADIM":"SET 2'Yİ TAMAMLADIM",true);LinearLayout.LayoutParams sbp=new LinearLayout.LayoutParams(-1,-2);sbp.topMargin=dp(8);item.addView(setButton,sbp);
            setButton.setOnClickListener(v->{if(setDone[idx]<2){setDone[idx]++;finishedSets++;progress.setText("Set durumu: "+setDone[idx]+" / 2");if(setDone[idx]>=2){setButton.setText("✓  HAREKET TAMAMLANDI");setButton.setEnabled(false);setButton.setAlpha(0.65f);}else{setButton.setText("SET 2'Yİ TAMAMLADIM");}updateWorkoutCount();}});
            card(item);
        }
        timerLabel=text("Dinlenme sayacı hazır",14,LIME,true);card(timerLabel);addAction("60 SANİYE DİNLENMEYİ BAŞLAT",false,()->startRest());
        TextView count=text("Tamamlanan set: 0 / 12",14,WHITE,true);count.setTag("set_count");body.addView(count);updateWorkoutCount();
        addAction("ANTRENMANI BİTİR VE KAYDET",true,()->finishWorkout());
        addAction("ANA SAYFAYA DÖN",false,()->showHome());
        TextView safety=text("GÜVENLİK NOTU\nKeskin ağrı, baş dönmesi veya olağandışı nefes darlığında dur. Hareketleri kontrollü yap; ilk hafta tükenişe gitme.",12,MUTED,false);card(safety);
    }
    private void updateWorkoutCount(){if(body==null)return;for(int i=0;i<body.getChildCount();i++){View v=body.getChildAt(i);if(v instanceof TextView && "set_count".equals(v.getTag())){((TextView)v).setText("Tamamlanan set: "+finishedSets+" / 12");break;}}}
    private void startRest(){if(restTimer!=null)restTimer.cancel();timerLabel.setText("Dinlenme: 60 sn");restTimer=new CountDownTimer(60000,1000){public void onTick(long ms){timerLabel.setText("Dinlenme: "+(ms/1000)+" sn");}public void onFinish(){timerLabel.setText("Dinlenme bitti. Sıradaki set!");}}.start();}
    private void finishWorkout(){if(restTimer!=null)restTimer.cancel();if(finishedSets==0){new AlertDialog.Builder(this).setTitle("Henüz set işaretlemedin").setMessage("Tamamladığın setleri işaretle. Antrenmanı kaydetmek için en az bir set tamamla.").setPositiveButton("Devam",null).show();return;}if(!workoutSaved){prefs.edit().putInt("sessions",prefs.getInt("sessions",0)+1).putInt("totalSets",prefs.getInt("totalSets",0)+finishedSets).putString("last",date()).apply();workoutSaved=true;}new AlertDialog.Builder(this).setTitle("İş tamam.").setMessage(finishedSets+" set kaydedildi. Sözünü tuttun. Toparlan, su iç ve iyi uyu.").setPositiveButton("Gelişimimi gör",(d,w)->showProgress()).setNegativeButton("Ana sayfa",(d,w)->showHome()).show();}

    private void showProgress(){
        base("Gelişim takibi","Kayıtların yalnızca bu telefonda saklanır.");
        LinearLayout stats=new LinearLayout(this);stats.setOrientation(LinearLayout.VERTICAL);stats.addView(text(""+prefs.getInt("sessions",0),38,LIME,true));stats.addView(text("TAMAMLANAN ANTRENMAN",12,MUTED,true));stats.addView(text("Toplam tamamlanan set: "+prefs.getInt("totalSets",0),14,WHITE,false));stats.addView(text("Son antrenman: "+prefs.getString("last","Henüz yok"),14,MUTED,false));card(stats);
        TextView label=text("KİLO TAKİBİ",16,WHITE,true);body.addView(label);gap(8);
        EditText weight=new EditText(this);weight.setSingleLine(true);weight.setHint("Kilonu gir (kg), ör. 55.5");weight.setHintTextColor(MUTED);weight.setTextColor(WHITE);weight.setTextSize(16);weight.setInputType(8194);weight.setPadding(dp(12),dp(10),dp(12),dp(10));weight.setBackground(shape(PANEL2,12));LinearLayout.LayoutParams wp=new LinearLayout.LayoutParams(-1,-2);wp.bottomMargin=dp(10);body.addView(weight,wp);
        TextView saved=text("Son kayıt: "+prefs.getString("weight","Henüz kayıt yok"),14,MUTED,false);card(saved);
        addAction("KİLOYU KAYDET",true,()->{String x=weight.getText().toString().trim().replace(',','.');try{float val=Float.parseFloat(x);if(val<25||val>300)throw new Exception();prefs.edit().putString("weight",x+" kg · "+date()).apply();saved.setText("Son kayıt: "+prefs.getString("weight",""));((InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(weight.getWindowToken(),0);Toast.makeText(this,"Kilon kaydedildi.",Toast.LENGTH_SHORT).show();}catch(Exception e){weight.setError("Geçerli bir kilo gir.");}});
        addAction("ANTRENMANA GİT  →",false,()->startWorkout("A"));
    }
    @Override protected void onDestroy(){if(restTimer!=null)restTimer.cancel();super.onDestroy();}
}
