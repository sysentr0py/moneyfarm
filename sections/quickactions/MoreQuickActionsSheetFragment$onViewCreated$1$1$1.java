package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [CustomActionType] */
/* compiled from: MoreQuickActionsSheetFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class MoreQuickActionsSheetFragment$onViewCreated$1$1$1<CustomActionType> extends FunctionReferenceImpl implements Function2<QuickActionUIModel.ClickAction<? extends CustomActionType>, ITrackableEvent, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MoreQuickActionsSheetFragment$onViewCreated$1$1$1(Object obj) {
        super(2, obj, MoreQuickActionsSheetFragment.class, "quickActionClickHandler", "quickActionClickHandler(Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Object obj, ITrackableEvent iTrackableEvent) {
        invoke((QuickActionUIModel.ClickAction) obj, iTrackableEvent);
        return Unit.INSTANCE;
    }

    public final void invoke(QuickActionUIModel.ClickAction<? extends CustomActionType> p0, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MoreQuickActionsSheetFragment) this.receiver).quickActionClickHandler(p0, iTrackableEvent);
    }
}
