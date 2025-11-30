package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2", f = "TradingRepositoryImpl.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<InstrumentEntity>>, Object> {
    final /* synthetic */ List<AssetTypeEntity> $assetTypes;
    final /* synthetic */ Integer $page;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ String $productId;
    final /* synthetic */ String $queryString;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2(TradingRepositoryImpl tradingRepositoryImpl, List<? extends AssetTypeEntity> list, String str, String str2, Integer num, Integer num2, Continuation<? super TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$assetTypes = list;
        this.$queryString = str;
        this.$productId = str2;
        this.$page = num;
        this.$pageSize = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2(this.this$0, this.$assetTypes, this.$queryString, this.$productId, this.$page, this.$pageSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<InstrumentEntity>> continuation) {
        return ((TradingRepositoryImpl$getTradingOrderInstrumentDiscover$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object obj2;
        InstrumentAssetTypeMapper instrumentAssetTypeMapper;
        PaginateMapper paginateMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            List<AssetTypeEntity> list = this.$assetTypes;
            TradingRepositoryImpl tradingRepositoryImpl = this.this$0;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AssetTypeEntity assetTypeEntity = (AssetTypeEntity) it.next();
                instrumentAssetTypeMapper = tradingRepositoryImpl.instrumentAssetTypeMapper;
                AssetType mapTo = instrumentAssetTypeMapper.mapTo(assetTypeEntity);
                obj2 = mapTo != null ? mapTo.getKey() : null;
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            obj2 = arrayList2.isEmpty() ? null : arrayList2;
            this.label = 1;
            obj = mfClientManagerDelegate.getTradingOrderInstrumentDiscover(this.$queryString, this.$productId, this.$page, this.$pageSize, (List) obj2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        paginateMapper = this.this$0.paginateInstrumentMapper;
        return paginateMapper.mapFrom((PaginateResponse) obj);
    }
}
