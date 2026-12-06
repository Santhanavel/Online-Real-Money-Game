package com.gameskraft.fraudsdk.features;

import android.content.Context;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.PrintStream;
import java.lang.reflect.Field;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DebugCheck.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugCheck {
    private final Context appContext;
    private Boolean isDebugable;

    public DebugCheck(Context context) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.appContext = context;
    }

    public final Boolean checkDebugableStatus() throws Exception {
        try {
            if (this.isDebugable != null) {
                return this.isDebugable;
            }
            Object buildConfigValue = getBuildConfigValue(this.appContext, "DEBUG");
            if (buildConfigValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            boolean zBooleanValue = ((Boolean) buildConfigValue).booleanValue();
            if (zBooleanValue) {
                this.isDebugable = Boolean.valueOf(zBooleanValue);
            } else {
                this.isDebugable = Boolean.FALSE;
            }
            return this.isDebugable;
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }

    public final Object getBuildConfigValue(Context context, String str) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        try {
            Field declaredField = Class.forName(l.l(context.getPackageName(), ".BuildConfig")).getDeclaredField(str);
            l.d(declaredField, "clazz.getDeclaredField(fieldName)");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (ClassNotFoundException unused) {
            return Boolean.FALSE;
        } catch (IllegalAccessException unused2) {
            return Boolean.FALSE;
        } catch (NoSuchFieldException unused3) {
            return Boolean.FALSE;
        } catch (Exception e2) {
            PrintStream printStream = System.out;
            e2.printStackTrace();
            printStream.println((Object) l.l("FSDK debug err4:", q.a));
            return null;
        }
    }
}
