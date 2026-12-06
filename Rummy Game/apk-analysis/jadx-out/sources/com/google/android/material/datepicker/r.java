package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class r extends RecyclerView.Adapter<b> {
    private final MaterialCalendar<?> d;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    class a implements View.OnClickListener {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.this.d.x(k.b(this.a, r.this.d.r().c));
            r.this.d.y(MaterialCalendar.CalendarSelector.DAY);
        }
    }

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f4157u;

        b(TextView textView) {
            super(textView);
            this.f4157u = textView;
        }
    }

    r(MaterialCalendar<?> materialCalendar) {
        this.d = materialCalendar;
    }

    private View.OnClickListener B(int i) {
        return new a(i);
    }

    int C(int i) {
        return i - this.d.p().i().d;
    }

    int D(int i) {
        return this.d.p().i().d + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void p(b bVar, int i) {
        int iD = D(i);
        String string = bVar.f4157u.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        bVar.f4157u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iD)));
        bVar.f4157u.setContentDescription(String.format(string, Integer.valueOf(iD)));
        c cVarQ = this.d.q();
        Calendar calendarI = q.i();
        com.google.android.material.datepicker.b bVar2 = calendarI.get(1) == iD ? cVarQ.f : cVarQ.d;
        Iterator<Long> it = this.d.s().q1().iterator();
        while (it.hasNext()) {
            calendarI.setTimeInMillis(it.next().longValue());
            if (calendarI.get(1) == iD) {
                bVar2 = cVarQ.f4144e;
            }
        }
        bVar2.d(bVar.f4157u);
        bVar.f4157u.setOnClickListener(B(iD));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b r(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int f() {
        return this.d.p().j();
    }
}
