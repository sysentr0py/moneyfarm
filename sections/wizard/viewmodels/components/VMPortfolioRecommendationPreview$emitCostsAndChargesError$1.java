package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$emitCostsAndChargesError$1", f = "VMPortfolioRecommendationPreview.kt", i = {}, l = {667}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$emitCostsAndChargesError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$emitCostsAndChargesError$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Continuation<? super VMPortfolioRecommendationPreview$emitCostsAndChargesError$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$emitCostsAndChargesError$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$emitCostsAndChargesError$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._costsAndChargesUiDataFlow;
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17830getWizardComponentPortfolioPreviewFeesErrorJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]);
            final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = this.this$0;
            this.label = 1;
            if (mutableStateFlow.emit(new CostsAndChargesUiState.Error(m12700smithersCeaDx_A, null, new AlertCta.Link(m12700smithersCeaDx_A2, null, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$emitCostsAndChargesError$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = VMPortfolioRecommendationPreview$emitCostsAndChargesError$1.invokeSuspend$lambda$0(VMPortfolioRecommendationPreview.this);
                    return invokeSuspend$lambda$0;
                }
            }, 2, null), 2, null), this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview) {
        vMPortfolioRecommendationPreview.fetchCostsAndCharges();
        return Unit.INSTANCE;
    }
}
