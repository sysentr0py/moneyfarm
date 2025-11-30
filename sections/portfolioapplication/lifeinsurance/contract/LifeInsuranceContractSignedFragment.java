package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceContractSignedFragment.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\f\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u000e\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0011X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractSignedFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceStepCompletedFragment;", "<init>", "()V", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getTitleKey-JxLJQgU", "Ljava/lang/String;", "markdownKey", "getMarkdownKey-JxLJQgU", "ctaKey", "getCtaKey-JxLJQgU", "showContactUs", "", "getShowContactUs", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCtaClick", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceContractSignedFragment extends LifeInsuranceStepCompletedFragment {
    public static final int $stable = 8;
    private final boolean showContactUs;
    private final String titleKey = MfSSmithersKey.INSTANCE.m14209getLifeInsuranceOnboardingPageContractSignedTitleJxLJQgU();
    private final String markdownKey = MfSSmithersKey.INSTANCE.m14208getLifeInsuranceOnboardingPageContractSignedMarkdownJxLJQgU();
    private final String ctaKey = MfSSmithersKey.INSTANCE.m14207getLifeInsuranceOnboardingPageContractSignedCtaAddFundsJxLJQgU();

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment, com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14151getLifeInsuranceBreadcrumbsContractTitleJxLJQgU(), new MfSParam[0]);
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

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    protected boolean getShowContactUs() {
        return this.showContactUs;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    public void onCtaClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        NavigationFlow.goToRoute$default(this, LifeInsurancePortfolioApplicationRoute.Funding.INSTANCE, null, 2, null);
    }
}
