package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.w;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class MaterialCalendar<S> extends o<S> {
    static final Object l = "MONTHS_VIEW_GROUP_TAG";
    static final Object m = "NAVIGATION_PREV_TAG";
    static final Object n = "NAVIGATION_NEXT_TAG";
    static final Object o = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4130b;
    private com.google.android.material.datepicker.d<S> c;
    private com.google.android.material.datepicker.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.material.datepicker.k f4131e;
    private CalendarSelector f;
    private com.google.android.material.datepicker.c g;
    private RecyclerView h;
    private RecyclerView i;
    private View j;
    private View k;

    enum CalendarSelector {
        DAY,
        YEAR
    }

    class a implements Runnable {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.i.smoothScrollToPosition(this.a);
        }
    }

    class b extends androidx.core.view.a {
        b(MaterialCalendar materialCalendar) {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.i0.c cVar) {
            super.onInitializeAccessibilityNodeInfo(view, cVar);
            cVar.c0(null);
        }
    }

    class c extends p {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.I = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void M1(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = MaterialCalendar.this.i.getWidth();
                iArr[1] = MaterialCalendar.this.i.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.i.getHeight();
                iArr[1] = MaterialCalendar.this.i.getHeight();
            }
        }
    }

    class d implements k {
        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.MaterialCalendar.k
        public void a(long j) {
            if (MaterialCalendar.this.d.e().c1(j)) {
                MaterialCalendar.this.c.K1(j);
                Iterator<n<S>> it = MaterialCalendar.this.a.iterator();
                while (it.hasNext()) {
                    it.next().a(MaterialCalendar.this.c.u1());
                }
                MaterialCalendar.this.i.getAdapter().k();
                if (MaterialCalendar.this.h != null) {
                    MaterialCalendar.this.h.getAdapter().k();
                }
            }
        }
    }

    class e extends RecyclerView.n {
        private final Calendar a = q.k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f4133b = q.k();

        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if ((recyclerView.getAdapter() instanceof r) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                r rVar = (r) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (androidx.core.util.d<Long, Long> dVar : MaterialCalendar.this.c.J()) {
                    Long l = dVar.a;
                    if (l != null && dVar.f1255b != null) {
                        this.a.setTimeInMillis(l.longValue());
                        this.f4133b.setTimeInMillis(dVar.f1255b.longValue());
                        int iC = rVar.C(this.a.get(1));
                        int iC2 = rVar.C(this.f4133b.get(1));
                        View viewC = gridLayoutManager.C(iC);
                        View viewC2 = gridLayoutManager.C(iC2);
                        int iT2 = iC / gridLayoutManager.T2();
                        int iT3 = iC2 / gridLayoutManager.T2();
                        int i = iT2;
                        while (i <= iT3) {
                            View viewC3 = gridLayoutManager.C(gridLayoutManager.T2() * i);
                            if (viewC3 != null) {
                                canvas.drawRect(i == iT2 ? viewC.getLeft() + (viewC.getWidth() / 2) : 0, viewC3.getTop() + MaterialCalendar.this.g.d.c(), i == iT3 ? viewC2.getLeft() + (viewC2.getWidth() / 2) : recyclerView.getWidth(), viewC3.getBottom() - MaterialCalendar.this.g.d.b(), MaterialCalendar.this.g.h);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    class f extends androidx.core.view.a {
        f() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.i0.c cVar) {
            super.onInitializeAccessibilityNodeInfo(view, cVar);
            cVar.l0(MaterialCalendar.this.k.getVisibility() == 0 ? MaterialCalendar.this.getString(R$string.mtrl_picker_toggle_to_year_selection) : MaterialCalendar.this.getString(R$string.mtrl_picker_toggle_to_day_selection));
        }
    }

    class g extends RecyclerView.t {
        final /* synthetic */ m a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f4134b;

        g(m mVar, MaterialButton materialButton) {
            this.a = mVar;
            this.f4134b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            if (i == 0) {
                CharSequence text = this.f4134b.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(2048);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            int iY1 = i < 0 ? MaterialCalendar.this.u().Y1() : MaterialCalendar.this.u().a2();
            MaterialCalendar.this.f4131e = this.a.B(iY1);
            this.f4134b.setText(this.a.C(iY1));
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.z();
        }
    }

    class i implements View.OnClickListener {
        final /* synthetic */ m a;

        i(m mVar) {
            this.a = mVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iY1 = MaterialCalendar.this.u().Y1() + 1;
            if (iY1 < MaterialCalendar.this.i.getAdapter().f()) {
                MaterialCalendar.this.x(this.a.B(iY1));
            }
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ m a;

        j(m mVar) {
            this.a = mVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iA2 = MaterialCalendar.this.u().a2() - 1;
            if (iA2 >= 0) {
                MaterialCalendar.this.x(this.a.B(iA2));
            }
        }
    }

    interface k {
        void a(long j);
    }

    private void n(View view, m mVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(R$id.month_navigation_fragment_toggle);
        materialButton.setTag(o);
        w.p0(materialButton, new f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(R$id.month_navigation_previous);
        materialButton2.setTag(m);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(R$id.month_navigation_next);
        materialButton3.setTag(n);
        this.j = view.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.k = view.findViewById(R$id.mtrl_calendar_day_selector_frame);
        y(CalendarSelector.DAY);
        materialButton.setText(this.f4131e.f());
        this.i.addOnScrollListener(new g(mVar, materialButton));
        materialButton.setOnClickListener(new h());
        materialButton3.setOnClickListener(new i(mVar));
        materialButton2.setOnClickListener(new j(mVar));
    }

    private RecyclerView.n o() {
        return new e();
    }

    static int t(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.mtrl_calendar_day_height);
    }

    static <T> MaterialCalendar<T> v(com.google.android.material.datepicker.d<T> dVar, int i2, com.google.android.material.datepicker.a aVar) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.h());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    private void w(int i2) {
        this.i.post(new a(i2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4130b = bundle.getInt("THEME_RES_ID_KEY");
        this.c = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f4131e = (com.google.android.material.datepicker.k) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f4130b);
        this.g = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.k kVarI = this.d.i();
        if (com.google.android.material.datepicker.h.J(contextThemeWrapper)) {
            i2 = R$layout.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i2 = R$layout.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        w.p0(gridView, new b(this));
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.g());
        gridView.setNumColumns(kVarI.f4150e);
        gridView.setEnabled(false);
        this.i = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.i.setLayoutManager(new c(getContext(), i3, false, i3));
        this.i.setTag(l);
        m mVar = new m(contextThemeWrapper, this.c, this.d, new d());
        this.i.setAdapter(mVar);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.h.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.h.setAdapter(new r(this));
            this.h.addItemDecoration(o());
        }
        if (viewInflate.findViewById(R$id.month_navigation_fragment_toggle) != null) {
            n(viewInflate, mVar);
        }
        if (!com.google.android.material.datepicker.h.J(contextThemeWrapper)) {
            new androidx.recyclerview.widget.h().b(this.i);
        }
        this.i.scrollToPosition(mVar.D(this.f4131e));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f4130b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f4131e);
    }

    com.google.android.material.datepicker.a p() {
        return this.d;
    }

    com.google.android.material.datepicker.c q() {
        return this.g;
    }

    com.google.android.material.datepicker.k r() {
        return this.f4131e;
    }

    public com.google.android.material.datepicker.d<S> s() {
        return this.c;
    }

    LinearLayoutManager u() {
        return (LinearLayoutManager) this.i.getLayoutManager();
    }

    void x(com.google.android.material.datepicker.k kVar) {
        m mVar = (m) this.i.getAdapter();
        int iD = mVar.D(kVar);
        int iD2 = iD - mVar.D(this.f4131e);
        boolean z = Math.abs(iD2) > 3;
        boolean z2 = iD2 > 0;
        this.f4131e = kVar;
        if (z && z2) {
            this.i.scrollToPosition(iD - 3);
            w(iD);
        } else if (!z) {
            w(iD);
        } else {
            this.i.scrollToPosition(iD + 3);
            w(iD);
        }
    }

    void y(CalendarSelector calendarSelector) {
        this.f = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.h.getLayoutManager().x1(((r) this.h.getAdapter()).C(this.f4131e.d));
            this.j.setVisibility(0);
            this.k.setVisibility(8);
        } else if (calendarSelector == CalendarSelector.DAY) {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
            x(this.f4131e);
        }
    }

    void z() {
        CalendarSelector calendarSelector = this.f;
        if (calendarSelector == CalendarSelector.YEAR) {
            y(CalendarSelector.DAY);
        } else if (calendarSelector == CalendarSelector.DAY) {
            y(CalendarSelector.YEAR);
        }
    }
}
