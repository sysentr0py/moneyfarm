package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: CuratedCollectionsUIFlowProducer.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052$\u0010\u0007\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\b0\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/CuratedCollectionsUIFlowProducer;", "", "<init>", "()V", "produce", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;", "collectionsFlow", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CuratedCollectionsUIFlowProducer {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    public final Flow<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections> produce(Flow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> collectionsFlow, AssetTypeEntity selectedAssetType) {
        Intrinsics.checkNotNullParameter(collectionsFlow, "collectionsFlow");
        return FlowKt.flow(new CuratedCollectionsUIFlowProducer$produce$1(collectionsFlow, selectedAssetType, (Feature.CuratedCollections.Config[]) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.CuratedCollections(), Reflection.getOrCreateKotlinClass(Feature.CuratedCollections.Config[].class)), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CuratedCollectionsUIFlowProducer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/CuratedCollectionsUIFlowProducer$Companion;", "", "<init>", "()V", "filterCurated", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "", "", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "configs", "", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;", "(Ljava/util/Map;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;[Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;)Ljava/util/List;", "mapToCuratedCollectionsUI", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<InstrumentCollectionEntity> filterCurated(Map<String, InstrumentCollectionEntity> map, AssetTypeEntity assetTypeEntity, Feature.CuratedCollections.Config[] configArr) {
            InstrumentCollectionEntity instrumentCollectionEntity;
            Intrinsics.checkNotNullParameter(map, "<this>");
            if (configArr == null || configArr.length == 0) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Feature.CuratedCollections.Config config : configArr) {
                InstrumentCollectionEntity instrumentCollectionEntity2 = null;
                if ((Intrinsics.areEqual((Object) config.getShowInAll(), (Object) true) || assetTypeEntity != null) && (instrumentCollectionEntity = map.get(config.getUuid())) != null && instrumentCollectionEntity.getType() == InstrumentCollectionEntity.Type.Curated) {
                    instrumentCollectionEntity2 = instrumentCollectionEntity;
                }
                if (instrumentCollectionEntity2 != null) {
                    arrayList.add(instrumentCollectionEntity2);
                }
            }
            return arrayList;
        }

        public final List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> mapToCuratedCollectionsUI(List<InstrumentCollectionEntity> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<InstrumentCollectionEntity> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (InstrumentCollectionEntity instrumentCollectionEntity : list2) {
                String id = instrumentCollectionEntity.getId();
                String name = instrumentCollectionEntity.getName();
                String description = instrumentCollectionEntity.getDescription();
                InstrumentCollectionEntity.Icon icon = instrumentCollectionEntity.getIcon();
                arrayList.add(new XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item(id, name, description, icon != null ? RemoteIconUIModel.INSTANCE.fromCollectionEntity(icon) : null));
            }
            return arrayList;
        }
    }
}
