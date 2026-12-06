package com.facebook.react.uimanager.e1;

import android.view.View;
import com.facebook.react.R$id;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ReactFindViewUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final List<b> a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<InterfaceC0199a, Set<String>> f3132b = new HashMap();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.e1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReactFindViewUtil.java */
    public interface InterfaceC0199a {
        void a(View view, String str);
    }

    /* JADX INFO: compiled from: ReactFindViewUtil.java */
    public interface b {
        String a();

        void b(View view);
    }

    private static String a(View view) {
        Object tag = view.getTag(R$id.view_tag_native_id);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public static void b(View view) {
        String strA = a(view);
        if (strA == null) {
            return;
        }
        Iterator<b> it = a.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (strA != null && strA.equals(next.a())) {
                next.b(view);
                it.remove();
            }
        }
        for (Map.Entry<InterfaceC0199a, Set<String>> entry : f3132b.entrySet()) {
            Set<String> value = entry.getValue();
            if (value != null && value.contains(strA)) {
                entry.getKey().a(view, strA);
            }
        }
    }
}
