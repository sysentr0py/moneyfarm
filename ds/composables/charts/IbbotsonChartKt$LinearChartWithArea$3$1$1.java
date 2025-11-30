package com.moneyfarm.ds.composables.charts;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IbbotsonChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IbbotsonChartKt$LinearChartWithArea$3$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableFloatState $dragPosition$delegate;
    final /* synthetic */ MutableState<Boolean> $isDragging$delegate;
    final /* synthetic */ MutableState<TooltipData> $tooltipData$delegate;

    /* JADX INFO: Access modifiers changed from: package-private */
    public IbbotsonChartKt$LinearChartWithArea$3$1$1(MutableState<Boolean> mutableState, MutableFloatState mutableFloatState, MutableState<TooltipData> mutableState2) {
        this.$isDragging$delegate = mutableState;
        this.$dragPosition$delegate = mutableFloatState;
        this.$tooltipData$delegate = mutableState2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final MutableState<Boolean> mutableState = this.$isDragging$delegate;
        final MutableFloatState mutableFloatState = this.$dragPosition$delegate;
        Function1 function1 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$LinearChartWithArea$3$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = IbbotsonChartKt$LinearChartWithArea$3$1$1.invoke$lambda$0(MutableState.this, mutableFloatState, (Offset) obj);
                return invoke$lambda$0;
            }
        };
        final MutableState<Boolean> mutableState2 = this.$isDragging$delegate;
        final MutableState<TooltipData> mutableState3 = this.$tooltipData$delegate;
        Function0 function0 = new Function0() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$LinearChartWithArea$3$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invoke$lambda$1;
                invoke$lambda$1 = IbbotsonChartKt$LinearChartWithArea$3$1$1.invoke$lambda$1(MutableState.this, mutableState3);
                return invoke$lambda$1;
            }
        };
        final MutableFloatState mutableFloatState2 = this.$dragPosition$delegate;
        Object detectDragGestures$default = DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, function1, function0, null, new Function2() { // from class: com.moneyfarm.ds.composables.charts.IbbotsonChartKt$LinearChartWithArea$3$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit invoke$lambda$2;
                invoke$lambda$2 = IbbotsonChartKt$LinearChartWithArea$3$1$1.invoke$lambda$2(PointerInputScope.this, mutableFloatState2, (PointerInputChange) obj, (Offset) obj2);
                return invoke$lambda$2;
            }
        }, continuation, 4, null);
        return detectDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableState mutableState, MutableFloatState mutableFloatState, Offset offset) {
        IbbotsonChartKt.LinearChartWithArea$lambda$13(mutableState, true);
        mutableFloatState.setFloatValue(Float.intBitsToFloat((int) (offset.m5844unboximpl() >> 32)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(MutableState mutableState, MutableState mutableState2) {
        IbbotsonChartKt.LinearChartWithArea$lambda$13(mutableState, false);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(PointerInputScope pointerInputScope, MutableFloatState mutableFloatState, PointerInputChange pointerInputChange, Offset offset) {
        float LinearChartWithArea$lambda$9;
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        LinearChartWithArea$lambda$9 = IbbotsonChartKt.LinearChartWithArea$lambda$9(mutableFloatState);
        mutableFloatState.setFloatValue(RangesKt.coerceIn(LinearChartWithArea$lambda$9 + Float.intBitsToFloat((int) (offset.m5844unboximpl() >> 32)), 0.0f, (int) (pointerInputScope.getBoundsSize() >> 32)));
        return Unit.INSTANCE;
    }
}
