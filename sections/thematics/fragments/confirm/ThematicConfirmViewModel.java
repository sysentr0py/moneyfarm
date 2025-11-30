package com.moneyfarm.sections.thematics.fragments.confirm;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ThematicConfirmViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0002\"#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0007J\u0006\u0010!\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel;", "Landroidx/lifecycle/ViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "flowIsFinished", "", "getFlowIsFinished", "()Z", "setFlowIsFinished", "(Z)V", "mDialogState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState;", "dialogState", "Lkotlinx/coroutines/flow/StateFlow;", "getDialogState", "()Lkotlinx/coroutines/flow/StateFlow;", "mUIFlow", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState;", "uiFlow", "getUiFlow", "setUIFlow", "", "amountToAdd", "", "marketValue", "portfolioId", "", "threshold", "showDialog", "show", "trackPortfolioGracePeriod", "UIState", "DialogState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicConfirmViewModel extends ViewModel {
    public static final int $stable = 8;
    private boolean flowIsFinished;
    private final MutableStateFlow<DialogState> mDialogState;
    private final MutableStateFlow<UIState> mUIFlow;
    private final Trackers trackers;

    public ThematicConfirmViewModel(Trackers trackers) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.trackers = trackers;
        this.mDialogState = StateFlowKt.MutableStateFlow(DialogState.Hide.INSTANCE);
        this.mUIFlow = StateFlowKt.MutableStateFlow(UIState.NoAmountToAdd.INSTANCE);
    }

    /* compiled from: ThematicConfirmViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState;", "", "amountToAdd", "", "portfolioId", "", "<init>", "(DLjava/lang/String;)V", "getAmountToAdd", "()D", "getPortfolioId", "()Ljava/lang/String;", "NoAmountToAdd", "AmountToAdd", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$NoAmountToAdd;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class UIState {
        public static final int $stable = 0;
        private final double amountToAdd;
        private final String portfolioId;

        public /* synthetic */ UIState(double d, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, str);
        }

        /* compiled from: ThematicConfirmViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$NoAmountToAdd;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class NoAmountToAdd extends UIState {
            public static final int $stable = 0;
            public static final NoAmountToAdd INSTANCE = new NoAmountToAdd();

            private NoAmountToAdd() {
                super(0.0d, null, 2, null);
            }
        }

        private UIState(double d, String str) {
            this.amountToAdd = d;
            this.portfolioId = str;
        }

        public /* synthetic */ UIState(double d, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, (i & 2) != 0 ? null : str, null);
        }

        public final double getAmountToAdd() {
            return this.amountToAdd;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* compiled from: ThematicConfirmViewModel.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState;", "amountToAdd", "", "portfolioId", "", "<init>", "(DLjava/lang/String;)V", "MarketValueAboveThreshold", "MarketValueBelowThreshold", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd$MarketValueAboveThreshold;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd$MarketValueBelowThreshold;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static abstract class AmountToAdd extends UIState {
            public static final int $stable = 0;

            public /* synthetic */ AmountToAdd(double d, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(d, str);
            }

            /* compiled from: ThematicConfirmViewModel.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd$MarketValueAboveThreshold;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd;", "amountToAdd", "", "portfolioId", "", "<init>", "(DLjava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class MarketValueAboveThreshold extends AmountToAdd {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MarketValueAboveThreshold(double d, String portfolioId) {
                    super(d, portfolioId, null);
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                }
            }

            private AmountToAdd(double d, String str) {
                super(d, str, null);
            }

            /* compiled from: ThematicConfirmViewModel.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd$MarketValueBelowThreshold;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$UIState$AmountToAdd;", "amountToAdd", "", "portfolioId", "", "<init>", "(DLjava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class MarketValueBelowThreshold extends AmountToAdd {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MarketValueBelowThreshold(double d, String portfolioId) {
                    super(d, portfolioId, null);
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                }
            }
        }
    }

    /* compiled from: ThematicConfirmViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState;", "", "<init>", "()V", "Displayed", "Hide", "Closed", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState$Closed;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState$Displayed;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState$Hide;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class DialogState {
        public static final int $stable = 0;

        public /* synthetic */ DialogState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: ThematicConfirmViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState$Displayed;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Displayed extends DialogState {
            public static final int $stable = 0;
            public static final Displayed INSTANCE = new Displayed();

            private Displayed() {
                super(null);
            }
        }

        private DialogState() {
        }

        /* compiled from: ThematicConfirmViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState$Hide;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Hide extends DialogState {
            public static final int $stable = 0;
            public static final Hide INSTANCE = new Hide();

            private Hide() {
                super(null);
            }
        }

        /* compiled from: ThematicConfirmViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState$Closed;", "Lcom/moneyfarm/sections/thematics/fragments/confirm/ThematicConfirmViewModel$DialogState;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Closed extends DialogState {
            public static final int $stable = 0;
            public static final Closed INSTANCE = new Closed();

            private Closed() {
                super(null);
            }
        }
    }

    public final boolean getFlowIsFinished() {
        return this.flowIsFinished;
    }

    public final void setFlowIsFinished(boolean z) {
        this.flowIsFinished = z;
    }

    public final StateFlow<DialogState> getDialogState() {
        return this.mDialogState;
    }

    public final StateFlow<UIState> getUiFlow() {
        return this.mUIFlow;
    }

    public final void setUIFlow(double amountToAdd, double marketValue, String portfolioId, double threshold) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        if (amountToAdd == 0.0d) {
            this.mUIFlow.setValue(UIState.NoAmountToAdd.INSTANCE);
            return;
        }
        if (amountToAdd > 0.0d && marketValue >= threshold) {
            this.mUIFlow.setValue(new UIState.AmountToAdd.MarketValueAboveThreshold(amountToAdd, portfolioId));
        } else {
            if (amountToAdd <= 0.0d || marketValue >= threshold) {
                return;
            }
            this.mUIFlow.setValue(new UIState.AmountToAdd.MarketValueBelowThreshold(amountToAdd, portfolioId));
        }
    }

    public final void showDialog(boolean show) {
        DialogState.Closed closed;
        MutableStateFlow<DialogState> mutableStateFlow = this.mDialogState;
        if (show) {
            closed = DialogState.Displayed.INSTANCE;
        } else {
            closed = DialogState.Closed.INSTANCE;
        }
        mutableStateFlow.setValue(closed);
    }

    public final void trackPortfolioGracePeriod() {
        if (this.mUIFlow.getValue() instanceof UIState.AmountToAdd.MarketValueBelowThreshold) {
            this.trackers.trackEvent(new TrackableEvent.PortfolioGracePeriodStart());
        }
    }
}
