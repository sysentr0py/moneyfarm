package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.repository.TradingRepository;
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
/* compiled from: GetInstrumentFeesUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.trading.GetInstrumentFeesUseCase$execute$2", f = "GetInstrumentFeesUseCase.kt", i = {}, l = {13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class GetInstrumentFeesUseCase$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends EstimateFeesEntity>>, Object> {
    final /* synthetic */ EstimateFeesRequestEntity $input;
    int label;
    final /* synthetic */ GetInstrumentFeesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetInstrumentFeesUseCase$execute$2(GetInstrumentFeesUseCase getInstrumentFeesUseCase, EstimateFeesRequestEntity estimateFeesRequestEntity, Continuation<? super GetInstrumentFeesUseCase$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = getInstrumentFeesUseCase;
        this.$input = estimateFeesRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetInstrumentFeesUseCase$execute$2(this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends EstimateFeesEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, EstimateFeesEntity>> continuation) {
        return ((GetInstrumentFeesUseCase$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingRepository tradingRepository;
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
        tradingRepository = this.this$0.tradingRepository;
        this.label = 1;
        Object estimateFees = tradingRepository.getEstimateFees(this.$input, this);
        return estimateFees == coroutine_suspended ? coroutine_suspended : estimateFees;
    }
}
