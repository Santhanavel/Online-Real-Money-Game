package com.swmansion.rnscreens;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;

/* JADX INFO: compiled from: SearchViewFormatter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    private Integer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f5323b;
    private SearchView c;

    public q(SearchView searchView) {
        kotlin.u.d.l.e(searchView, "searchView");
        this.c = searchView;
    }

    private final ImageView a() {
        return (ImageView) this.c.findViewById(androidx.appcompat.R$id.search_close_btn);
    }

    private final EditText b() {
        View viewFindViewById = this.c.findViewById(androidx.appcompat.R$id.search_src_text);
        if (!(viewFindViewById instanceof EditText)) {
            viewFindViewById = null;
        }
        return (EditText) viewFindViewById;
    }

    private final ImageView c() {
        return (ImageView) this.c.findViewById(androidx.appcompat.R$id.search_button);
    }

    private final View d() {
        return this.c.findViewById(androidx.appcompat.R$id.search_plate);
    }

    public final void e(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            c().setColorFilter(iIntValue);
            a().setColorFilter(iIntValue);
        }
    }

    public final void f(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            EditText editTextB = b();
            if (editTextB != null) {
                editTextB.setHintTextColor(iIntValue);
            }
        }
    }

    public final void g(String str, boolean z) {
        kotlin.u.d.l.e(str, ReactTextInputShadowNode.PROP_PLACEHOLDER);
        if (z) {
            this.c.setQueryHint(str);
            return;
        }
        EditText editTextB = b();
        if (editTextB != null) {
            editTextB.setHint(str);
        }
    }

    public final void h(Integer num) {
        EditText editTextB;
        ColorStateList textColors;
        Integer num2 = this.a;
        if (num == null) {
            if (num2 == null || (editTextB = b()) == null) {
                return;
            }
            editTextB.setTextColor(num2.intValue());
            return;
        }
        if (num2 == null) {
            EditText editTextB2 = b();
            this.a = (editTextB2 == null || (textColors = editTextB2.getTextColors()) == null) ? null : Integer.valueOf(textColors.getDefaultColor());
        }
        EditText editTextB3 = b();
        if (editTextB3 != null) {
            editTextB3.setTextColor(num.intValue());
        }
    }

    public final void i(Integer num) {
        Drawable drawable = this.f5323b;
        if (num != null) {
            if (drawable == null) {
                View viewD = d();
                kotlin.u.d.l.d(viewD, "searchTextPlate");
                this.f5323b = viewD.getBackground();
            }
            d().setBackgroundColor(num.intValue());
            return;
        }
        if (drawable != null) {
            View viewD2 = d();
            kotlin.u.d.l.d(viewD2, "searchTextPlate");
            viewD2.setBackground(drawable);
        }
    }
}
