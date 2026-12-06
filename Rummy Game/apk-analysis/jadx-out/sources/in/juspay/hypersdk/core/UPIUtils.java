package in.juspay.hypersdk.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.mystique.DynamicUI;
import io.sentry.protocol.OperatingSystem;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UPIUtils {
    boolean isBindStarted;
    int smsSendingTryCount;

    public class SendSmsThread extends Thread {
        String callback;
        Integer counter = 0;
        Integer length;
        String mobileNumber;
        private BroadcastReceiver sentSmsListener;
        String simSlot;
        String token;
        Integer tries;

        public SendSmsThread(String str, String str2, String str3, String str4, Integer num, Integer num2) {
            this.simSlot = str;
            this.mobileNumber = str2;
            this.token = str3;
            this.callback = str4;
            this.tries = num;
            this.length = num2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int i = Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
            final PendingIntent broadcast = PendingIntent.getBroadcast(UPIUtils.this.getActivity(), 0, new Intent("SMS_SENT" + this.mobileNumber), i);
            this.sentSmsListener = new BroadcastReceiver() { // from class: in.juspay.hypersdk.core.UPIUtils.SendSmsThread.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    int resultCode = getResultCode();
                    int i2 = (intent == null || intent.getExtras() == null) ? 0 : intent.getExtras().getInt("errorCode");
                    if (resultCode == -1) {
                        SendSmsThread sendSmsThread = SendSmsThread.this;
                        UPIUtils uPIUtils = UPIUtils.this;
                        if (!uPIUtils.isBindStarted) {
                            uPIUtils.isBindStarted = true;
                            sendSmsThread.sendCallback(Integer.valueOf(resultCode), Integer.valueOf(i2));
                            return;
                        }
                    }
                    if (resultCode != -1 && SendSmsThread.this.counter.intValue() < SendSmsThread.this.tries.intValue()) {
                        SendSmsThread.this.sendSMS(broadcast);
                        return;
                    }
                    SendSmsThread sendSmsThread2 = SendSmsThread.this;
                    UPIUtils uPIUtils2 = UPIUtils.this;
                    if (!uPIUtils2.isBindStarted && uPIUtils2.smsSendingTryCount == sendSmsThread2.length.intValue()) {
                        SendSmsThread.this.sendCallback(Integer.valueOf(resultCode), Integer.valueOf(i2));
                        return;
                    }
                    synchronized (this) {
                        UPIUtils.this.smsSendingTryCount++;
                    }
                    UPIUtils.this.getActivity().unregisterReceiver(SendSmsThread.this.sentSmsListener);
                }
            };
            UPIUtils.this.getActivity().registerReceiver(this.sentSmsListener, new IntentFilter("SMS_SENT" + this.mobileNumber));
            sendSMS(broadcast);
        }

        public void sendCallback(Integer num, Integer num2) {
            DynamicUI dynamicUI;
            StringBuilder sb;
            String str;
            String str2;
            String string;
            if (num.intValue() != -1) {
                if (num.intValue() == 1) {
                    dynamicUI = UPIUtils.this.getDynamicUI();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("window.callUICallback(\"");
                    sb2.append(this.callback);
                    sb2.append("\", \"GENERIC_FAILURE");
                    if (num2.intValue() == 0) {
                        str2 = "";
                    } else {
                        str2 = "_" + num2;
                    }
                    sb2.append(str2);
                    sb2.append("\", \"837\")");
                    string = sb2.toString();
                } else if (num.intValue() == 4) {
                    dynamicUI = UPIUtils.this.getDynamicUI();
                    sb = new StringBuilder();
                    sb.append("window.callUICallback(\"");
                    sb.append(this.callback);
                    str = "\", \"NO_SERVICE\", \"838\")";
                } else if (num.intValue() == 3) {
                    dynamicUI = UPIUtils.this.getDynamicUI();
                    sb = new StringBuilder();
                    sb.append("window.callUICallback(\"");
                    sb.append(this.callback);
                    str = "\", \"NULL_PDU\", \"839\")";
                } else if (num.intValue() == 2) {
                    dynamicUI = UPIUtils.this.getDynamicUI();
                    sb = new StringBuilder();
                    sb.append("window.callUICallback(\"");
                    sb.append(this.callback);
                    str = "\", \"RADIO_OFF\", \"840\")";
                } else {
                    dynamicUI = UPIUtils.this.getDynamicUI();
                    sb = new StringBuilder();
                    sb.append("window.callUICallback(\"");
                    sb.append(this.callback);
                    str = "\", \"EXCEPTION\", \"837\")";
                }
                dynamicUI.addJsToWebView(string);
                UPIUtils.this.getActivity().unregisterReceiver(this.sentSmsListener);
            }
            dynamicUI = UPIUtils.this.getDynamicUI();
            sb = new StringBuilder();
            sb.append("window.callUICallback(\"");
            sb.append(this.callback);
            str = "\", \"SUCCESS\")";
            sb.append(str);
            string = sb.toString();
            dynamicUI.addJsToWebView(string);
            UPIUtils.this.getActivity().unregisterReceiver(this.sentSmsListener);
        }

        public void sendSMS(PendingIntent pendingIntent) {
            this.counter = Integer.valueOf(this.counter.intValue() + 1);
            new PaymentUtils();
            PaymentUtils.sendSMS(UPIUtils.this.getContext(), UPIUtils.this.getHyperFragment(), Integer.parseInt(this.simSlot), this.mobileNumber, null, this.token + " " + this.mobileNumber, pendingIntent, null);
        }
    }

    public abstract Activity getActivity();

    public abstract Context getContext();

    public String getDeviceDetails() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("androidId", Settings.Secure.getString(getContext().getContentResolver(), "android_id"));
            jSONObject.put(OperatingSystem.TYPE, "ANDROID");
            jSONObject.put("androidAPILevel", Build.VERSION.SDK_INT + "");
            jSONObject.put(com.xiaomi.mipush.sdk.Constants.VERSION, Build.VERSION.RELEASE);
            jSONObject.put("appVersion", getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 0).versionName);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            jSONObject.put("geocode", "");
            jSONObject.put("location", "");
            jSONObject.put("capability", "");
            jSONObject.put("ip", "");
            jSONObject.put("packageName", getContext().getPackageName());
            jSONObject.put("deviceId", Settings.Secure.getString(getContext().getContentResolver(), "android_id"));
            jSONObject.put("subscriberId", getSubscriberId());
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public abstract DynamicUI getDynamicUI();

    public abstract HyperFragment getHyperFragment();

    @SuppressLint({"MissingPermission"})
    public String getSIMOperators() {
        try {
            JSONArray jSONArray = new JSONArray();
            if (Build.VERSION.SDK_INT >= 22) {
                List<SubscriptionInfo> activeSubscriptionInfoList = (Build.VERSION.SDK_INT >= 23 ? (SubscriptionManager) getContext().getSystemService(SubscriptionManager.class) : SubscriptionManager.from(getContext())).getActiveSubscriptionInfoList();
                int i = 0;
                if (activeSubscriptionInfoList == null) {
                    return "SIM_CARD_NOT_AVAILABLE";
                }
                for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        StringBuilder sb = new StringBuilder();
                        int i2 = i + 1;
                        try {
                            sb.append(i);
                            sb.append("");
                            jSONObject.put("id", sb.toString());
                            jSONObject.put("simSerialNo", subscriptionInfo.getSubscriptionId() + "");
                            jSONObject.put("provider", subscriptionInfo.getCarrierName());
                            if (subscriptionInfo.getNumber() != null && subscriptionInfo.getNumber().length() > 9) {
                                jSONObject.put("phoneNumber", subscriptionInfo.getNumber());
                            }
                            jSONArray.put(jSONObject);
                        } catch (Exception unused) {
                        }
                        i = i2;
                    } catch (Exception unused2) {
                    }
                }
            } else {
                TelephonyManager telephonyManager = (TelephonyManager) getContext().getSystemService("phone");
                if (telephonyManager != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", telephonyManager.getSimState() + "");
                        jSONObject2.put("simSerialNo", telephonyManager.getSubscriberId());
                        jSONObject2.put("provider", telephonyManager.getNetworkOperatorName());
                        if (telephonyManager.getLine1Number() != null && telephonyManager.getLine1Number().length() > 9) {
                            jSONObject2.put("phoneNumber", telephonyManager.getLine1Number());
                        }
                        jSONArray.put(jSONObject2);
                    } catch (Exception unused3) {
                    }
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("simDetails", jSONArray);
            return jSONObject3.toString();
        } catch (Exception unused4) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public String getSubscriberId() {
        try {
            if (Build.VERSION.SDK_INT < 22) {
                return ((TelephonyManager) getContext().getSystemService("phone")).getSubscriberId();
            }
            JSONArray jSONArray = new JSONArray();
            List<SubscriptionInfo> activeSubscriptionInfoList = (Build.VERSION.SDK_INT >= 23 ? (SubscriptionManager) getContext().getSystemService(SubscriptionManager.class) : SubscriptionManager.from(getContext())).getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList == null) {
                return "SIM_CARD_NOT_AVAILABLE";
            }
            Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().getSubscriptionId() + "");
            }
            return jSONArray.toString();
        } catch (Exception unused) {
            return "error while fetching SubscriberId";
        }
    }

    public boolean isAirplaneModeOn() {
        return Settings.Global.getInt(getContext().getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    @SuppressLint({"MissingPermission"})
    public boolean isSimActive(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 22) {
            TelephonyManager telephonyManager = (TelephonyManager) getContext().getSystemService("phone");
            return telephonyManager != null && telephonyManager.getSimState() == 5;
        }
        if (i2 >= 26) {
            int simSlotIndex = ((SubscriptionManager) getContext().getSystemService(SubscriptionManager.class)).getActiveSubscriptionInfoList().get(i).getSimSlotIndex();
            TelephonyManager telephonyManager2 = (TelephonyManager) getContext().getSystemService("phone");
            return telephonyManager2 != null && telephonyManager2.getSimState(simSlotIndex) == 5;
        }
        if (i2 < 24) {
            return true;
        }
        TelephonyManager telephonyManagerCreateForSubscriptionId = ((TelephonyManager) getContext().getSystemService("phone")).createForSubscriptionId(((SubscriptionManager) getContext().getSystemService(SubscriptionManager.class)).getActiveSubscriptionInfoList().get(i).getSubscriptionId());
        return telephonyManagerCreateForSubscriptionId != null && telephonyManagerCreateForSubscriptionId.getSimState() == 5;
    }

    public void sendSms(String str, String[] strArr, String str2, String str3, String str4) {
        this.isBindStarted = false;
        this.smsSendingTryCount = 1;
        int length = strArr.length;
        for (String str5 : strArr) {
            new SendSmsThread(str, str5, str2, str4, Integer.valueOf(Integer.parseInt(str3)), Integer.valueOf(length)).start();
        }
    }
}
