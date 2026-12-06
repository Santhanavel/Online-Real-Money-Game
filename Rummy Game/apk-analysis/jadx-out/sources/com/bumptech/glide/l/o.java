package com.bumptech.glide.l;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RequestManagerFragment.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class o extends Fragment {
    private final com.bumptech.glide.l.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f2206b;
    private final Set<o> c;
    private com.bumptech.glide.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o f2207e;
    private Fragment f;

    /* JADX INFO: compiled from: RequestManagerFragment.java */
    private class a implements q {
        a() {
        }

        @Override // com.bumptech.glide.l.q
        public Set<com.bumptech.glide.h> a() {
            Set<o> setB = o.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (o oVar : setB) {
                if (oVar.e() != null) {
                    hashSet.add(oVar.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        this(new com.bumptech.glide.l.a());
    }

    private void a(o oVar) {
        this.c.add(oVar);
    }

    @TargetApi(17)
    private Fragment d() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f;
    }

    @TargetApi(17)
    private boolean g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(Activity activity) {
        l();
        o oVarQ = com.bumptech.glide.c.e(activity).o().q(activity);
        this.f2207e = oVarQ;
        if (equals(oVarQ)) {
            return;
        }
        this.f2207e.a(this);
    }

    private void i(o oVar) {
        this.c.remove(oVar);
    }

    private void l() {
        o oVar = this.f2207e;
        if (oVar != null) {
            oVar.i(this);
            this.f2207e = null;
        }
    }

    @TargetApi(17)
    Set<o> b() {
        if (equals(this.f2207e)) {
            return Collections.unmodifiableSet(this.c);
        }
        if (this.f2207e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (o oVar : this.f2207e.b()) {
            if (g(oVar.getParentFragment())) {
                hashSet.add(oVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    com.bumptech.glide.l.a c() {
        return this.a;
    }

    public com.bumptech.glide.h e() {
        return this.d;
    }

    public q f() {
        return this.f2206b;
    }

    void j(Fragment fragment) {
        this.f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(com.bumptech.glide.h hVar) {
        this.d = hVar;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e2) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e2);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    @SuppressLint({"ValidFragment"})
    o(com.bumptech.glide.l.a aVar) {
        this.f2206b = new a();
        this.c = new HashSet();
        this.a = aVar;
    }
}
