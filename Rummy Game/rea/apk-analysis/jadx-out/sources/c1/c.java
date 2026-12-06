package c1;

import android.content.SharedPreferences;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public SharedPreferences a;

    public c(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public synchronized String a(String str) {
        return this.a.getString(str, "");
    }

    public synchronized void b() {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public synchronized void c(String str, String str2) {
        Timber.d("Writing key: %s and value %s", new Object[]{str, str2});
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public synchronized void d(String str) {
        if (str != null) {
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }
}
