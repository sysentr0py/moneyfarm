package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionElectRequestMapper;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectRequestEntity;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$electCorporateAction$2", f = "InstrumentRepositoryImpl.kt", i = {}, l = {b.m}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentRepositoryImpl$electCorporateAction$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ CorporateActionElectRequestEntity $request;
    int label;
    final /* synthetic */ InstrumentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentRepositoryImpl$electCorporateAction$2(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, String str2, CorporateActionElectRequestEntity corporateActionElectRequestEntity, Continuation<? super InstrumentRepositoryImpl$electCorporateAction$2> continuation) {
        super(1, continuation);
        this.this$0 = instrumentRepositoryImpl;
        this.$instrumentId = str;
        this.$id = str2;
        this.$request = corporateActionElectRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InstrumentRepositoryImpl$electCorporateAction$2(this.this$0, this.$instrumentId, this.$id, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InstrumentRepositoryImpl$electCorporateAction$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CorporateActionElectRequestMapper corporateActionElectRequestMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MfClientManagerDelegate mfClientManager = this.this$0.getMfClientManager();
            String str = this.$instrumentId;
            String str2 = this.$id;
            corporateActionElectRequestMapper = this.this$0.corporateActionElectRequestMapper;
            this.label = 1;
            if (mfClientManager.electCorporateAction(str, str2, corporateActionElectRequestMapper.mapTo(this.$request), this) == coroutine_suspended) {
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
