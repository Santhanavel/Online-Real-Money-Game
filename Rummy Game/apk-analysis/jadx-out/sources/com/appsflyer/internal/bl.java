package com.appsflyer.internal;

import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class bl<Body> implements ResponseNetwork<Body> {
    final Map<String, List<String>> AFInAppEventParameterName;
    final int AFInAppEventType;
    public final be AFKeystoreWrapper;
    final boolean valueOf;
    private final Body values;

    public bl(Body body, int i, boolean z, Map<String, List<String>> map, be beVar) {
        this.values = body;
        this.AFInAppEventType = i;
        this.valueOf = z;
        this.AFInAppEventParameterName = new HashMap(map);
        this.AFKeystoreWrapper = beVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl.class != obj.getClass()) {
            return false;
        }
        bl blVar = (bl) obj;
        if (this.AFInAppEventType == blVar.AFInAppEventType && this.valueOf == blVar.valueOf && this.values.equals(blVar.values) && this.AFInAppEventParameterName.equals(blVar.AFInAppEventParameterName)) {
            return this.AFKeystoreWrapper.equals(blVar.AFKeystoreWrapper);
        }
        return false;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public Body getBody() {
        return this.values;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public List<String> getHeaderField(String str) {
        for (String str2 : this.AFInAppEventParameterName.keySet()) {
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return this.AFInAppEventParameterName.get(str2);
            }
        }
        return null;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public int getStatusCode() {
        return this.AFInAppEventType;
    }

    public int hashCode() {
        return (((((((this.values.hashCode() * 31) + this.AFInAppEventType) * 31) + (this.valueOf ? 1 : 0)) * 31) + this.AFInAppEventParameterName.hashCode()) * 31) + this.AFKeystoreWrapper.hashCode();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public boolean isSuccessful() {
        return this.valueOf;
    }

    public final String values(String str) {
        List<String> headerField = getHeaderField(str);
        if (headerField == null || headerField.isEmpty()) {
            return null;
        }
        Iterator<String> it = headerField.iterator();
        StringBuilder sb = new StringBuilder(it.next());
        while (it.hasNext()) {
            sb.append(", ");
            sb.append(it.next());
        }
        return sb.toString();
    }
}
