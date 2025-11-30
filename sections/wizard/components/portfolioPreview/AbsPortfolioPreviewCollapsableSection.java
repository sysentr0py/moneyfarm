package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPortfolioPreviewCollapsableSection.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0004J(\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0004J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "", "<init>", "()V", "showLess", "", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/View;", "collapsed", "expanded", "headerCTA", "Landroid/widget/TextView;", "showMore", "showDetail", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "toolbarTitle", "", "detailView", "hideDetail", "detailLayer", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showLess(final View container, final View collapsed, final View expanded, final TextView headerCTA) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(collapsed, "collapsed");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(headerCTA, "headerCTA");
        headerCTA.setClickable(false);
        headerCTA.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17788getWizardComponentPortfolioPreviewCtaExpandJxLJQgU(), new MfSParam[0]));
        headerCTA.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AbsPortfolioPreviewCollapsableSection.showLess$lambda$3$lambda$2(collapsed, expanded, container, headerCTA, this, headerCTA);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLess$lambda$3$lambda$2(final View view, final View view2, final View view3, final TextView textView, final AbsPortfolioPreviewCollapsableSection absPortfolioPreviewCollapsableSection, final TextView textView2) {
        isNotAttached.animateAccordion$default(view, view2, view3, 0L, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showLess$lambda$3$lambda$2$lambda$1;
                showLess$lambda$3$lambda$2$lambda$1 = AbsPortfolioPreviewCollapsableSection.showLess$lambda$3$lambda$2$lambda$1(textView, absPortfolioPreviewCollapsableSection, view3, view, view2, textView2);
                return showLess$lambda$3$lambda$2$lambda$1;
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLess$lambda$3$lambda$2$lambda$1(TextView textView, final AbsPortfolioPreviewCollapsableSection absPortfolioPreviewCollapsableSection, final View view, final View view2, final View view3, final TextView textView2) {
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                AbsPortfolioPreviewCollapsableSection.this.showMore(view, view2, view3, textView2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMore(final View container, final View collapsed, final View expanded, final TextView headerCTA) {
        headerCTA.setClickable(false);
        headerCTA.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17787getWizardComponentPortfolioPreviewCtaCollapseJxLJQgU(), new MfSParam[0]));
        isNotAttached.animateAccordion$default(expanded, collapsed, container, 0L, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showMore$lambda$6$lambda$5;
                showMore$lambda$6$lambda$5 = AbsPortfolioPreviewCollapsableSection.showMore$lambda$6$lambda$5(headerCTA, this, container, collapsed, expanded, headerCTA);
                return showMore$lambda$6$lambda$5;
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMore$lambda$6$lambda$5(TextView textView, final AbsPortfolioPreviewCollapsableSection absPortfolioPreviewCollapsableSection, final View view, final View view2, final View view3, final TextView textView2) {
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                AbsPortfolioPreviewCollapsableSection.this.showLess(view, view2, view3, textView2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showDetail(final Fragment fragment, String toolbarTitle, View detailView) {
        final View view;
        FragmentActivity requireActivity;
        final Toolbar toolbar;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(detailView, "detailView");
        View requireView = fragment.requireView();
        final ViewGroup viewGroup = (ViewGroup) requireView.findViewById(R.id.detailLayer);
        PortfolioPreviewPage portfolioPreviewPage = fragment instanceof PortfolioPreviewPage ? (PortfolioPreviewPage) fragment : null;
        if (portfolioPreviewPage == null || (requireActivity = portfolioPreviewPage.requireActivity()) == null || (toolbar = (Toolbar) requireActivity.findViewById(R.id.toolbar)) == null) {
            view = detailView;
        } else {
            final CharSequence title = toolbar.getTitle();
            final Drawable navigationIcon = toolbar.getNavigationIcon();
            view = detailView;
            ((PortfolioPreviewPage) fragment).setOverriddenOnBackPressed(new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit showDetail$lambda$13$lambda$12$lambda$9$lambda$7;
                    showDetail$lambda$13$lambda$12$lambda$9$lambda$7 = AbsPortfolioPreviewCollapsableSection.showDetail$lambda$13$lambda$12$lambda$9$lambda$7(Toolbar.this, title, navigationIcon, this, viewGroup, view, fragment);
                    return showDetail$lambda$13$lambda$12$lambda$9$lambda$7;
                }
            });
            toolbar.setTitle(toolbarTitle);
            toolbar.setNavigationIcon(R.drawable.ic_navigation_back);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbsPortfolioPreviewCollapsableSection.showDetail$lambda$13$lambda$12$lambda$9$lambda$8(Fragment.this, view2);
                }
            });
        }
        view.setVisibility(4);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        Animation loadAnimation = AnimationUtils.loadAnimation(requireView.getContext(), R.anim.enter_right_no_fade_300);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$showDetail$1$1$3$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                view.setVisibility(0);
            }
        });
        view.startAnimation(loadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDetail$lambda$13$lambda$12$lambda$9$lambda$7(Toolbar toolbar, CharSequence charSequence, Drawable drawable, AbsPortfolioPreviewCollapsableSection absPortfolioPreviewCollapsableSection, ViewGroup viewGroup, View view, Fragment fragment) {
        toolbar.setTitle(charSequence);
        toolbar.setNavigationIcon(drawable);
        Intrinsics.checkNotNull(viewGroup);
        absPortfolioPreviewCollapsableSection.hideDetail(viewGroup, view);
        MfAbsFragment.INSTANCE.setupToolbarNavigationClickListener(fragment, toolbar);
        ((PortfolioPreviewPage) fragment).setOverriddenOnBackPressed(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDetail$lambda$13$lambda$12$lambda$9$lambda$8(Fragment fragment, View view) {
        Function0<Unit> overriddenOnBackPressed = ((PortfolioPreviewPage) fragment).getOverriddenOnBackPressed();
        if (overriddenOnBackPressed != null) {
            overriddenOnBackPressed.invoke();
        }
    }

    private final void hideDetail(final ViewGroup detailLayer, View detailView) {
        Animation loadAnimation = AnimationUtils.loadAnimation(detailView.getContext(), R.anim.exit_right_no_fade_300);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.AbsPortfolioPreviewCollapsableSection$hideDetail$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                detailLayer.removeAllViews();
            }
        });
        detailView.startAnimation(loadAnimation);
    }
}
