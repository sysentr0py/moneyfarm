package com.moneyfarm.sections.thematics.fragments.investAmount;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.webkit.Profile;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ThematicAmountViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\n\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel;", "Landroidx/lifecycle/ViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "getAmount", "()D", "setAmount", "(D)V", "mAmountFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState;", "amountFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getAmountFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "", "minimumAmount", "threshold", "amountToNotDilute", "trackPromisedAmountEvent", "UIState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicAmountViewModel extends ViewModel {
    public static final int $stable = 8;
    private double amount;
    private final MutableStateFlow<UIState> mAmountFlow;
    private final Trackers trackers;

    public ThematicAmountViewModel(Trackers trackers) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.trackers = trackers;
        this.mAmountFlow = StateFlowKt.MutableStateFlow(new UIState.MarketValueUnderThreshold.Default(0.0d));
    }

    /* compiled from: ThematicAmountViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState;", "", "amountToAdd", "", "<init>", "(D)V", "getAmountToAdd", "()D", "MarketValueOverThreshold", "MarketValueUnderThreshold", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueOverThreshold;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class UIState {
        public static final int $stable = 0;
        private final double amountToAdd;

        public /* synthetic */ UIState(double d, DefaultConstructorMarker defaultConstructorMarker) {
            this(d);
        }

        /* compiled from: ThematicAmountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueOverThreshold;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState;", "amountToAdd", "", "<init>", "(D)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class MarketValueOverThreshold extends UIState {
            public static final int $stable = 0;

            public MarketValueOverThreshold(double d) {
                super(d, null);
            }
        }

        private UIState(double d) {
            this.amountToAdd = d;
        }

        public final double getAmountToAdd() {
            return this.amountToAdd;
        }

        /* compiled from: ThematicAmountViewModel.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState;", "amountToAdd", "", "<init>", "(D)V", Profile.DEFAULT_PROFILE_NAME, "Ok", "Error", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold$Default;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold$Error;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold$Ok;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static abstract class MarketValueUnderThreshold extends UIState {
            public static final int $stable = 0;

            public /* synthetic */ MarketValueUnderThreshold(double d, DefaultConstructorMarker defaultConstructorMarker) {
                this(d);
            }

            /* compiled from: ThematicAmountViewModel.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold$Default;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold;", "amountToAdd", "", "<init>", "(D)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Default extends MarketValueUnderThreshold {
                public static final int $stable = 0;

                public Default(double d) {
                    super(d, null);
                }
            }

            private MarketValueUnderThreshold(double d) {
                super(d, null);
            }

            /* compiled from: ThematicAmountViewModel.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold$Ok;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold;", "amountToAdd", "", "<init>", "(D)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Ok extends MarketValueUnderThreshold {
                public static final int $stable = 0;

                public Ok(double d) {
                    super(d, null);
                }
            }

            /* compiled from: ThematicAmountViewModel.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold$Error;", "Lcom/moneyfarm/sections/thematics/fragments/investAmount/ThematicAmountViewModel$UIState$MarketValueUnderThreshold;", "amountToAdd", "", "<init>", "(D)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Error extends MarketValueUnderThreshold {
                public static final int $stable = 0;

                public Error(double d) {
                    super(d, null);
                }
            }
        }
    }

    public final double getAmount() {
        return this.amount;
    }

    public final void setAmount(double d) {
        this.amount = d;
    }

    public final StateFlow<UIState> getAmountFlow() {
        return this.mAmountFlow;
    }

    public final void setAmount(double amount, double minimumAmount, double threshold, double amountToNotDilute) {
        UIState.MarketValueUnderThreshold.Error error;
        UIState.MarketValueUnderThreshold.Error error2;
        this.amount = amount;
        MutableStateFlow<UIState> mutableStateFlow = this.mAmountFlow;
        if (minimumAmount >= threshold) {
            error = new UIState.MarketValueOverThreshold((int) amountToNotDilute);
        } else if (amount == 0.0d) {
            error = new UIState.MarketValueUnderThreshold.Default(threshold - minimumAmount);
        } else if (amount + minimumAmount >= threshold) {
            error = new UIState.MarketValueUnderThreshold.Ok(threshold - minimumAmount);
        } else {
            error = new UIState.MarketValueUnderThreshold.Error(threshold - minimumAmount);
        }
        mutableStateFlow.setValue(error);
        if (minimumAmount >= threshold) {
            this.mAmountFlow.setValue(new UIState.MarketValueOverThreshold((int) amountToNotDilute));
            return;
        }
        if (amount == 0.0d) {
            this.mAmountFlow.setValue(new UIState.MarketValueUnderThreshold.Default(threshold - minimumAmount));
            return;
        }
        MutableStateFlow<UIState> mutableStateFlow2 = this.mAmountFlow;
        if (amount + minimumAmount >= threshold) {
            error2 = new UIState.MarketValueUnderThreshold.Ok(threshold - minimumAmount);
        } else {
            error2 = new UIState.MarketValueUnderThreshold.Error(threshold - minimumAmount);
        }
        mutableStateFlow2.setValue(error2);
    }

    public final void trackPromisedAmountEvent() {
        this.trackers.trackEvent(new TrackableEvent.ThematicPromisedAmountEvent(!(this.amount == 0.0d)));
    }
}
