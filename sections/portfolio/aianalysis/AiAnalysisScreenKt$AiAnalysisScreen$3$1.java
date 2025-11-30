package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.sections.portfolio.aianalysis.AiAnalysis;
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
/* compiled from: AiAnalysisScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisScreenKt$AiAnalysisScreen$3$1", f = "AiAnalysisScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AiAnalysisScreenKt$AiAnalysisScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiAnalysisScreenKt$AiAnalysisScreen$3$1(MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> mviViewModel, String str, Continuation<? super AiAnalysisScreenKt$AiAnalysisScreen$3$1> continuation) {
        super(2, continuation);
        this.$viewModel = mviViewModel;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiAnalysisScreenKt$AiAnalysisScreen$3$1(this.$viewModel, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiAnalysisScreenKt$AiAnalysisScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$viewModel.onIntent(new AiAnalysis.UserIntent.LoadReport(this.$portfolioId));
        return Unit.INSTANCE;
    }
}
