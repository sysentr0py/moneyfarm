package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.MutableIntState;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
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
/* compiled from: AiAnalysisScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$GeneratingStateContent$1$1$1", f = "AiAnalysisScreen.kt", i = {0}, l = {225}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class AiAnalysisScreenKt$GeneratingStateContent$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $animatingTexts;
    final /* synthetic */ MutableIntState $currentTextIndex$delegate;
    final /* synthetic */ MutableIntState $cycleCount$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiAnalysisScreenKt$GeneratingStateContent$1$1$1(List<String> list, MutableIntState mutableIntState, MutableIntState mutableIntState2, Continuation<? super AiAnalysisScreenKt$GeneratingStateContent$1$1$1> continuation) {
        super(2, continuation);
        this.$animatingTexts = list;
        this.$cycleCount$delegate = mutableIntState;
        this.$currentTextIndex$delegate = mutableIntState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AiAnalysisScreenKt$GeneratingStateContent$1$1$1 aiAnalysisScreenKt$GeneratingStateContent$1$1$1 = new AiAnalysisScreenKt$GeneratingStateContent$1$1$1(this.$animatingTexts, this.$cycleCount$delegate, this.$currentTextIndex$delegate, continuation);
        aiAnalysisScreenKt$GeneratingStateContent$1$1$1.L$0 = obj;
        return aiAnalysisScreenKt$GeneratingStateContent$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiAnalysisScreenKt$GeneratingStateContent$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003a -> B:5:0x003d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int GeneratingStateContent$lambda$40$lambda$30;
        int GeneratingStateContent$lambda$40$lambda$27;
        int GeneratingStateContent$lambda$40$lambda$272;
        int GeneratingStateContent$lambda$40$lambda$302;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableIntState mutableIntState = this.$currentTextIndex$delegate;
        GeneratingStateContent$lambda$40$lambda$27 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$27(mutableIntState);
        mutableIntState.setIntValue((GeneratingStateContent$lambda$40$lambda$27 + 1) % this.$animatingTexts.size());
        GeneratingStateContent$lambda$40$lambda$272 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$27(this.$currentTextIndex$delegate);
        if (GeneratingStateContent$lambda$40$lambda$272 == 0) {
            GeneratingStateContent$lambda$40$lambda$302 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$30(this.$cycleCount$delegate);
            this.$cycleCount$delegate.setIntValue(GeneratingStateContent$lambda$40$lambda$302 + 1);
        }
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            GeneratingStateContent$lambda$40$lambda$30 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$30(this.$cycleCount$delegate);
            if (GeneratingStateContent$lambda$40$lambda$30 < 3) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                MutableIntState mutableIntState2 = this.$currentTextIndex$delegate;
                GeneratingStateContent$lambda$40$lambda$27 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$27(mutableIntState2);
                mutableIntState2.setIntValue((GeneratingStateContent$lambda$40$lambda$27 + 1) % this.$animatingTexts.size());
                GeneratingStateContent$lambda$40$lambda$272 = AiAnalysisScreenKt.GeneratingStateContent$lambda$40$lambda$27(this.$currentTextIndex$delegate);
                if (GeneratingStateContent$lambda$40$lambda$272 == 0) {
                }
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                }
            }
        }
        return Unit.INSTANCE;
    }
}
