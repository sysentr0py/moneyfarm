package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceQuestionnaireConfirmFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.LifeInsuranceQuestionnaireConfirmFragment$onViewCreated$1$1$1$1$1", f = "LifeInsuranceQuestionnaireConfirmFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsuranceQuestionnaireConfirmFragment$onViewCreated$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<LiveDataResult<Unit>> $uiState$delegate;
    int label;
    final /* synthetic */ LifeInsuranceQuestionnaireConfirmFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LifeInsuranceQuestionnaireConfirmFragment$onViewCreated$1$1$1$1$1(LifeInsuranceQuestionnaireConfirmFragment lifeInsuranceQuestionnaireConfirmFragment, State<? extends LiveDataResult<Unit>> state, Continuation<? super LifeInsuranceQuestionnaireConfirmFragment$onViewCreated$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceQuestionnaireConfirmFragment;
        this.$uiState$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceQuestionnaireConfirmFragment$onViewCreated$1$1$1$1$1(this.this$0, this.$uiState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceQuestionnaireConfirmFragment$onViewCreated$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveDataResult onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2 = LifeInsuranceQuestionnaireConfirmFragment.onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2(this.$uiState$delegate);
            if ((onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2 instanceof LiveDataResult.ErrorException) || (onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2 instanceof LiveDataResult.Failure) || (onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2 instanceof LiveDataResult.Success)) {
                this.this$0.setLoading(false);
            } else {
                if (!(onViewCreated$lambda$12$lambda$11$lambda$10$lambda$2 instanceof LiveDataResult.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.setLoading(true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
