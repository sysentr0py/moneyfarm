package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.TimeFrame;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PortfolioDetailViewModel$mPortfolioChartLiveData$2$1 extends FunctionReferenceImpl implements Function1<TimeFrame, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailViewModel$mPortfolioChartLiveData$2$1(Object obj) {
        super(1, obj, PortfolioDetailViewModel.class, "onChartTimeFrameChange", "onChartTimeFrameChange(Lcom/moneyfarm/ui/models/TimeFrame;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TimeFrame timeFrame) {
        invoke2(timeFrame);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TimeFrame p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortfolioDetailViewModel) this.receiver).onChartTimeFrameChange(p0);
    }
}
