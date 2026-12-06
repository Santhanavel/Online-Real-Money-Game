package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class l extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f4151e = q.k().getMaximum(4);
    final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d<?> f4152b;
    c c;
    final a d;

    l(k kVar, d<?> dVar, a aVar) {
        this.a = kVar;
        this.f4152b = dVar;
        this.d = aVar;
    }

    private void e(Context context) {
        if (this.c == null) {
            this.c = new c(context);
        }
    }

    int a(int i) {
        return b() + (i - 1);
    }

    int b() {
        return this.a.d();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.a.d() || i > h()) {
            return null;
        }
        return Long.valueOf(this.a.e(i(i)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            k kVar = this.a;
            if (iB >= kVar.f) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i2 = iB + 1;
                textView.setTag(kVar);
                textView.setText(String.valueOf(i2));
                long jE = this.a.e(i2);
                if (this.a.d == k.j().d) {
                    textView.setContentDescription(e.a(jE));
                } else {
                    textView.setContentDescription(e.c(jE));
                }
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        if (!this.d.e().c1(item.longValue())) {
            textView.setEnabled(false);
            this.c.g.d(textView);
            return textView;
        }
        textView.setEnabled(true);
        Iterator<Long> it = this.f4152b.q1().iterator();
        while (it.hasNext()) {
            if (q.a(item.longValue()) == q.a(it.next().longValue())) {
                this.c.f4143b.d(textView);
                return textView;
            }
        }
        if (q.i().getTimeInMillis() == item.longValue()) {
            this.c.c.d(textView);
            return textView;
        }
        this.c.a.d(textView);
        return textView;
    }

    boolean f(int i) {
        return i % this.a.f4150e == 0;
    }

    boolean g(int i) {
        return (i + 1) % this.a.f4150e == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.f + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.a.f4150e;
    }

    int h() {
        return (this.a.d() + this.a.f) - 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    int i(int i) {
        return (i - this.a.d()) + 1;
    }

    boolean j(int i) {
        return i >= b() && i <= h();
    }
}
