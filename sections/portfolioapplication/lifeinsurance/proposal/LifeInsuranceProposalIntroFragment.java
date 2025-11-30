package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import defpackage.isNotAttached;
import kotlin.Metadata;

/* compiled from: LifeInsuranceProposalIntroFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u0014X\u0094\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0016\u0010\u0017\u001a\u00020\u0014X\u0094\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsuranceProposalIntroFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepIntroFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "<init>", "()V", "viewModel", "", "getViewModel", "()Ljava/lang/Void;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "stepIndex", "", "getStepIndex", "()I", "illustrationRes", "getIllustrationRes", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getTitleKey-JxLJQgU", "Ljava/lang/String;", "markdownKey", "getMarkdownKey-JxLJQgU", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onClickContinue", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceProposalIntroFragment extends AbsLifeInsuranceStepIntroFragment<AbsLifeInsuranceStepViewModel> {
    public static final int $stable = 8;
    private final Void viewModel;
    private final int stepIndex = 1;
    private final int illustrationRes = R.drawable.illustration_create_portfolio;
    private final String titleKey = MfSSmithersKey.INSTANCE.m14153getLifeInsuranceBreadcrumbsProposalTitleJxLJQgU();
    private final String markdownKey = MfSSmithersKey.INSTANCE.m14260getLifeInsuranceOnboardingPageProposalIntroMarkdownJxLJQgU();

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public /* bridge */ /* synthetic */ AbsLifeInsuranceStepViewModel getViewModel() {
        return (AbsLifeInsuranceStepViewModel) getViewModel();
    }

    protected Void getViewModel() {
        return this.viewModel;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14153getLifeInsuranceBreadcrumbsProposalTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment
    public int getStepIndex() {
        return this.stepIndex;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment
    protected int getIllustrationRes() {
        return this.illustrationRes;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment
    /* renamed from: getTitleKey-JxLJQgU, reason: from getter */
    protected String getTitleKey() {
        return this.titleKey;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment
    /* renamed from: getMarkdownKey-JxLJQgU, reason: from getter */
    protected String getMarkdownKey() {
        return this.markdownKey;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment
    public void onClickContinue() {
        String id;
        LifeInsuranceEntity currentLifeInsuranceEntity = getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity == null || (id = currentLifeInsuranceEntity.getId()) == null) {
            return;
        }
        NavigationFlow.goToRoute$default(this, new LifeInsurancePortfolioApplicationRoute.Proposal.PortfolioPreview(id), null, 2, null);
    }
}
