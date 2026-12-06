package app.notifee.core;

import app.notifee.core.interfaces.EventListener;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class NotifeeConfig {
    public EventListener a;

    @KeepForSdk
    public static class Builder {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f1882b;
        public EventListener c;

        @KeepForSdk
        public NotifeeConfig build() {
            return new NotifeeConfig(this.a, this.f1882b, this.c);
        }

        @KeepForSdk
        public void setEventSubscriber(EventListener eventListener) {
            this.c = eventListener;
        }

        @KeepForSdk
        public void setFrameworkVersion(String str) {
            this.f1882b = str;
        }

        @KeepForSdk
        public void setProductVersion(String str) {
            this.a = str;
        }
    }

    public NotifeeConfig(String str, String str2, EventListener eventListener) {
        this.a = eventListener;
    }
}
