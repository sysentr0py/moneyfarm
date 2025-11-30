package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.content.Context;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LifeInsuranceConsentViewModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001 B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u001f\u001a\u00020\u001aR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentViewModel;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel;", "arguments", "Landroid/os/Bundle;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "_uiModelFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentViewModel$UIModel;", "uiModelFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "createInsurance", "", "context", "Landroid/content/Context;", "toggleDigitalSellingConsent", "toggleDocumentationTransmissionConsent", "reloadData", "UIModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceConsentViewModel extends AbsProductIntroViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LiveDataResult<UIModel>> _uiModelFlow;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final Trackers trackers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceConsentViewModel(Bundle bundle, AppRouter appRouter, NavigationFlow<ProductIntroRoute> navigationFlow, UserDataSource userDataSource, LifeInsuranceRepository lifeInsuranceRepository, Trackers trackers) {
        super(appRouter, navigationFlow, userDataSource, trackers);
        LiveDataResult.Success success;
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.trackers = trackers;
        if (bundle != null && bundle.getBoolean(ProductIntroRoute.API_FAILED)) {
            success = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
        } else {
            success = new LiveDataResult.Success(new UIModel(bundle != null && bundle.getBoolean(ProductIntroRoute.DIGITAL_SELLING_CONSENT), bundle != null && bundle.getBoolean(ProductIntroRoute.DOCUMENTATION_TRANSMISSION_CONSENT)));
        }
        this._uiModelFlow = StateFlowKt.MutableStateFlow(success);
    }

    public final StateFlow<LiveDataResult<UIModel>> getUiModelFlow() {
        return FlowKt.asStateFlow(this._uiModelFlow);
    }

    public final void createInsurance(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getMLoadingFlow().compareAndSet(false, true)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceConsentViewModel$createInsurance$1(this, null), 3, null);
        }
    }

    public final void toggleDigitalSellingConsent() {
        LiveDataResult<UIModel> value;
        LiveDataResult.Success success;
        LiveDataResult.Success copy;
        MutableStateFlow<LiveDataResult<UIModel>> mutableStateFlow = this._uiModelFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (copy = success2.copy(UIModel.copy$default((UIModel) success2.getData(), !((UIModel) success2.getData()).getDigitalSellingConsent(), false, 2, null))) != null) {
                success = copy;
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void toggleDocumentationTransmissionConsent() {
        LiveDataResult<UIModel> value;
        LiveDataResult.Success success;
        LiveDataResult.Success copy;
        MutableStateFlow<LiveDataResult<UIModel>> mutableStateFlow = this._uiModelFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            LiveDataResult.Success success2 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
            if (success2 != null && (copy = success2.copy(UIModel.copy$default((UIModel) success2.getData(), false, !((UIModel) success2.getData()).getDocumentationTransmissionConsent(), 1, null))) != null) {
                success = copy;
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void reloadData() {
        if (this._uiModelFlow.getValue() instanceof LiveDataResult.Loading) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceConsentViewModel$reloadData$1(this, null), 3, null);
    }

    /* compiled from: LifeInsuranceConsentViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceConsentViewModel$UIModel;", "", ProductIntroRoute.DIGITAL_SELLING_CONSENT, "", ProductIntroRoute.DOCUMENTATION_TRANSMISSION_CONSENT, "<init>", "(ZZ)V", "getDigitalSellingConsent", "()Z", "getDocumentationTransmissionConsent", "allChecked", "getAllChecked", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UIModel {
        public static final int $stable = 0;
        private final boolean allChecked;
        private final boolean digitalSellingConsent;
        private final boolean documentationTransmissionConsent;

        public static /* synthetic */ UIModel copy$default(UIModel uIModel, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = uIModel.digitalSellingConsent;
            }
            if ((i & 2) != 0) {
                z2 = uIModel.documentationTransmissionConsent;
            }
            return uIModel.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getDigitalSellingConsent() {
            return this.digitalSellingConsent;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getDocumentationTransmissionConsent() {
            return this.documentationTransmissionConsent;
        }

        public final UIModel copy(boolean digitalSellingConsent, boolean documentationTransmissionConsent) {
            return new UIModel(digitalSellingConsent, documentationTransmissionConsent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIModel)) {
                return false;
            }
            UIModel uIModel = (UIModel) other;
            return this.digitalSellingConsent == uIModel.digitalSellingConsent && this.documentationTransmissionConsent == uIModel.documentationTransmissionConsent;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.digitalSellingConsent) * 31) + Boolean.hashCode(this.documentationTransmissionConsent);
        }

        public String toString() {
            return "UIModel(digitalSellingConsent=" + this.digitalSellingConsent + ", documentationTransmissionConsent=" + this.documentationTransmissionConsent + ")";
        }

        public UIModel(boolean z, boolean z2) {
            this.digitalSellingConsent = z;
            this.documentationTransmissionConsent = z2;
            this.allChecked = z && z2;
        }

        public final boolean getDigitalSellingConsent() {
            return this.digitalSellingConsent;
        }

        public final boolean getDocumentationTransmissionConsent() {
            return this.documentationTransmissionConsent;
        }

        public final boolean getAllChecked() {
            return this.allChecked;
        }
    }
}
