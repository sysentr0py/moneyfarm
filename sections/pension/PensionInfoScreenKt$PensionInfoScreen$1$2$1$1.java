package com.moneyfarm.sections.pension;

import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionInfoScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PensionInfoScreenKt$PensionInfoScreen$1$2$1$1 extends FunctionReferenceImpl implements Function1<BottomSheetIds, Unit> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ Function1<String, Unit> $hideBottomSheet;
    final /* synthetic */ Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> $showBottomSheet;
    final /* synthetic */ SmithersContext $sm;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PensionInfoScreenKt$PensionInfoScreen$1$2$1$1(Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> function2, ComponentActivity componentActivity, SmithersContext smithersContext, Function1<? super String, Unit> function1) {
        super(1, Intrinsics.Kotlin.class, "showFaqBottomSheet", "PensionInfoScreen$lambda$26$showFaqBottomSheet(Lkotlin/jvm/functions/Function2;Landroidx/activity/ComponentActivity;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/sections/pension/BottomSheetIds;)V", 0);
        this.$showBottomSheet = function2;
        this.$activity = componentActivity;
        this.$sm = smithersContext;
        this.$hideBottomSheet = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BottomSheetIds bottomSheetIds) {
        invoke2(bottomSheetIds);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BottomSheetIds p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        PensionInfoScreenKt.PensionInfoScreen$lambda$26$showFaqBottomSheet(this.$showBottomSheet, this.$activity, this.$sm, this.$hideBottomSheet, p0);
    }
}
