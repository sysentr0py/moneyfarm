package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.FadingToolbar;
import com.moneyfarm.ui.StickyCTAs;

/* loaded from: classes9.dex */
public final class ScreenThematicsPortfolioUnlockStepBinding implements ViewBinding {
    public final NotificationView alertThreshold;
    public final ImageView illustration;
    public final LinkSimple linkWhy;
    private final ConstraintLayout rootView;
    public final RecyclerView rvEligibilityCriteria;
    public final NestedScrollView scrollView;
    public final StickyCTAs stickyCtas;
    public final TextView subtitle;
    public final TextView title;
    public final FadingToolbar toolbar;

    private ScreenThematicsPortfolioUnlockStepBinding(ConstraintLayout constraintLayout, NotificationView notificationView, ImageView imageView, LinkSimple linkSimple, RecyclerView recyclerView, NestedScrollView nestedScrollView, StickyCTAs stickyCTAs, TextView textView, TextView textView2, FadingToolbar fadingToolbar) {
        this.rootView = constraintLayout;
        this.alertThreshold = notificationView;
        this.illustration = imageView;
        this.linkWhy = linkSimple;
        this.rvEligibilityCriteria = recyclerView;
        this.scrollView = nestedScrollView;
        this.stickyCtas = stickyCTAs;
        this.subtitle = textView;
        this.title = textView2;
        this.toolbar = fadingToolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsPortfolioUnlockStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsPortfolioUnlockStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_portfolio_unlock_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsPortfolioUnlockStepBinding bind(View view) {
        int i = R.id.alertThreshold;
        NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
        if (notificationView != null) {
            i = R.id.illustration;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.linkWhy;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null) {
                    i = R.id.rvEligibilityCriteria;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.scrollView;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollView != null) {
                            i = R.id.stickyCtas;
                            StickyCTAs stickyCTAs = (StickyCTAs) ViewBindings.findChildViewById(view, i);
                            if (stickyCTAs != null) {
                                i = R.id.subtitle;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.toolbar;
                                        FadingToolbar fadingToolbar = (FadingToolbar) ViewBindings.findChildViewById(view, i);
                                        if (fadingToolbar != null) {
                                            return new ScreenThematicsPortfolioUnlockStepBinding((ConstraintLayout) view, notificationView, imageView, linkSimple, recyclerView, nestedScrollView, stickyCTAs, textView, textView2, fadingToolbar);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
