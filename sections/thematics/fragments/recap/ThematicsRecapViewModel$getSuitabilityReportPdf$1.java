package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$getSuitabilityReportPdf$1", f = "ThematicsRecapViewModel.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel$getSuitabilityReportPdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $documentId;
    int label;
    final /* synthetic */ ThematicsRecapViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapViewModel$getSuitabilityReportPdf$1(ThematicsRecapViewModel thematicsRecapViewModel, String str, Continuation<? super ThematicsRecapViewModel$getSuitabilityReportPdf$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsRecapViewModel;
        this.$documentId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsRecapViewModel$getSuitabilityReportPdf$1(this.this$0, this.$documentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsRecapViewModel$getSuitabilityReportPdf$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            portfolioSuitabilityReportPdfUseCase = this.this$0.portfolioSuitabilityReportPdfUseCase;
            Flow<SuitabilityReportPdfState> invoke = portfolioSuitabilityReportPdfUseCase.invoke(this.$documentId);
            final ThematicsRecapViewModel thematicsRecapViewModel = this.this$0;
            this.label = 1;
            if (invoke.collect(new FlowCollector() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$getSuitabilityReportPdf$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((SuitabilityReportPdfState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(SuitabilityReportPdfState suitabilityReportPdfState, Continuation<? super Unit> continuation) {
                    MutableStateFlow mutableStateFlow;
                    mutableStateFlow = ThematicsRecapViewModel.this.mSuitabilityReportPdfFlow;
                    Object emit = mutableStateFlow.emit(suitabilityReportPdfState, continuation);
                    return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
