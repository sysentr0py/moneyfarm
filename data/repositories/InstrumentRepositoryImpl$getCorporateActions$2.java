package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionStatusMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionSortFieldEntity;
import defpackage.read;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getCorporateActions$2", f = "InstrumentRepositoryImpl.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentRepositoryImpl$getCorporateActions$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<CorporateActionEntity>>, Object> {
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ Integer $page;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ SortTypeEntity<CorporateActionSortFieldEntity> $sort;
    final /* synthetic */ List<CorporateActionEntity.Status> $statuses;
    Object L$0;
    int label;
    final /* synthetic */ InstrumentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentRepositoryImpl$getCorporateActions$2(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, Integer num, Integer num2, SortTypeEntity<CorporateActionSortFieldEntity> sortTypeEntity, List<? extends CorporateActionEntity.Status> list, Continuation<? super InstrumentRepositoryImpl$getCorporateActions$2> continuation) {
        super(1, continuation);
        this.this$0 = instrumentRepositoryImpl;
        this.$instrumentId = str;
        this.$page = num;
        this.$pageSize = num2;
        this.$sort = sortTypeEntity;
        this.$statuses = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InstrumentRepositoryImpl$getCorporateActions$2(this.this$0, this.$instrumentId, this.$page, this.$pageSize, this.$sort, this.$statuses, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<CorporateActionEntity>> continuation) {
        return ((InstrumentRepositoryImpl$getCorporateActions$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaginateMapper paginateMapper;
        Object corporateActions;
        PaginateMapper paginateMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            paginateMapper = this.this$0.paginateMapper;
            MfClientManagerDelegate mfClientManager = this.this$0.getMfClientManager();
            String str = this.$instrumentId;
            Integer num = this.$page;
            Integer num2 = this.$pageSize;
            SortTypeEntity<CorporateActionSortFieldEntity> sortTypeEntity = this.$sort;
            String str2 = null;
            String queryParam = sortTypeEntity != null ? read.toQueryParam(sortTypeEntity) : null;
            List<CorporateActionEntity.Status> list = this.$statuses;
            if (list != null) {
                final InstrumentRepositoryImpl instrumentRepositoryImpl = this.this$0;
                str2 = CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getCorporateActions$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        CharSequence invokeSuspend$lambda$0;
                        invokeSuspend$lambda$0 = InstrumentRepositoryImpl$getCorporateActions$2.invokeSuspend$lambda$0(InstrumentRepositoryImpl.this, (CorporateActionEntity.Status) obj2);
                        return invokeSuspend$lambda$0;
                    }
                }, 30, null);
            }
            this.L$0 = paginateMapper;
            this.label = 1;
            corporateActions = mfClientManager.getCorporateActions(str, num, num2, queryParam, str2, this);
            if (corporateActions == coroutine_suspended) {
                return coroutine_suspended;
            }
            paginateMapper2 = paginateMapper;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paginateMapper2 = (PaginateMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
            corporateActions = obj;
        }
        return paginateMapper2.mapFrom((PaginateResponse) corporateActions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(InstrumentRepositoryImpl instrumentRepositoryImpl, CorporateActionEntity.Status status) {
        CorporateActionStatusMapper corporateActionStatusMapper;
        corporateActionStatusMapper = instrumentRepositoryImpl.corporateActionStatusMapper;
        return corporateActionStatusMapper.mapTo(status).getKey();
    }
}
