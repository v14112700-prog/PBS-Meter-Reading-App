package com.pbs.meterreading;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.webkit.*;
import android.widget.*;
import org.json.*;

public class MainActivity extends Activity {
    LinearLayout root; EditText book, account, meter, previous, current, note; TextView output;
    android.content.SharedPreferences prefs;
    @Override public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("pbs_readings",0); showHome();}
    TextView text(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.BLACK);t.setPadding(12,10,12,10);return t;}
    Button button(String s){Button b=new Button(this);b.setText(s);return b;}
    void base(String title){root=new LinearLayout(this);root.setOrientation(1);root.setPadding(12,12,12,12);root.setBackgroundColor(Color.WHITE);setContentView(root); TextView h=text(title,21);h.setTextColor(Color.rgb(0,95,55));root.addView(h);}
    void showHome(){base("PBS Meter Reading App");root.addView(button("ICBS Website")).setOnClickListener(v->showWeb());root.addView(button("নতুন মিটার রিডিং এন্ট্রি")).setOnClickListener(v->showEntry());root.addView(button("সংরক্ষিত রিডিং দেখুন")).setOnClickListener(v->showHistory());root.addView(text("নোট: রিডিং আপাতত ফোনে সংরক্ষণ হবে; ICBS-এ সরাসরি জমা হবে না।",14));}
    void showWeb(){base("ICBS Website");Button back=button("হোমে ফিরুন");root.addView(back);back.setOnClickListener(v->showHome());WebView w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.setWebViewClient(new WebViewClient());w.loadUrl("https://brebdc-pbs-app.rebpbs.com/ICBS/");root.addView(w,new LinearLayout.LayoutParams(-1,0,1));}
    EditText field(String hint){EditText e=new EditText(this);e.setSingleLine(true);e.setHint(hint);root.addView(e);return e;}
    void showEntry(){base("মিটার রিডিং এন্ট্রি");book=field("বই নম্বর (ঐচ্ছিক)");account=field("গ্রাহক / হিসাব নম্বর");meter=field("মিটার নম্বর");previous=field("পূর্ববর্তী রিডিং");current=field("বর্তমান রিডিং");note=field("মন্তব্য (ঐচ্ছিক)");Button save=button("রিডিং সংরক্ষণ করুন");root.addView(save);save.setOnClickListener(v->saveReading());root.addView(button("হোমে ফিরুন")).setOnClickListener(v->showHome());}
    void saveReading(){try{String a=account.getText().toString().trim(),m=meter.getText().toString().trim();if(a.isEmpty()||m.isEmpty()||previous.getText().toString().isEmpty()||current.getText().toString().isEmpty()){Toast.makeText(this,"প্রয়োজনীয় তথ্য পূরণ করুন",0).show();return;}double p=Double.parseDouble(previous.getText().toString()),c=Double.parseDouble(current.getText().toString());if(c<p){Toast.makeText(this,"বর্তমান রিডিং পূর্ববর্তী রিডিংয়ের চেয়ে কম হতে পারে না",0).show();return;}JSONObject o=new JSONObject();o.put("book",book.getText().toString());o.put("account",a);o.put("meter",m);o.put("previous",p);o.put("current",c);o.put("units",c-p);o.put("note",note.getText().toString());JSONArray arr=new JSONArray(prefs.getString("items","[]"));arr.put(o);prefs.edit().putString("items",arr.toString()).apply();Toast.makeText(this,"সংরক্ষণ হয়েছে",0).show();showHome();}catch(Exception ex){Toast.makeText(this,"রিডিং সঠিকভাবে লিখুন",0).show();}}
    void showHistory(){base("সংরক্ষিত রিডিং");try{JSONArray arr=new JSONArray(prefs.getString("items","[]"));for(int i=arr.length()-1;i>=0;i--){JSONObject o=arr.getJSONObject(i);root.addView(text("হিসাব: "+o.optString("account")+" | মিটার: "+o.optString("meter")+"\nপূর্ববর্তী: "+o.optDouble("previous")+" | বর্তমান: "+o.optDouble("current")+" | ইউনিট: "+o.optDouble("units"),15));}}catch(Exception ignored){}root.addView(button("হোমে ফিরুন")).setOnClickListener(v->showHome());}
}
