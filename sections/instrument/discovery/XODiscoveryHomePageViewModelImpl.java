package com.moneyfarm.sections.instrument.discovery;

import android.app.Application;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.ui.models.ImageModel;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001GB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0012\u0010%\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0016J\u0017\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010*J@\u0010+\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.0,0\u001f2\u0006\u00101\u001a\u0002022\u0006\u0010$\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J.\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0018040\u001f2\u0006\u00101\u001a\u0002022\u0006\u0010$\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002JK\u00105\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u000107060\u001f2\b\b\u0002\u0010(\u001a\u00020\u00152\u0018\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u0001070\u001f09H\u0002¢\u0006\u0004\b:\u0010;JL\u0010<\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u000107060=0\u001f2$\u0010>\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.0,0?H\u0002J>\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\u001f2$\u0010>\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.0,0?2\u0006\u0010B\u001a\u00020CH\u0002J&\u0010D\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u000107060=0\u001fH\u0007JV\u0010E\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u000107060=0\u001f2$\u0010>\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.0,0?2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J^\u0010F\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u000107060=0\u001f2$\u0010>\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.0,0?2\u0006\u0010$\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00100\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006H"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModelImpl;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModel;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "singleCollectionUIFlowProducer", "Lcom/moneyfarm/sections/instrument/discovery/SingleCollectionUIFlowProducer;", "curatedCollectionsUIFlowProducer", "Lcom/moneyfarm/sections/instrument/discovery/CuratedCollectionsUIFlowProducer;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/app/Application;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/sections/instrument/discovery/SingleCollectionUIFlowProducer;Lcom/moneyfarm/sections/instrument/discovery/CuratedCollectionsUIFlowProducer;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "parentUiModelFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "reloadSectionRequestFlow", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_sideEffectFlow", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "updateParentUiModel", "", "parentUIModel", "selectAssetType", "typeEntity", "reloadSection", "sectionId", "reloadSection-nrCZvp4", "(Ljava/util/UUID;)V", "collectionsMapProducer", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "invocationCount", "", "produceUIModel", "Lcom/moneyfarm/domain/entities/LiveDataResult$Success;", "produceSectionWithId", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "producer", "Lkotlin/Function0;", "produceSectionWithId-3hTZFzY", "(Ljava/util/UUID;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/Flow;", "produceCollectionGroupSections", "", "collectionsFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "produceCollectionGroup", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CollectionGroup;", "type", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "producePromoSection", "produceCuratedCollectionsSection", "produceSingleCollectionSections", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageViewModelImpl extends XODiscoveryHomePageViewModel {
    public static final int COLLECTION_GROUP_SIZE = 5;
    private final Channel<XODiscoveryHomeSideEffect> _sideEffectFlow;
    private final Application application;
    private final CuratedCollectionsUIFlowProducer curatedCollectionsUIFlowProducer;
    private final MutableSharedFlow<LiveDataResult<XODiscoveryParentModel>> parentUiModelFlow;
    private final MutableSharedFlow<XODiscoveryHomeUIModel.SectionId> reloadSectionRequestFlow;
    private final TradingRepository repository;
    private final MutableSharedFlow<AssetTypeEntity> selectedAssetType;
    private final Flow<XODiscoveryHomeSideEffect> sideEffectFlow;
    private final SingleCollectionUIFlowProducer singleCollectionUIFlowProducer;
    private final StateFlow<LiveDataResult<XODiscoveryHomeUIModel>> uiStateFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public XODiscoveryHomePageViewModelImpl(Application application, TradingRepository repository, SingleCollectionUIFlowProducer singleCollectionUIFlowProducer, CuratedCollectionsUIFlowProducer curatedCollectionsUIFlowProducer, Trackers trackers) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(singleCollectionUIFlowProducer, "singleCollectionUIFlowProducer");
        Intrinsics.checkNotNullParameter(curatedCollectionsUIFlowProducer, "curatedCollectionsUIFlowProducer");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.application = application;
        this.repository = repository;
        this.singleCollectionUIFlowProducer = singleCollectionUIFlowProducer;
        this.curatedCollectionsUIFlowProducer = curatedCollectionsUIFlowProducer;
        this.parentUiModelFlow = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.selectedAssetType = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.reloadSectionRequestFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.uiStateFlow = FlowKt.stateIn(FlowKt.channelFlow(new XODiscoveryHomePageViewModelImpl$uiStateFlow$1(this, null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
        Channel<XODiscoveryHomeSideEffect> Channel$default = ChannelKt.Channel$default(1, BufferOverflow.DROP_OLDEST, null, 4, null);
        this._sideEffectFlow = Channel$default;
        this.sideEffectFlow = FlowKt.receiveAsFlow(Channel$default);
        trackers.trackEvent(new TrackableEvent.ShareInvestingViewDiscoverInstruments());
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModel
    public StateFlow<LiveDataResult<XODiscoveryHomeUIModel>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModel
    public Flow<XODiscoveryHomeSideEffect> getSideEffectFlow() {
        return this.sideEffectFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryChildViewModel
    public void updateParentUiModel(LiveDataResult<XODiscoveryParentModel> parentUIModel) {
        XODiscoveryParentModel xODiscoveryParentModel;
        Intrinsics.checkNotNullParameter(parentUIModel, "parentUIModel");
        if (Intrinsics.areEqual(parentUIModel, CollectionsKt.firstOrNull((List) this.parentUiModelFlow.getReplayCache()))) {
            return;
        }
        MutableSharedFlow<AssetTypeEntity> mutableSharedFlow = this.selectedAssetType;
        AssetTypeEntity assetTypeEntity = null;
        LiveDataResult.Success success = parentUIModel instanceof LiveDataResult.Success ? (LiveDataResult.Success) parentUIModel : null;
        if (success != null && (xODiscoveryParentModel = (XODiscoveryParentModel) success.getData()) != null) {
            assetTypeEntity = xODiscoveryParentModel.getInitialSelectedAssetType();
        }
        mutableSharedFlow.tryEmit(assetTypeEntity);
        this.parentUiModelFlow.tryEmit(parentUIModel);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModel
    public void selectAssetType(AssetTypeEntity typeEntity) {
        this.selectedAssetType.tryEmit(typeEntity);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModel
    /* renamed from: reloadSection-nrCZvp4 */
    public void mo19235reloadSectionnrCZvp4(UUID sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new XODiscoveryHomePageViewModelImpl$reloadSection$1(this, sectionId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Either<MfErrorEntity, Map<String, InstrumentCollectionEntity>>> collectionsMapProducer(int invocationCount, XODiscoveryParentModel parentUIModel, AssetTypeEntity selectedAssetType) {
        return FlowKt.flow(new XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1(parentUIModel, this, selectedAssetType, invocationCount, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<LiveDataResult.Success<XODiscoveryHomeUIModel>> produceUIModel(int invocationCount, XODiscoveryParentModel parentUIModel, AssetTypeEntity selectedAssetType) {
        return FlowKt.channelFlow(new XODiscoveryHomePageViewModelImpl$produceUIModel$1(this, invocationCount, parentUIModel, selectedAssetType, null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: produceSectionWithId-3hTZFzY$default, reason: not valid java name */
    public static /* synthetic */ Flow m19238produceSectionWithId3hTZFzY$default(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, UUID uuid, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            UUID randomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(randomUUID, "randomUUID(...)");
            uuid = XODiscoveryHomeUIModel.SectionId.m19241constructorimpl(randomUUID);
        }
        return xODiscoveryHomePageViewModelImpl.m19237produceSectionWithId3hTZFzY(uuid, function0);
    }

    /* renamed from: produceSectionWithId-3hTZFzY, reason: not valid java name */
    private final Flow<Pair<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>>> m19237produceSectionWithId3hTZFzY(final UUID sectionId, Function0<? extends Flow<? extends XODiscoveryHomeUIModel.SectionUIModel<?>>> producer) {
        final MutableSharedFlow<XODiscoveryHomeUIModel.SectionId> mutableSharedFlow = this.reloadSectionRequestFlow;
        return FlowKt.transformLatest(FlowKt.onStart(new Flow<XODiscoveryHomeUIModel.SectionId>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSectionWithId-3hTZFzY$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super XODiscoveryHomeUIModel.SectionId> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, sectionId), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSectionWithId-3hTZFzY$$inlined$filter$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ UUID $sectionId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSectionWithId-3hTZFzY$$inlined$filter$1$2", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSectionWithId-3hTZFzY$$inlined$filter$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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

                public AnonymousClass2(FlowCollector flowCollector, UUID uuid) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$sectionId$inlined = uuid;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (XODiscoveryHomeUIModel.SectionId.m19244equalsimpl0(((XODiscoveryHomeUIModel.SectionId) obj).getValue(), this.$sectionId$inlined)) {
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new XODiscoveryHomePageViewModelImpl$produceSectionWithId$2(sectionId, null)), new XODiscoveryHomePageViewModelImpl$produceSectionWithId$3(producer, sectionId, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<List<Pair<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>>>> produceCollectionGroupSections(final SharedFlow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> collectionsFlow) {
        int size = XOCollectionGroupUIModel.Type.getEntries().size();
        Flow[] flowArr = new Flow[size];
        for (final int i = 0; i < size; i++) {
            flowArr[i] = m19238produceSectionWithId3hTZFzY$default(this, null, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Flow produceCollectionGroupSections$lambda$1;
                    produceCollectionGroupSections$lambda$1 = XODiscoveryHomePageViewModelImpl.produceCollectionGroupSections$lambda$1(XODiscoveryHomePageViewModelImpl.this, collectionsFlow, i);
                    return produceCollectionGroupSections$lambda$1;
                }
            }, 1, null);
        }
        final Flow[] flowArr2 = (Flow[]) Arrays.copyOf(flowArr, size);
        return (Flow) new Flow<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCollectionGroupSections$lambda$2$$inlined$combine$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation continuation) {
                Flow[] flowArr3 = flowArr2;
                final Flow[] flowArr4 = flowArr2;
                Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr3, new Function0<Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[]>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCollectionGroupSections$lambda$2$$inlined$combine$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[] invoke() {
                        return new Pair[flowArr4.length];
                    }
                }, new AnonymousClass3(null), continuation);
                return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
            }

            /* compiled from: Zip.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCollectionGroupSections$lambda$2$$inlined$combine$1$3", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0}, l = {234}, m = "invokeSuspend", n = {"$this$combineInternal", g.h}, s = {"L$0", "L$1"})
            /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCollectionGroupSections$lambda$2$$inlined$combine$1$3, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>, Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public AnonymousClass3(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[] pairArr, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                    anonymousClass3.L$0 = flowCollector;
                    anonymousClass3.L$1 = pairArr;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        Pair[] pairArr = (Pair[]) objArr;
                        List listOf = CollectionsKt.listOf(Arrays.copyOf(pairArr, pairArr.length));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                        this.label = 1;
                        if (flowCollector.emit(listOf, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Flow produceCollectionGroupSections$lambda$1(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, SharedFlow sharedFlow, int i) {
        return xODiscoveryHomePageViewModelImpl.produceCollectionGroup(sharedFlow, (XOCollectionGroupUIModel.Type) XOCollectionGroupUIModel.Type.getEntries().get(i));
    }

    private final Flow<XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup> produceCollectionGroup(SharedFlow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> collectionsFlow, XOCollectionGroupUIModel.Type type) {
        return FlowKt.flow(new XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1(type, collectionsFlow, null));
    }

    public final Flow<List<Pair<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>>>> producePromoSection() {
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.XoFreeTradesPromo())) {
            final Flow m19238produceSectionWithId3hTZFzY$default = m19238produceSectionWithId3hTZFzY$default(this, null, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Flow producePromoSection$lambda$3;
                    producePromoSection$lambda$3 = XODiscoveryHomePageViewModelImpl.producePromoSection$lambda$3(XODiscoveryHomePageViewModelImpl.this);
                    return producePromoSection$lambda$3;
                }
            }, 1, null);
            return (Flow) new Flow<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$producePromoSection$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$producePromoSection$$inlined$map$1$2, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$producePromoSection$$inlined$map$1$2", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$producePromoSection$$inlined$map$1$2$1, reason: invalid class name */
                    /* loaded from: classes10.dex */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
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

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        int i;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                i = anonymousClass1.label;
                                if (i != 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    List listOf = CollectionsKt.listOf((Pair) obj);
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(listOf, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i2 = anonymousClass1.I$0;
                                    Object obj3 = anonymousClass1.L$2;
                                    Object obj4 = anonymousClass1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        anonymousClass1 = new AnonymousClass1(continuation);
                        Object obj22 = anonymousClass1.result;
                        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        i = anonymousClass1.label;
                        if (i != 0) {
                        }
                        return Unit.INSTANCE;
                    }
                }
            };
        }
        return FlowKt.flowOf(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Flow producePromoSection$lambda$3(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl) {
        return FlowKt.flowOf(INSTANCE.getFreeTradesPromoUIModel(xODiscoveryHomePageViewModelImpl.application));
    }

    public final Flow<List<Pair<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>>>> produceCuratedCollectionsSection(final SharedFlow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> collectionsFlow, final AssetTypeEntity selectedAssetType) {
        Intrinsics.checkNotNullParameter(collectionsFlow, "collectionsFlow");
        final Flow m19238produceSectionWithId3hTZFzY$default = m19238produceSectionWithId3hTZFzY$default(this, null, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Flow produceCuratedCollectionsSection$lambda$5;
                produceCuratedCollectionsSection$lambda$5 = XODiscoveryHomePageViewModelImpl.produceCuratedCollectionsSection$lambda$5(XODiscoveryHomePageViewModelImpl.this, collectionsFlow, selectedAssetType);
                return produceCuratedCollectionsSection$lambda$5;
            }
        }, 1, null);
        return (Flow) new Flow<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCuratedCollectionsSection$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCuratedCollectionsSection$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCuratedCollectionsSection$$inlined$map$1$2", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCuratedCollectionsSection$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                List listOf = CollectionsKt.listOf((Pair) obj);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(listOf, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Flow produceCuratedCollectionsSection$lambda$5(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, SharedFlow sharedFlow, AssetTypeEntity assetTypeEntity) {
        return xODiscoveryHomePageViewModelImpl.curatedCollectionsUIFlowProducer.produce(sharedFlow, assetTypeEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<List<Pair<XODiscoveryHomeUIModel.SectionId, XODiscoveryHomeUIModel.SectionUIModel<?>>>> produceSingleCollectionSections(SharedFlow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> collectionsFlow, XODiscoveryParentModel parentUIModel, AssetTypeEntity selectedAssetType) {
        return FlowKt.onStart(FlowKt.flatMapConcat(collectionsFlow, new XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1(selectedAssetType, this, parentUIModel, null)), new XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2(null));
    }

    /* compiled from: XODiscoveryHomePageViewModelImpl.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ;\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0002\u0010\u0014J6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModelImpl$Companion;", "", "<init>", "()V", "COLLECTION_GROUP_SIZE", "", "getFreeTradesPromoUIModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$PromoCard;", "context", "Landroid/content/Context;", "filterSingle", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;", "", "", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "configs", "", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;", "(Ljava/util/Map;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;[Lcom/moneyfarm/core/facilities/featureproviding/Feature$CuratedCollections$Config;)Ljava/util/List;", "produce", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "Lcom/moneyfarm/sections/instrument/discovery/SingleCollectionUIFlowProducer;", "parentUIModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "type", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;", "collection", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final XODiscoveryHomeUIModel.SectionUIModel.PromoCard getFreeTradesPromoUIModel(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new XODiscoveryHomeUIModel.SectionUIModel.PromoCard(MfSSmithersKey.INSTANCE.m13543getDiscoverExecutionOnlyPromoFreeTradesTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13541getDiscoverExecutionOnlyPromoFreeTradesDescriptionJxLJQgU(), ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m13542getDiscoverExecutionOnlyPromoFreeTradesImagePathJxLJQgU())), MfSSmithersKey.INSTANCE.m13539getDiscoverExecutionOnlyPromoFreeTradesCtaLabelJxLJQgU(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13540getDiscoverExecutionOnlyPromoFreeTradesCtaUrlJxLJQgU(), new MfSParam[0]), new XOUIStateModel.Success(Unit.INSTANCE), null);
        }

        public final List<InstrumentCollectionEntity> filterSingle(Map<String, InstrumentCollectionEntity> map, AssetTypeEntity assetTypeEntity, Feature.CuratedCollections.Config[] configArr) {
            InstrumentCollectionEntity instrumentCollectionEntity;
            Intrinsics.checkNotNullParameter(map, "<this>");
            if (configArr == null || configArr.length == 0) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Feature.CuratedCollections.Config config : configArr) {
                InstrumentCollectionEntity instrumentCollectionEntity2 = null;
                if ((Intrinsics.areEqual((Object) config.getShowInAll(), (Object) true) || assetTypeEntity != null) && (instrumentCollectionEntity = map.get(config.getUuid())) != null && instrumentCollectionEntity.getType() == InstrumentCollectionEntity.Type.ManuallySelected) {
                    instrumentCollectionEntity2 = instrumentCollectionEntity;
                }
                if (instrumentCollectionEntity2 != null) {
                    arrayList.add(instrumentCollectionEntity2);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Flow<XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> produce(SingleCollectionUIFlowProducer singleCollectionUIFlowProducer, XODiscoveryParentModel xODiscoveryParentModel, AssetTypeEntity assetTypeEntity, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, InstrumentCollectionEntity instrumentCollectionEntity) {
            XOProductEntity product = xODiscoveryParentModel.getProduct();
            InstrumentsSortFieldEntity instrumentsSortFieldEntity = (InstrumentsSortFieldEntity) CollectionsKt.first((List) XOPageViewModelCommon.INSTANCE.findSortingOptions(assetTypeEntity, instrumentCollectionEntity));
            return singleCollectionUIFlowProducer.produce(product, new SortTypeEntity<>(instrumentsSortFieldEntity, instrumentsSortFieldEntity.getPreferredOrder()), XOPageViewModelCommon.INSTANCE.resolveAssetTypesFromSelection(assetTypeEntity, xODiscoveryParentModel), viewMode, instrumentCollectionEntity);
        }
    }
}
