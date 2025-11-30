package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LizardPageHeader;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceQuestionnaireFilledFragment.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\tX\u0094\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00148TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/questionnaire/LifeInsuranceQuestionnaireFilledFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceStepCompletedFragment;", "<init>", "()V", "illustration", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration$Drawable;", "getIllustration", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration$Drawable;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "markdownKey", "getMarkdownKey-JxLJQgU", "ctaKey", "getCtaKey-JxLJQgU", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "toolbarTitle", "", "getToolbarTitle", "onCtaClick", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceQuestionnaireFilledFragment extends LifeInsuranceStepCompletedFragment {
    public static final int $stable = 8;
    private final LizardPageHeader.Illustration.Drawable illustration = new LizardPageHeader.Illustration.Drawable(R.drawable.mf_clock_illustration);
    private final String titleKey = MfSSmithersKey.INSTANCE.m14272getLifeInsuranceOnboardingPageQuestionnaireFilledTitleJxLJQgU();
    private final String markdownKey = MfSSmithersKey.INSTANCE.m14271x6344dfc8();
    private final String ctaKey = MfSSmithersKey.INSTANCE.m14270getLifeInsuranceOnboardingPageQuestionnaireFilledCtaJxLJQgU();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    public LizardPageHeader.Illustration.Drawable getIllustration() {
        return this.illustration;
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

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment, com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14154getLifeInsuranceBreadcrumbsQuestionnaireTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment
    public void onCtaClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        trackEvent(new TrackableEvent.InsuranceQuestionnaireDashboard());
        AppRouter.navigateTo$default(getAppRouter(), view.getContext(), new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
    }
}
