package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.xiaomi.push.dt;
import com.xiaomi.push.ei;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PushMessageHelper {
    public static final String ERROR_MESSAGE = "error_message";
    public static final String ERROR_TYPE = "error_type";
    public static final String ERROR_TYPE_NEED_PERMISSION = "error_lack_of_permission";
    public static final String KEY_COMMAND = "key_command";
    public static final String KEY_MESSAGE = "key_message";
    public static final int MESSAGE_COMMAND = 3;
    public static final int MESSAGE_ERROR = 5;
    public static final int MESSAGE_QUIT = 4;
    public static final int MESSAGE_RAW = 1;
    public static final int MESSAGE_SENDMESSAGE = 2;
    public static final String MESSAGE_TYPE = "message_type";
    public static final int PUSH_MODE_BROADCAST = 2;
    public static final int PUSH_MODE_CALLBACK = 1;
    private static int pushMode;

    public static MiPushCommandMessage generateCommandMessage(String str, List<String> list, long j, String str2, String str3) {
        MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
        miPushCommandMessage.setCommand(str);
        miPushCommandMessage.setCommandArguments(list);
        miPushCommandMessage.setResultCode(j);
        miPushCommandMessage.setReason(str2);
        miPushCommandMessage.setCategory(str3);
        return miPushCommandMessage;
    }

    public static MiPushMessage generateMessage(ei eiVar, dt dtVar, boolean z) {
        MiPushMessage miPushMessage = new MiPushMessage();
        miPushMessage.setMessageId(eiVar.m379a());
        if (!TextUtils.isEmpty(eiVar.d())) {
            miPushMessage.setMessageType(1);
            miPushMessage.setAlias(eiVar.d());
        } else if (!TextUtils.isEmpty(eiVar.c())) {
            miPushMessage.setMessageType(2);
            miPushMessage.setTopic(eiVar.c());
        } else if (TextUtils.isEmpty(eiVar.f())) {
            miPushMessage.setMessageType(0);
        } else {
            miPushMessage.setMessageType(3);
            miPushMessage.setUserAccount(eiVar.f());
        }
        miPushMessage.setCategory(eiVar.e());
        if (eiVar.a() != null) {
            miPushMessage.setContent(eiVar.a().c());
        }
        if (dtVar != null) {
            if (TextUtils.isEmpty(miPushMessage.getMessageId())) {
                miPushMessage.setMessageId(dtVar.m309a());
            }
            if (TextUtils.isEmpty(miPushMessage.getTopic())) {
                miPushMessage.setTopic(dtVar.m314b());
            }
            miPushMessage.setDescription(dtVar.d());
            miPushMessage.setTitle(dtVar.m317c());
            miPushMessage.setNotifyType(dtVar.a());
            miPushMessage.setNotifyId(dtVar.c());
            miPushMessage.setPassThrough(dtVar.b());
            miPushMessage.setExtra(dtVar.m310a());
        }
        miPushMessage.setNotified(z);
        return miPushMessage;
    }

    public static dt generateMessage(MiPushMessage miPushMessage) {
        dt dtVar = new dt();
        dtVar.a(miPushMessage.getMessageId());
        dtVar.b(miPushMessage.getTopic());
        dtVar.d(miPushMessage.getDescription());
        dtVar.c(miPushMessage.getTitle());
        dtVar.c(miPushMessage.getNotifyId());
        dtVar.a(miPushMessage.getNotifyType());
        dtVar.b(miPushMessage.getPassThrough());
        dtVar.a(miPushMessage.getExtra());
        return dtVar;
    }

    public static int getPushMode(Context context) {
        if (pushMode == 0) {
            setPushMode(isUseCallbackPushMode(context) ? 1 : 2);
        }
        return pushMode;
    }

    private static boolean isIntentAvailable(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            return (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean isUseCallbackPushMode(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setClassName(context.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return isIntentAvailable(context, intent);
    }

    public static void sendCommandMessageBroadcast(Context context, MiPushCommandMessage miPushCommandMessage) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(MESSAGE_TYPE, 3);
        intent.putExtra(KEY_COMMAND, miPushCommandMessage);
        new PushServiceReceiver().onReceive(context, intent);
    }

    public static void sendQuitMessageBroadcast(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(MESSAGE_TYPE, 4);
        new PushServiceReceiver().onReceive(context, intent);
    }

    private static void setPushMode(int i) {
        pushMode = i;
    }
}
