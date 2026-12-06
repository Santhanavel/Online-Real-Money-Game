package com.amazon.identity.auth.device.api.authorization;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    static final class a implements d {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JSONObject f2169b;

        a(String str) {
            this(str, null);
        }

        a(String str, JSONObject jSONObject) {
            if (str == null) {
                throw new IllegalArgumentException("Scope must have a name");
            }
            this.a = str;
            this.f2169b = jSONObject;
        }

        @Override // com.amazon.identity.auth.device.api.authorization.d
        public JSONObject a() {
            return this.f2169b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.a;
            if (str == null) {
                if (aVar.a != null) {
                    return false;
                }
            } else if (!str.equals(aVar.a)) {
                return false;
            }
            JSONObject jSONObject = this.f2169b;
            JSONObject jSONObject2 = aVar.f2169b;
            if (jSONObject == null) {
                if (jSONObject2 != null) {
                    return false;
                }
            } else if (!jSONObject.equals(jSONObject2)) {
                return false;
            }
            return true;
        }

        @Override // com.amazon.identity.auth.device.api.authorization.d
        public String getName() {
            return this.a;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            JSONObject jSONObject = this.f2169b;
            return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
        }
    }

    public static d a(String str) {
        return new a(str);
    }
}
