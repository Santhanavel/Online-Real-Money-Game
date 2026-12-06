package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.push.aq;
import com.xiaomi.push.br;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.dz;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.ej;
import com.xiaomi.push.el;
import com.xiaomi.push.en;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.aw;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MiPushClient {
    public static final String COMMAND_REGISTER = "register";
    public static final String COMMAND_SET_ACCEPT_TIME = "accept-time";
    public static final String COMMAND_SET_ACCOUNT = "set-account";
    public static final String COMMAND_SET_ALIAS = "set-alias";
    public static final String COMMAND_SUBSCRIBE_TOPIC = "subscribe-topic";
    public static final String COMMAND_UNREGISTER = "unregister";
    public static final String COMMAND_UNSET_ACCOUNT = "unset-account";
    public static final String COMMAND_UNSET_ALIAS = "unset-alias";
    public static final String COMMAND_UNSUBSCRIBE_TOPIC = "unsubscibe-topic";
    public static final String PREF_EXTRA = "mipush_extra";
    private static Context sContext;
    private static long sCurMsgId = System.currentTimeMillis();

    public static class CodeResult {
        private long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        protected void setResultCode(long j) {
            this.resultCode = j;
        }
    }

    public interface ICallbackResult<R> {
        void onResult(R r);
    }

    @Deprecated
    public static abstract class MiPushClientCallback {
        private String category;

        protected String getCategory() {
            return this.category;
        }

        public void onCommandResult(String str, long j, String str2, List<String> list) {
        }

        public void onInitializeResult(long j, String str, String str2) {
        }

        public void onReceiveMessage(MiPushMessage miPushMessage) {
        }

        public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        }

        public void onSubscribeResult(long j, String str, String str2) {
        }

        public void onUnsubscribeResult(long j, String str, String str2) {
        }

        protected void setCategory(String str) {
            this.category = str;
        }
    }

    public static class TokenResult {
        private String token = null;
        private long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        public String getToken() {
            return this.token;
        }

        protected void setResultCode(long j) {
            this.resultCode = j;
        }

        protected void setToken(String str) {
            this.token = str;
        }
    }

    public interface UPSRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    public interface UPSTurnCallBack extends ICallbackResult<CodeResult> {
    }

    public interface UPSUnRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    private static boolean acceptTimeSet(Context context, String str, String str2) {
        return TextUtils.equals(getAcceptTime(context), str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
    }

    public static long accountSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("account_" + str, -1L);
    }

    static synchronized void addAcceptTime(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString(Constants.EXTRA_KEY_ACCEPT_TIME, str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
        com.xiaomi.push.p.a(editorEdit);
    }

    static synchronized void addAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("account_" + str, System.currentTimeMillis()).commit();
    }

    static synchronized void addAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("alias_" + str, System.currentTimeMillis()).commit();
    }

    private static void addPullNotificationTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_pull_notification", System.currentTimeMillis());
        com.xiaomi.push.p.a(editorEdit);
    }

    private static void addRegRequestTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_reg_request", System.currentTimeMillis());
        com.xiaomi.push.p.a(editorEdit);
    }

    static synchronized void addTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("topic_" + str, System.currentTimeMillis()).commit();
    }

    public static long aliasSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("alias_" + str, -1L);
    }

    private static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException("param " + str + " is not nullable");
    }

    protected static void clearExtras(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    private static void clearExtrasForInitialize(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            editorEdit.remove("alias_" + it.next());
        }
        Iterator<String> it2 = getAllUserAccount(context).iterator();
        while (it2.hasNext()) {
            editorEdit.remove("account_" + it2.next());
        }
        Iterator<String> it3 = getAllTopic(context).iterator();
        while (it3.hasNext()) {
            editorEdit.remove("topic_" + it3.next());
        }
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        editorEdit.commit();
    }

    public static void clearLocalNotificationType(Context context) {
        ag.a(context).m68e();
    }

    public static void clearNotification(Context context) {
        ag.a(context).a(-1);
    }

    public static void clearNotification(Context context, int i) {
        ag.a(context).a(i);
    }

    public static void clearNotification(Context context, String str, String str2) {
        ag.a(context).a(str, str2);
    }

    public static void disablePush(Context context) {
        ag.a(context).a(true);
    }

    public static void enablePush(Context context) {
        ag.a(context).a(false);
    }

    protected static String getAcceptTime(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString(Constants.EXTRA_KEY_ACCEPT_TIME, "00:00-23:59");
    }

    public static List<String> getAllAlias(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllTopic(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllUserAccount(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    public static String getAppRegion(Context context) {
        if (a.m34a(context).m43c()) {
            return a.m34a(context).f();
        }
        return null;
    }

    protected static boolean getOpenFCMPush(Context context) {
        checkNotNull(context, PaymentConstants.LogCategory.CONTEXT);
        return d.a(context).b(c.ASSEMBLE_PUSH_FCM);
    }

    protected static boolean getOpenHmsPush(Context context) {
        checkNotNull(context, PaymentConstants.LogCategory.CONTEXT);
        return d.a(context).b(c.ASSEMBLE_PUSH_HUAWEI);
    }

    protected static boolean getOpenOPPOPush(Context context) {
        checkNotNull(context, PaymentConstants.LogCategory.CONTEXT);
        return d.a(context).b(c.ASSEMBLE_PUSH_COS);
    }

    protected static boolean getOpenVIVOPush(Context context) {
        return d.a(context).b(c.ASSEMBLE_PUSH_FTOS);
    }

    public static String getRegId(Context context) {
        if (a.m34a(context).m43c()) {
            return a.m34a(context).m42c();
        }
        return null;
    }

    @Deprecated
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback) {
        initialize(context, str, str2, miPushClientCallback, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback, String str3, ICallbackResult iCallbackResult) {
        try {
            com.xiaomi.channel.commonutils.logger.b.a(context.getApplicationContext());
            com.xiaomi.channel.commonutils.logger.b.e("sdk_version = 4_8_2");
            if (miPushClientCallback != null) {
                PushMessageHandler.a(miPushClientCallback);
            }
            if (iCallbackResult != null) {
                PushMessageHandler.a(iCallbackResult);
            }
            if (com.xiaomi.push.r.m447a(sContext)) {
                p.a(sContext);
            }
            boolean z = a.m34a(sContext).a() != Constants.a();
            if (!z && !shouldSendRegRequest(sContext)) {
                ag.a(sContext).m61a();
                com.xiaomi.channel.commonutils.logger.b.m28a("Could not send  register message within 5s repeatly .");
                return;
            }
            if (z || !a.m34a(sContext).a(str, str2) || a.m34a(sContext).m46f()) {
                String strA = aq.a(6);
                a.m34a(sContext).m36a();
                a.m34a(sContext).a(Constants.a());
                a.m34a(sContext).a(str, str2, strA);
                clearExtras(sContext);
                clearNotification(context);
                ef efVar = new ef();
                efVar.a(aw.a());
                efVar.b(str);
                efVar.e(str2);
                efVar.d(sContext.getPackageName());
                efVar.f(strA);
                efVar.c(com.xiaomi.push.g.m428a(sContext, sContext.getPackageName()));
                efVar.b(com.xiaomi.push.g.a(sContext, sContext.getPackageName()));
                efVar.h("4_8_2");
                efVar.a(40082);
                efVar.a(du.Init);
                if (!TextUtils.isEmpty(str3)) {
                    efVar.g(str3);
                }
                int iA = com.xiaomi.push.i.a();
                if (iA >= 0) {
                    efVar.c(iA);
                }
                ag.a(sContext).a(efVar, z);
                sContext.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
            } else {
                if (1 == PushMessageHelper.getPushMode(sContext)) {
                    checkNotNull(miPushClientCallback, "callback");
                    miPushClientCallback.onInitializeResult(0L, null, a.m34a(sContext).m42c());
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a.m34a(sContext).m42c());
                    PushMessageHelper.sendCommandMessageBroadcast(sContext, PushMessageHelper.generateCommandMessage(br.COMMAND_REGISTER.f213a, arrayList, 0L, null, null));
                }
                ag.a(sContext).m61a();
                if (a.m34a(sContext).m38a()) {
                    ee eeVar = new ee();
                    eeVar.b(a.m34a(sContext).m35a());
                    eeVar.c(dq.ClientInfoUpdate.f321a);
                    eeVar.a(aw.a());
                    HashMap map = new HashMap();
                    eeVar.f458a = map;
                    map.put(Constants.EXTRA_KEY_APP_VERSION, com.xiaomi.push.g.m428a(sContext, sContext.getPackageName()));
                    eeVar.f458a.put(Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(sContext, sContext.getPackageName())));
                    eeVar.f458a.put("push_sdk_vn", "4_8_2");
                    eeVar.f458a.put("push_sdk_vc", Integer.toString(40082));
                    String strE = a.m34a(sContext).e();
                    if (!TextUtils.isEmpty(strE)) {
                        eeVar.f458a.put("deviceid", strE);
                    }
                    ag.a(sContext).a(eeVar, dk.Notification, false, (dt) null);
                }
                if (shouldUseMIUIPush(sContext) && shouldPullNotification(sContext)) {
                    ee eeVar2 = new ee();
                    eeVar2.b(a.m34a(sContext).m35a());
                    eeVar2.c(dq.PullOfflineMessage.f321a);
                    eeVar2.a(aw.a());
                    eeVar2.a(false);
                    ag.a(sContext).a(eeVar2, dk.Notification, false, (dt) null, false);
                    addPullNotificationTime(sContext);
                }
            }
            addRegRequestTime(sContext);
            scheduleOcVersionCheckJob();
            if (!sContext.getPackageName().equals("com.xiaomi.xmsf")) {
                if (Logger.getUserLogger() != null) {
                    Logger.setLogger(sContext, Logger.getUserLogger());
                }
                com.xiaomi.channel.commonutils.logger.b.a(2);
            }
            operateSyncAction(context);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }

    private static void operateSyncAction(Context context) {
        if ("syncing".equals(x.a(sContext).a(am.DISABLE_PUSH))) {
            disablePush(sContext);
        }
        if ("syncing".equals(x.a(sContext).a(am.ENABLE_PUSH))) {
            enablePush(sContext);
        }
        if ("syncing".equals(x.a(sContext).a(am.UPLOAD_HUAWEI_TOKEN))) {
            syncAssemblePushToken(sContext);
        }
        if ("syncing".equals(x.a(sContext).a(am.UPLOAD_FCM_TOKEN))) {
            syncAssembleFCMPushToken(sContext);
        }
        if ("syncing".equals(x.a(sContext).a(am.UPLOAD_COS_TOKEN))) {
            syncAssembleCOSPushToken(context);
        }
        if ("syncing".equals(x.a(sContext).a(am.UPLOAD_FTOS_TOKEN))) {
            syncAssembleFTOSPushToken(context);
        }
    }

    public static void pausePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 0, 0, str);
    }

    static void reInitialize(Context context, du duVar) {
        com.xiaomi.channel.commonutils.logger.b.e("re-register reason: " + duVar);
        String strA = aq.a(6);
        String strM35a = a.m34a(context).m35a();
        String strB = a.m34a(context).b();
        a.m34a(context).m36a();
        clearExtrasForInitialize(context);
        clearNotification(context);
        a.m34a(context).a(Constants.a());
        a.m34a(context).a(strM35a, strB, strA);
        ef efVar = new ef();
        efVar.a(aw.a());
        efVar.b(strM35a);
        efVar.e(strB);
        efVar.f(strA);
        efVar.d(context.getPackageName());
        efVar.c(com.xiaomi.push.g.m428a(context, context.getPackageName()));
        efVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        efVar.h("4_8_2");
        efVar.a(40082);
        efVar.a(duVar);
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            efVar.c(iA);
        }
        ag.a(context).a(efVar, false);
    }

    @Deprecated
    public static void registerCrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    private static void registerNetworkReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            com.xiaomi.push.m.a(context.getApplicationContext(), new NetworkStatusReceiver(null), intentFilter);
            com.xiaomi.push.m.a(context, (Class<?>) NetworkStatusReceiver.class);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m28a("dynamic register network status receiver failed:" + th);
        }
    }

    public static void registerPush(Context context, String str, String str2) {
        registerPush(context, str, str2, new PushConfiguration());
    }

    public static void registerPush(Context context, String str, String str2, PushConfiguration pushConfiguration) {
        registerPush(context, str, str2, pushConfiguration, null, null);
    }

    private static void registerPush(Context context, final String str, final String str2, PushConfiguration pushConfiguration, final String str3, final ICallbackResult iCallbackResult) {
        checkNotNull(context, PaymentConstants.LogCategory.CONTEXT);
        checkNotNull(str, "appID");
        checkNotNull(str2, "appToken");
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        if (applicationContext == null) {
            sContext = context;
        }
        Context context2 = sContext;
        com.xiaomi.push.r.a(context2);
        if (!NetworkStatusReceiver.a()) {
            registerNetworkReceiver(sContext);
        }
        d.a(sContext).a(pushConfiguration);
        com.xiaomi.push.ab.a(context2).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.1
            @Override // java.lang.Runnable
            public void run() {
                MiPushClient.initialize(MiPushClient.sContext, str, str2, null, str3, iCallbackResult);
            }
        });
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        registerPush(context, str, str2, new PushConfiguration(), str3, null);
    }

    public static void registerToken(Context context, String str, String str2, String str3, UPSRegisterCallBack uPSRegisterCallBack) {
        registerPush(context, str, str2, new PushConfiguration(), null, uPSRegisterCallBack);
    }

    static synchronized void removeAcceptTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        com.xiaomi.push.p.a(editorEdit);
    }

    static synchronized void removeAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("account_" + str).commit();
    }

    static synchronized void removeAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("alias_" + str).commit();
    }

    static synchronized void removeAllAccounts(Context context) {
        Iterator<String> it = getAllUserAccount(context).iterator();
        while (it.hasNext()) {
            removeAccount(context, it.next());
        }
    }

    static synchronized void removeAllAliases(Context context) {
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            removeAlias(context, it.next());
        }
    }

    static synchronized void removeAllTopics(Context context) {
        Iterator<String> it = getAllTopic(context).iterator();
        while (it.hasNext()) {
            removeTopic(context, it.next());
        }
    }

    static synchronized void removeTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("topic_" + str).commit();
    }

    public static void reportAppRunInBackground(Context context, boolean z) {
        if (a.m34a(context).m41b()) {
            dq dqVar = z ? dq.APP_SLEEP : dq.APP_WAKEUP;
            ee eeVar = new ee();
            eeVar.b(a.m34a(context).m35a());
            eeVar.c(dqVar.f321a);
            eeVar.d(context.getPackageName());
            eeVar.a(aw.a());
            eeVar.a(false);
            ag.a(context).a(eeVar, dk.Notification, false, (dt) null, false);
        }
    }

    static void reportIgnoreRegMessageClicked(Context context, String str, dt dtVar, String str2, String str3) {
        ee eeVar = new ee();
        if (TextUtils.isEmpty(str3)) {
            com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
            return;
        }
        eeVar.b(str3);
        eeVar.c("bar:click");
        eeVar.a(str);
        eeVar.a(false);
        ag.a(context).a(eeVar, dk.Notification, false, true, dtVar, true, str2, str3);
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        dt dtVar = new dt();
        dtVar.a(miPushMessage.getMessageId());
        dtVar.b(miPushMessage.getTopic());
        dtVar.d(miPushMessage.getDescription());
        dtVar.c(miPushMessage.getTitle());
        dtVar.c(miPushMessage.getNotifyId());
        dtVar.a(miPushMessage.getNotifyType());
        dtVar.b(miPushMessage.getPassThrough());
        dtVar.a(miPushMessage.getExtra());
        reportMessageClicked(context, miPushMessage.getMessageId(), dtVar, null);
    }

    @Deprecated
    public static void reportMessageClicked(Context context, String str) {
        reportMessageClicked(context, str, null, null);
    }

    static void reportMessageClicked(Context context, String str, dt dtVar, String str2) {
        ee eeVar = new ee();
        if (TextUtils.isEmpty(str2)) {
            if (!a.m34a(context).m41b()) {
                com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
                return;
            }
            str2 = a.m34a(context).m35a();
        }
        eeVar.b(str2);
        eeVar.c("bar:click");
        eeVar.a(str);
        eeVar.a(false);
        ag.a(context).a(eeVar, dk.Notification, false, dtVar);
    }

    public static void resumePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 23, 59, str);
    }

    private static void scheduleOcVersionCheckJob() {
        com.xiaomi.push.ab.a(sContext).a(new w(sContext), 86400, 5);
    }

    public static void setAcceptTime(Context context, int i, int i2, int i3, int i4, String str) {
        if (i < 0 || i >= 24 || i3 < 0 || i3 >= 24 || i2 < 0 || i2 >= 60 || i4 < 0 || i4 >= 60) {
            throw new IllegalArgumentException("the input parameter is not valid.");
        }
        long rawOffset = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / RNCWebViewManager.COMMAND_CLEAR_FORM_DATA) / 60;
        long j = ((((long) ((i * 60) + i2)) + rawOffset) + 1440) % 1440;
        long j2 = ((((long) ((i3 * 60) + i4)) + rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i), Integer.valueOf(i2)));
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i3), Integer.valueOf(i4)));
        if (!acceptTimeSet(context, (String) arrayList.get(0), (String) arrayList.get(1))) {
            setCommand(context, br.COMMAND_SET_ACCEPT_TIME.f213a, (ArrayList<String>) arrayList, str);
        } else if (1 == PushMessageHelper.getPushMode(context)) {
            PushMessageHandler.a(context, str, br.COMMAND_SET_ACCEPT_TIME.f213a, 0L, null, arrayList2);
        } else {
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(br.COMMAND_SET_ACCEPT_TIME.f213a, arrayList2, 0L, null, null));
        }
    }

    public static void setAlias(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, br.COMMAND_SET_ALIAS.f213a, str, str2);
    }

    protected static void setCommand(Context context, String str, String str2, String str3) {
        StringBuilder sb;
        String str4;
        br brVar;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (br.COMMAND_SET_ALIAS.f213a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - aliasSetTime(context, str2)) < 86400000) {
            if (1 != PushMessageHelper.getPushMode(context)) {
                brVar = br.COMMAND_SET_ALIAS;
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(brVar.f213a, arrayList, 0L, null, str3));
                return;
            }
            PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
            return;
        }
        if (br.COMMAND_UNSET_ALIAS.f213a.equalsIgnoreCase(str) && aliasSetTime(context, str2) < 0) {
            sb = new StringBuilder();
            str4 = "Don't cancel alias for ";
        } else {
            if (br.COMMAND_SET_ACCOUNT.f213a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - accountSetTime(context, str2)) < 3600000) {
                if (1 != PushMessageHelper.getPushMode(context)) {
                    brVar = br.COMMAND_SET_ACCOUNT;
                    PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(brVar.f213a, arrayList, 0L, null, str3));
                    return;
                }
                PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
                return;
            }
            if (!br.COMMAND_UNSET_ACCOUNT.f213a.equalsIgnoreCase(str) || accountSetTime(context, str2) >= 0) {
                setCommand(context, str, (ArrayList<String>) arrayList, str3);
                return;
            } else {
                sb = new StringBuilder();
                str4 = "Don't cancel account for ";
            }
        }
        sb.append(str4);
        sb.append(aq.a(arrayList.toString(), 3));
        sb.append(" is unseted");
        com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
    }

    protected static void setCommand(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(a.m34a(context).m35a())) {
            return;
        }
        dz dzVar = new dz();
        String strA = aw.a();
        dzVar.a(strA);
        dzVar.b(a.m34a(context).m35a());
        dzVar.c(str);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            dzVar.m331a(it.next());
        }
        dzVar.e(str2);
        dzVar.d(context.getPackageName());
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + str + ", " + strA);
        ag.a(context).a(dzVar, dk.Command, (dt) null);
    }

    public static void setLocalNotificationType(Context context, int i) {
        ag.a(context).b(i & (-1));
    }

    public static void setUserAccount(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, br.COMMAND_SET_ACCOUNT.f213a, str, str2);
    }

    private static boolean shouldPullNotification(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    private static boolean shouldSendRegRequest(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > 5000;
    }

    public static boolean shouldUseMIUIPush(Context context) {
        return ag.a(context).m62a();
    }

    public static void subscribe(Context context, String str, String str2) {
        if (TextUtils.isEmpty(a.m34a(context).m35a()) || TextUtils.isEmpty(str)) {
            return;
        }
        if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(context, str)) <= 86400000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str2, 0L, null, str);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(br.COMMAND_SUBSCRIBE_TOPIC.f213a, arrayList, 0L, null, null));
            return;
        }
        ej ejVar = new ej();
        String strA = aw.a();
        ejVar.a(strA);
        ejVar.b(a.m34a(context).m35a());
        ejVar.c(str);
        ejVar.d(context.getPackageName());
        ejVar.e(str2);
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + br.COMMAND_SUBSCRIBE_TOPIC + ", " + strA);
        ag.a(context).a(ejVar, dk.Subscription, (dt) null);
    }

    public static void syncAssembleCOSPushToken(Context context) {
        ag.a(context).a((String) null, am.UPLOAD_COS_TOKEN, c.ASSEMBLE_PUSH_COS);
    }

    public static void syncAssembleFCMPushToken(Context context) {
        ag.a(context).a((String) null, am.UPLOAD_FCM_TOKEN, c.ASSEMBLE_PUSH_FCM);
    }

    public static void syncAssembleFTOSPushToken(Context context) {
        ag.a(context).a((String) null, am.UPLOAD_FTOS_TOKEN, c.ASSEMBLE_PUSH_FTOS);
    }

    public static void syncAssemblePushToken(Context context) {
        ag.a(context).a((String) null, am.UPLOAD_HUAWEI_TOKEN, c.ASSEMBLE_PUSH_HUAWEI);
    }

    public static long topicSubscribedTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("topic_" + str, -1L);
    }

    public static void turnOffPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        disablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void turnOnPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        enablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void unRegisterToken(Context context, UPSUnRegisterCallBack uPSUnRegisterCallBack) {
        unregisterPush(context);
        if (uPSUnRegisterCallBack != null) {
            TokenResult tokenResult = new TokenResult();
            tokenResult.setToken(null);
            tokenResult.getToken();
            tokenResult.setResultCode(0L);
            tokenResult.getResultCode();
            uPSUnRegisterCallBack.onResult(tokenResult);
        }
    }

    public static void unregisterPush(Context context) {
        g.c(context);
        at.a(context).a();
        if (a.m34a(context).m41b()) {
            el elVar = new el();
            elVar.a(aw.a());
            elVar.b(a.m34a(context).m35a());
            elVar.c(a.m34a(context).m42c());
            elVar.e(a.m34a(context).b());
            elVar.d(context.getPackageName());
            ag.a(context).a(elVar);
            PushMessageHandler.a();
            PushMessageHandler.b();
            a.m34a(context).m40b();
            clearLocalNotificationType(context);
            clearNotification(context);
            clearExtras(context);
        }
    }

    public static void unsetAlias(Context context, String str, String str2) {
        setCommand(context, br.COMMAND_UNSET_ALIAS.f213a, str, str2);
    }

    public static void unsetUserAccount(Context context, String str, String str2) {
        setCommand(context, br.COMMAND_UNSET_ACCOUNT.f213a, str, str2);
    }

    public static void unsubscribe(Context context, String str, String str2) {
        if (a.m34a(context).m41b()) {
            if (topicSubscribedTime(context, str) < 0) {
                com.xiaomi.channel.commonutils.logger.b.m28a("Don't cancel subscribe for " + str + " is unsubscribed");
                return;
            }
            en enVar = new en();
            String strA = aw.a();
            enVar.a(strA);
            enVar.b(a.m34a(context).m35a());
            enVar.c(str);
            enVar.d(context.getPackageName());
            enVar.e(str2);
            com.xiaomi.channel.commonutils.logger.b.e("cmd:" + br.COMMAND_UNSUBSCRIBE_TOPIC + ", " + strA);
            ag.a(context).a(enVar, dk.UnSubscription, (dt) null);
        }
    }
}
