package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.interactor.portfolio.FindXOProductPortfolioUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentUISideEffect;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: XODiscoveryParentViewModelImpl.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0016J\f\u0010\"\u001a\u00020\u001f*\u00020\u0003H\u0002J\u001e\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00130$*\u00020\u0003H\u0082@¢\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModelImpl;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "findXOProductPortfolioUseCase", "Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;", "assetTypeRecurringPlanSupportUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;", "promoFreeFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;", "<init>", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/interactor/portfolio/FindXOProductPortfolioUseCase;Lcom/moneyfarm/domain/interactor/recurringOrder/AssetTypeRecurringPlanSupportUseCase;Lcom/moneyfarm/core/interactors/fees/PromoFreeFeesUseCase;)V", "emitArgsJob", "Lkotlinx/coroutines/Job;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "uiStateFlow", "getUiStateFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "_sideEffectFlow", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentUISideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "reloadPage", "", "updateArgs", "newArgs", "updateUIState", "mapToUIModel", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryParentViewModelImpl extends XODiscoveryParentViewModel {
    private final Channel<XODiscoveryParentUISideEffect> _sideEffectFlow;
    private final MutableStateFlow<LiveDataResult<XODiscoveryParentModel>> _uiStateFlow;
    private final AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase;
    private Job emitArgsJob;
    private final FindXOProductPortfolioUseCase findXOProductPortfolioUseCase;
    private XODiscoveryRootArgs navArgs;
    private final PromoFreeFeesUseCase promoFreeFeesUseCase;
    private final Flow<XODiscoveryParentUISideEffect> sideEffectFlow;
    private final MutableStateFlow<LiveDataResult<XODiscoveryParentModel>> uiStateFlow;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public XODiscoveryParentViewModelImpl(XODiscoveryRootArgs navArgs, UserDataSource userDataSource, FindXOProductPortfolioUseCase findXOProductPortfolioUseCase, AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase, PromoFreeFeesUseCase promoFreeFeesUseCase) {
        Intrinsics.checkNotNullParameter(navArgs, "navArgs");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(findXOProductPortfolioUseCase, "findXOProductPortfolioUseCase");
        Intrinsics.checkNotNullParameter(assetTypeRecurringPlanSupportUseCase, "assetTypeRecurringPlanSupportUseCase");
        Intrinsics.checkNotNullParameter(promoFreeFeesUseCase, "promoFreeFeesUseCase");
        this.navArgs = navArgs;
        this.userDataSource = userDataSource;
        this.findXOProductPortfolioUseCase = findXOProductPortfolioUseCase;
        this.assetTypeRecurringPlanSupportUseCase = assetTypeRecurringPlanSupportUseCase;
        this.promoFreeFeesUseCase = promoFreeFeesUseCase;
        MutableStateFlow<LiveDataResult<XODiscoveryParentModel>> MutableStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
        Channel<XODiscoveryParentUISideEffect> Channel$default = ChannelKt.Channel$default(1, BufferOverflow.DROP_OLDEST, null, 4, null);
        this._sideEffectFlow = Channel$default;
        this.sideEffectFlow = FlowKt.receiveAsFlow(Channel$default);
        reloadPage();
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModel
    public MutableStateFlow<LiveDataResult<XODiscoveryParentModel>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModel
    public Flow<XODiscoveryParentUISideEffect> getSideEffectFlow() {
        return this.sideEffectFlow;
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModel
    public void reloadPage() {
        updateUIState(this.navArgs);
    }

    @Override // com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModel
    public void updateArgs(XODiscoveryRootArgs newArgs) {
        Intrinsics.checkNotNullParameter(newArgs, "newArgs");
        this.navArgs = newArgs;
        this._sideEffectFlow.mo9388trySendJP2dKIU(XODiscoveryParentUISideEffect.NavArgsChanged.m19278boximpl(XODiscoveryParentUISideEffect.NavArgsChanged.m19279constructorimpl(newArgs)));
        if (INSTANCE.invalidateDataSource(this.navArgs, newArgs)) {
            reloadPage();
            return;
        }
        LiveDataResult<XODiscoveryParentModel> value = this._uiStateFlow.getValue();
        LiveDataResult.Success success = value instanceof LiveDataResult.Success ? (LiveDataResult.Success) value : null;
        if (success != null) {
            this._uiStateFlow.setValue(success.copy(XODiscoveryParentModel.copy$default((XODiscoveryParentModel) success.getData(), newArgs.getPortfolioId(), newArgs.getProduct(), null, newArgs.getInitialAssetType(), null, null, 52, null)));
        } else {
            reloadPage();
        }
    }

    private final void updateUIState(XODiscoveryRootArgs xODiscoveryRootArgs) {
        Job launch$default;
        Job job = this.emitArgsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new XODiscoveryParentViewModelImpl$updateUIState$1(this, xODiscoveryRootArgs, null), 3, null);
        launch$default.invokeOnCompletion(new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModelImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit updateUIState$lambda$2$lambda$1;
                updateUIState$lambda$2$lambda$1 = XODiscoveryParentViewModelImpl.updateUIState$lambda$2$lambda$1(XODiscoveryParentViewModelImpl.this, (Throwable) obj);
                return updateUIState$lambda$2$lambda$1;
            }
        });
        this.emitArgsJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateUIState$lambda$2$lambda$1(XODiscoveryParentViewModelImpl xODiscoveryParentViewModelImpl, Throwable th) {
        xODiscoveryParentViewModelImpl.emitArgsJob = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00a6: MOVE (r5 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:112:0x00a6 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00aa: MOVE (r5 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:110:0x00aa */
    /* JADX WARN: Removed duplicated region for block: B:18:0x021a A[Catch: all -> 0x00a5, RaiseCancellationException -> 0x00a9, TryCatch #4 {RaiseCancellationException -> 0x00a9, all -> 0x00a5, blocks: (B:16:0x0207, B:18:0x021a, B:20:0x0221, B:23:0x022b, B:24:0x022f, B:26:0x0235, B:29:0x0241, B:33:0x024a, B:51:0x007e, B:53:0x014a, B:55:0x0150, B:57:0x0170, B:58:0x0181, B:60:0x0187, B:62:0x01a0, B:63:0x01cf, B:64:0x01db, B:68:0x01a3, B:69:0x01b4, B:71:0x01ba, B:73:0x01cd, B:74:0x01d7, B:76:0x025e, B:77:0x0263, B:79:0x00a1, B:80:0x00e9, B:82:0x00ef, B:84:0x00f9, B:85:0x00ff, B:86:0x010c, B:87:0x0124, B:92:0x0108, B:94:0x0117, B:95:0x011c), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0150 A[Catch: all -> 0x00a5, RaiseCancellationException -> 0x00a9, TryCatch #4 {RaiseCancellationException -> 0x00a9, all -> 0x00a5, blocks: (B:16:0x0207, B:18:0x021a, B:20:0x0221, B:23:0x022b, B:24:0x022f, B:26:0x0235, B:29:0x0241, B:33:0x024a, B:51:0x007e, B:53:0x014a, B:55:0x0150, B:57:0x0170, B:58:0x0181, B:60:0x0187, B:62:0x01a0, B:63:0x01cf, B:64:0x01db, B:68:0x01a3, B:69:0x01b4, B:71:0x01ba, B:73:0x01cd, B:74:0x01d7, B:76:0x025e, B:77:0x0263, B:79:0x00a1, B:80:0x00e9, B:82:0x00ef, B:84:0x00f9, B:85:0x00ff, B:86:0x010c, B:87:0x0124, B:92:0x0108, B:94:0x0117, B:95:0x011c), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d7 A[Catch: all -> 0x00a5, RaiseCancellationException -> 0x00a9, TryCatch #4 {RaiseCancellationException -> 0x00a9, all -> 0x00a5, blocks: (B:16:0x0207, B:18:0x021a, B:20:0x0221, B:23:0x022b, B:24:0x022f, B:26:0x0235, B:29:0x0241, B:33:0x024a, B:51:0x007e, B:53:0x014a, B:55:0x0150, B:57:0x0170, B:58:0x0181, B:60:0x0187, B:62:0x01a0, B:63:0x01cf, B:64:0x01db, B:68:0x01a3, B:69:0x01b4, B:71:0x01ba, B:73:0x01cd, B:74:0x01d7, B:76:0x025e, B:77:0x0263, B:79:0x00a1, B:80:0x00e9, B:82:0x00ef, B:84:0x00f9, B:85:0x00ff, B:86:0x010c, B:87:0x0124, B:92:0x0108, B:94:0x0117, B:95:0x011c), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef A[Catch: all -> 0x00a5, RaiseCancellationException -> 0x00a9, TryCatch #4 {RaiseCancellationException -> 0x00a9, all -> 0x00a5, blocks: (B:16:0x0207, B:18:0x021a, B:20:0x0221, B:23:0x022b, B:24:0x022f, B:26:0x0235, B:29:0x0241, B:33:0x024a, B:51:0x007e, B:53:0x014a, B:55:0x0150, B:57:0x0170, B:58:0x0181, B:60:0x0187, B:62:0x01a0, B:63:0x01cf, B:64:0x01db, B:68:0x01a3, B:69:0x01b4, B:71:0x01ba, B:73:0x01cd, B:74:0x01d7, B:76:0x025e, B:77:0x0263, B:79:0x00a1, B:80:0x00e9, B:82:0x00ef, B:84:0x00f9, B:85:0x00ff, B:86:0x010c, B:87:0x0124, B:92:0x0108, B:94:0x0117, B:95:0x011c), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108 A[Catch: all -> 0x00a5, RaiseCancellationException -> 0x00a9, TryCatch #4 {RaiseCancellationException -> 0x00a9, all -> 0x00a5, blocks: (B:16:0x0207, B:18:0x021a, B:20:0x0221, B:23:0x022b, B:24:0x022f, B:26:0x0235, B:29:0x0241, B:33:0x024a, B:51:0x007e, B:53:0x014a, B:55:0x0150, B:57:0x0170, B:58:0x0181, B:60:0x0187, B:62:0x01a0, B:63:0x01cf, B:64:0x01db, B:68:0x01a3, B:69:0x01b4, B:71:0x01ba, B:73:0x01cd, B:74:0x01d7, B:76:0x025e, B:77:0x0263, B:79:0x00a1, B:80:0x00e9, B:82:0x00ef, B:84:0x00f9, B:85:0x00ff, B:86:0x010c, B:87:0x0124, B:92:0x0108, B:94:0x0117, B:95:0x011c), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mapToUIModel(XODiscoveryRootArgs xODiscoveryRootArgs, Continuation<? super Either<? extends MfErrorEntity, XODiscoveryParentModel>> continuation) {
        XODiscoveryParentViewModelImpl$mapToUIModel$1 xODiscoveryParentViewModelImpl$mapToUIModel$1;
        Object coroutine_suspended;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        int i2;
        DefaultRaise defaultRaise4;
        String portfolioId;
        int i3;
        DefaultRaise defaultRaise5;
        XODiscoveryRootArgs xODiscoveryRootArgs2;
        int i4;
        int i5;
        Raise raise;
        int i6;
        Object user;
        int i7;
        Raise raise2;
        Either.Right right;
        Either.Right right2;
        Object invoke;
        List list;
        String str;
        XODiscoveryRootArgs xODiscoveryRootArgs3;
        ArrayList arrayList;
        AssetTypeEntity initialAssetType;
        AssetTypeEntity assetTypeEntity;
        try {
            if (continuation instanceof XODiscoveryParentViewModelImpl$mapToUIModel$1) {
                xODiscoveryParentViewModelImpl$mapToUIModel$1 = (XODiscoveryParentViewModelImpl$mapToUIModel$1) continuation;
                if ((xODiscoveryParentViewModelImpl$mapToUIModel$1.label & Integer.MIN_VALUE) != 0) {
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.label -= Integer.MIN_VALUE;
                    Object obj = xODiscoveryParentViewModelImpl$mapToUIModel$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = xODiscoveryParentViewModelImpl$mapToUIModel$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        i2 = 0;
                        DefaultRaise defaultRaise6 = new DefaultRaise(false);
                        try {
                            defaultRaise4 = defaultRaise6;
                            portfolioId = xODiscoveryRootArgs.getPortfolioId();
                            if (portfolioId == null) {
                                FindXOProductPortfolioUseCase findXOProductPortfolioUseCase = this.findXOProductPortfolioUseCase;
                                XOProductEntity product = xODiscoveryRootArgs.getProduct();
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0 = xODiscoveryRootArgs;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1 = defaultRaise6;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2 = defaultRaise4;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3 = defaultRaise4;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0 = 0;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1 = 0;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2 = 0;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3 = 0;
                                xODiscoveryParentViewModelImpl$mapToUIModel$1.label = 1;
                                Object execute2 = findXOProductPortfolioUseCase.execute2(product, (Continuation<? super Either<? extends MfErrorEntity, AccountEntity.PortfolioPreview>>) xODiscoveryParentViewModelImpl$mapToUIModel$1);
                                if (execute2 != coroutine_suspended) {
                                    i3 = 0;
                                    defaultRaise5 = defaultRaise6;
                                    xODiscoveryRootArgs2 = xODiscoveryRootArgs;
                                    raise = defaultRaise4;
                                    i4 = 0;
                                    i5 = 0;
                                    obj = execute2;
                                    i6 = 0;
                                }
                                return coroutine_suspended;
                            }
                            i3 = 0;
                            defaultRaise5 = defaultRaise6;
                            xODiscoveryRootArgs2 = xODiscoveryRootArgs;
                            i4 = 0;
                            i5 = 0;
                            UserDataSource userDataSource = this.userDataSource;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0 = xODiscoveryRootArgs2;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1 = defaultRaise5;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise4);
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3 = defaultRaise4;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4 = portfolioId;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0 = i5;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1 = i3;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2 = i2;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3 = i4;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.label = 2;
                            user = userDataSource.getUser(xODiscoveryParentViewModelImpl$mapToUIModel$1);
                            if (user == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i7 = i2;
                            obj = user;
                            raise2 = defaultRaise4;
                            right2 = (Either) obj;
                            if (!(right2 instanceof Either.Right)) {
                            }
                            List list2 = (List) defaultRaise4.bind(right2);
                            PromoFreeFeesUseCase promoFreeFeesUseCase = this.promoFreeFeesUseCase;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0 = xODiscoveryRootArgs2;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1 = defaultRaise5;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2 = SpillingKt.nullOutSpilledVariable(raise2);
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3 = list2;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4 = portfolioId;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0 = i5;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1 = i3;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2 = i7;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3 = i4;
                            xODiscoveryParentViewModelImpl$mapToUIModel$1.label = 3;
                            invoke = promoFreeFeesUseCase.invoke(xODiscoveryParentViewModelImpl$mapToUIModel$1);
                            if (invoke != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2 = defaultRaise6;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise2 = defaultRaise6;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i8 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3;
                            int i9 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2;
                            int i10 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1;
                            int i11 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0;
                            String str2 = (String) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4;
                            List list3 = (List) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3;
                            defaultRaise2 = (DefaultRaise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1;
                            xODiscoveryRootArgs3 = (XODiscoveryRootArgs) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                list = list3;
                                defaultRaise5 = defaultRaise2;
                                str = str2;
                                PromoFreeFeesEntity promoFreeFeesEntity = (PromoFreeFeesEntity) ((Either) obj).getOrNull();
                                XOProductEntity product2 = xODiscoveryRootArgs3.getProduct();
                                initialAssetType = xODiscoveryRootArgs3.getInitialAssetType();
                                if (initialAssetType != null) {
                                    List<XODiscoveryParentModel.AssetTypeConfig> list4 = list;
                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                        for (XODiscoveryParentModel.AssetTypeConfig assetTypeConfig : list4) {
                                            if (assetTypeConfig.getType() == initialAssetType && assetTypeConfig.getEnabled()) {
                                                assetTypeEntity = initialAssetType;
                                                break;
                                            }
                                        }
                                    }
                                }
                                assetTypeEntity = null;
                                XODiscoveryParentModel xODiscoveryParentModel = new XODiscoveryParentModel(str, product2, list, assetTypeEntity, xODiscoveryRootArgs3.getLaunchMode(), promoFreeFeesEntity);
                                defaultRaise5.complete();
                                return new Either.Right(xODiscoveryParentModel);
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
                        i4 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3;
                        i7 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2;
                        int i12 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1;
                        int i13 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0;
                        String str3 = (String) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4;
                        defaultRaise4 = (Raise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3;
                        raise2 = (Raise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2;
                        defaultRaise5 = (DefaultRaise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1;
                        xODiscoveryRootArgs2 = (XODiscoveryRootArgs) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        i3 = i12;
                        portfolioId = str3;
                        i5 = i13;
                        right2 = (Either) obj;
                        if (!(right2 instanceof Either.Right)) {
                            List<AssetTypeEntity> supportedAssetTypes = XOPageViewModelCommon.INSTANCE.supportedAssetTypes(((UserEntity) ((Either.Right) right2).getValue()).getPlatform());
                            if (Intrinsics.areEqual(xODiscoveryRootArgs2.getLaunchMode(), XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE)) {
                                List<AssetTypeEntity> list5 = supportedAssetTypes;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                                for (Iterator it = list5.iterator(); it.hasNext(); it = it) {
                                    AssetTypeEntity assetTypeEntity2 = (AssetTypeEntity) it.next();
                                    arrayList2.add(new XODiscoveryParentModel.AssetTypeConfig(assetTypeEntity2, this.assetTypeRecurringPlanSupportUseCase.invoke(assetTypeEntity2)));
                                }
                                arrayList = arrayList2;
                            } else {
                                List<AssetTypeEntity> list6 = supportedAssetTypes;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                                for (Iterator it2 = list6.iterator(); it2.hasNext(); it2 = it2) {
                                    arrayList3.add(new XODiscoveryParentModel.AssetTypeConfig((AssetTypeEntity) it2.next(), true));
                                }
                                arrayList = arrayList3;
                            }
                            right2 = new Either.Right(arrayList);
                        } else if (!(right2 instanceof Either.Left)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        List list22 = (List) defaultRaise4.bind(right2);
                        PromoFreeFeesUseCase promoFreeFeesUseCase2 = this.promoFreeFeesUseCase;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0 = xODiscoveryRootArgs2;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1 = defaultRaise5;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2 = SpillingKt.nullOutSpilledVariable(raise2);
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3 = list22;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4 = portfolioId;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0 = i5;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1 = i3;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2 = i7;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3 = i4;
                        xODiscoveryParentViewModelImpl$mapToUIModel$1.label = 3;
                        invoke = promoFreeFeesUseCase2.invoke(xODiscoveryParentViewModelImpl$mapToUIModel$1);
                        if (invoke != coroutine_suspended) {
                            list = list22;
                            obj = invoke;
                            str = portfolioId;
                            xODiscoveryRootArgs3 = xODiscoveryRootArgs2;
                            PromoFreeFeesEntity promoFreeFeesEntity2 = (PromoFreeFeesEntity) ((Either) obj).getOrNull();
                            XOProductEntity product22 = xODiscoveryRootArgs3.getProduct();
                            initialAssetType = xODiscoveryRootArgs3.getInitialAssetType();
                            if (initialAssetType != null) {
                            }
                            assetTypeEntity = null;
                            XODiscoveryParentModel xODiscoveryParentModel2 = new XODiscoveryParentModel(str, product22, list, assetTypeEntity, xODiscoveryRootArgs3.getLaunchMode(), promoFreeFeesEntity2);
                            defaultRaise5.complete();
                            return new Either.Right(xODiscoveryParentModel2);
                        }
                        return coroutine_suspended;
                    }
                    i4 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3;
                    i6 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2;
                    i3 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1;
                    i5 = xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0;
                    defaultRaise4 = (Raise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3;
                    raise = (Raise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2;
                    defaultRaise5 = (DefaultRaise) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1;
                    xODiscoveryRootArgs2 = (XODiscoveryRootArgs) xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    right = (Either) obj;
                    if (!(right instanceof Either.Right)) {
                        AccountEntity.PortfolioPreview portfolioPreview = (AccountEntity.PortfolioPreview) ((Either.Right) right).getValue();
                        right = new Either.Right(portfolioPreview != null ? portfolioPreview.getId() : null);
                    } else if (!(right instanceof Either.Left)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String str4 = (String) defaultRaise4.bind(right);
                    int i14 = i6;
                    portfolioId = str4;
                    i2 = i14;
                    defaultRaise4 = raise;
                    UserDataSource userDataSource2 = this.userDataSource;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0 = xODiscoveryRootArgs2;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1 = defaultRaise5;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise4);
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3 = defaultRaise4;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4 = portfolioId;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0 = i5;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1 = i3;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2 = i2;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3 = i4;
                    xODiscoveryParentViewModelImpl$mapToUIModel$1.label = 2;
                    user = userDataSource2.getUser(xODiscoveryParentViewModelImpl$mapToUIModel$1);
                    if (user == coroutine_suspended) {
                    }
                }
            }
            if (i != 0) {
            }
            right = (Either) obj;
            if (!(right instanceof Either.Right)) {
            }
            String str42 = (String) defaultRaise4.bind(right);
            int i142 = i6;
            portfolioId = str42;
            i2 = i142;
            defaultRaise4 = raise;
            UserDataSource userDataSource22 = this.userDataSource;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$0 = xODiscoveryRootArgs2;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$1 = defaultRaise5;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise4);
            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$3 = defaultRaise4;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.L$4 = portfolioId;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$0 = i5;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$1 = i3;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$2 = i2;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.I$3 = i4;
            xODiscoveryParentViewModelImpl$mapToUIModel$1.label = 2;
            user = userDataSource22.getUser(xODiscoveryParentViewModelImpl$mapToUIModel$1);
            if (user == coroutine_suspended) {
            }
        } catch (RaiseCancellationException e3) {
            e = e3;
            defaultRaise2 = defaultRaise3;
        } catch (Throwable th3) {
            th = th3;
            defaultRaise2 = defaultRaise;
        }
        xODiscoveryParentViewModelImpl$mapToUIModel$1 = new XODiscoveryParentViewModelImpl$mapToUIModel$1(this, continuation);
        Object obj2 = xODiscoveryParentViewModelImpl$mapToUIModel$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = xODiscoveryParentViewModelImpl$mapToUIModel$1.label;
    }

    /* compiled from: XODiscoveryParentViewModelImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModelImpl$Companion;", "", "<init>", "()V", "invalidateDataSource", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "newArgs", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean invalidateDataSource(XODiscoveryRootArgs xODiscoveryRootArgs, XODiscoveryRootArgs xODiscoveryRootArgs2) {
            return (xODiscoveryRootArgs.getProduct() == xODiscoveryRootArgs2.getProduct() && Intrinsics.areEqual(xODiscoveryRootArgs.getPortfolioId(), xODiscoveryRootArgs2.getPortfolioId())) ? false : true;
        }
    }
}
