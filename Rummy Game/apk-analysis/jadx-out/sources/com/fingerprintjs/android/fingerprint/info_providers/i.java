package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: compiled from: CpuInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements h {

    /* JADX INFO: compiled from: CpuInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String str = Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS[0] : Build.CPU_ABI;
            kotlin.u.d.l.d(str, "if (Build.VERSION.SDK_INT >= 21) {\n                Build.SUPPORTED_ABIS[0]\n            } else {\n                Build.CPU_ABI\n            }");
            return str;
        }
    }

    /* JADX INFO: compiled from: CpuInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<Integer> {
        public static final b a = new b();

        b() {
            super(0);
        }

        public final int a() {
            return Runtime.getRuntime().availableProcessors();
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Integer c() {
            return Integer.valueOf(a());
        }
    }

    /* JADX INFO: compiled from: CpuInfoProvider.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.a<Map<String, ? extends String>> {
        c() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> c() {
            return i.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> e() {
        HashMap map = new HashMap();
        Scanner scanner = new Scanner(new File("/proc/cpuinfo"));
        while (scanner.hasNextLine()) {
            String strNextLine = scanner.nextLine();
            kotlin.u.d.l.d(strNextLine, "s.nextLine()");
            List listO0 = kotlin.text.q.o0(strNextLine, new String[]{": "}, false, 0, 6, null);
            if (listO0.size() > 1) {
                String str = (String) listO0.get(0);
                int length = str.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = kotlin.u.d.l.g(str.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                String string = str.subSequence(i, length + 1).toString();
                String str2 = (String) listO0.get(1);
                int length2 = str2.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length2) {
                    boolean z4 = kotlin.u.d.l.g(str2.charAt(!z3 ? i2 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length2--;
                    } else if (z4) {
                        i2++;
                    } else {
                        z3 = true;
                    }
                }
                map.put(string, str2.subSequence(i2, length2 + 1).toString());
            }
        }
        return map;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.h
    public Map<String, String> a() {
        return (Map) com.fingerprintjs.android.fingerprint.j.a.a(new c(), kotlin.collections.g0.d());
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.h
    public String b() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(a.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.h
    public int c() {
        return ((Number) com.fingerprintjs.android.fingerprint.j.a.a(b.a, 0)).intValue();
    }
}
