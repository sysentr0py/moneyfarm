package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.segment.SegmentView;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewSwitcherBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final LinearLayout stickySwitcher;
    public final TextView stickySwitcherHeading;
    public final SegmentView stickySwitcherSegmentView;

    private ScreenPortfolioPreviewSwitcherBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, SegmentView segmentView) {
        this.rootView = linearLayout;
        this.stickySwitcher = linearLayout2;
        this.stickySwitcherHeading = textView;
        this.stickySwitcherSegmentView = segmentView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewSwitcherBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewSwitcherBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_switcher, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewSwitcherBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.stickySwitcherHeading;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.stickySwitcherSegmentView;
            SegmentView segmentView = (SegmentView) ViewBindings.findChildViewById(view, i);
            if (segmentView != null) {
                return new ScreenPortfolioPreviewSwitcherBinding(linearLayout, linearLayout, textView, segmentView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
