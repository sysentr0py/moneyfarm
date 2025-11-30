package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewDetailsBlockBinding implements ViewBinding {
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewDetailsBlockBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewDetailsBlockBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewDetailsBlockBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_details_block, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewDetailsBlockBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new ScreenPortfolioPreviewDetailsBlockBinding((LinearLayout) view);
    }
}
