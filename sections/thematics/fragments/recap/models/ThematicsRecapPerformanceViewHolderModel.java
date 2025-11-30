package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceInfo;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapPerformanceViewHolderModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapPerformanceViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "expectedProjections", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "expectationText", "", "footerContributionText", "pastPerformance", "", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "pastPerformanceFooterText", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getExpectedProjections", "()Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "getExpectationText", "()Ljava/lang/String;", "getFooterContributionText", "getPastPerformance", "()Ljava/util/List;", "getPastPerformanceFooterText", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapPerformanceViewHolderModel extends AbsThematicsRecapViewHolderModel {
    public static final int $stable = 8;
    private final String expectationText;
    private final PerformanceInfo expectedProjections;
    private final String footerContributionText;
    private final List<PerformanceHistory> pastPerformance;
    private final String pastPerformanceFooterText;

    public /* synthetic */ ThematicsRecapPerformanceViewHolderModel(ViewHolderState viewHolderState, PerformanceInfo performanceInfo, String str, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? null : performanceInfo, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? "" : str3);
    }

    public final PerformanceInfo getExpectedProjections() {
        return this.expectedProjections;
    }

    public final String getExpectationText() {
        return this.expectationText;
    }

    public final String getFooterContributionText() {
        return this.footerContributionText;
    }

    public final List<PerformanceHistory> getPastPerformance() {
        return this.pastPerformance;
    }

    public final String getPastPerformanceFooterText() {
        return this.pastPerformanceFooterText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapPerformanceViewHolderModel(ViewHolderState state, PerformanceInfo performanceInfo, String expectationText, String footerContributionText, List<PerformanceHistory> pastPerformance, String pastPerformanceFooterText) {
        super(state, 2, "performance", ThematicsViewHolderType.Performance.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17414getThematicsPagePortfolioRecapPerformanceTitleJxLJQgU(), new MfSParam[0]), null);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(expectationText, "expectationText");
        Intrinsics.checkNotNullParameter(footerContributionText, "footerContributionText");
        Intrinsics.checkNotNullParameter(pastPerformance, "pastPerformance");
        Intrinsics.checkNotNullParameter(pastPerformanceFooterText, "pastPerformanceFooterText");
        this.expectedProjections = performanceInfo;
        this.expectationText = expectationText;
        this.footerContributionText = footerContributionText;
        this.pastPerformance = pastPerformance;
        this.pastPerformanceFooterText = pastPerformanceFooterText;
    }
}
