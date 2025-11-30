package com.moneyfarm.sections.portfolioUnlock;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity;
import com.moneyfarm.sections.thematics.models.EligibilityCriteria;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioUnlockViewModel.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001e\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u0015X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolioUnlock/PortfolioUnlockViewModel;", "Landroidx/lifecycle/ViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "mCriteria", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/moneyfarm/sections/thematics/models/EligibilityCriteria;", "criteria", "Landroidx/lifecycle/LiveData;", "getCriteria", "()Landroidx/lifecycle/LiveData;", "mShowContactUsButton", "", "showContactUsButton", "getShowContactUsButton", "minRiskLevel", "", "getMinRiskLevel", "()I", "", "portfolioLevel", "investmentAllocation", "", "isTimeHorizonShort", "checkContactUs", "trackActionToRecommendationReview", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioUnlockViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<List<EligibilityCriteria>> mCriteria;
    private final MutableLiveData<Boolean> mShowContactUsButton;
    private final int minRiskLevel;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public PortfolioUnlockViewModel(Trackers trackers, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.trackers = trackers;
        this.userDataSource = userDataSource;
        this.mCriteria = new MutableLiveData<>();
        this.mShowContactUsButton = new MutableLiveData<>();
        this.minRiskLevel = 3;
    }

    public final LiveData<List<EligibilityCriteria>> getCriteria() {
        return this.mCriteria;
    }

    public final LiveData<Boolean> getShowContactUsButton() {
        return this.mShowContactUsButton;
    }

    public final int getMinRiskLevel() {
        return this.minRiskLevel;
    }

    public final void getCriteria(int portfolioLevel, String investmentAllocation, boolean isTimeHorizonShort) {
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        MutableLiveData<List<EligibilityCriteria>> mutableLiveData = this.mCriteria;
        EligibilityCriteria[] eligibilityCriteriaArr = new EligibilityCriteria[3];
        eligibilityCriteriaArr[0] = new EligibilityCriteria(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17447getThematicsPageUnlockPortfolioCriteriaRiskLevelJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, this.minRiskLevel)), portfolioLevel >= this.minRiskLevel);
        eligibilityCriteriaArr[1] = new EligibilityCriteria(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17446x67a65dd9(), new MfSParam[0]), Intrinsics.areEqual(investmentAllocation, PortfolioUnlockActivity.PortfolioUnlockFragment.MANAGED_STRING_KEY));
        eligibilityCriteriaArr[2] = new EligibilityCriteria(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17448getThematicsPageUnlockPortfolioCriteriaTimeHorizonJxLJQgU(), new MfSParam[0]), !isTimeHorizonShort);
        mutableLiveData.setValue(CollectionsKt.sortedWith(CollectionsKt.listOf((Object[]) eligibilityCriteriaArr), ComparisonsKt.compareBy(new Function1() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable criteria$lambda$0;
                criteria$lambda$0 = PortfolioUnlockViewModel.getCriteria$lambda$0((EligibilityCriteria) obj);
                return criteria$lambda$0;
            }
        }, new Function1() { // from class: com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable criteria$lambda$1;
                criteria$lambda$1 = PortfolioUnlockViewModel.getCriteria$lambda$1((EligibilityCriteria) obj);
                return criteria$lambda$1;
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable getCriteria$lambda$0(EligibilityCriteria it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.getRespected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable getCriteria$lambda$1(EligibilityCriteria it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final void checkContactUs() {
        this.mShowContactUsButton.postValue(Boolean.valueOf(FeatureProviders.INSTANCE.isEnabled(new Feature.ThematicContactUs())));
    }

    public final void trackActionToRecommendationReview() {
        this.trackers.trackEvent(new TrackableEvent.UnlockPortfolioToRecommendationReview());
    }
}
