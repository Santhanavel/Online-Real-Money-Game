package org.webrtc;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class SessionDescription {
    public final Type a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6834b;

    public enum Type {
        OFFER,
        PRANSWER,
        ANSWER,
        ROLLBACK;

        public String canonicalForm() {
            return name().toLowerCase(Locale.US);
        }
    }

    public SessionDescription(Type type, String str) {
        this.a = type;
        this.f6834b = str;
    }
}
