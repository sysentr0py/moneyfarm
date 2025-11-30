package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewBinding implements ViewBinding {
    public final FrameLayout innerStickyTabHolder;
    public final NotificationView notificationMigrationSipp;
    public final NotificationView notificationPortfolioIsDraft;
    public final ScreenPortfolioPreviewComponentsBreakdownBinding portfolioComponentsBreakdown;
    public final ScreenPortfolioPreviewCompositionBinding portfolioPreviewComposition;
    public final ScreenPortfolioPreviewCostsAndChargesBinding portfolioPreviewCostsAndCharges;
    public final ScreenPortfolioPreviewDetailsBinding portfolioPreviewDetails;
    public final LinearLayout portfolioPreviewNotificationArea;
    public final ScreenPortfolioPreviewPackagesBinding portfolioPreviewPackages;
    public final ScreenPortfolioPreviewPerformanceBinding portfolioPreviewPerformance;
    public final ScreenPortfolioPreviewStoryBinding portfolioPreviewStoryAdvantagesByProductType;
    public final ScreenPortfolioPreviewStoryBinding portfolioPreviewStoryAdvantagesMfm;
    public final ScreenPortfolioPreviewSupportBinding portfolioPreviewSupport;
    public final ScreenPortfolioPreviewSwitcherBinding portfolioPreviewSwitcher;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewBinding(LinearLayout linearLayout, FrameLayout frameLayout, NotificationView notificationView, NotificationView notificationView2, ScreenPortfolioPreviewComponentsBreakdownBinding screenPortfolioPreviewComponentsBreakdownBinding, ScreenPortfolioPreviewCompositionBinding screenPortfolioPreviewCompositionBinding, ScreenPortfolioPreviewCostsAndChargesBinding screenPortfolioPreviewCostsAndChargesBinding, ScreenPortfolioPreviewDetailsBinding screenPortfolioPreviewDetailsBinding, LinearLayout linearLayout2, ScreenPortfolioPreviewPackagesBinding screenPortfolioPreviewPackagesBinding, ScreenPortfolioPreviewPerformanceBinding screenPortfolioPreviewPerformanceBinding, ScreenPortfolioPreviewStoryBinding screenPortfolioPreviewStoryBinding, ScreenPortfolioPreviewStoryBinding screenPortfolioPreviewStoryBinding2, ScreenPortfolioPreviewSupportBinding screenPortfolioPreviewSupportBinding, ScreenPortfolioPreviewSwitcherBinding screenPortfolioPreviewSwitcherBinding) {
        this.rootView = linearLayout;
        this.innerStickyTabHolder = frameLayout;
        this.notificationMigrationSipp = notificationView;
        this.notificationPortfolioIsDraft = notificationView2;
        this.portfolioComponentsBreakdown = screenPortfolioPreviewComponentsBreakdownBinding;
        this.portfolioPreviewComposition = screenPortfolioPreviewCompositionBinding;
        this.portfolioPreviewCostsAndCharges = screenPortfolioPreviewCostsAndChargesBinding;
        this.portfolioPreviewDetails = screenPortfolioPreviewDetailsBinding;
        this.portfolioPreviewNotificationArea = linearLayout2;
        this.portfolioPreviewPackages = screenPortfolioPreviewPackagesBinding;
        this.portfolioPreviewPerformance = screenPortfolioPreviewPerformanceBinding;
        this.portfolioPreviewStoryAdvantagesByProductType = screenPortfolioPreviewStoryBinding;
        this.portfolioPreviewStoryAdvantagesMfm = screenPortfolioPreviewStoryBinding2;
        this.portfolioPreviewSupport = screenPortfolioPreviewSupportBinding;
        this.portfolioPreviewSwitcher = screenPortfolioPreviewSwitcherBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.innerStickyTabHolder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.notificationMigrationSipp;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                i = R.id.notificationPortfolioIsDraft;
                NotificationView notificationView2 = (NotificationView) ViewBindings.findChildViewById(view, i);
                if (notificationView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.portfolioComponentsBreakdown))) != null) {
                    ScreenPortfolioPreviewComponentsBreakdownBinding bind = ScreenPortfolioPreviewComponentsBreakdownBinding.bind(findChildViewById);
                    i = R.id.portfolioPreviewComposition;
                    View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById3 != null) {
                        ScreenPortfolioPreviewCompositionBinding bind2 = ScreenPortfolioPreviewCompositionBinding.bind(findChildViewById3);
                        i = R.id.portfolioPreviewCostsAndCharges;
                        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById4 != null) {
                            ScreenPortfolioPreviewCostsAndChargesBinding bind3 = ScreenPortfolioPreviewCostsAndChargesBinding.bind(findChildViewById4);
                            i = R.id.portfolioPreviewDetails;
                            View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById5 != null) {
                                ScreenPortfolioPreviewDetailsBinding bind4 = ScreenPortfolioPreviewDetailsBinding.bind(findChildViewById5);
                                i = R.id.portfolioPreviewNotificationArea;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.portfolioPreviewPackages))) != null) {
                                    ScreenPortfolioPreviewPackagesBinding bind5 = ScreenPortfolioPreviewPackagesBinding.bind(findChildViewById2);
                                    i = R.id.portfolioPreviewPerformance;
                                    View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                    if (findChildViewById6 != null) {
                                        ScreenPortfolioPreviewPerformanceBinding bind6 = ScreenPortfolioPreviewPerformanceBinding.bind(findChildViewById6);
                                        i = R.id.portfolioPreviewStoryAdvantagesByProductType;
                                        View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                                        if (findChildViewById7 != null) {
                                            ScreenPortfolioPreviewStoryBinding bind7 = ScreenPortfolioPreviewStoryBinding.bind(findChildViewById7);
                                            i = R.id.portfolioPreviewStoryAdvantagesMfm;
                                            View findChildViewById8 = ViewBindings.findChildViewById(view, i);
                                            if (findChildViewById8 != null) {
                                                ScreenPortfolioPreviewStoryBinding bind8 = ScreenPortfolioPreviewStoryBinding.bind(findChildViewById8);
                                                i = R.id.portfolioPreviewSupport;
                                                View findChildViewById9 = ViewBindings.findChildViewById(view, i);
                                                if (findChildViewById9 != null) {
                                                    ScreenPortfolioPreviewSupportBinding bind9 = ScreenPortfolioPreviewSupportBinding.bind(findChildViewById9);
                                                    i = R.id.portfolioPreviewSwitcher;
                                                    View findChildViewById10 = ViewBindings.findChildViewById(view, i);
                                                    if (findChildViewById10 != null) {
                                                        return new ScreenPortfolioPreviewBinding((LinearLayout) view, frameLayout, notificationView, notificationView2, bind, bind2, bind3, bind4, linearLayout, bind5, bind6, bind7, bind8, bind9, ScreenPortfolioPreviewSwitcherBinding.bind(findChildViewById10));
                                                    }
                                                }
                                            }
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
