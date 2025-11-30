package com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceFundsAddedFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\f\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u000e\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/funding/LifeInsuranceFundsAddedFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceStepCompletedFragment;", "<init>", "()V", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getTitleKey-JxLJQgU", "Ljava/lang/String;", "markdownKey", "getMarkdownKey-JxLJQgU", "ctaKey", "getCtaKey-JxLJQgU", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCtaClick", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceFundsAddedFragment extends LifeInsuranceStepCompletedFragment {
    public static final int $stable = 8;
    private final String titleKey = MfSSmithersKey.INSTANCE.m14230getLifeInsuranceOnboardingPageFundsAddedTitleJxLJQgU();
    private final String markdownKey = MfSSmithersKey.INSTANCE.m14229getLifeInsuranceOnboardingPageFundsAddedMarkdownJxLJQgU();
    private final String ctaKey = MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU();

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment, com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14149getLifeInsuranceBreadcrumbsAddFundsTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    /* renamed from: getTitleKey-JxLJQgU, reason: from getter */
    protected String getTitleKey() {
        return this.titleKey;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    /* renamed from: getMarkdownKey-JxLJQgU, reason: from getter */
    protected String getMarkdownKey() {
        return this.markdownKey;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    /* renamed from: getCtaKey-JxLJQgU, reason: from getter */
    protected String getCtaKey() {
        return this.ctaKey;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    public void onCtaClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AppRouter.navigateTo$default(getAppRouter(), view.getContext(), new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
    }
}
