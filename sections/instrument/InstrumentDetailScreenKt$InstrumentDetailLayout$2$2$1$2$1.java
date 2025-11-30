package com.moneyfarm.sections.instrument;

import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.runtime.State;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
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
/* compiled from: InstrumentDetailScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1", f = "InstrumentDetailScreen.kt", i = {}, l = {SubsamplingScaleImageView.ORIENTATION_270, 272}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HapticFeedback $hapticFeedback;
    final /* synthetic */ State<Boolean> $isRefreshing$delegate;
    final /* synthetic */ PullRefreshState $refreshState;
    final /* synthetic */ State<Boolean> $willRefresh$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1(HapticFeedback hapticFeedback, PullRefreshState pullRefreshState, State<Boolean> state, State<Boolean> state2, Continuation<? super InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1> continuation) {
        super(2, continuation);
        this.$hapticFeedback = hapticFeedback;
        this.$refreshState = pullRefreshState;
        this.$willRefresh$delegate = state;
        this.$isRefreshing$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1(this.$hapticFeedback, this.$refreshState, this.$willRefresh$delegate, this.$isRefreshing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailScreenKt$InstrumentDetailLayout$2$2$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(100, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(70, r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$40;
        boolean InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$40 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$40(this.$willRefresh$delegate);
            if (!InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$40) {
                InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37 = InstrumentDetailScreenKt.InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37(this.$isRefreshing$delegate);
                if (!InstrumentDetailLayout$lambda$73$lambda$72$lambda$71$lambda$37 && this.$refreshState.getProgress() > 0.0f) {
                    this.$hapticFeedback.mo6878performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m6891getLongPress5zf0vsI());
                }
                return Unit.INSTANCE;
            }
            this.$hapticFeedback.mo6878performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m6895getTextHandleMove5zf0vsI());
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$hapticFeedback.mo6878performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m6891getLongPress5zf0vsI());
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$hapticFeedback.mo6878performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m6895getTextHandleMove5zf0vsI());
        this.label = 2;
    }
}
