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

/* compiled from: ForeignTaxFormRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl$generateTaxDocument$2", f = "ForeignTaxFormRepositoryImpl.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ForeignTaxFormRepositoryImpl$generateTaxDocument$2 extends SuspendLambda implements Function1<Continuation<? super TaxReliefDocument>, Object> {
    final /* synthetic */ TaxReliefDocumentType $documentType;
    Object L$0;
    int label;
    final /* synthetic */ ForeignTaxFormRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeignTaxFormRepositoryImpl$generateTaxDocument$2(ForeignTaxFormRepositoryImpl foreignTaxFormRepositoryImpl, TaxReliefDocumentType taxReliefDocumentType, Continuation<? super ForeignTaxFormRepositoryImpl$generateTaxDocument$2> continuation) {
        super(1, continuation);
        this.this$0 = foreignTaxFormRepositoryImpl;
        this.$documentType = taxReliefDocumentType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForeignTaxFormRepositoryImpl$generateTaxDocument$2(this.this$0, this.$documentType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TaxReliefDocument> continuation) {
        return ((ForeignTaxFormRepositoryImpl$generateTaxDocument$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TaxReliefMapper taxReliefMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        TaxReliefMapper taxReliefMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            taxReliefMapper = this.this$0.taxReliefMapper;
            mfClientManagerDelegate = this.this$0.clientManager;
            this.L$0 = taxReliefMapper;
            this.label = 1;
            Object generateForeignTaxReliefDocument = mfClientManagerDelegate.generateForeignTaxReliefDocument(this.$documentType, this);
            if (generateForeignTaxReliefDocument == coroutine_suspended) {
                return coroutine_suspended;
            }
            taxReliefMapper2 = taxReliefMapper;
            obj = generateForeignTaxReliefDocument;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            taxReliefMapper2 = (TaxReliefMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return taxReliefMapper2.mapFrom((TaxReliefResponse) obj);
    }
}
