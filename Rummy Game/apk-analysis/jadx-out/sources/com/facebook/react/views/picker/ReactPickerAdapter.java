package com.facebook.react.views.picker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.facebook.infer.annotation.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ReactPickerAdapter extends ArrayAdapter<ReactPickerItem> {
    private Integer mBackgroundColor;
    private final LayoutInflater mInflater;
    private Integer mPrimaryTextColor;

    public ReactPickerAdapter(Context context, List<ReactPickerItem> list) {
        super(context, 0, list);
        Object systemService = context.getSystemService("layout_inflater");
        a.c(systemService);
        this.mInflater = (LayoutInflater) systemService;
    }

    public Integer getBackgroundColor() {
        return this.mBackgroundColor;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return getView(i, view, viewGroup, true);
    }

    public Integer getPrimaryTextColor() {
        return this.mPrimaryTextColor;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return getView(i, view, viewGroup, false);
    }

    public void setBackgroundColor(Integer num) {
        this.mBackgroundColor = num;
        notifyDataSetChanged();
    }

    public void setPrimaryTextColor(Integer num) {
        this.mPrimaryTextColor = num;
        notifyDataSetChanged();
    }

    private View getView(int i, View view, ViewGroup viewGroup, boolean z) {
        Integer num;
        ReactPickerItem item = getItem(i);
        boolean z2 = false;
        if (view == null) {
            view = this.mInflater.inflate(z ? R.layout.simple_spinner_dropdown_item : R.layout.simple_spinner_item, viewGroup, false);
            view.setTag(((TextView) view).getTextColors());
            z2 = true;
        }
        TextView textView = (TextView) view;
        textView.setText(item.label);
        if (z || (num = this.mPrimaryTextColor) == null) {
            Integer num2 = item.color;
            if (num2 != null) {
                textView.setTextColor(num2.intValue());
            } else if (textView.getTag() != null && !z2) {
                textView.setTextColor((ColorStateList) textView.getTag());
            }
        } else {
            textView.setTextColor(num.intValue());
        }
        Integer num3 = this.mBackgroundColor;
        if (num3 != null) {
            textView.setBackgroundColor(num3.intValue());
        }
        return textView;
    }
}
