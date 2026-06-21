package org.bymaicon.faltantesia;

import android.app.*;import android.content.*;import android.os.*;import androidx.core.app.NotificationCompat;import java.util.*;

public class NotificationReceiver extends BroadcastReceiver{
    public void onReceive(Context ctx,Intent intent){
        try{
            if(intent!=null && Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())){schedule(ctx,6,0,6002); schedule(ctx,16,0,1602); new DatabaseHelper(ctx).inserirEvento("SISTEMA","Faltantes IA reativado","Alertas restaurados após reinício do celular."); return;}
            android.content.SharedPreferences sp=ctx.getSharedPreferences("resumo",Context.MODE_PRIVATE);
            int candidatos=sp.getInt("candidatos",0), selecionados=sp.getInt("selecionados",0), ok=sp.getInt("ok",0);String ini=sp.getString("ini",""), fim=sp.getString("fim",""), entrega=sp.getString("entrega","");String risco=sp.getString("risco","BAIXO");
            String titulo=selecionados>0?"🔴 Faltantes IA: revisar proteínas faltantes":"✅ Faltantes IA: sem faltantes selecionados";
            String msg="Período "+ini+" a "+fim+" | Entrega "+entrega+" | IA candidatos: "+candidatos+" | Revisados: "+selecionados+" | OK: "+ok+" | Risco "+risco;
            NotificationManager nm=(NotificationManager)ctx.getSystemService(Context.NOTIFICATION_SERVICE);
            if(Build.VERSION.SDK_INT>=26){NotificationChannel ch=new NotificationChannel("faltantes_ia_alertas","Faltantes IA",NotificationManager.IMPORTANCE_DEFAULT);ch.setDescription("Alertas diários do banco de notificações Faltantes IA");nm.createNotificationChannel(ch);} 
            NotificationCompat.Builder b=new NotificationCompat.Builder(ctx,"faltantes_ia_alertas").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(titulo).setContentText(msg).setStyle(new NotificationCompat.BigTextStyle().bigText(msg)).setAutoCancel(true).setPriority(NotificationCompat.PRIORITY_DEFAULT);
            nm.notify((int)(System.currentTimeMillis()%100000),b.build());
            new DatabaseHelper(ctx).inserirEvento("ALERTA",titulo,msg);
        }catch(Exception ignored){}
    }
    static void schedule(Context ctx,int hora,int minuto,int codigo){try{AlarmManager am=(AlarmManager)ctx.getSystemService(Context.ALARM_SERVICE);Intent it=new Intent(ctx,NotificationReceiver.class);it.setAction("org.bymaicon.faltantesia.ALERTA_DIARIO");PendingIntent pi=PendingIntent.getBroadcast(ctx,codigo,it,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);Calendar cal=Calendar.getInstance();cal.set(Calendar.HOUR_OF_DAY,hora);cal.set(Calendar.MINUTE,minuto);cal.set(Calendar.SECOND,0);if(cal.getTimeInMillis()<=System.currentTimeMillis())cal.add(Calendar.DAY_OF_YEAR,1);am.setInexactRepeating(AlarmManager.RTC_WAKEUP,cal.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);}catch(Exception ignored){}}
}
