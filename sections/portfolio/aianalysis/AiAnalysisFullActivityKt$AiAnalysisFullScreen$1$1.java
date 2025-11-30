package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AiAnalysisFullActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1", f = "AiAnalysisFullActivity.kt", i = {0}, l = {124}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Date $createdAt;
    final /* synthetic */ MutableIntState $daysRemaining$delegate;
    final /* synthetic */ MutableState<Boolean> $isButtonEnabled$delegate;
    final /* synthetic */ long $thresholdMillis;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1(Date date, long j, MutableState<Boolean> mutableState, MutableIntState mutableIntState, Continuation<? super AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1> continuation) {
        super(2, continuation);
        this.$createdAt = date;
        this.$thresholdMillis = j;
        this.$isButtonEnabled$delegate = mutableState;
        this.$daysRemaining$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 = new AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1(this.$createdAt, this.$thresholdMillis, this.$isButtonEnabled$delegate, this.$daysRemaining$delegate, continuation);
        aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1.L$0 = obj;
        return aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean AiAnalysisFullScreen$lambda$4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            try {
                if (this.$createdAt != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.$createdAt.getTime();
                    AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$5(this.$isButtonEnabled$delegate, currentTimeMillis >= this.$thresholdMillis);
                    AiAnalysisFullScreen$lambda$4 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$4(this.$isButtonEnabled$delegate);
                    if (!AiAnalysisFullScreen$lambda$4) {
                        this.$daysRemaining$delegate.setIntValue((int) ((this.$thresholdMillis - currentTimeMillis) / TimeUnit.DAYS.toMillis(1L)));
                    }
                }
            } catch (Exception unused) {
                AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$5(this.$isButtonEnabled$delegate, false);
                this.$daysRemaining$delegate.setIntValue(0);
            }
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
