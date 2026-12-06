package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.logging.type.LogSeverity;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bb {

    public static class a extends ba {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.ba
        public String a(Context context, String str, List<ak> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (ak akVar : list) {
                    builderBuildUpon.appendQueryParameter(akVar.a(), akVar.b());
                }
                url = new URL(builderBuildUpon.toString());
            }
            return al.a(context, url);
        }
    }

    static int a(int i, int i2) {
        return (((i2 + 243) / 1448) * 132) + 1080 + i + i2;
    }

    static int a(int i, int i2, int i3) {
        return (((i2 + LogSeverity.INFO_VALUE) / 1448) * 132) + 1011 + i2 + i + i3;
    }

    private static int a(ba baVar, String str, List<ak> list, String str2) {
        if (baVar.a() == 1) {
            return a(str.length(), a(str2));
        }
        if (baVar.a() != 2) {
            return -1;
        }
        return a(str.length(), a(list), a(str2));
    }

    static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    static int a(List<ak> list) {
        int length = 0;
        for (ak akVar : list) {
            if (!TextUtils.isEmpty(akVar.a())) {
                length += akVar.a().length();
            }
            if (!TextUtils.isEmpty(akVar.b())) {
                length += akVar.b().length();
            }
        }
        return length * 2;
    }

    public static String a(Context context, String str, List<ak> list) {
        return a(context, str, list, new a(), true);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00aa A[Catch: MalformedURLException -> 0x00c3, TRY_ENTER, TryCatch #4 {MalformedURLException -> 0x00c3, blocks: (B:4:0x000f, B:6:0x0016, B:8:0x0020, B:11:0x0027, B:13:0x002d, B:14:0x0030, B:15:0x0035, B:17:0x003b, B:19:0x0044, B:21:0x004c, B:49:0x00aa, B:50:0x00bc), top: B:64:0x000f }] */
    public static String a(Context context, String str, List<ak> list, ba baVar, boolean z) {
        at atVar;
        IOException iOException;
        String str2;
        String str3;
        if (al.m94a(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    at atVarM109a = ax.a().m109a(str);
                    if (atVarM109a != null) {
                        arrayList = atVarM109a.a(str);
                    }
                    atVar = atVarM109a;
                } else {
                    atVar = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                String str4 = null;
                for (String str5 : arrayList) {
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        if (!baVar.m131a(context, str5, (List<ak>) arrayList2)) {
                            return str4;
                        }
                        String strA = baVar.a(context, str5, (List<ak>) arrayList2);
                        try {
                            if (!TextUtils.isEmpty(strA)) {
                                if (atVar != null) {
                                    try {
                                        atVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(baVar, str5, arrayList2, strA));
                                    } catch (IOException e2) {
                                        iOException = e2;
                                        str2 = strA;
                                    }
                                }
                                return strA;
                            }
                            if (atVar != null) {
                                str3 = strA;
                                try {
                                    atVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(baVar, str5, arrayList2, strA), null);
                                } catch (IOException e3) {
                                    e = e3;
                                    String str6 = str3;
                                    iOException = e;
                                    str2 = str6;
                                    if (atVar != null) {
                                        atVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(baVar, str5, arrayList2, str2), iOException);
                                    }
                                    iOException.printStackTrace();
                                    str4 = str2;
                                }
                            } else {
                                str3 = strA;
                            }
                            str4 = str3;
                        } catch (IOException e4) {
                            e = e4;
                            str3 = strA;
                        }
                        String str7 = str3;
                        iOException = e;
                        str2 = str7;
                    } catch (IOException e5) {
                        iOException = e5;
                        str2 = str4;
                    }
                    if (atVar != null) {
                        atVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(baVar, str5, arrayList2, str2), iOException);
                    }
                    iOException.printStackTrace();
                    str4 = str2;
                }
                return str4;
            } catch (MalformedURLException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }
}
