package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.OTPInputGroup;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LifeInsuranceSignBrokerageMandateViewModel.kt */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0018\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010\u001f\u001a\u00020\u001bJ\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "_otpGroupState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel$OTPGroupState;", "otpGroupState", "Lkotlinx/coroutines/flow/StateFlow;", "getOtpGroupState", "()Lkotlinx/coroutines/flow/StateFlow;", "userPhoneNumber", "", "getUserPhoneNumber", "()Ljava/lang/String;", "otpRequestTimer", "com/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1;", "setPassword", "", "password", "setOtp", "otp", "requestOtp", "signMandate", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "OTPGroupState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceSignBrokerageMandateViewModel extends AbsLifeInsuranceStepViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<OTPGroupState> _otpGroupState;
    private final Datamanager datamanager;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1 otpRequestTimer;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public LifeInsuranceSignBrokerageMandateViewModel(Datamanager datamanager, LifeInsuranceRepository lifeInsuranceRepository, UserDataSource userDataSource, Trackers trackers) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.datamanager = datamanager;
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        this._otpGroupState = StateFlowKt.MutableStateFlow(new OTPGroupState("", "", false, null, false, 8, null));
        this.otpRequestTimer = new LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1(this);
    }

    public final StateFlow<OTPGroupState> getOtpGroupState() {
        return FlowKt.asStateFlow(this._otpGroupState);
    }

    public final String getUserPhoneNumber() {
        UserEntity.Contacts contacts;
        UserEntity cachedUser = this.userDataSource.cachedUser();
        if (cachedUser == null || (contacts = cachedUser.getContacts()) == null) {
            return null;
        }
        return contacts.getPhoneNumber();
    }

    public final void setPassword(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        MutableStateFlow<OTPGroupState> mutableStateFlow = this._otpGroupState;
        while (true) {
            OTPGroupState value = mutableStateFlow.getValue();
            String str = password;
            if (mutableStateFlow.compareAndSet(value, OTPGroupState.copy$default(value, str, null, (this.otpRequestTimer.isRunning() || StringsKt.isBlank(password)) ? false : true, null, false, 26, null))) {
                return;
            } else {
                password = str;
            }
        }
    }

    public final void setOtp(String otp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        MutableStateFlow<OTPGroupState> mutableStateFlow = this._otpGroupState;
        while (true) {
            OTPGroupState value = mutableStateFlow.getValue();
            String str = otp;
            if (mutableStateFlow.compareAndSet(value, OTPGroupState.copy$default(value, null, str, false, null, false, 13, null))) {
                return;
            } else {
                otp = str;
            }
        }
    }

    public final void requestOtp() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceSignBrokerageMandateViewModel$requestOtp$1(this, null), 3, null);
    }

    public final void signMandate(String lifeInsuranceId) {
        Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceSignBrokerageMandateViewModel$signMandate$1(this, null), 3, null);
    }

    /* compiled from: LifeInsuranceSignBrokerageMandateViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel$OTPGroupState;", "", "password", "", "otp", "canRequestOtp", "", "sendOtpState", "Lcom/moneyfarm/ui/OTPInputGroup$SendOtpState;", "otpIncorrect", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/ui/OTPInputGroup$SendOtpState;Z)V", "getPassword", "()Ljava/lang/String;", "getOtp", "getCanRequestOtp", "()Z", "getSendOtpState", "()Lcom/moneyfarm/ui/OTPInputGroup$SendOtpState;", "getOtpIncorrect", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OTPGroupState {
        public static final int $stable = 0;
        private final boolean canRequestOtp;
        private final String otp;
        private final boolean otpIncorrect;
        private final String password;
        private final OTPInputGroup.SendOtpState sendOtpState;

        public static /* synthetic */ OTPGroupState copy$default(OTPGroupState oTPGroupState, String str, String str2, boolean z, OTPInputGroup.SendOtpState sendOtpState, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = oTPGroupState.password;
            }
            if ((i & 2) != 0) {
                str2 = oTPGroupState.otp;
            }
            if ((i & 4) != 0) {
                z = oTPGroupState.canRequestOtp;
            }
            if ((i & 8) != 0) {
                sendOtpState = oTPGroupState.sendOtpState;
            }
            if ((i & 16) != 0) {
                z2 = oTPGroupState.otpIncorrect;
            }
            boolean z3 = z2;
            boolean z4 = z;
            return oTPGroupState.copy(str, str2, z4, sendOtpState, z3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOtp() {
            return this.otp;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getCanRequestOtp() {
            return this.canRequestOtp;
        }

        /* renamed from: component4, reason: from getter */
        public final OTPInputGroup.SendOtpState getSendOtpState() {
            return this.sendOtpState;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getOtpIncorrect() {
            return this.otpIncorrect;
        }

        public final OTPGroupState copy(String password, String otp, boolean canRequestOtp, OTPInputGroup.SendOtpState sendOtpState, boolean otpIncorrect) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(otp, "otp");
            return new OTPGroupState(password, otp, canRequestOtp, sendOtpState, otpIncorrect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OTPGroupState)) {
                return false;
            }
            OTPGroupState oTPGroupState = (OTPGroupState) other;
            return Intrinsics.areEqual(this.password, oTPGroupState.password) && Intrinsics.areEqual(this.otp, oTPGroupState.otp) && this.canRequestOtp == oTPGroupState.canRequestOtp && this.sendOtpState == oTPGroupState.sendOtpState && this.otpIncorrect == oTPGroupState.otpIncorrect;
        }

        public int hashCode() {
            int hashCode = ((((this.password.hashCode() * 31) + this.otp.hashCode()) * 31) + Boolean.hashCode(this.canRequestOtp)) * 31;
            OTPInputGroup.SendOtpState sendOtpState = this.sendOtpState;
            return ((hashCode + (sendOtpState == null ? 0 : sendOtpState.hashCode())) * 31) + Boolean.hashCode(this.otpIncorrect);
        }

        public String toString() {
            return "OTPGroupState(password=" + this.password + ", otp=" + this.otp + ", canRequestOtp=" + this.canRequestOtp + ", sendOtpState=" + this.sendOtpState + ", otpIncorrect=" + this.otpIncorrect + ")";
        }

        public OTPGroupState(String password, String otp, boolean z, OTPInputGroup.SendOtpState sendOtpState, boolean z2) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(otp, "otp");
            this.password = password;
            this.otp = otp;
            this.canRequestOtp = z;
            this.sendOtpState = sendOtpState;
            this.otpIncorrect = z2;
        }

        public /* synthetic */ OTPGroupState(String str, String str2, boolean z, OTPInputGroup.SendOtpState sendOtpState, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, (i & 8) != 0 ? null : sendOtpState, z2);
        }

        public final boolean getCanRequestOtp() {
            return this.canRequestOtp;
        }

        public final String getOtp() {
            return this.otp;
        }

        public final boolean getOtpIncorrect() {
            return this.otpIncorrect;
        }

        public final String getPassword() {
            return this.password;
        }

        public final OTPInputGroup.SendOtpState getSendOtpState() {
            return this.sendOtpState;
        }
    }
}
