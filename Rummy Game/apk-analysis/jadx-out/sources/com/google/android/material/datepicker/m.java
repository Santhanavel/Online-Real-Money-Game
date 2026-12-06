package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.w;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class m extends RecyclerView.Adapter<b> {
    private final com.google.android.material.datepicker.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d<?> f4153e;
    private final MaterialCalendar.k f;
    private final int g;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    class a implements AdapterView.OnItemClickListener {
        final /* synthetic */ MaterialCalendarGridView a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.a.getAdapter().j(i)) {
                m.this.f.a(this.a.getAdapter().getItem(i).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f4155u;
        final MaterialCalendarGridView v;

        b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
            this.f4155u = textView;
            w.q0(textView, true);
            this.v = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
            if (z) {
                return;
            }
            this.f4155u.setVisibility(8);
        }
    }

    m(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, MaterialCalendar.k kVar) {
        k kVarI = aVar.i();
        k kVarF = aVar.f();
        k kVarH = aVar.h();
        if (kVarI.compareTo(kVarH) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (kVarH.compareTo(kVarF) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.g = (l.f4151e * MaterialCalendar.t(context)) + (h.J(context) ? MaterialCalendar.t(context) : 0);
        this.d = aVar;
        this.f4153e = dVar;
        this.f = kVar;
        y(true);
    }

    k B(int i) {
        return this.d.i().h(i);
    }

    CharSequence C(int i) {
        return B(i).f();
    }

    int D(k kVar) {
        return this.d.i().i(kVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void p(b bVar, int i) {
        k kVarH = this.d.i().h(i);
        bVar.f4155u.setText(kVarH.f());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.v.findViewById(R$id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !kVarH.equals(materialCalendarGridView.getAdapter().a)) {
            l lVar = new l(kVarH, this.f4153e, this.d);
            materialCalendarGridView.setNumColumns(kVarH.f4150e);
            materialCalendarGridView.setAdapter((ListAdapter) lVar);
        } else {
            materialCalendarGridView.getAdapter().notifyDataSetChanged();
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b r(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!h.J(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.g));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int f() {
        return this.d.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long g(int i) {
        return this.d.i().h(i).g();
    }
}
