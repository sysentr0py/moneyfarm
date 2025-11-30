package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$1 extends FunctionReferenceImpl implements Function2<QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction>, ITrackableEvent, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailFragment$PortfolioDetailAdapter$onCreateViewHolder$1(Object obj) {
        super(2, obj, PortfolioDetailFragment.class, "quickActionClickHandler", "quickActionClickHandler(Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction> clickAction, ITrackableEvent iTrackableEvent) {
        invoke2(clickAction, iTrackableEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(QuickActionUIModel.ClickAction<? extends PortfolioCustomClickAction> p0, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortfolioDetailFragment) this.receiver).quickActionClickHandler(p0, iTrackableEvent);
    }
}
