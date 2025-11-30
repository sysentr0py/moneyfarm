package com.moneyfarm.ui.charts.performanceChart;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PerformanceChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceChartKt$PerformanceChart$3$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableIntState $barIndex$delegate;
    final /* synthetic */ List<ChartEntry<T>> $list;
    final /* synthetic */ MutableState<Boolean> $showBar$delegate;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PerformanceChartKt$PerformanceChart$3$1$1(List<ChartEntry<T>> list, MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
        this.$list = list;
        this.$barIndex$delegate = mutableIntState;
        this.$showBar$delegate = mutableState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Iterable iterable = this.$list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!Float.isNaN(((ChartEntry) obj).getY())) {
                arrayList.add(obj);
            }
        }
        final int size = arrayList.size() - 1;
        final int boundsSize = ((int) (pointerInputScope.getBoundsSize() >> 32)) / (this.$list.size() - 1);
        final MutableIntState mutableIntState = this.$barIndex$delegate;
        final MutableState<Boolean> mutableState = this.$showBar$delegate;
        Function1 function1 = new Function1() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$PerformanceChart$3$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit invoke$lambda$1;
                invoke$lambda$1 = PerformanceChartKt$PerformanceChart$3$1$1.invoke$lambda$1(boundsSize, size, mutableIntState, mutableState, (Offset) obj2);
                return invoke$lambda$1;
            }
        };
        final MutableState<Boolean> mutableState2 = this.$showBar$delegate;
        Function0 function0 = new Function0() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$PerformanceChart$3$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invoke$lambda$2;
                invoke$lambda$2 = PerformanceChartKt$PerformanceChart$3$1$1.invoke$lambda$2(MutableState.this);
                return invoke$lambda$2;
            }
        };
        final MutableIntState mutableIntState2 = this.$barIndex$delegate;
        final MutableState<Boolean> mutableState3 = this.$showBar$delegate;
        Object detectDragGestures$default = DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, function1, function0, null, new Function2() { // from class: com.moneyfarm.ui.charts.performanceChart.PerformanceChartKt$PerformanceChart$3$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Unit invoke$lambda$3;
                invoke$lambda$3 = PerformanceChartKt$PerformanceChart$3$1$1.invoke$lambda$3(boundsSize, size, mutableIntState2, mutableState3, (PointerInputChange) obj2, (Offset) obj3);
                return invoke$lambda$3;
            }
        }, continuation, 4, null);
        return detectDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(int i, int i2, MutableIntState mutableIntState, MutableState mutableState, Offset offset) {
        mutableIntState.setIntValue(RangesKt.coerceIn(MathKt.roundToInt(Float.intBitsToFloat((int) (offset.m5844unboximpl() >> 32)) / i), 0, i2));
        PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$29$lambda$12(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3(int i, int i2, MutableIntState mutableIntState, MutableState mutableState, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        mutableIntState.setIntValue(RangesKt.coerceIn(MathKt.roundToInt(Float.intBitsToFloat((int) (change.getPosition() >> 32)) / i), 0, i2));
        PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$29$lambda$12(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(MutableState mutableState) {
        PerformanceChartKt.PerformanceChart_x_PqTlM$lambda$29$lambda$12(mutableState, false);
        return Unit.INSTANCE;
    }
}
