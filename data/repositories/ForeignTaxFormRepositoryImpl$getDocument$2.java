package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.user.taxRelief.TaxReliefMapper;
import com.moneyfarm.data.publicApi.user.taxRelief.TaxReliefResponse;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForeignTaxFormRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl$getDocument$2", f = "ForeignTaxFormRepositoryImpl.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ForeignTaxFormRepositoryImpl$getDocument$2 extends SuspendLambda implements Function1<Continuation<? super TaxReliefDocument>, Object> {
    int label;
    final /* synthetic */ ForeignTaxFormRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeignTaxFormRepositoryImpl$getDocument$2(ForeignTaxFormRepositoryImpl foreignTaxFormRepositoryImpl, Continuation<? super ForeignTaxFormRepositoryImpl$getDocument$2> continuation) {
        super(1, continuation);
        this.this$0 = foreignTaxFormRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForeignTaxFormRepositoryImpl$getDocument$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TaxReliefDocument> continuation) {
        return ((ForeignTaxFormRepositoryImpl$getDocument$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        TaxReliefMapper taxReliefMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.clientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getForeignTaxReliefDocument(TaxReliefDocumentType.W8_BEN, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        taxReliefMapper = this.this$0.taxReliefMapper;
        return taxReliefMapper.mapFrom((TaxReliefResponse) obj);
    }
}
