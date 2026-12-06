package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.Protobuf;
import com.google.firebase.messaging.s0;

/* JADX INFO: compiled from: MessagingClientEventExtension.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final MessagingClientEvent a;

    /* JADX INFO: renamed from: com.google.firebase.messaging.reporting.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessagingClientEventExtension.java */
    public static final class C0279a {
        private MessagingClientEvent a = null;

        C0279a() {
        }

        public a a() {
            return new a(this.a);
        }

        public C0279a b(MessagingClientEvent messagingClientEvent) {
            this.a = messagingClientEvent;
            return this;
        }
    }

    static {
        new C0279a().a();
    }

    a(MessagingClientEvent messagingClientEvent) {
        this.a = messagingClientEvent;
    }

    public static C0279a b() {
        return new C0279a();
    }

    @Protobuf(tag = 1)
    public MessagingClientEvent a() {
        return this.a;
    }

    public byte[] c() {
        return s0.a(this);
    }
}
