package c2$b.a.a.a.a.a;

import android.graphics.Color;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public final Bundle a;

    public c(Bundle bundle) {
        this.a = bundle;
    }

    public Integer a() {
        if (this.a.containsKey("lightColor")) {
            return Integer.valueOf(Color.parseColor(this.a.getString("lightColor")));
        }
        return null;
    }
}
