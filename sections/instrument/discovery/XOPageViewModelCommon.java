package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.PagingConfig;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOPagingUIModel;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOPageViewModelCommon.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ \u0010#\u001a\b\u0012\u0004\u0012\u00020$0\r2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\b\u0010&\u001a\u0004\u0018\u00010'J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010)\u001a\u00020*J=\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\r2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0.2\u0006\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u00103\u001a\u000202¢\u0006\u0002\u00104J\u001e\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u00106\u001a\u0004\u0018\u00010\u000e2\u0006\u00107\u001a\u000208R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0010R\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u0004\u0018\u00010\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u00069"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOPageViewModelCommon;", "", "<init>", "()V", "mapper", "Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "getMapper", "()Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "PagingConfig", "Landroidx/paging/PagingConfig;", "getPagingConfig", "()Landroidx/paging/PagingConfig;", "ItAssetTypes", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getItAssetTypes", "()Ljava/util/List;", "GbAssetTypes", "getGbAssetTypes$annotations", "getGbAssetTypes", "getInstrumentRoute", "Lcom/moneyfarm/router/AppRoute;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "instrumentId", "", "mapInstrumentsToUI", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem$Asset;", MessageType.PAGE, "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "instrumentsWithPromo", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "implicitSelection", "getImplicitSelection", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)Ljava/util/List;", "findSortingOptions", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "collection", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "supportedAssetTypes", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "buildCollectionGroup", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "collections", "", "type", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "limit", "", "minInstrumentCount", "(Ljava/lang/Iterable;Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;Ljava/lang/Integer;I)Ljava/util/List;", "resolveAssetTypesFromSelection", "userSelected", "parentUIModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOPageViewModelCommon {
    public static final int $stable = 0;
    public static final XOPageViewModelCommon INSTANCE = new XOPageViewModelCommon();
    private static final PromoFreeCashbackMapper mapper = new PromoFreeCashbackMapper();

    /* compiled from: XOPageViewModelCommon.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[XOCollectionGroupUIModel.Type.values().length];
            try {
                iArr3[XOCollectionGroupUIModel.Type.Sectors.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[XOCollectionGroupUIModel.Type.Geographies.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static /* synthetic */ void getGbAssetTypes$annotations() {
    }

    private XOPageViewModelCommon() {
    }

    public final PromoFreeCashbackMapper getMapper() {
        return mapper;
    }

    public final PagingConfig getPagingConfig() {
        return new PagingConfig(20, 5, false, 20, 0, 0, 52, null);
    }

    private final List<AssetTypeEntity> getItAssetTypes() {
        return CollectionsKt.listOf((Object[]) new AssetTypeEntity[]{AssetTypeEntity.STOCK, AssetTypeEntity.ETF, AssetTypeEntity.BOND});
    }

    public final List<AssetTypeEntity> getGbAssetTypes() {
        return CollectionsKt.listOf((Object[]) new AssetTypeEntity[]{AssetTypeEntity.STOCK, AssetTypeEntity.ETF, AssetTypeEntity.MUTUAL_FUND, AssetTypeEntity.BOND});
    }

    public final AppRoute getInstrumentRoute(XODiscoveryParentViewModel xODiscoveryParentViewModel, String instrumentId) {
        Intrinsics.checkNotNullParameter(xODiscoveryParentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        LiveDataResult<XODiscoveryParentModel> value = xODiscoveryParentViewModel.getUiStateFlow().getValue();
        LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
        if (success == null) {
            return null;
        }
        boolean z = true;
        if (!Intrinsics.areEqual(((XODiscoveryParentModel) success.getData()).getLaunchMode(), XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE)) {
            XODiscoveryRootArgs.LaunchMode launchMode = ((XODiscoveryParentModel) success.getData()).getLaunchMode();
            XODiscoveryRootArgs.LaunchMode.OpenInstrumentInDiscovery openInstrumentInDiscovery = launchMode instanceof XODiscoveryRootArgs.LaunchMode.OpenInstrumentInDiscovery ? (XODiscoveryRootArgs.LaunchMode.OpenInstrumentInDiscovery) launchMode : null;
            if (openInstrumentInDiscovery == null || !openInstrumentInDiscovery.isRecurring()) {
                z = false;
            }
        }
        String portfolioId = ((XODiscoveryParentModel) success.getData()).getPortfolioId();
        if (portfolioId != null) {
            return new AppRoute.RouteToInstrumentDetails(new InstrumentDetailsPageArgs.WithPortfolio(instrumentId, portfolioId, z));
        }
        return new AppRoute.RouteToInstrumentDetails(new InstrumentDetailsPageArgs.WithXoProduct(instrumentId, ((XODiscoveryParentModel) success.getData()).getProduct(), z));
    }

    public final List<XOPagingUIModel.ListItem.Asset> mapInstrumentsToUI(PaginateEntity<InstrumentEntity> page, PromoFreeFeesEntity instrumentsWithPromo) {
        Intrinsics.checkNotNullParameter(page, "page");
        List<InstrumentEntity> items = page.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (InstrumentEntity instrumentEntity : items) {
            arrayList.add(XOPagingUIModel.ListItem.Asset.m19311boximpl(XOPagingUIModel.ListItem.Asset.m19312constructorimpl(XOAssetItemUIModel.INSTANCE.fromInstrumentEntity(mapper.hasAnyPromo(instrumentsWithPromo, instrumentEntity.getId()), instrumentEntity))));
        }
        return arrayList;
    }

    private final List<AssetTypeEntity> getImplicitSelection(AssetTypeEntity assetTypeEntity) {
        int i = assetTypeEntity == null ? -1 : WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()];
        if (i == -1 || i == 1) {
            return CollectionsKt.listOf(AssetTypeEntity.RIGHT);
        }
        return null;
    }

    public final List<InstrumentsSortFieldEntity> findSortingOptions(AssetTypeEntity selectedAssetType, InstrumentCollectionEntity collection) {
        List<InstrumentsSortFieldEntity> listOf;
        if (collection != null) {
            selectedAssetType = (AssetTypeEntity) CollectionsKt.singleOrNull((List) collection.getAssetTypes());
        }
        int i = selectedAssetType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[selectedAssetType.ordinal()];
        if (i == -1 || i == 2) {
            listOf = CollectionsKt.listOf(InstrumentsSortFieldEntity.Name);
        } else {
            listOf = CollectionsKt.listOf((Object[]) new InstrumentsSortFieldEntity[]{InstrumentsSortFieldEntity.Name, InstrumentsSortFieldEntity.Capitalization});
        }
        return FeatureProviders.INSTANCE.isEnabled(new Feature.XoAdvancedFilters()) ? CollectionsKt.plus((Collection<? extends InstrumentsSortFieldEntity>) listOf, InstrumentsSortFieldEntity.LatestPrice) : listOf;
    }

    public final List<AssetTypeEntity> supportedAssetTypes(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        if (i == 1) {
            return getItAssetTypes();
        }
        if (i == 2) {
            return CollectionsKt.listOf((Object[]) new AssetTypeEntity[]{AssetTypeEntity.STOCK, AssetTypeEntity.ETF, AssetTypeEntity.MUTUAL_FUND, AssetTypeEntity.BOND});
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ List buildCollectionGroup$default(XOPageViewModelCommon xOPageViewModelCommon, Iterable iterable, XOCollectionGroupUIModel.Type type, Integer num, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            i = 10;
        }
        return xOPageViewModelCommon.buildCollectionGroup(iterable, type, num, i);
    }

    public final List<XOCollectionGroupUIModel.Item> buildCollectionGroup(Iterable<InstrumentCollectionEntity> collections, XOCollectionGroupUIModel.Type type, Integer limit, int minInstrumentCount) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(type, "type");
        List createListBuilder = CollectionsKt.createListBuilder();
        int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        if (i == 1) {
            function1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean buildCollectionGroup$lambda$5$lambda$2;
                    buildCollectionGroup$lambda$5$lambda$2 = XOPageViewModelCommon.buildCollectionGroup$lambda$5$lambda$2((InstrumentCollectionEntity.GroupCriteria) obj);
                    return Boolean.valueOf(buildCollectionGroup$lambda$5$lambda$2);
                }
            };
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            function1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean buildCollectionGroup$lambda$5$lambda$3;
                    buildCollectionGroup$lambda$5$lambda$3 = XOPageViewModelCommon.buildCollectionGroup$lambda$5$lambda$3((InstrumentCollectionEntity.GroupCriteria) obj);
                    return Boolean.valueOf(buildCollectionGroup$lambda$5$lambda$3);
                }
            };
        }
        for (InstrumentCollectionEntity instrumentCollectionEntity : CollectionsKt.sortedWith(collections, new Comparator() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon$buildCollectionGroup$lambda$5$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((InstrumentCollectionEntity) t2).getInstrumentCount(), ((InstrumentCollectionEntity) t).getInstrumentCount());
            }
        })) {
            InstrumentCollectionEntity.GroupCriteria groupCriteria = instrumentCollectionEntity.getGroupCriteria();
            Integer instrumentCount = instrumentCollectionEntity.getInstrumentCount();
            int intValue = instrumentCount != null ? instrumentCount.intValue() : 0;
            if (groupCriteria != null && ((Boolean) function1.invoke(groupCriteria)).booleanValue() && intValue >= minInstrumentCount) {
                String id = instrumentCollectionEntity.getId();
                String name = instrumentCollectionEntity.getName();
                InstrumentCollectionEntity.Icon icon = instrumentCollectionEntity.getIcon();
                createListBuilder.add(new XOCollectionGroupUIModel.Item(id, name, intValue, icon != null ? RemoteIconUIModel.INSTANCE.fromCollectionEntity(icon) : null));
                int size = createListBuilder.size();
                if (limit != null && size == limit.intValue()) {
                    break;
                }
            }
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildCollectionGroup$lambda$5$lambda$2(InstrumentCollectionEntity.GroupCriteria groupCriteria) {
        return groupCriteria instanceof InstrumentCollectionEntity.GroupCriteria.Sector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildCollectionGroup$lambda$5$lambda$3(InstrumentCollectionEntity.GroupCriteria groupCriteria) {
        return groupCriteria instanceof InstrumentCollectionEntity.GroupCriteria.Geography;
    }

    public final List<AssetTypeEntity> resolveAssetTypesFromSelection(AssetTypeEntity userSelected, XODiscoveryParentModel parentUIModel) {
        Intrinsics.checkNotNullParameter(parentUIModel, "parentUIModel");
        List createListBuilder = CollectionsKt.createListBuilder();
        if (userSelected != null) {
            createListBuilder.add(userSelected);
        } else {
            for (XODiscoveryParentModel.AssetTypeConfig assetTypeConfig : parentUIModel.getSupportedAssetTypesConfig()) {
                if (assetTypeConfig.getEnabled()) {
                    createListBuilder.add(assetTypeConfig.getType());
                }
            }
        }
        List<AssetTypeEntity> implicitSelection = INSTANCE.getImplicitSelection(userSelected);
        if (implicitSelection != null) {
            createListBuilder.addAll(implicitSelection);
        }
        if (parentUIModel.getLaunchMode() instanceof XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection) {
            final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean resolveAssetTypesFromSelection$lambda$11$lambda$9;
                    resolveAssetTypesFromSelection$lambda$11$lambda$9 = XOPageViewModelCommon.resolveAssetTypesFromSelection$lambda$11$lambda$9((AssetTypeEntity) obj);
                    return Boolean.valueOf(resolveAssetTypesFromSelection$lambda$11$lambda$9);
                }
            };
            createListBuilder.removeIf(new Predicate() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon$$ExternalSyntheticLambda3
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean resolveAssetTypesFromSelection$lambda$11$lambda$10;
                    resolveAssetTypesFromSelection$lambda$11$lambda$10 = XOPageViewModelCommon.resolveAssetTypesFromSelection$lambda$11$lambda$10(Function1.this, obj);
                    return resolveAssetTypesFromSelection$lambda$11$lambda$10;
                }
            });
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAssetTypesFromSelection$lambda$11$lambda$10(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAssetTypesFromSelection$lambda$11$lambda$9(AssetTypeEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it == AssetTypeEntity.RIGHT;
    }
}
