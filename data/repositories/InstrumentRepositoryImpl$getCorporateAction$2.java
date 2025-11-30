package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionMapper;
import com.moneyfarm.data.publicApi.instruments.CorporateAction;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getCorporateAction$2", f = "InstrumentRepositoryImpl.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentRepositoryImpl$getCorporateAction$2 extends SuspendLambda implements Function1<Continuation<? super CorporateActionEntity>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $instrumentId;
    Object L$0;
    int label;
    final /* synthetic */ InstrumentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentRepositoryImpl$getCorporateAction$2(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, String str2, Continuation<? super InstrumentRepositoryImpl$getCorporateAction$2> continuation) {
        super(1, continuation);
        this.this$0 = instrumentRepositoryImpl;
        this.$instrumentId = str;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InstrumentRepositoryImpl$getCorporateAction$2(this.this$0, this.$instrumentId, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CorporateActionEntity> continuation) {
        return ((InstrumentRepositoryImpl$getCorporateAction$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CorporateActionMapper corporateActionMapper;
        CorporateActionMapper corporateActionMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            corporateActionMapper = this.this$0.corporateActionMapper;
            this.L$0 = corporateActionMapper;
            this.label = 1;
            Object corporateAction = this.this$0.getMfClientManager().getCorporateAction(this.$instrumentId, this.$id, this);
            if (corporateAction == coroutine_suspended) {
                return coroutine_suspended;
            }
            corporateActionMapper2 = corporateActionMapper;
            obj = corporateAction;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            corporateActionMapper2 = (CorporateActionMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return corporateActionMapper2.mapFrom((CorporateAction) obj);
    }
}
