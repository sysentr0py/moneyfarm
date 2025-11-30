package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.SavedStateHandleKt;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingLoggerKt;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOPagingUIModel;
import com.moneyfarm.sections.instrument.discovery.XOSearchPageCustomListItem;
import com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel;
import io.sentry.protocol.Message;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: XOSearchPageViewModelImpl.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0012\u0010#\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u0015H\u0016J8\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0010*\u00020(2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150)2\u0006\u0010\"\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R.\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u00100\u0019X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModelImpl;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "parentUiModelFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "searchQueryFlow", "", "getSearchQueryFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageCustomListItem;", "getUiStateFlow$annotations", "()V", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "updateParentUiModel", "", "parentUIModel", "selectAssetType", "typeEntity", "setQuery", "query", "transformToUiState", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/collections/IndexedValue;", "selected", PagingLoggerKt.LOG_TAG, "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOSearchPageViewModelImpl extends XOSearchPageViewModel {

    @Deprecated
    public static final long DEBOUNCE_TIME = 250;
    private final XODiscoveryRoute.Search navArgs;
    private final MutableStateFlow<LiveDataResult<XODiscoveryParentModel>> parentUiModelFlow;
    private final TradingRepository repository;
    private final MutableStateFlow<String> searchQueryFlow;
    private final MutableStateFlow<AssetTypeEntity> selectedAssetType;
    private final Trackers trackers;
    private final StateFlow<LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> uiStateFlow;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ void getUiStateFlow$annotations() {
    }

    public XOSearchPageViewModelImpl(SavedStateHandle savedStateHandle, TradingRepository repository, Trackers trackers) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.repository = repository;
        this.trackers = trackers;
        this.navArgs = (XODiscoveryRoute.Search) SavedStateHandleKt.toRoute(savedStateHandle, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.Search.class), MapsKt.emptyMap());
        this.parentUiModelFlow = StateFlowKt.MutableStateFlow(null);
        this.selectedAssetType = StateFlowKt.MutableStateFlow(getNavArgs().getSelectedAssetType());
        this.searchQueryFlow = StateFlowKt.MutableStateFlow("");
        this.uiStateFlow = FlowKt.stateIn(FlowKt.channelFlow(new XOSearchPageViewModelImpl$uiStateFlow$1(this, null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), null);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel
    public XODiscoveryRoute.Search getNavArgs() {
        return this.navArgs;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel
    public MutableStateFlow<String> getSearchQueryFlow() {
        return this.searchQueryFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel
    public StateFlow<LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryChildViewModel
    public void updateParentUiModel(LiveDataResult<XODiscoveryParentModel> parentUIModel) {
        Intrinsics.checkNotNullParameter(parentUIModel, "parentUIModel");
        this.parentUiModelFlow.setValue(parentUIModel);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel
    public void selectAssetType(AssetTypeEntity typeEntity) {
        this.selectedAssetType.setValue(typeEntity);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel
    public void setQuery(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        getSearchQueryFlow().setValue(query);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>> transformToUiState(CoroutineScope coroutineScope, final IndexedValue<String> indexedValue, final XODiscoveryParentModel xODiscoveryParentModel, final AssetTypeEntity assetTypeEntity) {
        return new LiveDataResult.Success(new XOPagingUIModel(xODiscoveryParentModel.getSupportedAssetTypesConfig(), assetTypeEntity, CachedPagingDataKt.cachedIn(new Pager(XOPageViewModelCommon.INSTANCE.getPagingConfig(), 0, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagingSource transformToUiState$lambda$0;
                transformToUiState$lambda$0 = XOSearchPageViewModelImpl.transformToUiState$lambda$0(XODiscoveryParentModel.this, assetTypeEntity, indexedValue, this);
                return transformToUiState$lambda$0;
            }
        }).getFlow(), coroutineScope), null, FeatureProviders.INSTANCE.isEnabled(new Feature.XoAdvancedFilters())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource transformToUiState$lambda$0(XODiscoveryParentModel xODiscoveryParentModel, AssetTypeEntity assetTypeEntity, IndexedValue indexedValue, XOSearchPageViewModelImpl xOSearchPageViewModelImpl) {
        return new Paging(xODiscoveryParentModel.getProduct().getValue().getKey(), XOPageViewModelCommon.INSTANCE.resolveAssetTypesFromSelection(assetTypeEntity, xODiscoveryParentModel), (String) indexedValue.getValue(), xOSearchPageViewModelImpl.repository, xOSearchPageViewModelImpl.trackers, xODiscoveryParentModel.getInstrumentsWithPromo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: XOSearchPageViewModelImpl.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B?\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0015H\u0016¢\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModelImpl$Paging;", "Landroidx/paging/PagingSource;", "", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageCustomListItem;", "productId", "", "assetTypes", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "searchQuery", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "instrumentsWithPromo", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;)V", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Paging extends PagingSource<Integer, XOPagingUIModel.ListItem<? extends XOSearchPageCustomListItem>> {
        private final List<AssetTypeEntity> assetTypes;
        private final PromoFreeFeesEntity instrumentsWithPromo;
        private final String productId;
        private final TradingRepository repository;
        private final String searchQuery;
        private final Trackers trackers;

        /* JADX WARN: Multi-variable type inference failed */
        public Paging(String productId, List<? extends AssetTypeEntity> assetTypes, String searchQuery, TradingRepository repository, Trackers trackers, PromoFreeFeesEntity promoFreeFeesEntity) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
            Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
            Intrinsics.checkNotNullParameter(repository, "repository");
            Intrinsics.checkNotNullParameter(trackers, "trackers");
            this.productId = productId;
            this.assetTypes = assetTypes;
            this.searchQuery = searchQuery;
            this.repository = repository;
            this.trackers = trackers;
            this.instrumentsWithPromo = promoFreeFeesEntity;
        }

        @Override // androidx.paging.PagingSource
        /* renamed from: getRefreshKey, reason: merged with bridge method [inline-methods] */
        public Integer getRefreshKey2(PagingState<Integer, XOPagingUIModel.ListItem<? extends XOSearchPageCustomListItem>> state) {
            Integer nextKey;
            int intValue;
            Integer prevKey;
            Intrinsics.checkNotNullParameter(state, "state");
            Integer anchorPosition = state.getAnchorPosition();
            if (anchorPosition != null) {
                PagingSource.LoadResult.Page<Integer, XOPagingUIModel.ListItem<? extends XOSearchPageCustomListItem>> closestPageToPosition = state.closestPageToPosition(anchorPosition.intValue());
                if (closestPageToPosition != null && (prevKey = closestPageToPosition.getPrevKey()) != null) {
                    intValue = prevKey.intValue() + 1;
                } else if (closestPageToPosition != null && (nextKey = closestPageToPosition.getNextKey()) != null) {
                    intValue = nextKey.intValue() - 1;
                }
                return Integer.valueOf(intValue);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // androidx.paging.PagingSource
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, XOPagingUIModel.ListItem<? extends XOSearchPageCustomListItem>>> continuation) {
            XOSearchPageViewModelImpl$Paging$load$1 xOSearchPageViewModelImpl$Paging$load$1;
            int i;
            int i2;
            Either either;
            if (continuation instanceof XOSearchPageViewModelImpl$Paging$load$1) {
                xOSearchPageViewModelImpl$Paging$load$1 = (XOSearchPageViewModelImpl$Paging$load$1) continuation;
                if ((xOSearchPageViewModelImpl$Paging$load$1.label & Integer.MIN_VALUE) != 0) {
                    xOSearchPageViewModelImpl$Paging$load$1.label -= Integer.MIN_VALUE;
                    XOSearchPageViewModelImpl$Paging$load$1 xOSearchPageViewModelImpl$Paging$load$12 = xOSearchPageViewModelImpl$Paging$load$1;
                    Object obj = xOSearchPageViewModelImpl$Paging$load$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = xOSearchPageViewModelImpl$Paging$load$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        if (StringsKt.isBlank(this.searchQuery)) {
                            return new PagingSource.LoadResult.Error(new XOSearchPageViewModel.PagingError.NoQuery());
                        }
                        Integer key = loadParams.getKey();
                        int intValue = key != null ? key.intValue() : 0;
                        TradingRepository tradingRepository = this.repository;
                        String str = this.searchQuery;
                        String str2 = this.productId;
                        Integer boxInt = Boxing.boxInt(intValue);
                        Integer boxInt2 = Boxing.boxInt(loadParams.getLoadSize());
                        List<AssetTypeEntity> list = this.assetTypes;
                        xOSearchPageViewModelImpl$Paging$load$12.L$0 = SpillingKt.nullOutSpilledVariable(loadParams);
                        xOSearchPageViewModelImpl$Paging$load$12.I$0 = intValue;
                        xOSearchPageViewModelImpl$Paging$load$12.label = 1;
                        Object tradingOrderInstrumentDiscover$default = TradingRepository.getTradingOrderInstrumentDiscover$default(tradingRepository, str, str2, boxInt, boxInt2, list, null, xOSearchPageViewModelImpl$Paging$load$12, 32, null);
                        if (tradingOrderInstrumentDiscover$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        int i3 = intValue;
                        obj = tradingOrderInstrumentDiscover$default;
                        i2 = i3;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = xOSearchPageViewModelImpl$Paging$load$12.I$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                        PaginateEntity<InstrumentEntity> paginateEntity = (PaginateEntity) ((Either.Right) either).getValue();
                        List<XOPagingUIModel.ListItem.Asset> mapInstrumentsToUI = XOPageViewModelCommon.INSTANCE.mapInstrumentsToUI(paginateEntity, this.instrumentsWithPromo);
                        if (i2 == 0) {
                            if (mapInstrumentsToUI.isEmpty()) {
                                this.trackers.trackEvent(new TrackableEvent.ShareInvestingNoInstrumentsFound(this.searchQuery));
                                return new PagingSource.LoadResult.Error(new XOSearchPageViewModel.PagingError.NoResults());
                            }
                            mapInstrumentsToUI = CollectionsKt.plus((Collection) CollectionsKt.listOf(XOPagingUIModel.ListItem.Custom.m19318boximpl(XOPagingUIModel.ListItem.Custom.m19319constructorimpl(XOSearchPageCustomListItem.Header.INSTANCE))), (Iterable) mapInstrumentsToUI);
                        }
                        return new PagingSource.LoadResult.Page(mapInstrumentsToUI, null, paginateEntity.getItems().isEmpty() ? null : Boxing.boxInt(i2 + 1));
                    }
                    if (either instanceof Either.Left) {
                        return new PagingSource.LoadResult.Error(((MfErrorEntity) ((Either.Left) either).getValue()).getCause());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            xOSearchPageViewModelImpl$Paging$load$1 = new XOSearchPageViewModelImpl$Paging$load$1(this, continuation);
            XOSearchPageViewModelImpl$Paging$load$1 xOSearchPageViewModelImpl$Paging$load$122 = xOSearchPageViewModelImpl$Paging$load$1;
            Object obj2 = xOSearchPageViewModelImpl$Paging$load$122.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = xOSearchPageViewModelImpl$Paging$load$122.label;
            if (i != 0) {
            }
            either = (Either) obj2;
            if (!(either instanceof Either.Right)) {
            }
        }
    }

    /* compiled from: XOSearchPageViewModelImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModelImpl$Companion;", "", "<init>", "()V", "DEBOUNCE_TIME", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
