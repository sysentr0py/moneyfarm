package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolio.PortfolioReportEntity;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.sections.portfolio.aianalysis.AiAnalysis;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AiAnalysisViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisViewModel$startPolling$1", f = "AiAnalysisViewModel.kt", i = {}, l = {132, 134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AiAnalysisViewModel$startPolling$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ AiAnalysisViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiAnalysisViewModel$startPolling$1(AiAnalysisViewModel aiAnalysisViewModel, String str, Continuation<? super AiAnalysisViewModel$startPolling$1> continuation) {
        super(2, continuation);
        this.this$0 = aiAnalysisViewModel;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiAnalysisViewModel$startPolling$1(this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiAnalysisViewModel$startPolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1000, r8) != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r9 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0040 -> B:6:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PortfolioRepository portfolioRepository;
        long j;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            portfolioRepository = this.this$0.portfolioRepository;
            this.label = 2;
            obj = portfolioRepository.getPortfolioReport(this.$portfolioId, this);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Either either = (Either) obj;
            if (either instanceof Either.Right) {
                PortfolioReportEntity portfolioReportEntity = (PortfolioReportEntity) ((Either.Right) either).getValue();
                long currentTimeMillis = System.currentTimeMillis();
                j = this.this$0.startTime;
                if (currentTimeMillis - j > 20000) {
                    mutableStateFlow = this.this$0._state;
                    if (!(mutableStateFlow.getValue() instanceof AiAnalysis.State.Slow)) {
                        mutableStateFlow2 = this.this$0._state;
                        mutableStateFlow2.setValue(AiAnalysis.State.Slow.INSTANCE);
                    }
                }
                this.this$0.handleReportResponse(portfolioReportEntity, this.$portfolioId, true);
                if (portfolioReportEntity.getStatus() != PortfolioReportEntity.Status.PROCESSING) {
                    return Unit.INSTANCE;
                }
            } else if (!(either instanceof Either.Left)) {
                throw new NoWhenBranchMatchedException();
            }
            this.label = 1;
        }
    }
}
