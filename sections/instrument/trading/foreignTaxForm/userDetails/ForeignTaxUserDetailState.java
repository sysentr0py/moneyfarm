package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ForeignTaxFormUserViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "", "Loading", "UserDetail", "Error", "AlreadySubmitted", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$AlreadySubmitted;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$Error;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$Loading;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$UserDetail;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ForeignTaxUserDetailState {

    /* compiled from: ForeignTaxFormUserViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$Loading;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading implements ForeignTaxUserDetailState {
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
            return -1781502565;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
        }
    }

    /* compiled from: ForeignTaxFormUserViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$UserDetail;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "name", "", "citizenshipKey", "taxResidenceKey", "ninLabelKey", "ninValueKey", "formIsAccepted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getCitizenshipKey", "getTaxResidenceKey", "getNinLabelKey", "getNinValueKey", "getFormIsAccepted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UserDetail implements ForeignTaxUserDetailState {
        public static final int $stable = 0;
        private final String citizenshipKey;
        private final boolean formIsAccepted;
        private final String name;
        private final String ninLabelKey;
        private final String ninValueKey;
        private final String taxResidenceKey;

        public static /* synthetic */ UserDetail copy$default(UserDetail userDetail, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userDetail.name;
            }
            if ((i & 2) != 0) {
                str2 = userDetail.citizenshipKey;
            }
            if ((i & 4) != 0) {
                str3 = userDetail.taxResidenceKey;
            }
            if ((i & 8) != 0) {
                str4 = userDetail.ninLabelKey;
            }
            if ((i & 16) != 0) {
                str5 = userDetail.ninValueKey;
            }
            if ((i & 32) != 0) {
                z = userDetail.formIsAccepted;
            }
            String str6 = str5;
            boolean z2 = z;
            return userDetail.copy(str, str2, str3, str4, str6, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCitizenshipKey() {
            return this.citizenshipKey;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTaxResidenceKey() {
            return this.taxResidenceKey;
        }

        /* renamed from: component4, reason: from getter */
        public final String getNinLabelKey() {
            return this.ninLabelKey;
        }

        /* renamed from: component5, reason: from getter */
        public final String getNinValueKey() {
            return this.ninValueKey;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getFormIsAccepted() {
            return this.formIsAccepted;
        }

        public final UserDetail copy(String name, String citizenshipKey, String taxResidenceKey, String ninLabelKey, String ninValueKey, boolean formIsAccepted) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(citizenshipKey, "citizenshipKey");
            Intrinsics.checkNotNullParameter(taxResidenceKey, "taxResidenceKey");
            Intrinsics.checkNotNullParameter(ninLabelKey, "ninLabelKey");
            Intrinsics.checkNotNullParameter(ninValueKey, "ninValueKey");
            return new UserDetail(name, citizenshipKey, taxResidenceKey, ninLabelKey, ninValueKey, formIsAccepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserDetail)) {
                return false;
            }
            UserDetail userDetail = (UserDetail) other;
            return Intrinsics.areEqual(this.name, userDetail.name) && Intrinsics.areEqual(this.citizenshipKey, userDetail.citizenshipKey) && Intrinsics.areEqual(this.taxResidenceKey, userDetail.taxResidenceKey) && Intrinsics.areEqual(this.ninLabelKey, userDetail.ninLabelKey) && Intrinsics.areEqual(this.ninValueKey, userDetail.ninValueKey) && this.formIsAccepted == userDetail.formIsAccepted;
        }

        public int hashCode() {
            return (((((((((this.name.hashCode() * 31) + this.citizenshipKey.hashCode()) * 31) + this.taxResidenceKey.hashCode()) * 31) + this.ninLabelKey.hashCode()) * 31) + this.ninValueKey.hashCode()) * 31) + Boolean.hashCode(this.formIsAccepted);
        }

        public String toString() {
            return "UserDetail(name=" + this.name + ", citizenshipKey=" + this.citizenshipKey + ", taxResidenceKey=" + this.taxResidenceKey + ", ninLabelKey=" + this.ninLabelKey + ", ninValueKey=" + this.ninValueKey + ", formIsAccepted=" + this.formIsAccepted + ")";
        }

        public UserDetail(String name, String citizenshipKey, String taxResidenceKey, String ninLabelKey, String ninValueKey, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(citizenshipKey, "citizenshipKey");
            Intrinsics.checkNotNullParameter(taxResidenceKey, "taxResidenceKey");
            Intrinsics.checkNotNullParameter(ninLabelKey, "ninLabelKey");
            Intrinsics.checkNotNullParameter(ninValueKey, "ninValueKey");
            this.name = name;
            this.citizenshipKey = citizenshipKey;
            this.taxResidenceKey = taxResidenceKey;
            this.ninLabelKey = ninLabelKey;
            this.ninValueKey = ninValueKey;
            this.formIsAccepted = z;
        }

        public final String getCitizenshipKey() {
            return this.citizenshipKey;
        }

        public final boolean getFormIsAccepted() {
            return this.formIsAccepted;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNinLabelKey() {
            return this.ninLabelKey;
        }

        public final String getNinValueKey() {
            return this.ninValueKey;
        }

        public final String getTaxResidenceKey() {
            return this.taxResidenceKey;
        }
    }

    /* compiled from: ForeignTaxFormUserViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$Error;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements ForeignTaxUserDetailState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1670780377;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
        }
    }

    /* compiled from: ForeignTaxFormUserViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState$AlreadySubmitted;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AlreadySubmitted implements ForeignTaxUserDetailState {
        public static final int $stable = 0;
        public static final AlreadySubmitted INSTANCE = new AlreadySubmitted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlreadySubmitted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -64968188;
        }

        public String toString() {
            return "AlreadySubmitted";
        }

        private AlreadySubmitted() {
        }
    }
}
