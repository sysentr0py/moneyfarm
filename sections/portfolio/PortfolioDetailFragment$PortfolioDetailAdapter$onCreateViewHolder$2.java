package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolio.PortfolioDetailFragment;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$2 extends FunctionReferenceImpl implements Function1<List<? extends QuickActionUIModel<PortfolioCustomClickAction>>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$2(Object obj) {
        super(1, obj, PortfolioDetailFragment.PortfolioDetailAdapter.class, "showCollapsedActions", "showCollapsedActions(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends QuickActionUIModel<PortfolioCustomClickAction>> list) {
        invoke2((List<QuickActionUIModel<PortfolioCustomClickAction>>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<QuickActionUIModel<PortfolioCustomClickAction>> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortfolioDetailFragment.PortfolioDetailAdapter) this.receiver).showCollapsedActions(p0);
    }
}
