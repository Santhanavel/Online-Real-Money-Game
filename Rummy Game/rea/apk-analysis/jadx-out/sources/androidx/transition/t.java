package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: classes.dex */
public class t {
    private ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f1679b;

    public static t b(ViewGroup viewGroup) {
        return (t) viewGroup.getTag(R$id.transition_current_scene);
    }

    static void c(ViewGroup viewGroup, t tVar) {
        viewGroup.setTag(R$id.transition_current_scene, tVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.a) != this || (runnable = this.f1679b) == null) {
            return;
        }
        runnable.run();
    }
}
