package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenOrdersHistoryFilterBinding implements ViewBinding {
    public final ButtonSimple applyButton;
    public final LinearLayout buttonLayout;
    public final ButtonSimple dismissButton;
    public final ScreenOrdersHistoryFilterSectionBinding filterOrderType;
    public final LinkSimple filterReset;
    public final ScreenOrdersHistoryFilterSectionBinding filterStatus;
    public final TextView filterTitle;
    private final LinearLayout rootView;
    public final NestedScrollView scrollableContentMeasuredAtRuntime;

    private ScreenOrdersHistoryFilterBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, LinearLayout linearLayout2, ButtonSimple buttonSimple2, ScreenOrdersHistoryFilterSectionBinding screenOrdersHistoryFilterSectionBinding, LinkSimple linkSimple, ScreenOrdersHistoryFilterSectionBinding screenOrdersHistoryFilterSectionBinding2, TextView textView, NestedScrollView nestedScrollView) {
        this.rootView = linearLayout;
        this.applyButton = buttonSimple;
        this.buttonLayout = linearLayout2;
        this.dismissButton = buttonSimple2;
        this.filterOrderType = screenOrdersHistoryFilterSectionBinding;
        this.filterReset = linkSimple;
        this.filterStatus = screenOrdersHistoryFilterSectionBinding2;
        this.filterTitle = textView;
        this.scrollableContentMeasuredAtRuntime = nestedScrollView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenOrdersHistoryFilterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenOrdersHistoryFilterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_orders_history_filter, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenOrdersHistoryFilterBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.applyButton;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.buttonLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.dismissButton;
                ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                if (buttonSimple2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.filterOrderType))) != null) {
                    ScreenOrdersHistoryFilterSectionBinding bind = ScreenOrdersHistoryFilterSectionBinding.bind(findChildViewById);
                    i = R.id.filterReset;
                    LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                    if (linkSimple != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.filterStatus))) != null) {
                        ScreenOrdersHistoryFilterSectionBinding bind2 = ScreenOrdersHistoryFilterSectionBinding.bind(findChildViewById2);
                        i = R.id.filterTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.scrollableContentMeasuredAtRuntime;
                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                            if (nestedScrollView != null) {
                                return new ScreenOrdersHistoryFilterBinding((LinearLayout) view, buttonSimple, linearLayout, buttonSimple2, bind, linkSimple, bind2, textView, nestedScrollView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
