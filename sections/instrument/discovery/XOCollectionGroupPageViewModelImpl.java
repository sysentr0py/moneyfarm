package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.SavedStateHandleKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: XOCollectionGroupPageViewModelImpl.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupPageViewModelImpl;", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupPageViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "repository", "Lcom/moneyfarm/domain/repository/TradingRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "parentUiModelFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "uiModelFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;", "getUiModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "getUiModel", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "parentUIModel", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateParentUiModel", "", "reloadPage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOCollectionGroupPageViewModelImpl extends XOCollectionGroupPageViewModel {
    public static final int $stable = 8;
    private final XODiscoveryRoute.CollectionGroup navArgs;
    private final MutableSharedFlow<LiveDataResult<XODiscoveryParentModel>> parentUiModelFlow;
    private final TradingRepository repository;
    private final StateFlow<XOCollectionGroupUIModel> uiModelFlow;

    /* compiled from: XOCollectionGroupPageViewModelImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[XOCollectionGroupUIModel.Type.values().length];
            try {
                iArr[XOCollectionGroupUIModel.Type.Sectors.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XOCollectionGroupUIModel.Type.Geographies.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public XOCollectionGroupPageViewModelImpl(SavedStateHandle savedStateHandle, TradingRepository repository, Trackers trackers) {
        TrackableEvent.ShareInvestingDiscoverAllSectorsViewed shareInvestingDiscoverAllSectorsViewed;
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.repository = repository;
        this.navArgs = (XODiscoveryRoute.CollectionGroup) SavedStateHandleKt.toRoute(savedStateHandle, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.CollectionGroup.class), MapsKt.emptyMap());
        MutableSharedFlow<LiveDataResult<XODiscoveryParentModel>> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.parentUiModelFlow = MutableSharedFlow$default;
        final Flow flow = FlowKt.flow(new XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1(MutableSharedFlow$default, null, this));
        this.uiModelFlow = FlowKt.stateIn(new Flow<XOCollectionGroupUIModel>() { // from class: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ XOCollectionGroupPageViewModelImpl this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$map$1$2", f = "XOCollectionGroupPageViewModelImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, XOCollectionGroupPageViewModelImpl xOCollectionGroupPageViewModelImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = xOCollectionGroupPageViewModelImpl;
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
                                XOCollectionGroupUIModel xOCollectionGroupUIModel = new XOCollectionGroupUIModel(this.this$0.getNavArgs().getType(), (XOUIStateModel) obj);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(xOCollectionGroupUIModel, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super XOCollectionGroupUIModel> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
        int i = WhenMappings.$EnumSwitchMapping$0[getNavArgs().getType().ordinal()];
        if (i == 1) {
            shareInvestingDiscoverAllSectorsViewed = new TrackableEvent.ShareInvestingDiscoverAllSectorsViewed();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            shareInvestingDiscoverAllSectorsViewed = new TrackableEvent.ShareInvestingDiscoverAllGeoViewed();
        }
        trackers.trackEvent(shareInvestingDiscoverAllSectorsViewed);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModel
    public XODiscoveryRoute.CollectionGroup getNavArgs() {
        return this.navArgs;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModel
    public StateFlow<XOCollectionGroupUIModel> getUiModelFlow() {
        return this.uiModelFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getUiModel(XODiscoveryParentModel xODiscoveryParentModel, Continuation<? super XOUIStateModel<? extends List<XOCollectionGroupUIModel.Item>>> continuation) {
        XOCollectionGroupPageViewModelImpl$getUiModel$1 xOCollectionGroupPageViewModelImpl$getUiModel$1;
        int i;
        Either either;
        if (continuation instanceof XOCollectionGroupPageViewModelImpl$getUiModel$1) {
            xOCollectionGroupPageViewModelImpl$getUiModel$1 = (XOCollectionGroupPageViewModelImpl$getUiModel$1) continuation;
            if ((xOCollectionGroupPageViewModelImpl$getUiModel$1.label & Integer.MIN_VALUE) != 0) {
                xOCollectionGroupPageViewModelImpl$getUiModel$1.label -= Integer.MIN_VALUE;
                Object obj = xOCollectionGroupPageViewModelImpl$getUiModel$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = xOCollectionGroupPageViewModelImpl$getUiModel$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    TradingRepository tradingRepository = this.repository;
                    String key = xODiscoveryParentModel.getProduct().getValue().getKey();
                    List<AssetTypeEntity> resolveAssetTypesFromSelection = XOPageViewModelCommon.INSTANCE.resolveAssetTypesFromSelection(getNavArgs().getSelectedAssetType(), xODiscoveryParentModel);
                    xOCollectionGroupPageViewModelImpl$getUiModel$1.L$0 = SpillingKt.nullOutSpilledVariable(xODiscoveryParentModel);
                    xOCollectionGroupPageViewModelImpl$getUiModel$1.label = 1;
                    obj = tradingRepository.getTradingCollections(key, resolveAssetTypesFromSelection, xOCollectionGroupPageViewModelImpl$getUiModel$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    return new XOUIStateModel.Success(XOPageViewModelCommon.buildCollectionGroup$default(XOPageViewModelCommon.INSTANCE, (List) ((Either.Right) either).getValue(), getNavArgs().getType(), null, 0, 12, null));
                }
                if (either instanceof Either.Left) {
                    return XOUIStateModel.Error.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        xOCollectionGroupPageViewModelImpl$getUiModel$1 = new XOCollectionGroupPageViewModelImpl$getUiModel$1(this, continuation);
        Object obj2 = xOCollectionGroupPageViewModelImpl$getUiModel$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = xOCollectionGroupPageViewModelImpl$getUiModel$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryChildViewModel
    public void updateParentUiModel(LiveDataResult<XODiscoveryParentModel> parentUIModel) {
        Intrinsics.checkNotNullParameter(parentUIModel, "parentUIModel");
        this.parentUiModelFlow.tryEmit(parentUIModel);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModel
    public void reloadPage() {
        LiveDataResult<XODiscoveryParentModel> liveDataResult = (LiveDataResult) CollectionsKt.firstOrNull((List) this.parentUiModelFlow.getReplayCache());
        if (liveDataResult != null) {
            this.parentUiModelFlow.tryEmit(liveDataResult);
        }
    }
}
