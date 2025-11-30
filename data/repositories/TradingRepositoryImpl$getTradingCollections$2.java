package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.mappers.trading.InstrumentCollectionMapper;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import com.moneyfarm.data.publicApi.trading.InstrumentCollection;
import com.moneyfarm.data.publicApi.trading.TradingCollectionsResponse;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import java.util.ArrayList;
import java.util.Iterator;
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

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$getTradingCollections$2", f = "TradingRepositoryImpl.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$getTradingCollections$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends InstrumentCollectionEntity>>, Object> {
    final /* synthetic */ List<AssetTypeEntity> $assetTypes;
    final /* synthetic */ String $productId;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TradingRepositoryImpl$getTradingCollections$2(TradingRepositoryImpl tradingRepositoryImpl, String str, List<? extends AssetTypeEntity> list, Continuation<? super TradingRepositoryImpl$getTradingCollections$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$productId = str;
        this.$assetTypes = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$getTradingCollections$2(this.this$0, this.$productId, this.$assetTypes, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends InstrumentCollectionEntity>> continuation) {
        return invoke2((Continuation<? super List<InstrumentCollectionEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<InstrumentCollectionEntity>> continuation) {
        return ((TradingRepositoryImpl$getTradingCollections$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object obj2;
        InstrumentAssetTypeMapper instrumentAssetTypeMapper;
        InstrumentCollectionMapper instrumentCollectionMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$productId;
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
            obj = mfClientManagerDelegate.getTradingCollections(str, (List) obj2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<InstrumentCollection> items = ((TradingCollectionsResponse) obj).getItems();
        instrumentCollectionMapper = this.this$0.instrumentCollectionMapper;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it2 = items.iterator();
        while (it2.hasNext()) {
            arrayList3.add(instrumentCollectionMapper.mapFrom((InstrumentCollection) it2.next()));
        }
        return arrayList3;
    }
}
