package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: compiled from: DateSelector.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d<S> extends Parcelable {
    Collection<androidx.core.util.d<Long, Long>> J();

    void K1(long j);

    int Y0(Context context);

    boolean f1();

    Collection<Long> q1();

    S u1();

    String x(Context context);

    View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, n<S> nVar);
}
