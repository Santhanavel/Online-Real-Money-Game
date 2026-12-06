package com.facebook.react.modules.datepicker;

import android.R;
import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.d;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: DatePickerDialogFragment.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ValidFragment"})
public class a extends d {
    private DatePickerDialog.OnDateSetListener q;
    private DialogInterface.OnDismissListener r;

    /* JADX INFO: renamed from: com.facebook.react.modules.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DatePickerDialogFragment.java */
    static /* synthetic */ class C0192a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DatePickerMode.values().length];
            a = iArr;
            try {
                iArr[DatePickerMode.CALENDAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DatePickerMode.SPINNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DatePickerMode.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00be  */
    static Dialog u(Bundle bundle, Context context, DatePickerDialog.OnDateSetListener onDateSetListener) {
        b bVar;
        DatePicker datePicker;
        Calendar calendar = Calendar.getInstance();
        if (bundle != null && bundle.containsKey("date")) {
            calendar.setTimeInMillis(bundle.getLong("date"));
        }
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        DatePickerMode datePickerModeValueOf = DatePickerMode.DEFAULT;
        b bVar2 = null;
        if (bundle != null && bundle.getString("mode", null) != null) {
            datePickerModeValueOf = DatePickerMode.valueOf(bundle.getString("mode").toUpperCase(Locale.US));
        }
        int i4 = C0192a.a[datePickerModeValueOf.ordinal()];
        if (i4 == 1) {
            bVar = new b(context, context.getResources().getIdentifier("CalendarDatePickerDialog", "style", context.getPackageName()), onDateSetListener, i, i2, i3);
        } else {
            if (i4 != 2) {
                if (i4 == 3) {
                    bVar = new b(context, onDateSetListener, i, i2, i3);
                }
                datePicker = bVar2.getDatePicker();
                if (bundle == null && bundle.containsKey("minDate")) {
                    calendar.setTimeInMillis(bundle.getLong("minDate"));
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    datePicker.setMinDate(calendar.getTimeInMillis());
                } else {
                    datePicker.setMinDate(-2208988800001L);
                }
                if (bundle != null && bundle.containsKey("maxDate")) {
                    calendar.setTimeInMillis(bundle.getLong("maxDate"));
                    calendar.set(11, 23);
                    calendar.set(12, 59);
                    calendar.set(13, 59);
                    calendar.set(14, 999);
                    datePicker.setMaxDate(calendar.getTimeInMillis());
                }
                return bVar2;
            }
            bVar = new b(context, R.style.Theme.Holo.Light.Dialog, onDateSetListener, i, i2, i3);
            bVar.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        bVar2 = bVar;
        datePicker = bVar2.getDatePicker();
        if (bundle == null) {
            datePicker.setMinDate(-2208988800001L);
        } else {
            datePicker.setMinDate(-2208988800001L);
        }
        if (bundle != null) {
            calendar.setTimeInMillis(bundle.getLong("maxDate"));
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 999);
            datePicker.setMaxDate(calendar.getTimeInMillis());
        }
        return bVar2;
    }

    @Override // androidx.fragment.app.d
    public Dialog l(Bundle bundle) {
        return u(getArguments(), getActivity(), this.q);
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.r;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    void v(DatePickerDialog.OnDateSetListener onDateSetListener) {
        this.q = onDateSetListener;
    }

    void w(DialogInterface.OnDismissListener onDismissListener) {
        this.r = onDismissListener;
    }
}
