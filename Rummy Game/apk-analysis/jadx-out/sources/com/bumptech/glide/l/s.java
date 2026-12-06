package com.bumptech.glide.l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: SupportRequestManagerFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends Fragment {
    private final com.bumptech.glide.l.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f2211b;
    private final Set<s> c;
    private s d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.h f2212e;
    private Fragment f;

    /* JADX INFO: compiled from: SupportRequestManagerFragment.java */
    private class a implements q {
        a() {
        }

        @Override // com.bumptech.glide.l.q
        public Set<com.bumptech.glide.h> a() {
            Set<s> setF = s.this.f();
            HashSet hashSet = new HashSet(setF.size());
            for (s sVar : setF) {
                if (sVar.i() != null) {
                    hashSet.add(sVar.i());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + s.this + "}";
        }
    }

    public s() {
        this(new com.bumptech.glide.l.a());
    }

    private void e(s sVar) {
        this.c.add(sVar);
    }

    private Fragment h() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    private static androidx.fragment.app.m k(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean l(Fragment fragment) {
        Fragment fragmentH = h();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentH)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void m(Context context, androidx.fragment.app.m mVar) {
        q();
        s sVarS = com.bumptech.glide.c.e(context).o().s(mVar);
        this.d = sVarS;
        if (equals(sVarS)) {
            return;
        }
        this.d.e(this);
    }

    private void n(s sVar) {
        this.c.remove(sVar);
    }

    private void q() {
        s sVar = this.d;
        if (sVar != null) {
            sVar.n(this);
            this.d = null;
        }
    }

    Set<s> f() {
        s sVar = this.d;
        if (sVar == null) {
            return Collections.emptySet();
        }
        if (equals(sVar)) {
            return Collections.unmodifiableSet(this.c);
        }
        HashSet hashSet = new HashSet();
        for (s sVar2 : this.d.f()) {
            if (l(sVar2.h())) {
                hashSet.add(sVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    com.bumptech.glide.l.a g() {
        return this.a;
    }

    public com.bumptech.glide.h i() {
        return this.f2212e;
    }

    public q j() {
        return this.f2211b;
    }

    void o(Fragment fragment) {
        androidx.fragment.app.m mVarK;
        this.f = fragment;
        if (fragment == null || fragment.getContext() == null || (mVarK = k(fragment)) == null) {
            return;
        }
        m(fragment.getContext(), mVarK);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        androidx.fragment.app.m mVarK = k(this);
        if (mVarK == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                m(getContext(), mVarK);
            } catch (IllegalStateException e2) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
        q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    public void p(com.bumptech.glide.h hVar) {
        this.f2212e = hVar;
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + h() + "}";
    }

    @SuppressLint({"ValidFragment"})
    public s(com.bumptech.glide.l.a aVar) {
        this.f2211b = new a();
        this.c = new HashSet();
        this.a = aVar;
    }
}
