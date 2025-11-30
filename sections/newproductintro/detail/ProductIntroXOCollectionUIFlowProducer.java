package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.SingleCollectionUIFlowProducer;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: ProductIntroXOCollectionUIFlowProducer.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroXOCollectionUIFlowProducer;", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "singleCollectionUIFlowProducer", "Lcom/moneyfarm/sections/instrument/discovery/SingleCollectionUIFlowProducer;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/sections/instrument/discovery/SingleCollectionUIFlowProducer;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "collectionId", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "getCollectionId", "(Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;)Ljava/lang/String;", "produce", "Lkotlinx/coroutines/flow/Flow;", "baseSection", "(Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroXOCollectionUIFlowProducer {
    public static final int $stable = 8;
    private final SingleCollectionUIFlowProducer singleCollectionUIFlowProducer;
    private final TradingRepository tradingRepository;
    private final UserDataSource userDataSource;

    /* compiled from: ProductIntroXOCollectionUIFlowProducer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[XOProductEntity.values().length];
            try {
                iArr[XOProductEntity.Gia.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XOProductEntity.Isa.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProductIntroXOCollectionUIFlowProducer(TradingRepository tradingRepository, SingleCollectionUIFlowProducer singleCollectionUIFlowProducer, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(singleCollectionUIFlowProducer, "singleCollectionUIFlowProducer");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.tradingRepository = tradingRepository;
        this.singleCollectionUIFlowProducer = singleCollectionUIFlowProducer;
        this.userDataSource = userDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCollectionId(ProductIntro.InstrumentsCollection instrumentsCollection) {
        Feature.CollectionsExploreProduct.Config config = (Feature.CollectionsExploreProduct.Config) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.CollectionsExploreProduct(), Reflection.getOrCreateKotlinClass(Feature.CollectionsExploreProduct.Config.class));
        if (config == null) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[instrumentsCollection.getProduct().ordinal()];
        if (i == 1) {
            return config.getGiaCollectionId();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return config.getIsaCollectionId();
    }

    public final Object produce(ProductIntro.InstrumentsCollection instrumentsCollection, Continuation<? super Flow<ProductIntro.InstrumentsCollection>> continuation) {
        return FlowKt.flow(new ProductIntroXOCollectionUIFlowProducer$produce$2(instrumentsCollection, this, null));
    }
}
