package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    private final e a;

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class a extends e {
        protected final Window a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f1277b;

        /* JADX INFO: renamed from: androidx.core.view.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
        class RunnableC0042a implements Runnable {
            final /* synthetic */ View a;

            RunnableC0042a(a aVar, View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((InputMethodManager) this.a.getContext().getSystemService("input_method")).showSoftInput(this.a, 0);
            }
        }

        a(Window window, View view) {
            this.a = window;
            this.f1277b = view;
        }

        private void e(int i) {
            if (i == 1) {
                f(4);
            } else if (i == 2) {
                f(2);
            } else {
                if (i != 8) {
                    return;
                }
                ((InputMethodManager) this.a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.a.getDecorView().getWindowToken(), 0);
            }
        }

        private void h(int i) {
            if (i == 1) {
                i(4);
                j(1024);
                return;
            }
            if (i == 2) {
                i(2);
                return;
            }
            if (i != 8) {
                return;
            }
            View currentFocus = this.f1277b;
            if (currentFocus == null || !(currentFocus.isInEditMode() || currentFocus.onCheckIsTextEditor())) {
                currentFocus = this.a.getCurrentFocus();
            } else {
                currentFocus.requestFocus();
            }
            if (currentFocus == null) {
                currentFocus = this.a.findViewById(R.id.content);
            }
            if (currentFocus == null || !currentFocus.hasWindowFocus()) {
                return;
            }
            currentFocus.post(new RunnableC0042a(this, currentFocus));
        }

        @Override // androidx.core.view.h0.e
        void a(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    e(i2);
                }
            }
        }

        @Override // androidx.core.view.h0.e
        void c(int i) {
            if (i == 0) {
                i(6144);
                return;
            }
            if (i == 1) {
                i(4096);
                f(2048);
            } else {
                if (i != 2) {
                    return;
                }
                i(2048);
                f(4096);
            }
        }

        @Override // androidx.core.view.h0.e
        void d(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    h(i2);
                }
            }
        }

        protected void f(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        protected void g(int i) {
            this.a.addFlags(i);
        }

        protected void i(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        protected void j(int i) {
            this.a.clearFlags(i);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class b extends a {
        b(Window window, View view) {
            super(window, view);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class c extends b {
        c(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.h0.e
        public void b(boolean z) {
            if (!z) {
                i(16);
                return;
            }
            j(134217728);
            g(RecyclerView.UNDEFINED_DURATION);
            f(16);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class d extends e {
        final WindowInsetsController a;

        d(Window window, h0 h0Var) {
            this(window.getInsetsController(), h0Var);
        }

        @Override // androidx.core.view.h0.e
        void a(int i) {
            this.a.hide(i);
        }

        @Override // androidx.core.view.h0.e
        public void b(boolean z) {
            if (z) {
                this.a.setSystemBarsAppearance(16, 16);
            } else {
                this.a.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.h0.e
        void c(int i) {
            this.a.setSystemBarsBehavior(i);
        }

        @Override // androidx.core.view.h0.e
        void d(int i) {
            this.a.show(i);
        }

        d(WindowInsetsController windowInsetsController, h0 h0Var) {
            new u.b.g();
            this.a = windowInsetsController;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class e {
        e() {
        }

        void a(int i) {
        }

        public void b(boolean z) {
        }

        void c(int i) {
        }

        void d(int i) {
        }
    }

    public h0(Window window, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new d(window, this);
            return;
        }
        if (i >= 26) {
            this.a = new c(window, view);
            return;
        }
        if (i >= 23) {
            this.a = new b(window, view);
        } else if (i >= 20) {
            this.a = new a(window, view);
        } else {
            this.a = new e();
        }
    }

    public void a(int i) {
        this.a.a(i);
    }

    public void b(boolean z) {
        this.a.b(z);
    }

    public void c(int i) {
        this.a.c(i);
    }

    public void d(int i) {
        this.a.d(i);
    }
}
