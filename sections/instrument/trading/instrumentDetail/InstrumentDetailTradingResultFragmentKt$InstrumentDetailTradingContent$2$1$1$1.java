package com.moneyfarm.sections.instrument.trading.instrumentDetail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.LottieAnimatable;
import com.airbnb.lottie.compose.LottieCompositionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailTradingResultFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1", f = "InstrumentDetailTradingResultFragment.kt", i = {}, l = {152, 153}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LottieAnimatable $animation;
    final /* synthetic */ LottieCompositionResult $composition$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1(LottieAnimatable lottieAnimatable, LottieCompositionResult lottieCompositionResult, Continuation<? super InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1> continuation) {
        super(2, continuation);
        this.$animation = lottieAnimatable;
        this.$composition$delegate = lottieCompositionResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1(this.$animation, this.$composition$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        if (com.airbnb.lottie.compose.LottieAnimatable.DefaultImpls.animate$default(r19.$animation, r5, 1, 0, false, 0.0f, null, 0.0f, false, null, false, false, r19, 1980, null) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(200, r19) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LottieComposition InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$animation.isPlaying()) {
                this.label = 1;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2 = InstrumentDetailTradingResultFragmentKt.InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2(this.$composition$delegate);
        this.label = 2;
    }
}
