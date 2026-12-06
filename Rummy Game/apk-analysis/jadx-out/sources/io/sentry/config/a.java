package io.sentry.config;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PropertiesProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a {
    public static Boolean $default$getBooleanProperty(PropertiesProvider _this, String str) {
        String property = _this.getProperty(str);
        if (property != null) {
            return Boolean.valueOf(property);
        }
        return null;
    }

    public static Double $default$getDoubleProperty(PropertiesProvider _this, String str) {
        String property = _this.getProperty(str);
        if (property != null) {
            return Double.valueOf(property);
        }
        return null;
    }

    public static List $default$getList(PropertiesProvider _this, String str) {
        String property = _this.getProperty(str);
        return property != null ? Arrays.asList(property.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) : Collections.emptyList();
    }

    public static String $default$getProperty(PropertiesProvider _this, String str, String str2) {
        String property = _this.getProperty(str);
        return property != null ? property : str2;
    }
}
