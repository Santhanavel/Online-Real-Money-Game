package cl.json;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import in.juspay.hypersdk.core.Labels;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShareFiles.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<Uri> f1947b;
    private ArrayList<String> c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f1948e;

    public e(ReadableArray readableArray, ArrayList<String> arrayList, String str, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(readableArray, arrayList, bool, reactApplicationContext);
        this.d = str;
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private String b(Uri uri) {
        return b.d(this.a, uri, this.f1948e);
    }

    private boolean e(Uri uri) {
        if (uri.getScheme() == null || !uri.getScheme().equals(Labels.Device.DATA)) {
            return false;
        }
        String strSubstring = uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";"));
        String str = this.d;
        if (str == null) {
            this.d = strSubstring;
            return true;
        }
        if (!str.equalsIgnoreCase(strSubstring) && this.d.split("/")[0].equalsIgnoreCase(strSubstring.split("/")[0])) {
            this.d = this.d.split("/")[0].concat("/*");
            return true;
        }
        if (this.d.equalsIgnoreCase(strSubstring)) {
            return true;
        }
        this.d = "*/*";
        return true;
    }

    private boolean g(Uri uri) {
        if ((uri.getScheme() == null || !uri.getScheme().equals("content")) && !"file".equals(uri.getScheme())) {
            return false;
        }
        String strA = a(uri.toString());
        if (strA == null) {
            strA = a(b(uri));
        }
        if (strA == null) {
            strA = "*/*";
        }
        String str = this.d;
        if (str == null) {
            this.d = strA;
            return true;
        }
        if (!str.equalsIgnoreCase(strA) && this.d.split("/")[0].equalsIgnoreCase(strA.split("/")[0])) {
            this.d = this.d.split("/")[0].concat("/*");
            return true;
        }
        if (this.d.equalsIgnoreCase(strA)) {
            return true;
        }
        this.d = "*/*";
        return true;
    }

    public String c() {
        String str = this.d;
        return str == null ? "*/*" : str;
    }

    public ArrayList<Uri> d() {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        ArrayList<Uri> arrayList = new ArrayList<>();
        for (int i = 0; i < this.f1947b.size(); i++) {
            Uri uri = this.f1947b.get(i);
            if (e(uri)) {
                String extensionFromMimeType = singleton.getExtensionFromMimeType(uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";")));
                String strSubstring = uri.getSchemeSpecificPart().substring(uri.getSchemeSpecificPart().indexOf(";base64,") + 8);
                String str = this.c.size() >= i + 1 ? this.c.get(i) : System.currentTimeMillis() + "." + extensionFromMimeType;
                try {
                    File file = new File(this.f1948e.booleanValue() ? this.a.getCacheDir() : this.a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                    }
                    File file2 = new File(file, str);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(Base64.decode(strSubstring, 0));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    arrayList.add(b.a(this.a, file2));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } else if (g(uri) && uri.getPath() != null) {
                if (this.c.size() >= i + 1) {
                    arrayList.add(b.a(this.a, new File(uri.getPath(), this.c.get(i))));
                } else {
                    arrayList.add(b.a(this.a, new File(uri.getPath())));
                }
            }
        }
        return arrayList;
    }

    public boolean f() {
        boolean z = true;
        for (Uri uri : this.f1947b) {
            z = e(uri) || g(uri);
            if (!z) {
                break;
            }
        }
        return z;
    }

    public e(ReadableArray readableArray, ArrayList<String> arrayList, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f1947b = new ArrayList<>();
        for (int i = 0; i < readableArray.size(); i++) {
            String string = readableArray.getString(i);
            if (string != null) {
                this.f1947b.add(Uri.parse(string));
            }
        }
        this.c = arrayList;
        this.f1948e = bool;
        this.a = reactApplicationContext;
    }
}
