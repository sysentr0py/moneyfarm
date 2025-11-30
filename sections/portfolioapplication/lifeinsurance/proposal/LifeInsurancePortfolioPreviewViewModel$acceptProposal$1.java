package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$acceptProposal$1", f = "LifeInsurancePortfolioPreviewViewModel.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioPreviewViewModel$acceptProposal$1 extends SuspendLambda implements Function1<Continuation<? super Either<? extends MfErrorEntity, ? extends LifeInsuranceEntity>>, Object> {
    int label;
    final /* synthetic */ LifeInsurancePortfolioPreviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsurancePortfolioPreviewViewModel$acceptProposal$1(LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel, Continuation<? super LifeInsurancePortfolioPreviewViewModel$acceptProposal$1> continuation) {
        super(1, continuation);
        this.this$0 = lifeInsurancePortfolioPreviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LifeInsurancePortfolioPreviewViewModel$acceptProposal$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Either<? extends MfErrorEntity, ? extends LifeInsuranceEntity>> continuation) {
        return invoke2((Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return ((LifeInsurancePortfolioPreviewViewModel$acceptProposal$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifeInsuranceRepository lifeInsuranceRepository;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        lifeInsuranceRepository = this.this$0.lifeInsuranceRepository;
        str = this.this$0.lifeInsuranceId;
        this.label = 1;
        Object postAcceptLifeInsuranceProposal = lifeInsuranceRepository.postAcceptLifeInsuranceProposal(str, this);
        return postAcceptLifeInsuranceProposal == coroutine_suspended ? coroutine_suspended : postAcceptLifeInsuranceProposal;
    }
}
