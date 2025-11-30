package com.moneyfarm.sections.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RequiredActionsViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel;", "Lcom/moneyfarm/MfViewModel;", "requiredActionsUseCase", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase;", "<init>", "(Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase;)V", "_actionsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState;", "actionsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getActionsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "fetchActions", "", "UiState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RequiredActionsViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UiState> _actionsFlow;
    private final StateFlow<UiState> actionsFlow;
    private final RequiredActionsUseCase requiredActionsUseCase;

    public RequiredActionsViewModel(RequiredActionsUseCase requiredActionsUseCase) {
        Intrinsics.checkNotNullParameter(requiredActionsUseCase, "requiredActionsUseCase");
        this.requiredActionsUseCase = requiredActionsUseCase;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this._actionsFlow = MutableStateFlow;
        this.actionsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* compiled from: RequiredActionsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState;", "", "Loading", "Success", "Empty", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState$Empty;", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState$Loading;", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UiState {

        /* compiled from: RequiredActionsViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState$Loading;", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements UiState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -769311570;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: RequiredActionsViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState$Success;", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState;", "data", "", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Success implements UiState {
            public static final int $stable = 8;
            private final List<RequiredActionsUseCase.Action> data;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = success.data;
                }
                return success.copy(list);
            }

            public final List<RequiredActionsUseCase.Action> component1() {
                return this.data;
            }

            public final Success copy(List<? extends RequiredActionsUseCase.Action> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Success(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.data + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Success(List<? extends RequiredActionsUseCase.Action> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final List<RequiredActionsUseCase.Action> getData() {
                return this.data;
            }
        }

        /* compiled from: RequiredActionsViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState$Empty;", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel$UiState;", "data", "Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "<init>", "(Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;)V", "getData", "()Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Empty implements UiState {
            public static final int $stable = EmptyStateData.Generic.$stable;
            private final EmptyStateData.Generic data;

            /* JADX WARN: Multi-variable type inference failed */
            public Empty() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ Empty copy$default(Empty empty, EmptyStateData.Generic generic, int i, Object obj) {
                if ((i & 1) != 0) {
                    generic = empty.data;
                }
                return empty.copy(generic);
            }

            /* renamed from: component1, reason: from getter */
            public final EmptyStateData.Generic getData() {
                return this.data;
            }

            public final Empty copy(EmptyStateData.Generic data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Empty(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Empty) && Intrinsics.areEqual(this.data, ((Empty) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Empty(data=" + this.data + ")";
            }

            public Empty(EmptyStateData.Generic data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public /* synthetic */ Empty(EmptyStateData.Generic generic, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? new EmptyStateData.Generic(null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16916getRequiredActionsPlaceholderEmptyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16915getRequiredActionsPlaceholderEmptySubtitleJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("megaphone-01"), null, 17, null) : generic);
            }

            public final EmptyStateData.Generic getData() {
                return this.data;
            }
        }
    }

    public final StateFlow<UiState> getActionsFlow() {
        return this.actionsFlow;
    }

    public final String getToolbarTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16917getRequiredActionsTitleJxLJQgU(), new MfSParam[0]);
    }

    public final void fetchActions() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RequiredActionsViewModel$fetchActions$1(this, null), 3, null);
    }
}
