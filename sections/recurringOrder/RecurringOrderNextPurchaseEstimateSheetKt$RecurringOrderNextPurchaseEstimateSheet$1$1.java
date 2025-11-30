package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderNextPurchaseEstimateSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheet$1$1 extends AdaptedFunctionReference implements Function0<Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheet$1$1(Object obj) {
        super(0, obj, NavController.class, "navigateUp", "navigateUp()Z", 8);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((NavController) this.receiver).navigateUp();
    }
}
