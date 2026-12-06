package cl.json;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import in.juspay.hypersdk.core.Labels;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: ShareFile.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1945b;
    private Uri c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1946e;
    private Boolean f;

    public d(String str, String str2, String str3, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(str, str3, bool, reactApplicationContext);
        this.d = str2;
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private String b(Uri uri) {
        return b.d(this.a, uri, this.f);
    }

    private boolean e() {
        if (this.c.getScheme() == null || !this.c.getScheme().equals(Labels.Device.DATA)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : this.c.toString().substring(5).toCharArray()) {
            if (c == ';') {
                break;
            }
            sb.append(c);
        }
        this.d = sb.toString();
        return true;
    }

    private boolean g() {
        if (this.c.getScheme() == null || !(this.c.getScheme().equals("content") || this.c.getScheme().equals("file"))) {
            return false;
        }
        if (this.d != null) {
            return true;
        }
        String strA = a(this.c.toString());
        this.d = strA;
        if (strA == null) {
            String strB = b(this.c);
            if (strB == null) {
                return false;
            }
            this.d = a(strB);
        }
        if (this.d == null) {
            this.d = "*/*";
        }
        return true;
    }

    public String c() {
        String str = this.d;
        return str == null ? "*/*" : str;
    }

    public Uri d() {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(c());
        if (e()) {
            String strSubstring = this.c.toString().substring(this.d.length() + 5 + 8);
            String str = this.f1946e;
            if (str == null) {
                str = System.nanoTime() + "";
            }
            try {
                File file = new File(this.f.booleanValue() ? this.a.getCacheDir() : this.a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                if (!file.exists() && !file.mkdirs()) {
                    throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                }
                File file2 = new File(file, str + "." + extensionFromMimeType);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(Base64.decode(strSubstring, 0));
                fileOutputStream.flush();
                fileOutputStream.close();
                return b.a(this.a, file2);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else if (g()) {
            Uri uri = Uri.parse(this.f1945b);
            if (uri.getPath() == null) {
                return null;
            }
            return b.a(this.a, new File(uri.getPath()));
        }
        return null;
    }

    public boolean f() {
        return e() || g();
    }

    public d(String str, String str2, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f1945b = str;
        this.c = Uri.parse(str);
        this.f1946e = str2;
        this.f = bool;
        this.a = reactApplicationContext;
    }
}
