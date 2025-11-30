package com.moneyfarm.sections.mfa;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: MFAMethodsViewModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\rR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel;", "Lcom/moneyfarm/MfViewModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "caption", "getCaption", "mEntriesLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MethodData;", "entriesLiveData", "Landroidx/lifecycle/LiveData;", "getEntriesLiveData", "()Landroidx/lifecycle/LiveData;", "setupAuthenticators", "", "currentAuthenticator", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "mfaAuthenticators", "MFAMethod", "MethodData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MFAMethodsViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<LiveDataResult<List<MethodData>>> mEntriesLiveData = new MutableLiveData<>();

    /* compiled from: MFAMethodsViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00102\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u0014B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eR\u0015\u0010\u0002\u001a\u00020\u00038G¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0004\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "", "mLabelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;)V", "getMLabelKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "label", "", "methodName", "Companion", "OTP", "Push", "RecoveryCode", "SMS", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$OTP;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$Push;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$RecoveryCode;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$SMS;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class MFAMethod {
        private final IconInterface icon;
        private final String mLabelKey;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public /* synthetic */ MFAMethod(String str, IconInterface iconInterface, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, iconInterface);
        }

        private MFAMethod(String mLabelKey, IconInterface icon) {
            Intrinsics.checkNotNullParameter(mLabelKey, "mLabelKey");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.mLabelKey = mLabelKey;
            this.icon = icon;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: getMLabelKey-JxLJQgU, reason: not valid java name and from getter */
        public final String getMLabelKey() {
            return this.mLabelKey;
        }

        /* compiled from: MFAMethodsViewModel.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$Companion;", "", "<init>", "()V", "values", "", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final List<MFAMethod> values() {
                return CollectionsKt.listOf((Object[]) new MFAMethod[]{Push.INSTANCE, SMS.INSTANCE, OTP.INSTANCE, RecoveryCode.INSTANCE});
            }
        }

        public final String label(String methodName) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(this.mLabelKey, new MfSParam(MfSParam.Key.Value.INSTANCE, methodName));
        }

        /* compiled from: MFAMethodsViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$OTP;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class OTP extends MFAMethod {
            public static final OTP INSTANCE = new OTP();
            public static final int $stable = 8;

            private OTP() {
                super(MfSSmithersKey.INSTANCE.m14414getMfaMethodSelectionItemOtpJxLJQgU(), HugeIcons.INSTANCE.getIcon("dialpad-circle-02"), null);
            }
        }

        /* compiled from: MFAMethodsViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$Push;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Push extends MFAMethod {
            public static final Push INSTANCE = new Push();
            public static final int $stable = 8;

            private Push() {
                super(MfSSmithersKey.INSTANCE.m14415getMfaMethodSelectionItemPushJxLJQgU(), HugeIcons.INSTANCE.getIcon("smart-phone-01"), null);
            }
        }

        /* compiled from: MFAMethodsViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$RecoveryCode;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class RecoveryCode extends MFAMethod {
            public static final RecoveryCode INSTANCE = new RecoveryCode();
            public static final int $stable = 8;

            private RecoveryCode() {
                super(MfSSmithersKey.INSTANCE.m14416getMfaMethodSelectionItemRecoveryCodeJxLJQgU(), HugeIcons.INSTANCE.getIcon("refresh"), null);
            }
        }

        /* compiled from: MFAMethodsViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod$SMS;", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class SMS extends MFAMethod {
            public static final SMS INSTANCE = new SMS();
            public static final int $stable = 8;

            private SMS() {
                super(MfSSmithersKey.INSTANCE.m14417getMfaMethodSelectionItemSmsJxLJQgU(), HugeIcons.INSTANCE.getIcon("bubble-chat"), null);
            }
        }
    }

    /* compiled from: MFAMethodsViewModel.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MethodData;", "", "authenticator", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "method", "Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "<init>", "(Lcom/moneyfarm/data/network/model/Auth0Authenticator;Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;)V", "getAuthenticator", "()Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "getMethod", "()Lcom/moneyfarm/sections/mfa/MFAMethodsViewModel$MFAMethod;", "label", "", "getLabel", "()Ljava/lang/String;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "onClick", "", "parent", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MethodData {
        public static final int $stable = 8;
        private final Auth0Authenticator authenticator;
        private final MFAMethod method;

        public static /* synthetic */ MethodData copy$default(MethodData methodData, Auth0Authenticator auth0Authenticator, MFAMethod mFAMethod, int i, Object obj) {
            if ((i & 1) != 0) {
                auth0Authenticator = methodData.authenticator;
            }
            if ((i & 2) != 0) {
                mFAMethod = methodData.method;
            }
            return methodData.copy(auth0Authenticator, mFAMethod);
        }

        /* renamed from: component1, reason: from getter */
        public final Auth0Authenticator getAuthenticator() {
            return this.authenticator;
        }

        /* renamed from: component2, reason: from getter */
        public final MFAMethod getMethod() {
            return this.method;
        }

        public final MethodData copy(Auth0Authenticator authenticator, MFAMethod method) {
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            Intrinsics.checkNotNullParameter(method, "method");
            return new MethodData(authenticator, method);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodData)) {
                return false;
            }
            MethodData methodData = (MethodData) other;
            return Intrinsics.areEqual(this.authenticator, methodData.authenticator) && Intrinsics.areEqual(this.method, methodData.method);
        }

        public int hashCode() {
            return (this.authenticator.hashCode() * 31) + this.method.hashCode();
        }

        public String toString() {
            return "MethodData(authenticator=" + this.authenticator + ", method=" + this.method + ")";
        }

        public MethodData(Auth0Authenticator authenticator, MFAMethod method) {
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            Intrinsics.checkNotNullParameter(method, "method");
            this.authenticator = authenticator;
            this.method = method;
        }

        public final Auth0Authenticator getAuthenticator() {
            return this.authenticator;
        }

        public final MFAMethod getMethod() {
            return this.method;
        }

        public final String getLabel() {
            return this.method.label(this.authenticator.getName());
        }

        public final IconInterface getIcon() {
            return this.method.getIcon();
        }

        public final void onClick(AbsMFAFragment parent) {
            AbsMFAFragment.Page page;
            Intrinsics.checkNotNullParameter(parent, "parent");
            parent.getMVM().setCurrentAuthenticator(this.authenticator);
            MFAMethod mFAMethod = this.method;
            if (Intrinsics.areEqual(mFAMethod, MFAMethod.OTP.INSTANCE)) {
                page = AbsMFAFragment.Page.LoginWithOTP;
            } else if (Intrinsics.areEqual(mFAMethod, MFAMethod.Push.INSTANCE)) {
                page = AbsMFAFragment.Page.LoginWithPushNotification;
            } else if (Intrinsics.areEqual(mFAMethod, MFAMethod.RecoveryCode.INSTANCE)) {
                page = AbsMFAFragment.Page.LoginWithRecoveryCode;
            } else {
                if (!Intrinsics.areEqual(mFAMethod, MFAMethod.SMS.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                page = AbsMFAFragment.Page.LoginWithSMS;
            }
            AbsMFAFragment.replaceCurrentPage$default(parent, page, false, 2, null);
        }
    }

    public final String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14418getMfaMethodSelectionTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getCaption() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14413getMfaMethodSelectionCaptionJxLJQgU(), new MfSParam[0]);
    }

    public final LiveData<LiveDataResult<List<MethodData>>> getEntriesLiveData() {
        return this.mEntriesLiveData;
    }

    public final void setupAuthenticators(Auth0Authenticator currentAuthenticator, List<Auth0Authenticator> mfaAuthenticators) {
        Intrinsics.checkNotNullParameter(mfaAuthenticators, "mfaAuthenticators");
        this.mEntriesLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MFAMethodsViewModel$setupAuthenticators$1(this, mfaAuthenticators, currentAuthenticator, null), 3, null);
    }
}
