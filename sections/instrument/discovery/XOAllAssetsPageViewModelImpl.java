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
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsCustomListItem;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOPagingUIModel;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import io.sentry.protocol.Message;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: XOAllAssetsPageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 92\u00020\u0001:\u000289B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0012\u0010,\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010\u001aH\u0016J\u0016\u0010.\u001a\u00020*2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\b\u00100\u001a\u00020*H\u0016JL\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00102\u0006\u00102\u001a\u0002032\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\b\u00105\u001a\u0004\u0018\u00010\u001a2\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002J\b\u00107\u001a\u00020*H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u0012\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u00100\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u001f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0018\u00010\u00100 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006:"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModelImpl;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "parentUiModelFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "parentUiModelAndCollectionFlow", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "getParentUiModelAndCollectionFlow", "()Lkotlinx/coroutines/flow/Flow;", "userSelectedAssetTypeFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "filtersCacheFlow", "", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "searchSupported", "", "getSearchSupported", "()Z", "updateParentUiModel", "", "parentUIModel", "selectAssetType", "typeEntity", "selectSort", "sort", "reloadPage", "transformToUiState", "paginateCacheScope", "Lkotlinx/coroutines/CoroutineScope;", "parentUIModelAndCollection", "userSelected", "userSelectedSort", "onCleared", PagingLoggerKt.LOG_TAG, "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOAllAssetsPageViewModelImpl extends XOAllAssetsPageViewModel {
    private final MutableStateFlow<Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>> filtersCacheFlow;
    private final XODiscoveryRoute.AllAssets navArgs;
    private final MutableSharedFlow<LiveDataResult<XODiscoveryParentModel>> parentUiModelFlow;
    private final TradingRepository repository;
    private final boolean searchSupported;
    private final StateFlow<LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> uiStateFlow;
    private final MutableStateFlow<AssetTypeEntity> userSelectedAssetTypeFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public XOAllAssetsPageViewModelImpl(SavedStateHandle savedStateHandle, TradingRepository repository, Trackers trackers) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.repository = repository;
        this.navArgs = (XODiscoveryRoute.AllAssets) SavedStateHandleKt.toRoute(savedStateHandle, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.AllAssets.class), MapsKt.emptyMap());
        this.parentUiModelFlow = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.userSelectedAssetTypeFlow = StateFlowKt.MutableStateFlow(getNavArgs().getSelectedAssetType());
        this.filtersCacheFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.uiStateFlow = FlowKt.stateIn(FlowKt.channelFlow(new XOAllAssetsPageViewModelImpl$uiStateFlow$1(this, trackers, null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
        this.searchSupported = getNavArgs().getCollectionId() == null;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel
    public XODiscoveryRoute.AllAssets getNavArgs() {
        return this.navArgs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>>> getParentUiModelAndCollectionFlow() {
        final MutableSharedFlow<LiveDataResult<XODiscoveryParentModel>> mutableSharedFlow = this.parentUiModelFlow;
        return (Flow) new Flow<LiveDataResult<Pair<? extends XODiscoveryParentModel, ? extends InstrumentCollectionEntity>>>() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ XOAllAssetsPageViewModelImpl this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$special$$inlined$map$1$2", f = "XOAllAssetsPageViewModelImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {58, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", g.h, "$this$mapSuccess$iv", "parentUiModel", "collectionId", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-XOAllAssetsPageViewModelImpl$parentUiModelAndCollectionFlow$1", "$i$f$mapSuccess", "$i$a$-mapSuccess-XOAllAssetsPageViewModelImpl$parentUiModelAndCollectionFlow$1$1", "$i$a$-let-XOAllAssetsPageViewModelImpl$parentUiModelAndCollectionFlow$1$1$1", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    int I$1;
                    int I$2;
                    int I$3;
                    int I$4;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, XOAllAssetsPageViewModelImpl xOAllAssetsPageViewModelImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = xOAllAssetsPageViewModelImpl;
                }

                /* JADX WARN: Code restructure failed: missing block: B:23:0x01cc, code lost:
                
                    if (r8.emit(r1, r2) != r3) goto L53;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:19:0x014d  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0161  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    int i2;
                    Object obj2;
                    Object obj3;
                    AnonymousClass1 anonymousClass12;
                    LiveDataResult.Success success;
                    FlowCollector flowCollector;
                    TradingRepository tradingRepository;
                    int i3;
                    XODiscoveryParentModel xODiscoveryParentModel;
                    FlowCollector flowCollector2;
                    FlowCollector flowCollector3;
                    FlowCollector flowCollector4;
                    FlowCollector flowCollector5;
                    FlowCollector flowCollector6;
                    Either either;
                    LiveDataResult.Failure failure;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj4 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj4);
                                FlowCollector flowCollector7 = this.$this_unsafeFlow;
                                AnonymousClass1 anonymousClass13 = anonymousClass1;
                                LiveDataResult liveDataResult = (LiveDataResult) obj;
                                i2 = 0;
                                if (liveDataResult == null) {
                                    obj2 = obj;
                                    obj3 = obj2;
                                    anonymousClass12 = anonymousClass1;
                                    success = null;
                                    flowCollector = flowCollector7;
                                    flowCollector4 = flowCollector7;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.L$4 = null;
                                    anonymousClass1.L$5 = null;
                                    anonymousClass1.L$6 = null;
                                    anonymousClass1.L$7 = null;
                                    anonymousClass1.L$8 = null;
                                    anonymousClass1.L$9 = null;
                                    anonymousClass1.I$0 = i2;
                                    anonymousClass1.label = 2;
                                } else {
                                    if (liveDataResult instanceof LiveDataResult.ErrorException) {
                                        success = new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) liveDataResult).getErr());
                                    } else if (liveDataResult instanceof LiveDataResult.Failure) {
                                        success = new LiveDataResult.Failure(((LiveDataResult.Failure) liveDataResult).getErr());
                                    } else if (liveDataResult instanceof LiveDataResult.Loading) {
                                        LiveDataResult.Loading loading = (LiveDataResult.Loading) liveDataResult;
                                        success = new LiveDataResult.Loading(loading.getLoading(), loading.getLoadingMessage());
                                    } else {
                                        if (!(liveDataResult instanceof LiveDataResult.Success)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        XODiscoveryParentModel xODiscoveryParentModel2 = (XODiscoveryParentModel) ((LiveDataResult.Success) liveDataResult).getData();
                                        String collectionId = this.this$0.getNavArgs().getCollectionId();
                                        if (collectionId != null) {
                                            XOAllAssetsPageViewModelImpl.Companion companion = XOAllAssetsPageViewModelImpl.INSTANCE;
                                            tradingRepository = this.this$0.repository;
                                            String key = xODiscoveryParentModel2.getProduct().getValue().getKey();
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                                            anonymousClass1.L$4 = flowCollector7;
                                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                            anonymousClass1.L$8 = xODiscoveryParentModel2;
                                            anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(collectionId);
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.I$1 = 0;
                                            anonymousClass1.I$2 = 0;
                                            anonymousClass1.I$3 = 0;
                                            anonymousClass1.I$4 = 0;
                                            anonymousClass1.label = 1;
                                            obj4 = companion.getTradingCollection(tradingRepository, key, collectionId, anonymousClass1);
                                            if (obj4 != coroutine_suspended) {
                                                obj3 = obj;
                                                anonymousClass12 = anonymousClass1;
                                                i3 = 0;
                                                xODiscoveryParentModel = xODiscoveryParentModel2;
                                                obj2 = obj3;
                                                flowCollector2 = flowCollector7;
                                                flowCollector6 = flowCollector7;
                                            }
                                            return coroutine_suspended;
                                        }
                                        success = new LiveDataResult.Success(TuplesKt.to(xODiscoveryParentModel2, null));
                                    }
                                    obj2 = obj;
                                    obj3 = obj2;
                                    anonymousClass12 = anonymousClass1;
                                    flowCollector3 = flowCollector7;
                                    flowCollector5 = flowCollector7;
                                    FlowCollector flowCollector8 = flowCollector5;
                                    flowCollector4 = flowCollector3;
                                    flowCollector = flowCollector8;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.L$4 = null;
                                    anonymousClass1.L$5 = null;
                                    anonymousClass1.L$6 = null;
                                    anonymousClass1.L$7 = null;
                                    anonymousClass1.L$8 = null;
                                    anonymousClass1.L$9 = null;
                                    anonymousClass1.I$0 = i2;
                                    anonymousClass1.label = 2;
                                }
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i4 = anonymousClass1.I$0;
                                    Object obj5 = anonymousClass1.L$2;
                                    Object obj6 = anonymousClass1.L$0;
                                    ResultKt.throwOnFailure(obj4);
                                    return Unit.INSTANCE;
                                }
                                int i5 = anonymousClass1.I$4;
                                int i6 = anonymousClass1.I$3;
                                int i7 = anonymousClass1.I$2;
                                int i8 = anonymousClass1.I$1;
                                i3 = anonymousClass1.I$0;
                                xODiscoveryParentModel = (XODiscoveryParentModel) anonymousClass1.L$8;
                                FlowCollector flowCollector9 = (FlowCollector) anonymousClass1.L$4;
                                flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                                obj2 = anonymousClass1.L$2;
                                anonymousClass12 = (AnonymousClass1) anonymousClass1.L$1;
                                obj3 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj4);
                                flowCollector6 = flowCollector9;
                            }
                            either = (Either) obj4;
                            if (!(either instanceof Either.Right)) {
                                failure = new LiveDataResult.Success(TuplesKt.to(xODiscoveryParentModel, (InstrumentCollectionEntity) ((Either.Right) either).getValue()));
                            } else {
                                if (!(either instanceof Either.Left)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                            }
                            FlowCollector flowCollector10 = flowCollector2;
                            i2 = i3;
                            flowCollector3 = flowCollector6;
                            flowCollector5 = flowCollector10;
                            success = failure;
                            FlowCollector flowCollector82 = flowCollector5;
                            flowCollector4 = flowCollector3;
                            flowCollector = flowCollector82;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.I$0 = i2;
                            anonymousClass1.label = 2;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj42 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    either = (Either) obj42;
                    if (!(either instanceof Either.Right)) {
                    }
                    FlowCollector flowCollector102 = flowCollector2;
                    i2 = i3;
                    flowCollector3 = flowCollector6;
                    flowCollector5 = flowCollector102;
                    success = failure;
                    FlowCollector flowCollector822 = flowCollector5;
                    flowCollector4 = flowCollector3;
                    flowCollector = flowCollector822;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super LiveDataResult<Pair<? extends XODiscoveryParentModel, ? extends InstrumentCollectionEntity>>> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel
    public StateFlow<LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel
    public boolean getSearchSupported() {
        return this.searchSupported;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryChildViewModel
    public void updateParentUiModel(LiveDataResult<XODiscoveryParentModel> parentUIModel) {
        Intrinsics.checkNotNullParameter(parentUIModel, "parentUIModel");
        if (Intrinsics.areEqual(parentUIModel, CollectionsKt.firstOrNull((List) this.parentUiModelFlow.getReplayCache()))) {
            return;
        }
        this.parentUiModelFlow.tryEmit(parentUIModel);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel
    public void selectAssetType(AssetTypeEntity typeEntity) {
        this.userSelectedAssetTypeFlow.tryEmit(typeEntity);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel
    public void selectSort(SortTypeEntity<InstrumentsSortFieldEntity> sort) {
        Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>> value;
        Intrinsics.checkNotNullParameter(sort, "sort");
        MutableStateFlow<Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>> mutableStateFlow = this.filtersCacheFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(this.userSelectedAssetTypeFlow.getValue(), sort))));
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel
    public void reloadPage() {
        LiveDataResult<XODiscoveryParentModel> liveDataResult = (LiveDataResult) CollectionsKt.firstOrNull((List) this.parentUiModelFlow.getReplayCache());
        if (liveDataResult != null) {
            this.parentUiModelFlow.tryEmit(liveDataResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>> transformToUiState(CoroutineScope paginateCacheScope, Pair<XODiscoveryParentModel, InstrumentCollectionEntity> parentUIModelAndCollection, final AssetTypeEntity userSelected, final SortTypeEntity<InstrumentsSortFieldEntity> userSelectedSort) {
        SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity;
        AssetTypeEntity assetTypeEntity;
        List<AssetTypeEntity> assetTypes;
        final XODiscoveryParentModel component1 = parentUIModelAndCollection.component1();
        final InstrumentCollectionEntity component2 = parentUIModelAndCollection.component2();
        final List<InstrumentsSortFieldEntity> findSortingOptions = XOPageViewModelCommon.INSTANCE.findSortingOptions(userSelected, component2);
        if (userSelectedSort == null) {
            InstrumentsSortFieldEntity instrumentsSortFieldEntity = (InstrumentsSortFieldEntity) CollectionsKt.first((List) findSortingOptions);
            sortTypeEntity = new SortTypeEntity<>(instrumentsSortFieldEntity, instrumentsSortFieldEntity.getPreferredOrder());
        } else {
            sortTypeEntity = userSelectedSort;
        }
        AssetTypeEntity assetTypeEntity2 = null;
        List<XODiscoveryParentModel.AssetTypeConfig> supportedAssetTypesConfig = INSTANCE.getAllowAssetTypeChange(getNavArgs()) ? component1.getSupportedAssetTypesConfig() : null;
        if (userSelected == null) {
            if (component2 != null && (assetTypes = component2.getAssetTypes()) != null) {
                assetTypeEntity2 = (AssetTypeEntity) CollectionsKt.singleOrNull((List) assetTypes);
            }
            assetTypeEntity = assetTypeEntity2;
        } else {
            assetTypeEntity = userSelected;
        }
        return new LiveDataResult.Success(new XOPagingUIModel(supportedAssetTypesConfig, assetTypeEntity, CachedPagingDataKt.cachedIn(new Pager(XOPageViewModelCommon.INSTANCE.getPagingConfig(), 0, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagingSource transformToUiState$lambda$11$lambda$10;
                transformToUiState$lambda$11$lambda$10 = XOAllAssetsPageViewModelImpl.transformToUiState$lambda$11$lambda$10(XODiscoveryParentModel.this, component2, userSelected, userSelectedSort, findSortingOptions, this);
                return transformToUiState$lambda$11$lambda$10;
            }
        }).getFlow(), paginateCacheScope), new XOFiltersUIModel(sortTypeEntity, findSortingOptions), FeatureProviders.INSTANCE.isEnabled(new Feature.XoAdvancedFilters())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource transformToUiState$lambda$11$lambda$10(XODiscoveryParentModel xODiscoveryParentModel, InstrumentCollectionEntity instrumentCollectionEntity, AssetTypeEntity assetTypeEntity, SortTypeEntity sortTypeEntity, List list, XOAllAssetsPageViewModelImpl xOAllAssetsPageViewModelImpl) {
        String key = xODiscoveryParentModel.getProduct().getValue().getKey();
        List<AssetTypeEntity> resolveAssetTypesFromSelection = XOPageViewModelCommon.INSTANCE.resolveAssetTypesFromSelection(assetTypeEntity, xODiscoveryParentModel);
        if (sortTypeEntity == null) {
            InstrumentsSortFieldEntity instrumentsSortFieldEntity = (InstrumentsSortFieldEntity) CollectionsKt.first(list);
            sortTypeEntity = new SortTypeEntity(instrumentsSortFieldEntity, instrumentsSortFieldEntity.getPreferredOrder());
        }
        return new Paging(key, instrumentCollectionEntity, resolveAssetTypesFromSelection, sortTypeEntity, xOAllAssetsPageViewModelImpl.repository, xODiscoveryParentModel.getInstrumentsWithPromo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: XOAllAssetsPageViewModelImpl.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BG\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0017H\u0016¢\u0006\u0002\u0010\u0018J.\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModelImpl$Paging;", "Landroidx/paging/PagingSource;", "", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel$ListItem;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "productId", "", "collection", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "assetTypes", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "instrumentsWithPromo", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;Ljava/util/List;Lcom/moneyfarm/domain/entities/SortTypeEntity;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;)V", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Paging extends PagingSource<Integer, XOPagingUIModel.ListItem<? extends XOAllAssetsCustomListItem>> {
        private final List<AssetTypeEntity> assetTypes;
        private final InstrumentCollectionEntity collection;
        private final PromoFreeFeesEntity instrumentsWithPromo;
        private final String productId;
        private final TradingRepository repository;
        private final SortTypeEntity<InstrumentsSortFieldEntity> sort;

        /* JADX WARN: Multi-variable type inference failed */
        public Paging(String productId, InstrumentCollectionEntity instrumentCollectionEntity, List<? extends AssetTypeEntity> assetTypes, SortTypeEntity<InstrumentsSortFieldEntity> sort, TradingRepository repository, PromoFreeFeesEntity promoFreeFeesEntity) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
            Intrinsics.checkNotNullParameter(sort, "sort");
            Intrinsics.checkNotNullParameter(repository, "repository");
            this.productId = productId;
            this.collection = instrumentCollectionEntity;
            this.assetTypes = assetTypes;
            this.sort = sort;
            this.repository = repository;
            this.instrumentsWithPromo = promoFreeFeesEntity;
        }

        @Override // androidx.paging.PagingSource
        /* renamed from: getRefreshKey */
        public Integer getRefreshKey2(PagingState<Integer, XOPagingUIModel.ListItem<? extends XOAllAssetsCustomListItem>> state) {
            Integer nextKey;
            int intValue;
            Integer prevKey;
            Intrinsics.checkNotNullParameter(state, "state");
            Integer anchorPosition = state.getAnchorPosition();
            if (anchorPosition != null) {
                PagingSource.LoadResult.Page<Integer, XOPagingUIModel.ListItem<? extends XOAllAssetsCustomListItem>> closestPageToPosition = state.closestPageToPosition(anchorPosition.intValue());
                if (closestPageToPosition != null && (prevKey = closestPageToPosition.getPrevKey()) != null) {
                    intValue = prevKey.intValue() + 1;
                } else if (closestPageToPosition != null && (nextKey = closestPageToPosition.getNextKey()) != null) {
                    intValue = nextKey.intValue() - 1;
                }
                return Integer.valueOf(intValue);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
        @Override // androidx.paging.PagingSource
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, XOPagingUIModel.ListItem<? extends XOAllAssetsCustomListItem>>> continuation) {
            XOAllAssetsPageViewModelImpl$Paging$load$1 xOAllAssetsPageViewModelImpl$Paging$load$1;
            int i;
            char c;
            int i2;
            Either either;
            List emptyList;
            List emptyList2;
            InstrumentCollectionEntity instrumentCollectionEntity;
            if (continuation instanceof XOAllAssetsPageViewModelImpl$Paging$load$1) {
                xOAllAssetsPageViewModelImpl$Paging$load$1 = (XOAllAssetsPageViewModelImpl$Paging$load$1) continuation;
                if ((xOAllAssetsPageViewModelImpl$Paging$load$1.label & Integer.MIN_VALUE) != 0) {
                    xOAllAssetsPageViewModelImpl$Paging$load$1.label -= Integer.MIN_VALUE;
                    XOAllAssetsPageViewModelImpl$Paging$load$1 xOAllAssetsPageViewModelImpl$Paging$load$12 = xOAllAssetsPageViewModelImpl$Paging$load$1;
                    Object obj = xOAllAssetsPageViewModelImpl$Paging$load$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = xOAllAssetsPageViewModelImpl$Paging$load$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Integer key = loadParams.getKey();
                        int intValue = key != null ? key.intValue() : 0;
                        TradingRepository tradingRepository = this.repository;
                        String str = this.productId;
                        InstrumentCollectionEntity instrumentCollectionEntity2 = this.collection;
                        String id = instrumentCollectionEntity2 != null ? instrumentCollectionEntity2.getId() : null;
                        Integer boxInt = Boxing.boxInt(intValue);
                        Integer boxInt2 = Boxing.boxInt(loadParams.getLoadSize());
                        SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity = this.sort;
                        List<AssetTypeEntity> list = this.assetTypes;
                        xOAllAssetsPageViewModelImpl$Paging$load$12.L$0 = SpillingKt.nullOutSpilledVariable(loadParams);
                        xOAllAssetsPageViewModelImpl$Paging$load$12.I$0 = intValue;
                        xOAllAssetsPageViewModelImpl$Paging$load$12.label = 1;
                        c = 1;
                        Object tradingOrderInstrument$default = TradingRepository.getTradingOrderInstrument$default(tradingRepository, str, id, boxInt, boxInt2, sortTypeEntity, list, null, xOAllAssetsPageViewModelImpl$Paging$load$12, 64, null);
                        if (tradingOrderInstrument$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = intValue;
                        obj = tradingOrderInstrument$default;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = xOAllAssetsPageViewModelImpl$Paging$load$12.I$0;
                        ResultKt.throwOnFailure(obj);
                        c = 1;
                    }
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                        PaginateEntity<InstrumentEntity> paginateEntity = (PaginateEntity) ((Either.Right) either).getValue();
                        List<XOPagingUIModel.ListItem.Asset> mapInstrumentsToUI = XOPageViewModelCommon.INSTANCE.mapInstrumentsToUI(paginateEntity, this.instrumentsWithPromo);
                        if (i2 == 0) {
                            int totalItems = paginateEntity.getTotalItems();
                            InstrumentCollectionEntity instrumentCollectionEntity3 = this.collection;
                            emptyList = CollectionsKt.listOf(XOPagingUIModel.ListItem.Custom.m19318boximpl(XOPagingUIModel.ListItem.Custom.m19319constructorimpl(new XOAllAssetsCustomListItem.Header(totalItems, instrumentCollectionEntity3 != null ? instrumentCollectionEntity3.getDescription() : null))));
                        } else {
                            emptyList = CollectionsKt.emptyList();
                        }
                        if (paginateEntity.getItems().isEmpty() && (instrumentCollectionEntity = this.collection) != null) {
                            XOPagingUIModel.ListItem.Custom[] customArr = new XOPagingUIModel.ListItem.Custom[2];
                            customArr[0] = XOPagingUIModel.ListItem.Custom.m19318boximpl(XOPagingUIModel.ListItem.Custom.m19319constructorimpl(XOAllAssetsCustomListItem.BrowseAllAction.m19188boximpl(XOAllAssetsCustomListItem.BrowseAllAction.m19189constructorimpl((AssetTypeEntity) CollectionsKt.singleOrNull((List) instrumentCollectionEntity.getAssetTypes())))));
                            customArr[c] = XOPagingUIModel.ListItem.Custom.m19318boximpl(XOPagingUIModel.ListItem.Custom.m19319constructorimpl(XOAllAssetsCustomListItem.Footer.m19195boximpl(XOAllAssetsCustomListItem.Footer.m19196constructorimpl(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13519x35135861(), new MfSParam[0])))));
                            emptyList2 = CollectionsKt.listOf((Object[]) customArr);
                        } else {
                            emptyList2 = CollectionsKt.emptyList();
                        }
                        return new PagingSource.LoadResult.Page(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) emptyList, (Iterable) mapInstrumentsToUI), (Iterable) emptyList2), null, paginateEntity.getItems().isEmpty() ? null : Boxing.boxInt(i2 + 1));
                    }
                    if (either instanceof Either.Left) {
                        return new PagingSource.LoadResult.Error(((MfErrorEntity) ((Either.Left) either).getValue()).getCause());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            xOAllAssetsPageViewModelImpl$Paging$load$1 = new XOAllAssetsPageViewModelImpl$Paging$load$1(this, continuation);
            XOAllAssetsPageViewModelImpl$Paging$load$1 xOAllAssetsPageViewModelImpl$Paging$load$122 = xOAllAssetsPageViewModelImpl$Paging$load$1;
            Object obj2 = xOAllAssetsPageViewModelImpl$Paging$load$122.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = xOAllAssetsPageViewModelImpl$Paging$load$122.label;
            if (i != 0) {
            }
            either = (Either) obj2;
            if (!(either instanceof Either.Right)) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        System.out.println((Object) "cleared");
    }

    /* compiled from: XOAllAssetsPageViewModelImpl.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\fR\u0015\u0010\r\u001a\u00020\u000e*\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModelImpl$Companion;", "", "<init>", "()V", "getTradingCollection", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "Lcom/moneyfarm/domain/repository/TradingRepository;", "productId", "", "id", "(Lcom/moneyfarm/domain/repository/TradingRepository;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allowAssetTypeChange", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "getAllowAssetTypeChange", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;)Z", "viewedTrackingEvent", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "getViewedTrackingEvent", "(Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;)Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: XOAllAssetsPageViewModelImpl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[InstrumentCollectionEntity.Type.values().length];
                try {
                    iArr[InstrumentCollectionEntity.Type.Curated.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InstrumentCollectionEntity.Type.MarketDataDriven.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InstrumentCollectionEntity.Type.ManuallySelected.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[InstrumentCollectionEntity.Type.Unknown.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0099 A[Catch: all -> 0x00f3, RaiseCancellationException -> 0x00fd, TryCatch #3 {RaiseCancellationException -> 0x00fd, all -> 0x00f3, blocks: (B:13:0x0093, B:15:0x0099, B:16:0x00a7, B:18:0x00ad, B:22:0x00c0, B:24:0x00c4, B:25:0x00dc, B:28:0x00cd, B:29:0x00d7, B:33:0x00d8, B:35:0x00ed, B:36:0x00f2, B:48:0x0064), top: B:47:0x0064 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00d8 A[Catch: all -> 0x00f3, RaiseCancellationException -> 0x00fd, TryCatch #3 {RaiseCancellationException -> 0x00fd, all -> 0x00f3, blocks: (B:13:0x0093, B:15:0x0099, B:16:0x00a7, B:18:0x00ad, B:22:0x00c0, B:24:0x00c4, B:25:0x00dc, B:28:0x00cd, B:29:0x00d7, B:33:0x00d8, B:35:0x00ed, B:36:0x00f2, B:48:0x0064), top: B:47:0x0064 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object getTradingCollection(TradingRepository tradingRepository, String str, String str2, Continuation<? super Either<? extends MfErrorEntity, InstrumentCollectionEntity>> continuation) {
            XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1 xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1;
            int i;
            DefaultRaise defaultRaise;
            DefaultRaise defaultRaise2;
            Object obj;
            Raise raise;
            Raise raise2;
            Either.Right right;
            Object obj2;
            if (continuation instanceof XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1) {
                xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1 = (XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1) continuation;
                if ((xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.label & Integer.MIN_VALUE) != 0) {
                    xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.label -= Integer.MIN_VALUE;
                    Object obj3 = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj3);
                        defaultRaise = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise3 = defaultRaise;
                            List<? extends AssetTypeEntity> emptyList = CollectionsKt.emptyList();
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$0 = SpillingKt.nullOutSpilledVariable(tradingRepository);
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$2 = str2;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$3 = defaultRaise;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$4 = defaultRaise3;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$5 = defaultRaise3;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$0 = 0;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$1 = 0;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$2 = 0;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$3 = 0;
                            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.label = 1;
                            Object tradingCollections = tradingRepository.getTradingCollections(str, emptyList, xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1);
                            if (tradingCollections == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = tradingCollections;
                            raise = defaultRaise3;
                            raise2 = raise;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2 = defaultRaise;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise2 = defaultRaise;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$3;
                        int i3 = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$2;
                        int i4 = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$1;
                        int i5 = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.I$0;
                        raise = (Raise) xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$5;
                        raise2 = (Raise) xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$4;
                        defaultRaise2 = (DefaultRaise) xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$3;
                        String str3 = (String) xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.L$2;
                        try {
                            ResultKt.throwOnFailure(obj3);
                            obj = obj3;
                            defaultRaise = defaultRaise2;
                            str2 = str3;
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    right = (Either) obj;
                    if (!(right instanceof Either.Right)) {
                        Iterator it = ((List) ((Either.Right) right).getValue()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            if (Intrinsics.areEqual(((InstrumentCollectionEntity) obj2).getId(), str2)) {
                                break;
                            }
                        }
                        InstrumentCollectionEntity instrumentCollectionEntity = (InstrumentCollectionEntity) obj2;
                        if (instrumentCollectionEntity == null) {
                            raise2.raise(MfErrorEntity.EmptyError.INSTANCE);
                            throw new KotlinNothingValueException();
                        }
                        right = new Either.Right(instrumentCollectionEntity);
                    } else if (!(right instanceof Either.Left)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InstrumentCollectionEntity instrumentCollectionEntity2 = (InstrumentCollectionEntity) raise.bind(right);
                    defaultRaise.complete();
                    return new Either.Right(instrumentCollectionEntity2);
                }
            }
            xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1 = new XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1(this, continuation);
            Object obj32 = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = xOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1.label;
            if (i != 0) {
            }
            right = (Either) obj;
            if (!(right instanceof Either.Right)) {
            }
            InstrumentCollectionEntity instrumentCollectionEntity22 = (InstrumentCollectionEntity) raise.bind(right);
            defaultRaise.complete();
            return new Either.Right(instrumentCollectionEntity22);
        }

        public final boolean getAllowAssetTypeChange(XODiscoveryRoute.AllAssets allAssets) {
            Intrinsics.checkNotNullParameter(allAssets, "<this>");
            return allAssets.getSelectedAssetType() == null && allAssets.getCollectionId() == null;
        }

        public final ITrackableEvent getViewedTrackingEvent(InstrumentCollectionEntity instrumentCollectionEntity) {
            InstrumentCollectionEntity.Type type = instrumentCollectionEntity != null ? instrumentCollectionEntity.getType() : null;
            int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == -1) {
                return new TrackableEvent.ShareInvestingDiscoverAllAssetsViewed();
            }
            if (i == 1) {
                return new TrackableEvent.ShareInvestingDiscoverCuratedCollectionViewed(instrumentCollectionEntity.getName());
            }
            if (i != 2) {
                if (i == 3) {
                    return new TrackableEvent.ShareInvestingDiscoverManuallyCollectionViewed(instrumentCollectionEntity.getName());
                }
                if (i == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            InstrumentCollectionEntity.GroupCriteria groupCriteria = instrumentCollectionEntity.getGroupCriteria();
            if (groupCriteria instanceof InstrumentCollectionEntity.GroupCriteria.Geography) {
                return new TrackableEvent.ShareInvestingDiscoverGeoCollectionViewed(instrumentCollectionEntity.getName());
            }
            if (groupCriteria instanceof InstrumentCollectionEntity.GroupCriteria.Sector) {
                return new TrackableEvent.ShareInvestingDiscoverSectorCollectionViewed(instrumentCollectionEntity.getName());
            }
            if (groupCriteria == null) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
