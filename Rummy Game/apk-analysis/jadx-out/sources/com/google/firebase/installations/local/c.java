package com.google.firebase.installations.local;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class c {

    /* JADX INFO: compiled from: PersistedInstallationEntry.java */
    @AutoValue.Builder
    public static abstract class a {
        public abstract c a();

        public abstract a b(String str);

        public abstract a c(long j);

        public abstract a d(String str);

        public abstract a e(String str);

        public abstract a f(String str);

        public abstract a g(PersistedInstallation.RegistrationStatus registrationStatus);

        public abstract a h(long j);
    }

    static {
        a().a();
    }

    public static a a() {
        com.google.firebase.installations.local.a.b bVar = new com.google.firebase.installations.local.a.b();
        bVar.h(0L);
        bVar.g(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION);
        bVar.c(0L);
        return bVar;
    }

    public abstract String b();

    public abstract long c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract PersistedInstallation.RegistrationStatus g();

    public abstract long h();

    public boolean i() {
        return g() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
    }

    public boolean j() {
        return g() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    public boolean k() {
        return g() == PersistedInstallation.RegistrationStatus.REGISTERED;
    }

    public boolean l() {
        return g() == PersistedInstallation.RegistrationStatus.UNREGISTERED;
    }

    public boolean m() {
        return g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    public abstract a n();

    public c o(String str, long j, long j2) {
        a aVarN = n();
        aVarN.b(str);
        aVarN.c(j);
        aVarN.h(j2);
        return aVarN.a();
    }

    public c p() {
        a aVarN = n();
        aVarN.b(null);
        return aVarN.a();
    }

    public c q(String str) {
        a aVarN = n();
        aVarN.e(str);
        aVarN.g(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
        return aVarN.a();
    }

    public c r() {
        a aVarN = n();
        aVarN.g(PersistedInstallation.RegistrationStatus.NOT_GENERATED);
        return aVarN.a();
    }

    public c s(String str, String str2, long j, String str3, long j2) {
        a aVarN = n();
        aVarN.d(str);
        aVarN.g(PersistedInstallation.RegistrationStatus.REGISTERED);
        aVarN.b(str3);
        aVarN.f(str2);
        aVarN.c(j2);
        aVarN.h(j);
        return aVarN.a();
    }

    public c t(String str) {
        a aVarN = n();
        aVarN.d(str);
        aVarN.g(PersistedInstallation.RegistrationStatus.UNREGISTERED);
        return aVarN.a();
    }
}
