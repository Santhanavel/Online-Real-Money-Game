package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.measurement.n1;
import com.google.android.gms.measurement.internal.n6;
import com.google.android.gms.measurement.internal.q5;
import com.google.android.gms.measurement.internal.x7;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile AppMeasurement f3837b;
    private final e a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @Keep
        public String mExpiredEventName;

        @Keep
        public Bundle mExpiredEventParams;

        @Keep
        public String mName;

        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @Keep
        public String mTimedOutEventName;

        @Keep
        public Bundle mTimedOutEventParams;

        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @Keep
        public String mTriggeredEventName;

        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        ConditionalUserProperty(Bundle bundle) {
            r.k(bundle);
            this.mAppId = (String) n6.a(bundle, Constants.APP_ID, String.class, null);
            this.mOrigin = (String) n6.a(bundle, "origin", String.class, null);
            this.mName = (String) n6.a(bundle, "name", String.class, null);
            this.mValue = n6.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) n6.a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) n6.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) n6.a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) n6.a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) n6.a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) n6.a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) n6.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) n6.a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) n6.a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) n6.a(bundle, AppStateModule.APP_STATE_ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) n6.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) n6.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(q5 q5Var) {
        this.a = new b(q5Var);
    }

    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        x7 x7Var;
        if (f3837b == null) {
            synchronized (AppMeasurement.class) {
                if (f3837b == null) {
                    try {
                        x7Var = (x7) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    } catch (ClassNotFoundException | Exception unused) {
                        x7Var = null;
                    }
                    if (x7Var != null) {
                        f3837b = new AppMeasurement(x7Var);
                    } else {
                        f3837b = new AppMeasurement(q5.H(context, new n1(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return f3837b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.a.j(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.a.k(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.a.l(str);
    }

    @Keep
    public long generateEventId() {
        return this.a.D();
    }

    @Keep
    public String getAppInstanceId() {
        return this.a.g();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listB = this.a.b(str, str2);
        ArrayList arrayList = new ArrayList(listB == null ? 0 : listB.size());
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.a.h();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.a.d();
    }

    @Keep
    public String getGmpAppId() {
        return this.a.e();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.a.a(str);
    }

    @Keep
    protected Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.a.c(str, str2, z);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.a.i(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        r.k(conditionalUserProperty);
        e eVar = this.a;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString(Constants.APP_ID, str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            n6.b(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean(AppStateModule.APP_STATE_ACTIVE, conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        eVar.f(bundle);
    }

    public AppMeasurement(x7 x7Var) {
        this.a = new c(x7Var);
    }
}
