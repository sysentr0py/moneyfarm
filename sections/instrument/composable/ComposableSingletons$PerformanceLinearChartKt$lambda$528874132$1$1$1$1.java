package com.moneyfarm.sections.instrument.composable;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.ui.models.TimeFrame;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PerformanceLinearChart.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1", f = "PerformanceLinearChart.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<List<HistoryMarketPriceEntity>> $producer$delegate;
    final /* synthetic */ MutableState<TimeFrame> $timeFrame$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1(CoroutineScope coroutineScope, MutableState<TimeFrame> mutableState, MutableState<List<HistoryMarketPriceEntity>> mutableState2, Continuation<? super ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1> continuation) {
        super(2, continuation);
        this.$coroutineScope = coroutineScope;
        this.$timeFrame$delegate = mutableState;
        this.$producer$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1(this.$coroutineScope, this.$timeFrame$delegate, this.$producer$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PerformanceLinearChart.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1$1", f = "PerformanceLinearChart.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<List<HistoryMarketPriceEntity>> $producer$delegate;
        final /* synthetic */ MutableState<TimeFrame> $timeFrame$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableState<TimeFrame> mutableState, MutableState<List<HistoryMarketPriceEntity>> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timeFrame$delegate = mutableState;
            this.$producer$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$timeFrame$delegate, this.$producer$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TimeFrame lambda_528874132$lambda$18$lambda$17$lambda$10;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            lambda_528874132$lambda$18$lambda$17$lambda$10 = ComposableSingletons$PerformanceLinearChartKt.lambda_528874132$lambda$18$lambda$17$lambda$10(this.$timeFrame$delegate);
            int i2 = 0;
            if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.ONE_DAY) {
                i = 10;
            } else if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.ONE_WEEK) {
                i = 7;
            } else if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.ONE_MONTH) {
                i = 30;
            } else if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.THREE_MONTHS) {
                i = 90;
            } else if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.SIX_MONTHS) {
                i = SubsamplingScaleImageView.ORIENTATION_180;
            } else if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.ONE_YEAR || lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.YTD) {
                i = 365;
            } else if (lambda_528874132$lambda$18$lambda$17$lambda$10 == TimeFrame.Preset.ALL) {
                i = 1095;
            } else {
                if (!(lambda_528874132$lambda$18$lambda$17$lambda$10 instanceof TimeFrame.Custom)) {
                    throw new NoWhenBranchMatchedException();
                }
                i = 0;
            }
            Iterator<Integer> it = new IntRange(0, i).iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new HistoryMarketPriceEntity(Boxing.boxLong(System.currentTimeMillis() + (i2 * 86400000)), new BigDecimal(String.valueOf((Random.INSTANCE.nextDouble() * 20) - 10)), false, 4, null));
                i2 = i3;
            }
            this.$producer$delegate.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(this.$coroutineScope, null, null, new AnonymousClass1(this.$timeFrame$delegate, this.$producer$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
