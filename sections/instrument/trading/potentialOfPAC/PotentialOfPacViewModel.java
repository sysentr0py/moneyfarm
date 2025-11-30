package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.ds.composables.models.ExpectedChartPoint;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACState;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacAction;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacEffect;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.models.PotentialOfPACSection;
import com.salesforce.marketingcloud.UrlHandler;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PotentialOfPacViewModel.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020!H\u0082@¢\u0006\u0002\u0010#J\b\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u0004\u0018\u00010+H\u0082@¢\u0006\u0002\u0010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R(\u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacViewModel;", "Landroidx/lifecycle/ViewModel;", "args", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "instrumentDetailsUseCase", "Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;", "generatePotentialOfPacChartUseCase", "Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase;", "<init>", "(Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase;)V", "_effects", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect;", "effects", "Lkotlinx/coroutines/flow/StateFlow;", "getEffects", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", "state", "getState", "portfolioAndInstrumentDetail", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;", "sliderData", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PacSliderData;", "loadInitialData", "", "loadPortfolio", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacAction;", "computeSections", "getHeader", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Header;", "getExpectedPACChart", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Chart;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PotentialOfPacViewModel extends ViewModel {
    private static final float CONTRIBUTION_INITIAL = 200.0f;
    private static final float CONTRIBUTION_MAX = 3000.0f;
    private static final float CONTRIBUTION_MIN = 100.0f;
    private static final int CONTRIBUTION_STEP = 25;
    private final Channel<PotentialOfPacEffect> _effects;
    private final MutableStateFlow<PotentialOfPACState> _state;
    private final InstrumentDetailRoute.PotentialOfPacScreen args;
    private final GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase;
    private final InstrumentDetailsUseCase instrumentDetailsUseCase;
    private Either<? extends MfErrorEntity, ? extends Pair<? extends PortfolioDefinition, DetailsInstrumentUIModel>> portfolioAndInstrumentDetail;
    private PacSliderData sliderData;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    public PotentialOfPacViewModel(InstrumentDetailRoute.PotentialOfPacScreen args, UserDataSource userDataSource, InstrumentDetailsUseCase instrumentDetailsUseCase, GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(instrumentDetailsUseCase, "instrumentDetailsUseCase");
        Intrinsics.checkNotNullParameter(generatePotentialOfPacChartUseCase, "generatePotentialOfPacChartUseCase");
        this.args = args;
        this.userDataSource = userDataSource;
        this.instrumentDetailsUseCase = instrumentDetailsUseCase;
        this.generatePotentialOfPacChartUseCase = generatePotentialOfPacChartUseCase;
        this._effects = ChannelKt.Channel$default(0, null, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(PotentialOfPACState.Idle.INSTANCE);
        this.sliderData = new PacSliderData(RangesKt.rangeTo(100.0f, CONTRIBUTION_MAX), 200.0f, 25);
    }

    public final StateFlow<PotentialOfPacEffect> getEffects() {
        return FlowKt.stateIn(FlowKt.receiveAsFlow(this._effects), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), PotentialOfPacEffect.Idle.INSTANCE);
    }

    public final StateFlow<PotentialOfPACState> getState() {
        return this._state;
    }

    public final void loadInitialData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new PotentialOfPacViewModel$loadInitialData$1(this, null), 2, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|(1:(1:(6:10|11|12|13|14|15)(2:23|24))(4:25|26|27|28))(5:44|45|46|(1:48)|32)|29|30|(4:33|13|14|15)|32))|52|6|(0)(0)|29|30|(0)|32|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0120, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0121, code lost:
    
        r2 = r4;
        r3 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r10v4, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r11v3, types: [arrow.core.raise.Raise] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadPortfolio(Continuation<? super Unit> continuation) {
        PotentialOfPacViewModel$loadPortfolio$1 potentialOfPacViewModel$loadPortfolio$1;
        Object coroutine_suspended;
        int i;
        DefaultRaise defaultRaise;
        PotentialOfPacViewModel potentialOfPacViewModel;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        int i2;
        int i3;
        int i4;
        PotentialOfPacViewModel potentialOfPacViewModel2;
        DefaultRaise defaultRaise4;
        int i5;
        Object execute2;
        PortfolioDefinition portfolioDefinition;
        Raise raise;
        Either.Left left;
        if (continuation instanceof PotentialOfPacViewModel$loadPortfolio$1) {
            potentialOfPacViewModel$loadPortfolio$1 = (PotentialOfPacViewModel$loadPortfolio$1) continuation;
            if ((potentialOfPacViewModel$loadPortfolio$1.label & Integer.MIN_VALUE) != 0) {
                potentialOfPacViewModel$loadPortfolio$1.label -= Integer.MIN_VALUE;
                Object obj = potentialOfPacViewModel$loadPortfolio$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = potentialOfPacViewModel$loadPortfolio$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    defaultRaise = new DefaultRaise(false);
                    try {
                        try {
                            defaultRaise3 = defaultRaise;
                            UserDataSource userDataSource = this.userDataSource;
                            String portfolioId = this.args.getPortfolioId();
                            potentialOfPacViewModel$loadPortfolio$1.L$0 = defaultRaise;
                            potentialOfPacViewModel$loadPortfolio$1.L$1 = defaultRaise3;
                            potentialOfPacViewModel$loadPortfolio$1.L$2 = defaultRaise3;
                            potentialOfPacViewModel$loadPortfolio$1.L$3 = this;
                            potentialOfPacViewModel$loadPortfolio$1.I$0 = 0;
                            potentialOfPacViewModel$loadPortfolio$1.I$1 = 0;
                            potentialOfPacViewModel$loadPortfolio$1.I$2 = 0;
                            potentialOfPacViewModel$loadPortfolio$1.I$3 = 0;
                            potentialOfPacViewModel$loadPortfolio$1.label = 1;
                            Object portfolioDetail = userDataSource.getPortfolioDetail(portfolioId, potentialOfPacViewModel$loadPortfolio$1);
                            if (portfolioDetail != coroutine_suspended) {
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                                potentialOfPacViewModel2 = this;
                                defaultRaise4 = defaultRaise3;
                                obj = portfolioDetail;
                                i5 = 0;
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            potentialOfPacViewModel = this;
                            defaultRaise2 = defaultRaise;
                            defaultRaise2.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            potentialOfPacViewModel.portfolioAndInstrumentDetail = left;
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i6 = potentialOfPacViewModel$loadPortfolio$1.I$3;
                    int i7 = potentialOfPacViewModel$loadPortfolio$1.I$2;
                    int i8 = potentialOfPacViewModel$loadPortfolio$1.I$1;
                    int i9 = potentialOfPacViewModel$loadPortfolio$1.I$0;
                    potentialOfPacViewModel = (PotentialOfPacViewModel) potentialOfPacViewModel$loadPortfolio$1.L$4;
                    portfolioDefinition = (PortfolioDefinition) potentialOfPacViewModel$loadPortfolio$1.L$3;
                    raise = (Raise) potentialOfPacViewModel$loadPortfolio$1.L$2;
                    defaultRaise2 = (DefaultRaise) potentialOfPacViewModel$loadPortfolio$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Pair pair = TuplesKt.to(portfolioDefinition, (DetailsInstrumentUIModel) raise.bind((Either) obj));
                        defaultRaise2.complete();
                        left = new Either.Right(pair);
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        potentialOfPacViewModel.portfolioAndInstrumentDetail = left;
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    potentialOfPacViewModel.portfolioAndInstrumentDetail = left;
                    return Unit.INSTANCE;
                }
                int i10 = potentialOfPacViewModel$loadPortfolio$1.I$3;
                int i11 = potentialOfPacViewModel$loadPortfolio$1.I$2;
                int i12 = potentialOfPacViewModel$loadPortfolio$1.I$1;
                int i13 = potentialOfPacViewModel$loadPortfolio$1.I$0;
                potentialOfPacViewModel2 = (PotentialOfPacViewModel) potentialOfPacViewModel$loadPortfolio$1.L$3;
                ?? r10 = (Raise) potentialOfPacViewModel$loadPortfolio$1.L$2;
                ?? r11 = (Raise) potentialOfPacViewModel$loadPortfolio$1.L$1;
                DefaultRaise defaultRaise5 = (DefaultRaise) potentialOfPacViewModel$loadPortfolio$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i5 = i10;
                    defaultRaise = defaultRaise5;
                    defaultRaise4 = r10;
                    defaultRaise3 = r11;
                    i4 = i13;
                    i3 = i12;
                    i2 = i11;
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    potentialOfPacViewModel = potentialOfPacViewModel2;
                    defaultRaise2 = defaultRaise5;
                    defaultRaise2.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    potentialOfPacViewModel.portfolioAndInstrumentDetail = left;
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise2 = defaultRaise5;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                PortfolioDefinition portfolioDefinition2 = (PortfolioDefinition) defaultRaise4.bind((Either) obj);
                InstrumentDetailsUseCase instrumentDetailsUseCase = this.instrumentDetailsUseCase;
                InstrumentDetailsUseCase.Params params = new InstrumentDetailsUseCase.Params(portfolioDefinition2, this.args.getInstrumentId(), FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()));
                potentialOfPacViewModel$loadPortfolio$1.L$0 = defaultRaise;
                potentialOfPacViewModel$loadPortfolio$1.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                potentialOfPacViewModel$loadPortfolio$1.L$2 = defaultRaise3;
                potentialOfPacViewModel$loadPortfolio$1.L$3 = portfolioDefinition2;
                potentialOfPacViewModel$loadPortfolio$1.L$4 = potentialOfPacViewModel2;
                potentialOfPacViewModel$loadPortfolio$1.I$0 = i4;
                potentialOfPacViewModel$loadPortfolio$1.I$1 = i3;
                potentialOfPacViewModel$loadPortfolio$1.I$2 = i2;
                potentialOfPacViewModel$loadPortfolio$1.I$3 = i5;
                potentialOfPacViewModel$loadPortfolio$1.label = 2;
                execute2 = instrumentDetailsUseCase.execute2(params, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) potentialOfPacViewModel$loadPortfolio$1);
                if (execute2 != coroutine_suspended) {
                    DefaultRaise defaultRaise6 = defaultRaise;
                    portfolioDefinition = portfolioDefinition2;
                    obj = execute2;
                    defaultRaise2 = defaultRaise6;
                    potentialOfPacViewModel = potentialOfPacViewModel2;
                    raise = defaultRaise3;
                    Pair pair2 = TuplesKt.to(portfolioDefinition, (DetailsInstrumentUIModel) raise.bind((Either) obj));
                    defaultRaise2.complete();
                    left = new Either.Right(pair2);
                    potentialOfPacViewModel.portfolioAndInstrumentDetail = left;
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        }
        potentialOfPacViewModel$loadPortfolio$1 = new PotentialOfPacViewModel$loadPortfolio$1(this, continuation);
        Object obj2 = potentialOfPacViewModel$loadPortfolio$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = potentialOfPacViewModel$loadPortfolio$1.label;
        if (i != 0) {
        }
        PortfolioDefinition portfolioDefinition22 = (PortfolioDefinition) defaultRaise4.bind((Either) obj2);
        InstrumentDetailsUseCase instrumentDetailsUseCase2 = this.instrumentDetailsUseCase;
        InstrumentDetailsUseCase.Params params2 = new InstrumentDetailsUseCase.Params(portfolioDefinition22, this.args.getInstrumentId(), FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()));
        potentialOfPacViewModel$loadPortfolio$1.L$0 = defaultRaise;
        potentialOfPacViewModel$loadPortfolio$1.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
        potentialOfPacViewModel$loadPortfolio$1.L$2 = defaultRaise3;
        potentialOfPacViewModel$loadPortfolio$1.L$3 = portfolioDefinition22;
        potentialOfPacViewModel$loadPortfolio$1.L$4 = potentialOfPacViewModel2;
        potentialOfPacViewModel$loadPortfolio$1.I$0 = i4;
        potentialOfPacViewModel$loadPortfolio$1.I$1 = i3;
        potentialOfPacViewModel$loadPortfolio$1.I$2 = i2;
        potentialOfPacViewModel$loadPortfolio$1.I$3 = i5;
        potentialOfPacViewModel$loadPortfolio$1.label = 2;
        execute2 = instrumentDetailsUseCase2.execute2(params2, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) potentialOfPacViewModel$loadPortfolio$1);
        if (execute2 != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    public final void onAction(PotentialOfPacAction action) {
        Pair<? extends PortfolioDefinition, DetailsInstrumentUIModel> orNull;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof PotentialOfPacAction.OnSlideChange) {
            PotentialOfPACState value = this._state.getValue();
            if (value instanceof PotentialOfPACState.Data) {
                this.sliderData = PacSliderData.copy$default(this.sliderData, null, ((PotentialOfPacAction.OnSlideChange) action).getValue(), 0, 5, null);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new PotentialOfPacViewModel$onAction$1(this, null), 2, null);
                return;
            } else {
                if (!Intrinsics.areEqual(value, PotentialOfPACState.Error.INSTANCE) && !Intrinsics.areEqual(value, PotentialOfPACState.Idle.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        if (Intrinsics.areEqual(action, PotentialOfPacAction.OnRetry.INSTANCE)) {
            loadInitialData();
            return;
        }
        if (!Intrinsics.areEqual(action, PotentialOfPacAction.SetUpRegularPlan.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Either<? extends MfErrorEntity, ? extends Pair<? extends PortfolioDefinition, DetailsInstrumentUIModel>> either = this.portfolioAndInstrumentDetail;
        if (either == null || (orNull = either.getOrNull()) == null) {
            return;
        }
        ChannelResult.m24457boximpl(this._effects.mo9388trySendJP2dKIU(new PotentialOfPacEffect.NavigateToRecurringPlan(orNull.getSecond().getInstrumentBasedStock(), this.sliderData.getCurrentValue())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(2:10|11)(2:20|21))(3:22|23|(1:25)(1:26))|12|(1:14)|15|16|17))|28|6|7|(0)(0)|12|(0)|15|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        r1 = com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACState.Error.INSTANCE;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:11:0x0030, B:12:0x0060, B:14:0x0064, B:15:0x006d, B:23:0x003f), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeSections(Continuation<? super Unit> continuation) {
        PotentialOfPacViewModel$computeSections$1 potentialOfPacViewModel$computeSections$1;
        int i;
        List list;
        List list2;
        PotentialOfPACSection.Chart chart;
        if (continuation instanceof PotentialOfPacViewModel$computeSections$1) {
            potentialOfPacViewModel$computeSections$1 = (PotentialOfPacViewModel$computeSections$1) continuation;
            if ((potentialOfPacViewModel$computeSections$1.label & Integer.MIN_VALUE) != 0) {
                potentialOfPacViewModel$computeSections$1.label -= Integer.MIN_VALUE;
                Object obj = potentialOfPacViewModel$computeSections$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = potentialOfPacViewModel$computeSections$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(getHeader());
                    potentialOfPacViewModel$computeSections$1.L$0 = arrayList;
                    potentialOfPacViewModel$computeSections$1.L$1 = arrayList;
                    potentialOfPacViewModel$computeSections$1.I$0 = 0;
                    potentialOfPacViewModel$computeSections$1.label = 1;
                    Object expectedPACChart = getExpectedPACChart(potentialOfPacViewModel$computeSections$1);
                    if (expectedPACChart == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = arrayList;
                    obj = expectedPACChart;
                    list2 = list;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = potentialOfPacViewModel$computeSections$1.I$0;
                    list = (List) potentialOfPacViewModel$computeSections$1.L$1;
                    list2 = (List) potentialOfPacViewModel$computeSections$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                chart = (PotentialOfPACSection.Chart) obj;
                if (chart != null) {
                    Boxing.boxBoolean(list.add(chart));
                }
                PotentialOfPACState.Error error = new PotentialOfPACState.Data(CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacViewModel$computeSections$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((PotentialOfPACSection) t).getOrder()), Integer.valueOf(((PotentialOfPACSection) t2).getOrder()));
                    }
                }), this.sliderData, false, 4, null);
                this._state.tryEmit(error);
                return Unit.INSTANCE;
            }
        }
        potentialOfPacViewModel$computeSections$1 = new PotentialOfPacViewModel$computeSections$1(this, continuation);
        Object obj2 = potentialOfPacViewModel$computeSections$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = potentialOfPacViewModel$computeSections$1.label;
        if (i != 0) {
        }
        chart = (PotentialOfPACSection.Chart) obj2;
        if (chart != null) {
        }
        PotentialOfPACState.Error error2 = new PotentialOfPACState.Data(CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacViewModel$computeSections$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((PotentialOfPACSection) t).getOrder()), Integer.valueOf(((PotentialOfPACSection) t2).getOrder()));
            }
        }), this.sliderData, false, 4, null);
        this._state.tryEmit(error2);
        return Unit.INSTANCE;
    }

    private final PotentialOfPACSection.Header getHeader() {
        return new PotentialOfPACSection.Header(this.args.getTitle(), this.args.getSector(), this.args.getIsin(), this.args.getLogoUrl(), this.args.getPlaceholderRes(), this.args.getTextToCopy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getExpectedPACChart(Continuation<? super PotentialOfPACSection.Chart> continuation) {
        PotentialOfPacViewModel$getExpectedPACChart$1 potentialOfPacViewModel$getExpectedPACChart$1;
        int i;
        IbbotsonChartData ibbotsonChartData;
        LocalDate x;
        if (continuation instanceof PotentialOfPacViewModel$getExpectedPACChart$1) {
            potentialOfPacViewModel$getExpectedPACChart$1 = (PotentialOfPacViewModel$getExpectedPACChart$1) continuation;
            if ((potentialOfPacViewModel$getExpectedPACChart$1.label & Integer.MIN_VALUE) != 0) {
                potentialOfPacViewModel$getExpectedPACChart$1.label -= Integer.MIN_VALUE;
                Object obj = potentialOfPacViewModel$getExpectedPACChart$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = potentialOfPacViewModel$getExpectedPACChart$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase = this.generatePotentialOfPacChartUseCase;
                    GeneratePotentialOfPacChartUseCase.Params params = new GeneratePotentialOfPacChartUseCase.Params(this.args.getPortfolioId(), this.args.getInstrumentId(), this.sliderData.getCurrentValue(), 0, 8, null);
                    potentialOfPacViewModel$getExpectedPACChart$1.label = 1;
                    obj = generatePotentialOfPacChartUseCase.execute2(params, (Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>>) potentialOfPacViewModel$getExpectedPACChart$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ibbotsonChartData = (IbbotsonChartData) ((Either) obj).getOrNull();
                if (ibbotsonChartData != null) {
                    return null;
                }
                ExpectedChartPoint.ProjectionPoint projectionPoint = (ExpectedChartPoint.ProjectionPoint) CollectionsKt.lastOrNull((List) ibbotsonChartData.getProjectionLine().getData());
                return new PotentialOfPACSection.Chart(ibbotsonChartData, (projectionPoint == null || (x = projectionPoint.getX()) == null) ? 0 : x.getYear());
            }
        }
        potentialOfPacViewModel$getExpectedPACChart$1 = new PotentialOfPacViewModel$getExpectedPACChart$1(this, continuation);
        Object obj2 = potentialOfPacViewModel$getExpectedPACChart$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = potentialOfPacViewModel$getExpectedPACChart$1.label;
        if (i != 0) {
        }
        ibbotsonChartData = (IbbotsonChartData) ((Either) obj2).getOrNull();
        if (ibbotsonChartData != null) {
        }
    }
}
