package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SingleCollectionUIFlowProducer.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJD\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013*\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\u00020 *\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/SingleCollectionUIFlowProducer;", "", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "promoFreeFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "promoMapper", "Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;)V", "produce", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "assetTypes", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "type", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;", "collection", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "mapToCollectionItems", "Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "promoFees", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "pageSize", "", "getPageSize", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;)I", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SingleCollectionUIFlowProducer {
    public static final int $stable = 8;
    private final PromoFreeFeesUseCase promoFreeFeesUseCase;
    private final PromoFreeCashbackMapper promoMapper;
    private final TradingRepository repository;

    /* compiled from: SingleCollectionUIFlowProducer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.values().length];
            try {
                iArr[XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SingleCollectionUIFlowProducer(TradingRepository repository, PromoFreeFeesUseCase promoFreeFeesUseCase, PromoFreeCashbackMapper promoMapper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(promoFreeFeesUseCase, "promoFreeFeesUseCase");
        Intrinsics.checkNotNullParameter(promoMapper, "promoMapper");
        this.repository = repository;
        this.promoFreeFeesUseCase = promoFreeFeesUseCase;
        this.promoMapper = promoMapper;
    }

    public final Flow<XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> produce(XOProductEntity product, SortTypeEntity<InstrumentsSortFieldEntity> sort, List<? extends AssetTypeEntity> assetTypes, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode type, InstrumentCollectionEntity collection) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
        Intrinsics.checkNotNullParameter(type, "type");
        return FlowKt.flow(new SingleCollectionUIFlowProducer$produce$1(type, collection, this, product, sort, assetTypes, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<XOAssetItemUIModel> mapToCollectionItems(PaginateEntity<InstrumentEntity> paginateEntity, PromoFreeFeesEntity promoFreeFeesEntity) {
        List<InstrumentEntity> items = paginateEntity.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (InstrumentEntity instrumentEntity : items) {
            arrayList.add(XOAssetItemUIModel.INSTANCE.fromInstrumentEntity(this.promoMapper.hasAnyPromo(promoFreeFeesEntity, instrumentEntity.getId()), instrumentEntity));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPageSize(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[viewMode.ordinal()];
        if (i == 1) {
            return 6;
        }
        if (i == 2) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }
}
