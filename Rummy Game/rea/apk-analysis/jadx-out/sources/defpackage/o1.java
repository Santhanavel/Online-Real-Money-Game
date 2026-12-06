package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes3.dex */
public class o1 {
    private static final String d = "o1";
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6556b;
    private final String c = g();

    public o1(Context context, String str) {
        this.a = str;
        this.f6556b = context;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[SYNTHETIC] */
    static String b(InputStream inputStream) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable th;
        InputStreamReader inputStreamReader2 = null;
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    String line = bufferedReader.readLine();
                    if (line != null && line.startsWith("\ufeff")) {
                        line = line.substring(1);
                    }
                    try {
                        inputStreamReader.close();
                    } catch (IOException e2) {
                        q1.j(d, "Unable to close InputStreamReader: " + e2.getMessage());
                    }
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (IOException e3) {
                        q1.j(d, "Unable to close BufferedReader: " + e3.getMessage());
                        return line;
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStreamReader2 = inputStreamReader;
                    try {
                        q1.i(d, "Unable read from asset: " + e.getMessage());
                        if (inputStreamReader2 != null) {
                            try {
                                inputStreamReader2.close();
                            } catch (IOException e5) {
                                q1.j(d, "Unable to close InputStreamReader: " + e5.getMessage());
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e6) {
                                q1.j(d, "Unable to close BufferedReader: " + e6.getMessage());
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        inputStreamReader = inputStreamReader2;
                        th = th2;
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e7) {
                                q1.j(d, "Unable to close InputStreamReader: " + e7.getMessage());
                            }
                        }
                        if (bufferedReader != null) {
                            throw th;
                        }
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (IOException e8) {
                            q1.j(d, "Unable to close BufferedReader: " + e8.getMessage());
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        throw th;
                    }
                    bufferedReader.close();
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                inputStreamReader2 = inputStreamReader;
                q1.i(d, "Unable read from asset: " + e.getMessage());
                if (inputStreamReader2 != null) {
                    inputStreamReader2.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (IOException e10) {
            e = e10;
        } catch (Throwable th5) {
            inputStreamReader = null;
            th = th5;
            bufferedReader = null;
        }
    }

    private String c(String str) {
        if (this.f6556b == null) {
            return null;
        }
        q1.i(d, "Attempting to parse API Key from meta data in Android manifest");
        try {
            ApplicationInfo applicationInfo = this.f6556b.getPackageManager().getApplicationInfo(this.a, 128);
            if (applicationInfo.metaData != null) {
                return applicationInfo.metaData.getString(str);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            q1.j(d, "(key=" + str + ") " + e2.getMessage());
            return null;
        }
    }

    private String g() throws Throwable {
        String str;
        StringBuilder sb;
        String message;
        InputStream inputStreamOpen;
        Context context = this.f6556b;
        try {
            if (context != null) {
                try {
                    inputStreamOpen = context.getPackageManager().getResourcesForApplication(e()).getAssets().open(a());
                    try {
                        q1.i(d, "Attempting to parse API Key from assets directory");
                        String strB = b(inputStreamOpen);
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        return strB;
                    } catch (Throwable th) {
                        th = th;
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamOpen = null;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            str = d;
            sb = new StringBuilder();
            sb.append("Unable to get api key asset document: ");
            message = e2.getMessage();
            sb.append(message);
            q1.i(str, sb.toString());
        } catch (IOException e3) {
            str = d;
            sb = new StringBuilder();
            sb.append("Unable to get api key asset document: ");
            message = e3.getMessage();
            sb.append(message);
            q1.i(str, sb.toString());
        }
        return null;
    }

    protected String a() {
        return "api_key.txt";
    }

    public boolean d() {
        return this.c != null;
    }

    protected String e() {
        return this.a;
    }

    public String f() {
        if (d()) {
            return this.c;
        }
        q1.j(d, "Unable to get API Key from Assests");
        String strC = c("APIKey");
        return strC != null ? strC : c("AmazonAPIKey");
    }
}
