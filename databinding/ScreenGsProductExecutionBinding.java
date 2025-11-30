package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;

/* loaded from: classes9.dex */
public final class ScreenGsProductExecutionBinding implements ViewBinding {
    public final ButtonSimple productExecutionCta;
    public final HeaderIcon productExecutionHeader;
    private final LinearLayout rootView;

    private ScreenGsProductExecutionBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderIcon headerIcon) {
        this.rootView = linearLayout;
        this.productExecutionCta = buttonSimple;
        this.productExecutionHeader = headerIcon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenGsProductExecutionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenGsProductExecutionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_gs_product_execution, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenGsProductExecutionBinding bind(View view) {
        int i = R.id.product_execution_cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.product_execution_header;
            HeaderIcon headerIcon = (HeaderIcon) ViewBindings.findChildViewById(view, i);
            if (headerIcon != null) {
                return new ScreenGsProductExecutionBinding((LinearLayout) view, buttonSimple, headerIcon);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
