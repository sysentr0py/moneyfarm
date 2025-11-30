package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class InvestmentsFragment$initAdapter$1$onCreateViewHolder$1 extends FunctionReferenceImpl implements Function2<QuickActionUIModel.ClickAction<? extends InvestmentsCustomClickAction>, ITrackableEvent, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InvestmentsFragment$initAdapter$1$onCreateViewHolder$1(Object obj) {
        super(2, obj, InvestmentsFragment.class, "quickActionClickHandler", "quickActionClickHandler(Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(QuickActionUIModel.ClickAction<? extends InvestmentsCustomClickAction> clickAction, ITrackableEvent iTrackableEvent) {
        invoke2(clickAction, iTrackableEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(QuickActionUIModel.ClickAction<? extends InvestmentsCustomClickAction> p0, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InvestmentsFragment) this.receiver).quickActionClickHandler(p0, iTrackableEvent);
    }
}
