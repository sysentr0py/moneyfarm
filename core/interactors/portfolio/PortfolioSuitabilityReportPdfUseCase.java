package com.moneyfarm.core.interactors.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PortfolioSuitabilityReportPdfUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/interactors/portfolio/PortfolioSuitabilityReportPdfUseCase;", "", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/core/Datamanager;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportPdfState;", "documentId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioSuitabilityReportPdfUseCase {
    public static final int $stable = 8;
    private final Datamanager datamanager;

    public PortfolioSuitabilityReportPdfUseCase(Datamanager datamanager) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
    }

    public final Flow<SuitabilityReportPdfState> invoke(String documentId) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        return FlowKt.flow(new PortfolioSuitabilityReportPdfUseCase$invoke$1(this, documentId, null));
    }
}
