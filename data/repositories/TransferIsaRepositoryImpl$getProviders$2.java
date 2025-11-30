package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TransferIsaRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TransferIsaRepositoryImpl$getProviders$2", f = "TransferIsaRepositoryImpl.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TransferIsaRepositoryImpl$getProviders$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<ProviderEntity>>, Object> {
    final /* synthetic */ Integer $page;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ String $searchByName;
    Object L$0;
    int label;
    final /* synthetic */ TransferIsaRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaRepositoryImpl$getProviders$2(TransferIsaRepositoryImpl transferIsaRepositoryImpl, Integer num, Integer num2, String str, Continuation<? super TransferIsaRepositoryImpl$getProviders$2> continuation) {
        super(1, continuation);
        this.this$0 = transferIsaRepositoryImpl;
        this.$page = num;
        this.$pageSize = num2;
        this.$searchByName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TransferIsaRepositoryImpl$getProviders$2(this.this$0, this.$page, this.$pageSize, this.$searchByName, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<ProviderEntity>> continuation) {
        return ((TransferIsaRepositoryImpl$getProviders$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaginateMapper paginateMapper;
        PaginateMapper paginateMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            paginateMapper = this.this$0.paginateMapper;
            MfClientManagerDelegate mfClientManager = this.this$0.getMfClientManager();
            Integer num = this.$page;
            Integer num2 = this.$pageSize;
            String str = this.$searchByName;
            String str2 = (str == null || str.length() < 3) ? null : str;
            this.L$0 = paginateMapper;
            this.label = 1;
            Object providers = mfClientManager.getProviders(InvestmentTypeKt.ISA_KEY, num, num2, str2, this);
            if (providers == coroutine_suspended) {
                return coroutine_suspended;
            }
            paginateMapper2 = paginateMapper;
            obj = providers;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paginateMapper2 = (PaginateMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return paginateMapper2.mapFrom((PaginateResponse) obj);
    }
}
