package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.fees.CommonPricing2025StaticFees;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.fees.PipFees;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: VMFees.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001(BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020$H\u0002R\u0013\u0010\n\u001a\u00020\u000b8G¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u00020\r8G¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "promotionsRepository", "Lcom/moneyfarm/domain/repository/PromotionsRepository;", "getManagementFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/PromotionsRepository;Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "getPromotionsRepository", "()Lcom/moneyfarm/domain/repository/PromotionsRepository;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "minimumInvestedAmount", "Ljava/math/BigDecimal;", "renderFees", "Lkotlinx/coroutines/Job;", "submitPromoCode", "", "promoCode", "fetchPromoCodes", "fetchFees", "UiState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMFees extends VMComponent {
    public static final int $stable = 8;
    private final MutableStateFlow<UiState> _uiStateFlow;
    private final Datamanager datamanager;
    private final GetCustomManagementFeesUseCase getManagementFeesUseCase;
    private final GetStaticFeesUseCase getStaticFeesUseCase;
    private BigDecimal minimumInvestedAmount;
    private final PromotionsRepository promotionsRepository;
    private final StateFlow<UiState> uiStateFlow;

    /* compiled from: VMFees.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    public final PromotionsRepository getPromotionsRepository() {
        return this.promotionsRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMFees(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager, PromotionsRepository promotionsRepository, GetCustomManagementFeesUseCase getManagementFeesUseCase, GetStaticFeesUseCase getStaticFeesUseCase) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(promotionsRepository, "promotionsRepository");
        Intrinsics.checkNotNullParameter(getManagementFeesUseCase, "getManagementFeesUseCase");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        this.datamanager = datamanager;
        this.promotionsRepository = promotionsRepository;
        this.getManagementFeesUseCase = getManagementFeesUseCase;
        this.getStaticFeesUseCase = getStaticFeesUseCase;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, false, null, 11, null));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* compiled from: VMFees.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState;", "", "fees", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$Fees;", "promoCode", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode;", "loading", "", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$Fees;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode;ZLcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getFees", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$Fees;", "getPromoCode", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode;", "getLoading", "()Z", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Fees", "PromoCode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class UiState {
        public static final int $stable = 8;
        private final MfErrorEntity error;
        private final Fees fees;
        private final boolean loading;
        private final PromoCode promoCode;

        public UiState() {
            this(null, null, false, null, 15, null);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, Fees fees, PromoCode promoCode, boolean z, MfErrorEntity mfErrorEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                fees = uiState.fees;
            }
            if ((i & 2) != 0) {
                promoCode = uiState.promoCode;
            }
            if ((i & 4) != 0) {
                z = uiState.loading;
            }
            if ((i & 8) != 0) {
                mfErrorEntity = uiState.error;
            }
            return uiState.copy(fees, promoCode, z, mfErrorEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final Fees getFees() {
            return this.fees;
        }

        /* renamed from: component2, reason: from getter */
        public final PromoCode getPromoCode() {
            return this.promoCode;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* renamed from: component4, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final UiState copy(Fees fees, PromoCode promoCode, boolean loading, MfErrorEntity error) {
            return new UiState(fees, promoCode, loading, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.fees, uiState.fees) && Intrinsics.areEqual(this.promoCode, uiState.promoCode) && this.loading == uiState.loading && Intrinsics.areEqual(this.error, uiState.error);
        }

        public int hashCode() {
            Fees fees = this.fees;
            int hashCode = (fees == null ? 0 : fees.hashCode()) * 31;
            PromoCode promoCode = this.promoCode;
            int hashCode2 = (((hashCode + (promoCode == null ? 0 : promoCode.hashCode())) * 31) + Boolean.hashCode(this.loading)) * 31;
            MfErrorEntity mfErrorEntity = this.error;
            return hashCode2 + (mfErrorEntity != null ? mfErrorEntity.hashCode() : 0);
        }

        public String toString() {
            return "UiState(fees=" + this.fees + ", promoCode=" + this.promoCode + ", loading=" + this.loading + ", error=" + this.error + ")";
        }

        public UiState(Fees fees, PromoCode promoCode, boolean z, MfErrorEntity mfErrorEntity) {
            this.fees = fees;
            this.promoCode = promoCode;
            this.loading = z;
            this.error = mfErrorEntity;
        }

        public /* synthetic */ UiState(Fees fees, PromoCode promoCode, boolean z, MfErrorEntity mfErrorEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : fees, (i & 2) != 0 ? null : promoCode, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : mfErrorEntity);
        }

        public final MfErrorEntity getError() {
            return this.error;
        }

        public final Fees getFees() {
            return this.fees;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final PromoCode getPromoCode() {
            return this.promoCode;
        }

        /* compiled from: VMFees.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$Fees;", "", "staticFees", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "pipFees", "<init>", "(Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;)V", "getStaticFees", "()Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "getPipFees", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Fees {
            public static final int $stable = 8;
            private final FeesUtils.FeesUI.Success pipFees;
            private final FeesUtils.FeesUI.Success staticFees;

            public static /* synthetic */ Fees copy$default(Fees fees, FeesUtils.FeesUI.Success success, FeesUtils.FeesUI.Success success2, int i, Object obj) {
                if ((i & 1) != 0) {
                    success = fees.staticFees;
                }
                if ((i & 2) != 0) {
                    success2 = fees.pipFees;
                }
                return fees.copy(success, success2);
            }

            /* renamed from: component1, reason: from getter */
            public final FeesUtils.FeesUI.Success getStaticFees() {
                return this.staticFees;
            }

            /* renamed from: component2, reason: from getter */
            public final FeesUtils.FeesUI.Success getPipFees() {
                return this.pipFees;
            }

            public final Fees copy(FeesUtils.FeesUI.Success staticFees, FeesUtils.FeesUI.Success pipFees) {
                Intrinsics.checkNotNullParameter(staticFees, "staticFees");
                return new Fees(staticFees, pipFees);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Fees)) {
                    return false;
                }
                Fees fees = (Fees) other;
                return Intrinsics.areEqual(this.staticFees, fees.staticFees) && Intrinsics.areEqual(this.pipFees, fees.pipFees);
            }

            public int hashCode() {
                int hashCode = this.staticFees.hashCode() * 31;
                FeesUtils.FeesUI.Success success = this.pipFees;
                return hashCode + (success == null ? 0 : success.hashCode());
            }

            public String toString() {
                return "Fees(staticFees=" + this.staticFees + ", pipFees=" + this.pipFees + ")";
            }

            public Fees(FeesUtils.FeesUI.Success staticFees, FeesUtils.FeesUI.Success success) {
                Intrinsics.checkNotNullParameter(staticFees, "staticFees");
                this.staticFees = staticFees;
                this.pipFees = success;
            }

            public final FeesUtils.FeesUI.Success getPipFees() {
                return this.pipFees;
            }

            public final FeesUtils.FeesUI.Success getStaticFees() {
                return this.staticFees;
            }
        }

        /* compiled from: VMFees.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode;", "", "Data", "Error", "Type", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Data;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Error;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public interface PromoCode {

            /* compiled from: VMFees.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Data;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode;", "code", "", "description", "freeDiscountedAmount", "type", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Type;)V", "getCode", "()Ljava/lang/String;", "getDescription", "getFreeDiscountedAmount", "getType", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final /* data */ class Data implements PromoCode {
                public static final int $stable = 0;
                private final String code;
                private final String description;
                private final String freeDiscountedAmount;
                private final Type type;

                public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, Type type, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = data.code;
                    }
                    if ((i & 2) != 0) {
                        str2 = data.description;
                    }
                    if ((i & 4) != 0) {
                        str3 = data.freeDiscountedAmount;
                    }
                    if ((i & 8) != 0) {
                        type = data.type;
                    }
                    return data.copy(str, str2, str3, type);
                }

                /* renamed from: component1, reason: from getter */
                public final String getCode() {
                    return this.code;
                }

                /* renamed from: component2, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                /* renamed from: component3, reason: from getter */
                public final String getFreeDiscountedAmount() {
                    return this.freeDiscountedAmount;
                }

                /* renamed from: component4, reason: from getter */
                public final Type getType() {
                    return this.type;
                }

                public final Data copy(String code, String description, String freeDiscountedAmount, Type type) {
                    Intrinsics.checkNotNullParameter(code, "code");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return new Data(code, description, freeDiscountedAmount, type);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Data)) {
                        return false;
                    }
                    Data data = (Data) other;
                    return Intrinsics.areEqual(this.code, data.code) && Intrinsics.areEqual(this.description, data.description) && Intrinsics.areEqual(this.freeDiscountedAmount, data.freeDiscountedAmount) && this.type == data.type;
                }

                public int hashCode() {
                    int hashCode = ((this.code.hashCode() * 31) + this.description.hashCode()) * 31;
                    String str = this.freeDiscountedAmount;
                    return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode();
                }

                public String toString() {
                    return "Data(code=" + this.code + ", description=" + this.description + ", freeDiscountedAmount=" + this.freeDiscountedAmount + ", type=" + this.type + ")";
                }

                public Data(String code, String description, String str, Type type) {
                    Intrinsics.checkNotNullParameter(code, "code");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(type, "type");
                    this.code = code;
                    this.description = description;
                    this.freeDiscountedAmount = str;
                    this.type = type;
                }

                public /* synthetic */ Data(String str, String str2, String str3, Type type, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, (i & 4) != 0 ? null : str3, type);
                }

                public final String getCode() {
                    return this.code;
                }

                public final String getDescription() {
                    return this.description;
                }

                public final String getFreeDiscountedAmount() {
                    return this.freeDiscountedAmount;
                }

                public final Type getType() {
                    return this.type;
                }
            }

            /* compiled from: VMFees.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Error;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final /* data */ class Error implements PromoCode {
                public static final int $stable = 8;
                private final MfErrorEntity error;

                public static /* synthetic */ Error copy$default(Error error, MfErrorEntity mfErrorEntity, int i, Object obj) {
                    if ((i & 1) != 0) {
                        mfErrorEntity = error.error;
                    }
                    return error.copy(mfErrorEntity);
                }

                /* renamed from: component1, reason: from getter */
                public final MfErrorEntity getError() {
                    return this.error;
                }

                public final Error copy(MfErrorEntity error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    return new Error(error);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
                }

                public int hashCode() {
                    return this.error.hashCode();
                }

                public String toString() {
                    return "Error(error=" + this.error + ")";
                }

                public Error(MfErrorEntity error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.error = error;
                }

                public final MfErrorEntity getError() {
                    return this.error;
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: VMFees.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DiscountedFee", "DiscountedAmount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Type {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Type[] $VALUES;
                public static final Type DiscountedFee = new Type("DiscountedFee", 0);
                public static final Type DiscountedAmount = new Type("DiscountedAmount", 1);

                private static final /* synthetic */ Type[] $values() {
                    return new Type[]{DiscountedFee, DiscountedAmount};
                }

                public static EnumEntries<Type> getEntries() {
                    return $ENTRIES;
                }

                public static Type valueOf(String str) {
                    return (Type) Enum.valueOf(Type.class, str);
                }

                public static Type[] values() {
                    return (Type[]) $VALUES.clone();
                }

                static {
                    Type[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }

                private Type(String str, int i) {
                }
            }
        }
    }

    public final StateFlow<UiState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Job renderFees() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMFees$renderFees$1(this, null), 3, null);
        return launch$default;
    }

    public final void submitPromoCode(String promoCode) {
        Intrinsics.checkNotNullParameter(promoCode, "promoCode");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMFees$submitPromoCode$1(this, promoCode, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchPromoCodes() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VMFees$fetchPromoCodes$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchFees$handleNewFees(VMFees vMFees, FeesUtils.FeesUI feesUI, FeesUtils.FeesUI feesUI2) {
        UiState value;
        UiState value2;
        UiState value3;
        FeesUtils.FeesUI.Loading loading = feesUI instanceof FeesUtils.FeesUI.Loading ? (FeesUtils.FeesUI.Loading) feesUI : null;
        if (loading == null || !loading.getLoading()) {
            FeesUtils.FeesUI.Loading loading2 = feesUI2 instanceof FeesUtils.FeesUI.Loading ? (FeesUtils.FeesUI.Loading) feesUI2 : null;
            if (loading2 == null || !loading2.getLoading()) {
                if ((feesUI instanceof FeesUtils.FeesUI.Error) || (feesUI2 instanceof FeesUtils.FeesUI.Error)) {
                    MutableStateFlow<UiState> mutableStateFlow = vMFees._uiStateFlow;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(value, null, null, false, MfErrorEntity.EmptyError.INSTANCE, 3, null)));
                    return;
                } else {
                    if (feesUI instanceof FeesUtils.FeesUI.Success) {
                        MutableStateFlow<UiState> mutableStateFlow2 = vMFees._uiStateFlow;
                        do {
                            value2 = mutableStateFlow2.getValue();
                        } while (!mutableStateFlow2.compareAndSet(value2, UiState.copy$default(value2, new UiState.Fees((FeesUtils.FeesUI.Success) feesUI, feesUI2 instanceof FeesUtils.FeesUI.Success ? (FeesUtils.FeesUI.Success) feesUI2 : null), null, false, null, 10, null)));
                        return;
                    }
                    return;
                }
            }
        }
        MutableStateFlow<UiState> mutableStateFlow3 = vMFees._uiStateFlow;
        do {
            value3 = mutableStateFlow3.getValue();
        } while (!mutableStateFlow3.compareAndSet(value3, UiState.copy$default(value3, null, null, true, null, 3, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchFees() {
        Flow<Unit> combine;
        PlatformEntity platformEntity = this.datamanager.getPlatformEntity();
        Map<String, Object> params = getComponent().getParams();
        Object obj = params != null ? params.get("productId") : null;
        String str = obj instanceof String ? (String) obj : null;
        int i = WhenMappings.$EnumSwitchMapping$0[platformEntity.ordinal()];
        if (i == 1) {
            VMFees vMFees = this;
            StateFlow<FeesUtils.FeesUI> wizardFeesData = CommonPricing2025StaticFees.INSTANCE.getWizardFeesData(platformEntity, this.getStaticFeesUseCase, ViewModelKt.getViewModelScope(vMFees), str);
            final StateFlow<FeesUtils.FeesUI> bottomSheetData = PipFees.INSTANCE.getBottomSheetData(this.datamanager, this.getManagementFeesUseCase, ViewModelKt.getViewModelScope(vMFees));
            combine = FlowKt.combine(wizardFeesData, new Flow<FeesUtils.FeesUI>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super FeesUtils.FeesUI> flowCollector, Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$1$2, reason: invalid class name */
                /* loaded from: classes11.dex */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    @DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$1$2", f = "VMFees.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$1$2$1, reason: invalid class name */
                    /* loaded from: classes11.dex */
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

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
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
                                    FeesUtils.FeesUI.Success success = (FeesUtils.FeesUI) obj;
                                    if (success instanceof FeesUtils.FeesUI.Success) {
                                        FeesUtils.FeesUI.Success success2 = (FeesUtils.FeesUI.Success) success;
                                        FeesTableBottomSheet.BottomSheetData data = success2.getData();
                                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17696getWizardComponentFeesTitlePipDiscretionaryJxLJQgU(), new MfSParam[0]);
                                        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17692getWizardComponentFeesSubtitlePipDiscretionaryJxLJQgU(), new MfSParam[0]);
                                        List emptyList = CollectionsKt.emptyList();
                                        List<FeesTableBottomSheet.TableData> tables = success2.getData().getTables();
                                        int i2 = 10;
                                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tables, 10));
                                        Iterator<T> it = tables.iterator();
                                        while (it.hasNext()) {
                                            FeesTableBottomSheet.TableData tableData = (FeesTableBottomSheet.TableData) it.next();
                                            List<FeesTableBottomSheet.TableData.SectionData> sections = tableData.getSections();
                                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sections, i2));
                                            Iterator<T> it2 = sections.iterator();
                                            while (it2.hasNext()) {
                                                arrayList2.add(FeesTableBottomSheet.TableData.SectionData.copy$default((FeesTableBottomSheet.TableData.SectionData) it2.next(), "", null, 2, null));
                                                it = it;
                                            }
                                            arrayList.add(FeesTableBottomSheet.TableData.copy$default(tableData, null, arrayList2, null, null, null, null, null, 125, null));
                                            i2 = 10;
                                        }
                                        success = success2.copy(FeesTableBottomSheet.BottomSheetData.copy$default(data, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, null, null, arrayList, emptyList, null, null, 192, null));
                                    } else if (!(success instanceof FeesUtils.FeesUI.Loading) && !(success instanceof FeesUtils.FeesUI.Error)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(success, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i3 = anonymousClass1.I$0;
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
            }, new VMFees$fetchFees$2(this, null));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            final StateFlow<FeesUtils.FeesUI> wizardFeesData2 = CommonPricing2025StaticFees.INSTANCE.getWizardFeesData(platformEntity, this.getStaticFeesUseCase, ViewModelKt.getViewModelScope(this), str);
            combine = new Flow<Unit>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$2
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$2$2, reason: invalid class name */
                /* loaded from: classes11.dex */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                    final /* synthetic */ VMFees this$0;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    @DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$2$2", f = "VMFees.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchFees$$inlined$map$2$2$1, reason: invalid class name */
                    /* loaded from: classes11.dex */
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

                    public AnonymousClass2(FlowCollector flowCollector, VMFees vMFees) {
                        this.$this_unsafeFlow = flowCollector;
                        this.this$0 = vMFees;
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
                                    VMFees.fetchFees$handleNewFees(this.this$0, (FeesUtils.FeesUI) obj, null);
                                    Unit unit = Unit.INSTANCE;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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
        FlowKt.stateIn(combine, ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), new Pair(new FeesUtils.FeesUI.Loading(false), new FeesUtils.FeesUI.Loading(false)));
    }
}
