package com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioBreakdownViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ModelPortfolioBreakdown {
    public static final int $stable = 0;
    public static final ModelPortfolioBreakdown INSTANCE = new ModelPortfolioBreakdown();

    /* compiled from: ModelPortfolioBreakdownViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bv\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown$UserIntent;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {
    }

    /* compiled from: ModelPortfolioBreakdownViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown$State;", "", "breakdown", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "modelPortfolioId", "", "<init>", "(Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;Ljava/lang/String;)V", "getBreakdown", "()Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "getModelPortfolioId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class State {
        public static final int $stable = 8;
        private final ModelPortfolioBreakdownEntity breakdown;
        private final String modelPortfolioId;

        public static /* synthetic */ State copy$default(State state, ModelPortfolioBreakdownEntity modelPortfolioBreakdownEntity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                modelPortfolioBreakdownEntity = state.breakdown;
            }
            if ((i & 2) != 0) {
                str = state.modelPortfolioId;
            }
            return state.copy(modelPortfolioBreakdownEntity, str);
        }

        /* renamed from: component1, reason: from getter */
        public final ModelPortfolioBreakdownEntity getBreakdown() {
            return this.breakdown;
        }

        /* renamed from: component2, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final State copy(ModelPortfolioBreakdownEntity breakdown, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(breakdown, "breakdown");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            return new State(breakdown, modelPortfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.breakdown, state.breakdown) && Intrinsics.areEqual(this.modelPortfolioId, state.modelPortfolioId);
        }

        public int hashCode() {
            return (this.breakdown.hashCode() * 31) + this.modelPortfolioId.hashCode();
        }

        public String toString() {
            return "State(breakdown=" + this.breakdown + ", modelPortfolioId=" + this.modelPortfolioId + ")";
        }

        public State(ModelPortfolioBreakdownEntity breakdown, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(breakdown, "breakdown");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            this.breakdown = breakdown;
            this.modelPortfolioId = modelPortfolioId;
        }

        public final ModelPortfolioBreakdownEntity getBreakdown() {
            return this.breakdown;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }
    }

    private ModelPortfolioBreakdown() {
    }
}
