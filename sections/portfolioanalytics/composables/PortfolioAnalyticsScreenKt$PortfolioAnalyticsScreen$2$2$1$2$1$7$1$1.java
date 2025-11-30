package com.moneyfarm.sections.portfolioanalytics.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioAnalyticsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$2$2$1$2$1$7$1$1 extends FunctionReferenceImpl implements Function1<Set<? extends String>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$2$2$1$2$1$7$1$1(Object obj) {
        super(1, obj, PortfolioInsightViewModel.class, "setSelectedPortfolioIds", "setSelectedPortfolioIds(Ljava/util/Set;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends String> set) {
        invoke2((Set<String>) set);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Set<String> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortfolioInsightViewModel) this.receiver).setSelectedPortfolioIds(p0);
    }
}
