package cl.json.social;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import cl.json.RNShareModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: ShareIntent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    protected final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Intent f1951b;
    protected String c = "Share";
    protected cl.json.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ReadableMap f1952e;

    /* JADX INFO: compiled from: ShareIntent.java */
    class a implements Comparator<HashMap<String, String>> {
        a(m mVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(HashMap<String, String> map, HashMap<String, String> map2) {
            return map.get("simpleName").compareTo(map2.get("simpleName"));
        }
    }

    public m(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
        o(new Intent("android.intent.action.SEND"));
        g().setType("text/plain");
    }

    private ComponentName[] d(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        Intent intent = new Intent(g().getAction());
        intent.setType(g().getType());
        ArrayList arrayList = new ArrayList();
        List<ResolveInfo> listQueryIntentActivities = this.a.getPackageManager().queryIntentActivities(intent, 0);
        for (int i = 0; i < readableArray.size(); i++) {
            String string = readableArray.getString(i);
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                if (resolveInfo.activityInfo.packageName.equals(string)) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    arrayList.add(new ComponentName(activityInfo.packageName, activityInfo.name));
                }
            }
        }
        return (ComponentName[]) arrayList.toArray(new ComponentName[0]);
    }

    public static boolean k(String str, ReadableMap readableMap) {
        return (readableMap == null || !readableMap.hasKey(str) || readableMap.isNull(str)) ? false : true;
    }

    public static boolean l(String str, Context context) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    protected static String p(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("URLEncoder.encode() failed for " + str);
        }
    }

    public Intent a(Intent intent, ReadableMap readableMap) {
        ArrayList arrayList = new ArrayList();
        ArrayList<HashMap> arrayList2 = new ArrayList();
        Intent intent2 = new Intent(intent.getAction());
        intent2.setType(intent.getType());
        List<ResolveInfo> listQueryIntentActivities = this.a.getPackageManager().queryIntentActivities(intent2, 0);
        if (!listQueryIntentActivities.isEmpty()) {
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                if (resolveInfo.activityInfo != null && !readableMap.getArray("excludedActivityTypes").toString().contains(resolveInfo.activityInfo.packageName)) {
                    HashMap map = new HashMap();
                    map.put("packageName", resolveInfo.activityInfo.packageName);
                    map.put("className", resolveInfo.activityInfo.name);
                    map.put("simpleName", String.valueOf(resolveInfo.activityInfo.loadLabel(this.a.getPackageManager())));
                    arrayList2.add(map);
                }
            }
            if (!arrayList2.isEmpty()) {
                Collections.sort(arrayList2, new a(this));
                for (HashMap map2 : arrayList2) {
                    Intent intent3 = (Intent) intent.clone();
                    intent3.setPackage((String) map2.get("packageName"));
                    intent3.setClassName((String) map2.get("packageName"), (String) map2.get("className"));
                    arrayList.add(intent3);
                }
                Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.remove(arrayList.size() - 1), "share");
                intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
                return intentCreateChooser;
            }
        }
        return Intent.createChooser(intent, "Share");
    }

    protected String b() {
        return null;
    }

    protected abstract String c();

    protected cl.json.d e(ReadableMap readableMap) {
        String string = k("filename", readableMap) ? readableMap.getString("filename") : null;
        Boolean boolValueOf = Boolean.FALSE;
        if (k("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool = boolValueOf;
        return k("type", readableMap) ? new cl.json.d(readableMap.getString(PaymentConstants.URL), readableMap.getString("type"), string, bool, this.a) : new cl.json.d(readableMap.getString(PaymentConstants.URL), string, bool, this.a);
    }

    protected cl.json.e f(ReadableMap readableMap) {
        ArrayList arrayList = new ArrayList();
        if (k("filenames", readableMap)) {
            ReadableArray array = readableMap.getArray("filenames");
            for (int i = 0; i < array.size(); i++) {
                arrayList.add(array.getString(i));
            }
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (k("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool = boolValueOf;
        return k("type", readableMap) ? new cl.json.e(readableMap.getArray("urls"), arrayList, readableMap.getString("type"), bool, this.a) : new cl.json.e(readableMap.getArray("urls"), arrayList, bool, this.a);
    }

    protected Intent g() {
        return this.f1951b;
    }

    protected Intent[] h(Intent intent, Uri uri) {
        List<ResolveInfo> listQueryIntentActivities = this.a.getPackageManager().queryIntentActivities(intent, 0);
        Intent[] intentArr = new Intent[listQueryIntentActivities.size()];
        for (int i = 0; i < listQueryIntentActivities.size(); i++) {
            ResolveInfo resolveInfo = listQueryIntentActivities.get(i);
            String str = resolveInfo.activityInfo.packageName;
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(str, resolveInfo.activityInfo.name));
            intent2.setAction("android.intent.action.VIEW");
            intent2.setDataAndType(uri, intent.getType());
            intent2.addFlags(1);
            intentArr[i] = new Intent(intent2);
        }
        return intentArr;
    }

    protected abstract String i();

    protected abstract String j();

    public void m(ReadableMap readableMap) throws ActivityNotFoundException {
        this.f1952e = readableMap;
        if (k("isNewTask", readableMap) && readableMap.getBoolean("isNewTask")) {
            g().addFlags(268468224);
        }
        if (k("subject", readableMap)) {
            g().putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (k("email", readableMap)) {
            g().putExtra("android.intent.extra.EMAIL", new String[]{readableMap.getString("email")});
        }
        if (k("title", readableMap)) {
            this.c = readableMap.getString("title");
        }
        String string = k("message", readableMap) ? readableMap.getString("message") : "";
        String string2 = k("social", readableMap) ? readableMap.getString("social") : "";
        if (string2.equals("sms")) {
            String string3 = readableMap.getString("recipient");
            if (!string3.isEmpty()) {
                g().putExtra("address", string3);
            }
        }
        if (string2.equals("whatsapp") && readableMap.hasKey("whatsAppNumber")) {
            g().putExtra("jid", readableMap.getString("whatsAppNumber") + "@s.whatsapp.net");
        }
        if (string2.equals("whatsappbusiness") && readableMap.hasKey("whatsAppNumber")) {
            g().putExtra("jid", readableMap.getString("whatsAppNumber") + "@s.whatsapp.net");
        }
        if (k("urls", readableMap)) {
            cl.json.e eVarF = f(readableMap);
            if (eVarF.f()) {
                ArrayList<Uri> arrayListD = eVarF.d();
                g().setAction("android.intent.action.SEND_MULTIPLE");
                g().setType(eVarF.c());
                g().putParcelableArrayListExtra("android.intent.extra.STREAM", arrayListD);
                g().addFlags(1);
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                g().putExtra("android.intent.extra.TEXT", string);
                return;
            }
            if (TextUtils.isEmpty(string)) {
                g().putExtra("android.intent.extra.TEXT", readableMap.getArray("urls").getString(0));
                return;
            }
            g().putExtra("android.intent.extra.TEXT", string + " " + readableMap.getArray("urls").getString(0));
            return;
        }
        if (!k(PaymentConstants.URL, readableMap)) {
            if (TextUtils.isEmpty(string)) {
                return;
            }
            g().putExtra("android.intent.extra.TEXT", string);
            return;
        }
        cl.json.d dVarE = e(readableMap);
        this.d = dVarE;
        if (dVarE.f()) {
            Uri uriD = this.d.d();
            g().setType(this.d.c());
            g().putExtra("android.intent.extra.STREAM", uriD);
            g().addFlags(1);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            g().putExtra("android.intent.extra.TEXT", string);
            return;
        }
        if (TextUtils.isEmpty(string)) {
            g().putExtra("android.intent.extra.TEXT", readableMap.getString(PaymentConstants.URL));
            return;
        }
        g().putExtra("android.intent.extra.TEXT", string + " " + readableMap.getString(PaymentConstants.URL));
    }

    protected void n() throws ActivityNotFoundException {
        Intent intentCreateChooser;
        Activity currentActivity = this.a.getCurrentActivity();
        if (currentActivity == null) {
            TargetChosenReceiver.d(false, "Something went wrong");
            return;
        }
        IntentSender intentSenderA = null;
        if (TargetChosenReceiver.b()) {
            intentSenderA = TargetChosenReceiver.a(this.a);
            intentCreateChooser = Intent.createChooser(g(), this.c, intentSenderA);
        } else {
            intentCreateChooser = Intent.createChooser(g(), this.c);
        }
        intentCreateChooser.addFlags(1073741824);
        if (k("showAppsToView", this.f1952e) && k(PaymentConstants.URL, this.f1952e)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setType(this.d.c());
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", h(intent, this.d.d()));
        }
        if (!k("excludedActivityTypes", this.f1952e)) {
            currentActivity.startActivityForResult(intentCreateChooser, RNShareModule.SHARE_REQUEST_CODE);
        } else if (Build.VERSION.SDK_INT >= 24) {
            intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", d(this.f1952e.getArray("excludedActivityTypes")));
            currentActivity.startActivityForResult(intentCreateChooser, RNShareModule.SHARE_REQUEST_CODE);
        } else {
            currentActivity.startActivityForResult(a(g(), this.f1952e), RNShareModule.SHARE_REQUEST_CODE);
        }
        if (intentSenderA == null) {
            TargetChosenReceiver.d(true, Boolean.TRUE, "OK");
        }
    }

    protected void o(Intent intent) {
        this.f1951b = intent;
    }
}
