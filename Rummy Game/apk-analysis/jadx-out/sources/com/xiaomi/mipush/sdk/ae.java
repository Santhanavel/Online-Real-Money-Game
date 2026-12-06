package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.push.aq;
import com.xiaomi.push.br;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.ds;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.dw;
import com.xiaomi.push.dx;
import com.xiaomi.push.ea;
import com.xiaomi.push.eb;
import com.xiaomi.push.ec;
import com.xiaomi.push.ed;
import com.xiaomi.push.ee;
import com.xiaomi.push.eg;
import com.xiaomi.push.ei;
import com.xiaomi.push.ek;
import com.xiaomi.push.em;
import com.xiaomi.push.eo;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.eu;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.bd;
import com.xiaomi.push.service.bj;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private static ae a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f52a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Queue<String> f53a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f54a;

    private ae(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f54a = applicationContext;
        if (applicationContext == null) {
            this.f54a = context;
        }
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return com.xiaomi.push.service.ag.b(context, str, map, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    private PushMessageHandler.a a(eb ebVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        MiPushMessage miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        miPushMessage = null;
        ArrayList arrayList3 = null;
        miPushMessage = null;
        try {
            eq eqVarA = aa.a(this.f54a, ebVar);
            if (eqVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + ebVar.f439a);
                n.c(this.f54a, ebVar, z);
                return null;
            }
            dk dkVarA = ebVar.a();
            com.xiaomi.channel.commonutils.logger.b.m28a("processing a message, action=" + dkVarA);
            switch (af.a[dkVarA.ordinal()]) {
                case 1:
                    if (!ebVar.m350b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    }
                    if (a.m34a(this.f54a).m45e() && !z) {
                        com.xiaomi.channel.commonutils.logger.b.m28a("receive a message in pause state. drop it");
                        return null;
                    }
                    ei eiVar = (ei) eqVarA;
                    ds dsVarA = eiVar.a();
                    if (dsVarA == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
                        n.d(this.f54a, ebVar, z);
                        return null;
                    }
                    int intExtra = intent.getIntExtra("notification_click_button", 0);
                    if (z) {
                        if (com.xiaomi.push.service.ag.m486a(ebVar)) {
                            MiPushClient.reportIgnoreRegMessageClicked(this.f54a, dsVarA.m301a(), ebVar.m342a(), ebVar.f446b, dsVarA.b());
                        } else {
                            dt dtVar = ebVar.m342a() != null ? new dt(ebVar.m342a()) : new dt();
                            if (dtVar.m310a() == null) {
                                dtVar.a(new HashMap());
                            }
                            dtVar.m310a().put("notification_click_button", String.valueOf(intExtra));
                            MiPushClient.reportMessageClicked(this.f54a, dsVarA.m301a(), dtVar, dsVarA.b());
                        }
                    }
                    if (!z) {
                        if (!TextUtils.isEmpty(eiVar.d()) && MiPushClient.aliasSetTime(this.f54a, eiVar.d()) < 0) {
                            MiPushClient.addAlias(this.f54a, eiVar.d());
                        } else if (!TextUtils.isEmpty(eiVar.c()) && MiPushClient.topicSubscribedTime(this.f54a, eiVar.c()) < 0) {
                            MiPushClient.addTopic(this.f54a, eiVar.c());
                        }
                    }
                    dt dtVar2 = ebVar.f440a;
                    String strM301a = (dtVar2 == null || dtVar2.m310a() == null) ? null : ebVar.f440a.f356a.get("jobkey");
                    String str2 = strM301a;
                    if (TextUtils.isEmpty(strM301a)) {
                        strM301a = dsVarA.m301a();
                    }
                    if (z || !m50a(this.f54a, strM301a)) {
                        MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(eiVar, ebVar.m342a(), z);
                        if (miPushMessageGenerateMessage.getPassThrough() == 0 && !z && com.xiaomi.push.service.ag.m487a(miPushMessageGenerateMessage.getExtra())) {
                            com.xiaomi.push.service.ag.m483a(this.f54a, ebVar, bArr);
                            return null;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m28a("receive a message, msgid=" + dsVarA.m301a() + ", jobkey=" + strM301a + ", btn=" + intExtra);
                        String strA = com.xiaomi.push.service.ag.a(miPushMessageGenerateMessage.getExtra(), intExtra);
                        if (z && miPushMessageGenerateMessage.getExtra() != null && !TextUtils.isEmpty(strA)) {
                            Map<String, String> extra = miPushMessageGenerateMessage.getExtra();
                            if (intExtra != 0 && ebVar.m342a() != null) {
                                ag.a(this.f54a).a(ebVar.m342a().c(), intExtra);
                            }
                            if (com.xiaomi.push.service.ag.m486a(ebVar)) {
                                Intent intentA = a(this.f54a, ebVar.f446b, extra, intExtra);
                                intentA.putExtra("eventMessageType", i);
                                intentA.putExtra("messageId", str);
                                intentA.putExtra("jobkey", str2);
                                if (intentA == null) {
                                    com.xiaomi.channel.commonutils.logger.b.m28a("Getting Intent fail from ignore reg message. ");
                                    return null;
                                }
                                String strC = dsVarA.c();
                                if (!TextUtils.isEmpty(strC)) {
                                    intentA.putExtra(PaymentConstants.PAYLOAD, strC);
                                }
                                this.f54a.startActivity(intentA);
                                n.a(this.f54a, ebVar);
                            } else {
                                Context context = this.f54a;
                                Intent intentA2 = a(context, context.getPackageName(), extra, intExtra);
                                if (intentA2 != null) {
                                    if (!strA.equals(bd.c)) {
                                        intentA2.putExtra(PushMessageHelper.KEY_MESSAGE, miPushMessageGenerateMessage);
                                        intentA2.putExtra("eventMessageType", i);
                                        intentA2.putExtra("messageId", str);
                                        intentA2.putExtra("jobkey", str2);
                                    }
                                    this.f54a.startActivity(intentA2);
                                    n.a(this.f54a, ebVar);
                                    com.xiaomi.channel.commonutils.logger.b.m28a("start activity succ");
                                    strA.equals(bd.c);
                                }
                            }
                            return null;
                        }
                        miPushMessage = miPushMessageGenerateMessage;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m28a("drop a duplicate message, key=" + strM301a);
                    }
                    if (ebVar.m342a() == null && !z) {
                        a(eiVar, ebVar);
                    }
                    return miPushMessage;
                case 2:
                    eg egVar = (eg) eqVarA;
                    String str3 = a.m34a(this.f54a).f45a;
                    if (TextUtils.isEmpty(str3) || !TextUtils.equals(str3, egVar.m371a())) {
                        com.xiaomi.channel.commonutils.logger.b.m28a("bad Registration result:");
                        return null;
                    }
                    a.m34a(this.f54a).f45a = null;
                    if (egVar.f502a == 0) {
                        a.m34a(this.f54a).b(egVar.f512e, egVar.f513f, egVar.f519l);
                        FCMPushHelper.persistIfXmsfSupDecrypt(this.f54a);
                    }
                    if (!TextUtils.isEmpty(egVar.f512e)) {
                        arrayList3 = new ArrayList();
                        arrayList3.add(egVar.f512e);
                    }
                    MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(br.COMMAND_REGISTER.f213a, arrayList3, egVar.f502a, egVar.f511d, null);
                    ag.a(this.f54a).m67d();
                    return miPushCommandMessageGenerateCommandMessage;
                case 3:
                    if (!ebVar.m350b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(UnRegistration).");
                        return null;
                    }
                    if (((em) eqVarA).f578a == 0) {
                        a.m34a(this.f54a).m36a();
                        MiPushClient.clearExtras(this.f54a);
                    }
                    PushMessageHandler.a();
                    return miPushMessage;
                case 4:
                    ek ekVar = (ek) eqVarA;
                    if (ekVar.f553a == 0) {
                        MiPushClient.addTopic(this.f54a, ekVar.b());
                    }
                    if (!TextUtils.isEmpty(ekVar.b())) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(ekVar.b());
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + br.COMMAND_SUBSCRIBE_TOPIC + ", " + ekVar.a());
                    return PushMessageHelper.generateCommandMessage(br.COMMAND_SUBSCRIBE_TOPIC.f213a, arrayList2, ekVar.f553a, ekVar.f559d, ekVar.c());
                case 5:
                    eo eoVar = (eo) eqVarA;
                    if (eoVar.f598a == 0) {
                        MiPushClient.removeTopic(this.f54a, eoVar.b());
                    }
                    if (!TextUtils.isEmpty(eoVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(eoVar.b());
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + br.COMMAND_UNSUBSCRIBE_TOPIC + ", " + eoVar.a());
                    return PushMessageHelper.generateCommandMessage(br.COMMAND_UNSUBSCRIBE_TOPIC.f213a, arrayList, eoVar.f598a, eoVar.f604d, eoVar.c());
                case 6:
                    ea eaVar = (ea) eqVarA;
                    String strB = eaVar.b();
                    List<String> listM336a = eaVar.m336a();
                    if (eaVar.f427a == 0) {
                        if (TextUtils.equals(strB, br.COMMAND_SET_ACCEPT_TIME.f213a) && listM336a != null && listM336a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f54a, listM336a.get(0), listM336a.get(1));
                            if ("00:00".equals(listM336a.get(0)) && "00:00".equals(listM336a.get(1))) {
                                a.m34a(this.f54a).a(true);
                            } else {
                                a.m34a(this.f54a).a(false);
                            }
                            listM336a = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), listM336a);
                        } else if (TextUtils.equals(strB, br.COMMAND_SET_ALIAS.f213a) && listM336a != null && listM336a.size() > 0) {
                            MiPushClient.addAlias(this.f54a, listM336a.get(0));
                        } else if (TextUtils.equals(strB, br.COMMAND_UNSET_ALIAS.f213a) && listM336a != null && listM336a.size() > 0) {
                            MiPushClient.removeAlias(this.f54a, listM336a.get(0));
                        } else if (TextUtils.equals(strB, br.COMMAND_SET_ACCOUNT.f213a) && listM336a != null && listM336a.size() > 0) {
                            MiPushClient.addAccount(this.f54a, listM336a.get(0));
                        } else if (TextUtils.equals(strB, br.COMMAND_UNSET_ACCOUNT.f213a) && listM336a != null && listM336a.size() > 0) {
                            MiPushClient.removeAccount(this.f54a, listM336a.get(0));
                        } else if (TextUtils.equals(strB, br.COMMAND_CHK_VDEVID.f213a)) {
                            return null;
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + strB + ", " + eaVar.a());
                    return PushMessageHelper.generateCommandMessage(strB, listM336a, eaVar.f427a, eaVar.f435d, eaVar.c());
                case 7:
                    if (eqVarA instanceof dx) {
                        dx dxVar = (dx) eqVarA;
                        String strA2 = dxVar.a();
                        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + dxVar.b() + ", code:" + dxVar.f399a + ", " + strA2);
                        if (dq.DisablePushMessage.f321a.equalsIgnoreCase(dxVar.f406d)) {
                            if (dxVar.f399a == 0) {
                                synchronized (x.class) {
                                    if (x.a(this.f54a).m83a(strA2)) {
                                        x.a(this.f54a).c(strA2);
                                        if ("syncing".equals(x.a(this.f54a).a(am.DISABLE_PUSH))) {
                                            x.a(this.f54a).a(am.DISABLE_PUSH, "synced");
                                            MiPushClient.clearNotification(this.f54a);
                                            MiPushClient.clearLocalNotificationType(this.f54a);
                                            PushMessageHandler.a();
                                            ag.a(this.f54a).m64b();
                                        }
                                    }
                                }
                            } else if ("syncing".equals(x.a(this.f54a).a(am.DISABLE_PUSH))) {
                                synchronized (x.class) {
                                    if (x.a(this.f54a).m83a(strA2)) {
                                        if (x.a(this.f54a).a(strA2) < 10) {
                                            x.a(this.f54a).b(strA2);
                                            ag.a(this.f54a).a(true, strA2);
                                        } else {
                                            x.a(this.f54a).c(strA2);
                                        }
                                    }
                                }
                            } else {
                                x.a(this.f54a).c(strA2);
                            }
                        } else if (dq.EnablePushMessage.f321a.equalsIgnoreCase(dxVar.f406d)) {
                            if (dxVar.f399a == 0) {
                                synchronized (x.class) {
                                    if (x.a(this.f54a).m83a(strA2)) {
                                        x.a(this.f54a).c(strA2);
                                        if ("syncing".equals(x.a(this.f54a).a(am.ENABLE_PUSH))) {
                                            x.a(this.f54a).a(am.ENABLE_PUSH, "synced");
                                        }
                                    }
                                }
                            } else if ("syncing".equals(x.a(this.f54a).a(am.ENABLE_PUSH))) {
                                synchronized (x.class) {
                                    if (x.a(this.f54a).m83a(strA2)) {
                                        if (x.a(this.f54a).a(strA2) < 10) {
                                            x.a(this.f54a).b(strA2);
                                            ag.a(this.f54a).a(false, strA2);
                                        } else {
                                            x.a(this.f54a).c(strA2);
                                        }
                                    }
                                }
                            } else {
                                x.a(this.f54a).c(strA2);
                            }
                        } else if (dq.ThirdPartyRegUpdate.f321a.equalsIgnoreCase(dxVar.f406d)) {
                            a(dxVar);
                        }
                        break;
                    } else if (eqVarA instanceof ee) {
                        ee eeVar = (ee) eqVarA;
                        if ("registration id expired".equalsIgnoreCase(eeVar.f463d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f54a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f54a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f54a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f54a);
                            com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + eeVar.f463d + ", " + eeVar.m357a());
                            MiPushClient.reInitialize(this.f54a, du.RegIdExpired);
                            for (String str4 : allAlias) {
                                MiPushClient.removeAlias(this.f54a, str4);
                                MiPushClient.setAlias(this.f54a, str4, null);
                            }
                            for (String str5 : allTopic) {
                                MiPushClient.removeTopic(this.f54a, str5);
                                MiPushClient.subscribe(this.f54a, str5, null);
                            }
                            for (String str6 : allUserAccount) {
                                MiPushClient.removeAccount(this.f54a, str6);
                                MiPushClient.setUserAccount(this.f54a, str6, null);
                            }
                            String[] strArrSplit = acceptTime.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit.length == 2) {
                                MiPushClient.removeAcceptTime(this.f54a);
                                MiPushClient.addAcceptTime(this.f54a, strArrSplit[0], strArrSplit[1]);
                            }
                        } else if (!dq.ClientInfoUpdateOk.f321a.equalsIgnoreCase(eeVar.f463d)) {
                            try {
                                if (dq.NormalClientConfigUpdate.f321a.equalsIgnoreCase(eeVar.f463d)) {
                                    ed edVar = new ed();
                                    ep.a(edVar, eeVar.m363a());
                                    au.a(at.a(this.f54a), edVar);
                                } else if (dq.CustomClientConfigUpdate.f321a.equalsIgnoreCase(eeVar.f463d)) {
                                    ec ecVar = new ec();
                                    ep.a(ecVar, eeVar.m363a());
                                    au.a(at.a(this.f54a), ecVar);
                                } else if (dq.SyncInfoResult.f321a.equalsIgnoreCase(eeVar.f463d)) {
                                    an.a(this.f54a, eeVar);
                                } else if (dq.CancelPushMessage.f321a.equals(eeVar.f463d)) {
                                    com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + eeVar.f463d + ", " + eeVar.m357a());
                                    if (eeVar.m358a() != null) {
                                        int i2 = -2;
                                        if (eeVar.m358a().containsKey(bd.N)) {
                                            String str7 = eeVar.m358a().get(bd.N);
                                            if (!TextUtils.isEmpty(str7)) {
                                                try {
                                                    i2 = Integer.parseInt(str7);
                                                } catch (NumberFormatException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i2 >= -1) {
                                            MiPushClient.clearNotification(this.f54a, i2);
                                        } else {
                                            MiPushClient.clearNotification(this.f54a, eeVar.m358a().containsKey(bd.L) ? eeVar.m358a().get(bd.L) : "", eeVar.m358a().containsKey(bd.M) ? eeVar.m358a().get(bd.M) : "");
                                        }
                                    }
                                    a(eeVar);
                                    break;
                                } else {
                                    try {
                                        if (dq.HybridRegisterResult.f321a.equals(eeVar.f463d)) {
                                            eg egVar2 = new eg();
                                            ep.a(egVar2, eeVar.m363a());
                                            MiPushClient4Hybrid.onReceiveRegisterResult(this.f54a, egVar2);
                                        } else if (dq.HybridUnregisterResult.f321a.equals(eeVar.f463d)) {
                                            em emVar = new em();
                                            ep.a(emVar, eeVar.m363a());
                                            MiPushClient4Hybrid.onReceiveUnregisterResult(this.f54a, emVar);
                                        } else if (com.xiaomi.push.service.i.a(eeVar)) {
                                            com.xiaomi.channel.commonutils.logger.b.b("receive notification handle by cpra");
                                        }
                                    } catch (eu e3) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e3);
                                    }
                                }
                                break;
                            } catch (eu unused) {
                            }
                        } else if (eeVar.m358a() != null && eeVar.m358a().containsKey(Constants.EXTRA_KEY_APP_VERSION)) {
                            a.m34a(this.f54a).m37a(eeVar.m358a().get(Constants.EXTRA_KEY_APP_VERSION));
                        }
                    }
                    return miPushMessage;
                default:
                    return miPushMessage;
            }
        } catch (o e4) {
            com.xiaomi.channel.commonutils.logger.b.a(e4);
            a(ebVar);
            n.c(this.f54a, ebVar, z);
            return null;
        } catch (eu e5) {
            com.xiaomi.channel.commonutils.logger.b.a(e5);
            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
            n.c(this.f54a, ebVar, z);
            return null;
        }
    }

    private PushMessageHandler.a a(eb ebVar, byte[] bArr) {
        String str;
        String str2 = null;
        try {
            eq eqVarA = aa.a(this.f54a, ebVar);
            if (eqVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + ebVar.f439a);
                return null;
            }
            dk dkVarA = ebVar.a();
            com.xiaomi.channel.commonutils.logger.b.m28a("message arrived: processing an arrived message, action=" + dkVarA);
            if (af.a[dkVarA.ordinal()] != 1) {
                return null;
            }
            if (ebVar.m350b()) {
                ei eiVar = (ei) eqVarA;
                ds dsVarA = eiVar.a();
                if (dsVarA != null) {
                    dt dtVar = ebVar.f440a;
                    if (dtVar != null && dtVar.m310a() != null) {
                        str2 = ebVar.f440a.f356a.get("jobkey");
                    }
                    MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(eiVar, ebVar.m342a(), false);
                    miPushMessageGenerateMessage.setArrivedMessage(true);
                    com.xiaomi.channel.commonutils.logger.b.m28a("message arrived: receive a message, msgid=" + dsVarA.m301a() + ", jobkey=" + str2);
                    return miPushMessageGenerateMessage;
                }
                str = "message arrived: receive an empty message without push content, drop it";
            } else {
                str = "message arrived: receiving an un-encrypt message(SendMessage).";
            }
        } catch (o e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (eu e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
        return null;
    }

    public static ae a(Context context) {
        if (a == null) {
            a = new ae(context);
        }
        return a;
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f54a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f54a, du.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, jCurrentTimeMillis).commit();
        }
    }

    public static void a(Context context, String str) {
        synchronized (f52a) {
            f53a.remove(str);
            a.m34a(context);
            SharedPreferences sharedPreferencesA = a.a(context);
            String strA = aq.a(f53a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.p.a(editorEdit);
        }
    }

    private void a(dx dxVar) {
        long j;
        c cVar;
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + dxVar.toString());
        String strA = dxVar.a();
        Map<String, String> mapM324a = dxVar.m324a();
        if (mapM324a != null) {
            String str = mapM324a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + y.FCM.name())) {
                com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : receive fcm token sync ack");
                g.b(this.f54a, c.ASSEMBLE_PUSH_FCM, str);
                j = dxVar.f399a;
                cVar = c.ASSEMBLE_PUSH_FCM;
            } else {
                if (str.contains("brand:" + y.HUAWEI.name())) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : receive hw token sync ack");
                    g.b(this.f54a, c.ASSEMBLE_PUSH_HUAWEI, str);
                    j = dxVar.f399a;
                    cVar = c.ASSEMBLE_PUSH_HUAWEI;
                } else {
                    if (str.contains("brand:" + y.OPPO.name())) {
                        com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : receive COS token sync ack");
                        g.b(this.f54a, c.ASSEMBLE_PUSH_COS, str);
                        j = dxVar.f399a;
                        cVar = c.ASSEMBLE_PUSH_COS;
                    } else {
                        if (!str.contains("brand:" + y.VIVO.name())) {
                            return;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m28a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                        g.b(this.f54a, c.ASSEMBLE_PUSH_FTOS, str);
                        j = dxVar.f399a;
                        cVar = c.ASSEMBLE_PUSH_FTOS;
                    }
                }
            }
            a(strA, j, cVar);
        }
    }

    private void a(eb ebVar) {
        com.xiaomi.channel.commonutils.logger.b.m28a("receive a message but decrypt failed. report now.");
        ee eeVar = new ee(ebVar.m342a().f354a, false);
        eeVar.c(dq.DecryptMessageFail.f321a);
        eeVar.b(ebVar.m343a());
        eeVar.d(ebVar.f446b);
        HashMap map = new HashMap();
        eeVar.f458a = map;
        map.put("regid", MiPushClient.getRegId(this.f54a));
        ag.a(this.f54a).a(eeVar, dk.Notification, false, (dt) null);
    }

    private void a(ee eeVar) {
        dx dxVar = new dx();
        dxVar.c(dq.CancelPushMessageACK.f321a);
        dxVar.a(eeVar.m357a());
        dxVar.a(eeVar.a());
        dxVar.b(eeVar.b());
        dxVar.e(eeVar.c());
        dxVar.a(0L);
        dxVar.d("success clear push message.");
        ag.a(this.f54a).a(dxVar, dk.Notification, false, true, null, false, this.f54a.getPackageName(), a.m34a(this.f54a).m35a(), false);
    }

    private void a(ei eiVar, eb ebVar) {
        dt dtVarM342a = ebVar.m342a();
        if (dtVarM342a != null) {
            dtVarM342a = bj.a(dtVarM342a.m308a());
        }
        dw dwVar = new dw();
        dwVar.b(eiVar.b());
        dwVar.a(eiVar.m379a());
        dwVar.a(eiVar.a().a());
        if (!TextUtils.isEmpty(eiVar.c())) {
            dwVar.c(eiVar.c());
        }
        if (!TextUtils.isEmpty(eiVar.d())) {
            dwVar.d(eiVar.d());
        }
        dwVar.a(ep.a(this.f54a, ebVar));
        ag.a(this.f54a).a(dwVar, dk.AckMessage, dtVarM342a);
    }

    private void a(String str, long j, c cVar) {
        am amVarA = j.a(cVar);
        if (amVarA == null) {
            return;
        }
        if (j == 0) {
            synchronized (x.class) {
                if (x.a(this.f54a).m83a(str)) {
                    x.a(this.f54a).c(str);
                    if ("syncing".equals(x.a(this.f54a).a(amVarA))) {
                        x.a(this.f54a).a(amVarA, "synced");
                    }
                }
            }
            return;
        }
        if (!"syncing".equals(x.a(this.f54a).a(amVarA))) {
            x.a(this.f54a).c(str);
            return;
        }
        synchronized (x.class) {
            if (x.a(this.f54a).m83a(str)) {
                if (x.a(this.f54a).a(str) < 10) {
                    x.a(this.f54a).b(str);
                    ag.a(this.f54a).a(str, amVarA, cVar);
                } else {
                    x.a(this.f54a).c(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m50a(Context context, String str) {
        synchronized (f52a) {
            a.m34a(context);
            SharedPreferences sharedPreferencesA = a.a(context);
            if (f53a == null) {
                String[] strArrSplit = sharedPreferencesA.getString("pref_msg_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                f53a = new LinkedList();
                for (String str2 : strArrSplit) {
                    f53a.add(str2);
                }
            }
            if (f53a.contains(str)) {
                return true;
            }
            f53a.add(str);
            if (f53a.size() > 25) {
                f53a.poll();
            }
            String strA = aq.a(f53a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.p.a(editorEdit);
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m51a(eb ebVar) {
        Map<String, String> mapM310a = ebVar.m342a() == null ? null : ebVar.m342a().m310a();
        if (mapM310a == null) {
            return false;
        }
        String str = mapM310a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }

    private void b(eb ebVar) {
        dt dtVarM342a = ebVar.m342a();
        if (dtVarM342a != null) {
            dtVarM342a = bj.a(dtVarM342a.m308a());
        }
        dw dwVar = new dw();
        dwVar.b(ebVar.m343a());
        dwVar.a(dtVarM342a.m309a());
        dwVar.a(dtVarM342a.m307a());
        if (!TextUtils.isEmpty(dtVarM342a.m314b())) {
            dwVar.c(dtVarM342a.m314b());
        }
        dwVar.a(ep.a(this.f54a, ebVar));
        ag.a(this.f54a).a(dwVar, dk.AckMessage, false, dtVarM342a);
    }

    public PushMessageHandler.a a(Intent intent) {
        String str;
        String str2;
        String str3;
        String action = intent.getAction();
        com.xiaomi.channel.commonutils.logger.b.m28a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if (!"com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                eb ebVar = new eb();
                try {
                    byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra != null) {
                        ep.a(ebVar, byteArrayExtra);
                    }
                } catch (eu unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(ebVar.a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra2 == null) {
                    str2 = "message arrived: receiving an empty message, drop";
                    com.xiaomi.channel.commonutils.logger.b.d(str2);
                    return null;
                }
                eb ebVar2 = new eb();
                try {
                    ep.a(ebVar2, byteArrayExtra2);
                    a aVarM34a = a.m34a(this.f54a);
                    if (com.xiaomi.push.service.ag.m486a(ebVar2)) {
                        str = "message arrived: receive ignore reg message, ignore!";
                    } else if (!aVarM34a.m43c()) {
                        str = "message arrived: receive message without registration. need unregister or re-register!";
                    } else {
                        if (!aVarM34a.m43c() || !aVarM34a.m46f()) {
                            return a(ebVar2, byteArrayExtra2);
                        }
                        str = "message arrived: app info is invalidated";
                    }
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("fail to deal with arrived message. " + e2);
                }
            }
            return null;
        }
        byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
        if (byteArrayExtra3 == null) {
            str2 = "receiving an empty message, drop";
            com.xiaomi.channel.commonutils.logger.b.d(str2);
            return null;
        }
        eb ebVar3 = new eb();
        try {
            ep.a(ebVar3, byteArrayExtra3);
            a aVarM34a2 = a.m34a(this.f54a);
            dt dtVarM342a = ebVar3.m342a();
            if (ebVar3.a() == dk.SendMessage && dtVarM342a != null && !aVarM34a2.m45e() && !booleanExtra) {
                dtVarM342a.a("mrt", stringExtra);
                dtVarM342a.a("mat", Long.toString(System.currentTimeMillis()));
                if (m51a(ebVar3)) {
                    com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                    dtVarM342a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(dtVarM342a.m307a()));
                    dtVarM342a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) ep.a(this.f54a, ebVar3)));
                } else {
                    b(ebVar3);
                }
            }
            if (ebVar3.a() == dk.SendMessage && !ebVar3.m350b()) {
                if (com.xiaomi.push.service.ag.m486a(ebVar3)) {
                    Object[] objArr = new Object[2];
                    objArr[0] = ebVar3.b();
                    objArr[1] = dtVarM342a != null ? dtVarM342a.m309a() : "";
                    str3 = String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr);
                } else {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = ebVar3.b();
                    objArr2[1] = dtVarM342a != null ? dtVarM342a.m309a() : "";
                    str3 = String.format("drop an un-encrypted messages. %1$s, %2$s", objArr2);
                }
                com.xiaomi.channel.commonutils.logger.b.m28a(str3);
                n.a(this.f54a, ebVar3, booleanExtra);
                return null;
            }
            if (ebVar3.a() == dk.SendMessage && ebVar3.m350b() && com.xiaomi.push.service.ag.m486a(ebVar3) && (!booleanExtra || dtVarM342a == null || dtVarM342a.m310a() == null || !dtVarM342a.m310a().containsKey("notify_effect"))) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = ebVar3.b();
                objArr3[1] = dtVarM342a != null ? dtVarM342a.m309a() : "";
                com.xiaomi.channel.commonutils.logger.b.m28a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr3));
                n.b(this.f54a, ebVar3, booleanExtra);
                return null;
            }
            if (aVarM34a2.m43c() || ebVar3.f439a == dk.Registration) {
                if (!aVarM34a2.m43c() || !aVarM34a2.m46f()) {
                    return a(ebVar3, booleanExtra, byteArrayExtra3, stringExtra2, intExtra, intent);
                }
                if (ebVar3.f439a != dk.UnRegistration) {
                    n.e(this.f54a, ebVar3, booleanExtra);
                    MiPushClient.unregisterPush(this.f54a);
                } else if (ebVar3.m350b()) {
                    aVarM34a2.m36a();
                    MiPushClient.clearExtras(this.f54a);
                    PushMessageHandler.a();
                } else {
                    com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt unregistration message");
                }
            } else {
                if (com.xiaomi.push.service.ag.m486a(ebVar3)) {
                    return a(ebVar3, booleanExtra, byteArrayExtra3, stringExtra2, intExtra, intent);
                }
                n.e(this.f54a, ebVar3, booleanExtra);
                boolean zM44d = aVarM34a2.m44d();
                com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!registered?" + zM44d);
                if (zM44d) {
                    a();
                }
            }
            return null;
        } catch (eu | Exception e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
        }
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / RNCWebViewManager.COMMAND_CLEAR_FORM_DATA) / 60;
        long j = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long j2 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        return arrayList;
    }
}
