package com.moneyfarm.data.mappers.recommendations;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsExAnteSuitabilityReport;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsExAnteSuitabilityReportMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/recommendations/PortfolioRecommendationsExAnteSuitabilityReportMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReport;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioRecommendationsExAnteSuitabilityReportMapper implements Mapper<PortfolioRecommendationsExAnteSuitabilityReport, PortfolioRecommendationsExAnteSuitabilityReportEntity> {

    /* compiled from: PortfolioRecommendationsExAnteSuitabilityReportMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioRecommendationsExAnteSuitabilityReport.Status.values().length];
            try {
                iArr[PortfolioRecommendationsExAnteSuitabilityReport.Status.Accepted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioRecommendationsExAnteSuitabilityReport.Status.Generated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioRecommendationsExAnteSuitabilityReportEntity mapFrom(PortfolioRecommendationsExAnteSuitabilityReport from) {
        PortfolioRecommendationsExAnteSuitabilityReportEntity.Status status;
        Intrinsics.checkNotNullParameter(from, "from");
        String documentId = from.getDocumentId();
        PortfolioRecommendationsExAnteSuitabilityReport.Status status2 = from.getStatus();
        int i = status2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status2.ordinal()];
        if (i == -1) {
            status = PortfolioRecommendationsExAnteSuitabilityReportEntity.Status.Unknown;
        } else if (i == 1) {
            status = PortfolioRecommendationsExAnteSuitabilityReportEntity.Status.Accepted;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            status = PortfolioRecommendationsExAnteSuitabilityReportEntity.Status.Generated;
        }
        return new PortfolioRecommendationsExAnteSuitabilityReportEntity(documentId, status);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioRecommendationsExAnteSuitabilityReport mapTo(PortfolioRecommendationsExAnteSuitabilityReportEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The " + getClass().getSimpleName() + " doesn't support this mapping direction");
    }
}
