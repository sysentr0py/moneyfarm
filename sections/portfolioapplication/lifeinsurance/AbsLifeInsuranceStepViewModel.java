package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AbsLifeInsuranceStepViewModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b'\u0018\u0000 $2\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0084@¢\u0006\u0002\u0010\u001aJ5\u0010\u001b\u001a\u00020\u00072(\u0010\u001c\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00190\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010!0\u001d¢\u0006\u0002\u0010\"R \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "Lcom/moneyfarm/MfViewModel;", "<init>", "()V", "protectedUiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "getProtectedUiStateFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "commonSideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "getCommonSideEffectChannel", "()Lkotlinx/coroutines/channels/Channel;", "commonSideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getCommonSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "notifyEntityChanged", "lifeInsuranceEntity", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLifeInsuranceWith", "apiCall", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "(Lkotlin/jvm/functions/Function1;)V", "SideEffect", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsLifeInsuranceStepViewModel extends MfViewModel {
    protected static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private final MutableStateFlow<LiveDataResult<Unit>> protectedUiStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Success(Unit.INSTANCE));
    private final Channel<SideEffect> commonSideEffectChannel = ChannelKt.Channel$default(-2, null, null, 6, null);

    /* JADX INFO: Access modifiers changed from: protected */
    public final MutableStateFlow<LiveDataResult<Unit>> getProtectedUiStateFlow() {
        return this.protectedUiStateFlow;
    }

    public final StateFlow<LiveDataResult<Unit>> getUiStateFlow() {
        return FlowKt.asStateFlow(this.protectedUiStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Channel<SideEffect> getCommonSideEffectChannel() {
        return this.commonSideEffectChannel;
    }

    public final Flow<SideEffect> getCommonSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.commonSideEffectChannel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Object notifyEntityChanged(LifeInsuranceEntity lifeInsuranceEntity, Continuation<? super Unit> continuation) {
        Object send = this.commonSideEffectChannel.send(new SideEffect.LifeInsuranceEntityChange(lifeInsuranceEntity), continuation);
        return send == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send : Unit.INSTANCE;
    }

    public final void updateLifeInsuranceWith(Function1<? super Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>>, ? extends Object> apiCall) {
        Intrinsics.checkNotNullParameter(apiCall, "apiCall");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AbsLifeInsuranceStepViewModel$updateLifeInsuranceWith$1(this, apiCall, null), 3, null);
    }

    /* compiled from: AbsLifeInsuranceStepViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "", "ReloadParentFlow", "LifeInsuranceEntityChange", "PortfolioApplicationEntityChange", "GoToRoute", "GoToError", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$GoToError;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$GoToRoute;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$LifeInsuranceEntityChange;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$PortfolioApplicationEntityChange;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$ReloadParentFlow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SideEffect {

        /* compiled from: AbsLifeInsuranceStepViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$ReloadParentFlow;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ReloadParentFlow implements SideEffect {
            public static final int $stable = 0;
            public static final ReloadParentFlow INSTANCE = new ReloadParentFlow();

            private ReloadParentFlow() {
            }
        }

        /* compiled from: AbsLifeInsuranceStepViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$LifeInsuranceEntityChange;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "entity", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;)V", "getEntity", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class LifeInsuranceEntityChange implements SideEffect {
            public static final int $stable = 8;
            private final LifeInsuranceEntity entity;

            public static /* synthetic */ LifeInsuranceEntityChange copy$default(LifeInsuranceEntityChange lifeInsuranceEntityChange, LifeInsuranceEntity lifeInsuranceEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    lifeInsuranceEntity = lifeInsuranceEntityChange.entity;
                }
                return lifeInsuranceEntityChange.copy(lifeInsuranceEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final LifeInsuranceEntity getEntity() {
                return this.entity;
            }

            public final LifeInsuranceEntityChange copy(LifeInsuranceEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new LifeInsuranceEntityChange(entity);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LifeInsuranceEntityChange) && Intrinsics.areEqual(this.entity, ((LifeInsuranceEntityChange) other).entity);
            }

            public int hashCode() {
                return this.entity.hashCode();
            }

            public String toString() {
                return "LifeInsuranceEntityChange(entity=" + this.entity + ")";
            }

            public LifeInsuranceEntityChange(LifeInsuranceEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                this.entity = entity;
            }

            public final LifeInsuranceEntity getEntity() {
                return this.entity;
            }
        }

        /* compiled from: AbsLifeInsuranceStepViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$PortfolioApplicationEntityChange;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "entity", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;)V", "getEntity", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PortfolioApplicationEntityChange implements SideEffect {
            public static final int $stable = 8;
            private final PortfolioApplicationEntity entity;

            public static /* synthetic */ PortfolioApplicationEntityChange copy$default(PortfolioApplicationEntityChange portfolioApplicationEntityChange, PortfolioApplicationEntity portfolioApplicationEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    portfolioApplicationEntity = portfolioApplicationEntityChange.entity;
                }
                return portfolioApplicationEntityChange.copy(portfolioApplicationEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final PortfolioApplicationEntity getEntity() {
                return this.entity;
            }

            public final PortfolioApplicationEntityChange copy(PortfolioApplicationEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new PortfolioApplicationEntityChange(entity);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PortfolioApplicationEntityChange) && Intrinsics.areEqual(this.entity, ((PortfolioApplicationEntityChange) other).entity);
            }

            public int hashCode() {
                return this.entity.hashCode();
            }

            public String toString() {
                return "PortfolioApplicationEntityChange(entity=" + this.entity + ")";
            }

            public PortfolioApplicationEntityChange(PortfolioApplicationEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                this.entity = entity;
            }

            public final PortfolioApplicationEntity getEntity() {
                return this.entity;
            }
        }

        /* compiled from: AbsLifeInsuranceStepViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$GoToRoute;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "route", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "<init>", "(Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;)V", "getRoute", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class GoToRoute implements SideEffect {
            public static final int $stable = 0;
            private final LifeInsurancePortfolioApplicationRoute route;

            public static /* synthetic */ GoToRoute copy$default(GoToRoute goToRoute, LifeInsurancePortfolioApplicationRoute lifeInsurancePortfolioApplicationRoute, int i, Object obj) {
                if ((i & 1) != 0) {
                    lifeInsurancePortfolioApplicationRoute = goToRoute.route;
                }
                return goToRoute.copy(lifeInsurancePortfolioApplicationRoute);
            }

            /* renamed from: component1, reason: from getter */
            public final LifeInsurancePortfolioApplicationRoute getRoute() {
                return this.route;
            }

            public final GoToRoute copy(LifeInsurancePortfolioApplicationRoute route) {
                Intrinsics.checkNotNullParameter(route, "route");
                return new GoToRoute(route);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GoToRoute) && Intrinsics.areEqual(this.route, ((GoToRoute) other).route);
            }

            public int hashCode() {
                return this.route.hashCode();
            }

            public String toString() {
                return "GoToRoute(route=" + this.route + ")";
            }

            public GoToRoute(LifeInsurancePortfolioApplicationRoute route) {
                Intrinsics.checkNotNullParameter(route, "route");
                this.route = route;
            }

            public final LifeInsurancePortfolioApplicationRoute getRoute() {
                return this.route;
            }
        }

        /* compiled from: AbsLifeInsuranceStepViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect$GoToError;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$SideEffect;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class GoToError implements SideEffect {
            public static final int $stable = 8;
            private final MfErrorEntity error;

            public static /* synthetic */ GoToError copy$default(GoToError goToError, MfErrorEntity mfErrorEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    mfErrorEntity = goToError.error;
                }
                return goToError.copy(mfErrorEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final MfErrorEntity getError() {
                return this.error;
            }

            public final GoToError copy(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new GoToError(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GoToError) && Intrinsics.areEqual(this.error, ((GoToError) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "GoToError(error=" + this.error + ")";
            }

            public GoToError(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final MfErrorEntity getError() {
                return this.error;
            }
        }
    }

    /* compiled from: AbsLifeInsuranceStepViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0084\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel$Companion;", "", "<init>", "()V", "isInconsistentStateError", "", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    protected static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isInconsistentStateError(MfErrorEntity mfErrorEntity) {
            Intrinsics.checkNotNullParameter(mfErrorEntity, "<this>");
            MfErrorEntity.ApiErrorEntity apiErrorEntity = mfErrorEntity instanceof MfErrorEntity.ApiErrorEntity ? (MfErrorEntity.ApiErrorEntity) mfErrorEntity : null;
            return apiErrorEntity != null && apiErrorEntity.getStatusCode() == 409;
        }
    }
}
