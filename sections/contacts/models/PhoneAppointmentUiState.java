package com.moneyfarm.sections.contacts.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.composables.AlertStyle;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhoneAppointmentUiState.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0004+,-.BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J[\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006/"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState;", "", "appointmentType", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentTypeData;", "callType", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$CallTypeData;", "avatarImageUrls", "", "", "phoneNumberLabel", "cta", "Lcom/moneyfarm/sections/contacts/models/CtaData;", "loading", "", "error", "<init>", "(Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentTypeData;Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$CallTypeData;Ljava/util/List;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/models/CtaData;ZZ)V", "getAppointmentType", "()Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentTypeData;", "getCallType", "()Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$CallTypeData;", "getAvatarImageUrls", "()Ljava/util/List;", "getPhoneNumberLabel", "()Ljava/lang/String;", "getCta", "()Lcom/moneyfarm/sections/contacts/models/CtaData;", "getLoading", "()Z", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "AppointmentType", "AlertData", "AppointmentTypeData", "CallTypeData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PhoneAppointmentUiState {
    public static final int $stable = 8;
    private final AppointmentTypeData appointmentType;
    private final List<String> avatarImageUrls;
    private final CallTypeData callType;
    private final CtaData cta;
    private final boolean error;
    private final boolean loading;
    private final String phoneNumberLabel;

    public static /* synthetic */ PhoneAppointmentUiState copy$default(PhoneAppointmentUiState phoneAppointmentUiState, AppointmentTypeData appointmentTypeData, CallTypeData callTypeData, List list, String str, CtaData ctaData, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            appointmentTypeData = phoneAppointmentUiState.appointmentType;
        }
        if ((i & 2) != 0) {
            callTypeData = phoneAppointmentUiState.callType;
        }
        if ((i & 4) != 0) {
            list = phoneAppointmentUiState.avatarImageUrls;
        }
        if ((i & 8) != 0) {
            str = phoneAppointmentUiState.phoneNumberLabel;
        }
        if ((i & 16) != 0) {
            ctaData = phoneAppointmentUiState.cta;
        }
        if ((i & 32) != 0) {
            z = phoneAppointmentUiState.loading;
        }
        if ((i & 64) != 0) {
            z2 = phoneAppointmentUiState.error;
        }
        boolean z3 = z;
        boolean z4 = z2;
        CtaData ctaData2 = ctaData;
        List list2 = list;
        return phoneAppointmentUiState.copy(appointmentTypeData, callTypeData, list2, str, ctaData2, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final AppointmentTypeData getAppointmentType() {
        return this.appointmentType;
    }

    /* renamed from: component2, reason: from getter */
    public final CallTypeData getCallType() {
        return this.callType;
    }

    public final List<String> component3() {
        return this.avatarImageUrls;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPhoneNumberLabel() {
        return this.phoneNumberLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final CtaData getCta() {
        return this.cta;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getError() {
        return this.error;
    }

    public final PhoneAppointmentUiState copy(AppointmentTypeData appointmentType, CallTypeData callType, List<String> avatarImageUrls, String phoneNumberLabel, CtaData cta, boolean loading, boolean error) {
        Intrinsics.checkNotNullParameter(avatarImageUrls, "avatarImageUrls");
        Intrinsics.checkNotNullParameter(phoneNumberLabel, "phoneNumberLabel");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new PhoneAppointmentUiState(appointmentType, callType, avatarImageUrls, phoneNumberLabel, cta, loading, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneAppointmentUiState)) {
            return false;
        }
        PhoneAppointmentUiState phoneAppointmentUiState = (PhoneAppointmentUiState) other;
        return Intrinsics.areEqual(this.appointmentType, phoneAppointmentUiState.appointmentType) && Intrinsics.areEqual(this.callType, phoneAppointmentUiState.callType) && Intrinsics.areEqual(this.avatarImageUrls, phoneAppointmentUiState.avatarImageUrls) && Intrinsics.areEqual(this.phoneNumberLabel, phoneAppointmentUiState.phoneNumberLabel) && Intrinsics.areEqual(this.cta, phoneAppointmentUiState.cta) && this.loading == phoneAppointmentUiState.loading && this.error == phoneAppointmentUiState.error;
    }

    public int hashCode() {
        AppointmentTypeData appointmentTypeData = this.appointmentType;
        int hashCode = (appointmentTypeData == null ? 0 : appointmentTypeData.hashCode()) * 31;
        CallTypeData callTypeData = this.callType;
        return ((((((((((hashCode + (callTypeData != null ? callTypeData.hashCode() : 0)) * 31) + this.avatarImageUrls.hashCode()) * 31) + this.phoneNumberLabel.hashCode()) * 31) + this.cta.hashCode()) * 31) + Boolean.hashCode(this.loading)) * 31) + Boolean.hashCode(this.error);
    }

    public String toString() {
        return "PhoneAppointmentUiState(appointmentType=" + this.appointmentType + ", callType=" + this.callType + ", avatarImageUrls=" + this.avatarImageUrls + ", phoneNumberLabel=" + this.phoneNumberLabel + ", cta=" + this.cta + ", loading=" + this.loading + ", error=" + this.error + ")";
    }

    public PhoneAppointmentUiState(AppointmentTypeData appointmentTypeData, CallTypeData callTypeData, List<String> avatarImageUrls, String phoneNumberLabel, CtaData cta, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(avatarImageUrls, "avatarImageUrls");
        Intrinsics.checkNotNullParameter(phoneNumberLabel, "phoneNumberLabel");
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.appointmentType = appointmentTypeData;
        this.callType = callTypeData;
        this.avatarImageUrls = avatarImageUrls;
        this.phoneNumberLabel = phoneNumberLabel;
        this.cta = cta;
        this.loading = z;
        this.error = z2;
    }

    public final AppointmentTypeData getAppointmentType() {
        return this.appointmentType;
    }

    public final CallTypeData getCallType() {
        return this.callType;
    }

    public final List<String> getAvatarImageUrls() {
        return this.avatarImageUrls;
    }

    public final String getPhoneNumberLabel() {
        return this.phoneNumberLabel;
    }

    public final CtaData getCta() {
        return this.cta;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getError() {
        return this.error;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PhoneAppointmentUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentType;", "", "<init>", "(Ljava/lang/String;I)V", "ImmediateCallback", "BookAppointment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AppointmentType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppointmentType[] $VALUES;
        public static final AppointmentType ImmediateCallback = new AppointmentType("ImmediateCallback", 0);
        public static final AppointmentType BookAppointment = new AppointmentType("BookAppointment", 1);

        private static final /* synthetic */ AppointmentType[] $values() {
            return new AppointmentType[]{ImmediateCallback, BookAppointment};
        }

        public static EnumEntries<AppointmentType> getEntries() {
            return $ENTRIES;
        }

        public static AppointmentType valueOf(String str) {
            return (AppointmentType) Enum.valueOf(AppointmentType.class, str);
        }

        public static AppointmentType[] values() {
            return (AppointmentType[]) $VALUES.clone();
        }

        static {
            AppointmentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AppointmentType(String str, int i) {
        }
    }

    /* compiled from: PhoneAppointmentUiState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AlertData;", "", "title", "", "message", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AlertData {
        public static final int $stable = 8;
        private final String message;
        private final AlertStyle style;
        private final String title;

        public static /* synthetic */ AlertData copy$default(AlertData alertData, String str, String str2, AlertStyle alertStyle, int i, Object obj) {
            if ((i & 1) != 0) {
                str = alertData.title;
            }
            if ((i & 2) != 0) {
                str2 = alertData.message;
            }
            if ((i & 4) != 0) {
                alertStyle = alertData.style;
            }
            return alertData.copy(str, str2, alertStyle);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3, reason: from getter */
        public final AlertStyle getStyle() {
            return this.style;
        }

        public final AlertData copy(String title, String message, AlertStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            return new AlertData(title, message, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlertData)) {
                return false;
            }
            AlertData alertData = (AlertData) other;
            return Intrinsics.areEqual(this.title, alertData.title) && Intrinsics.areEqual(this.message, alertData.message) && Intrinsics.areEqual(this.style, alertData.style);
        }

        public int hashCode() {
            String str = this.title;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.style.hashCode();
        }

        public String toString() {
            return "AlertData(title=" + this.title + ", message=" + this.message + ", style=" + this.style + ")";
        }

        public AlertData(String str, String str2, AlertStyle style) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.title = str;
            this.message = str2;
            this.style = style;
        }

        public /* synthetic */ AlertData(String str, String str2, AlertStyle alertStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, alertStyle);
        }

        public final String getMessage() {
            return this.message;
        }

        public final AlertStyle getStyle() {
            return this.style;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: PhoneAppointmentUiState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentTypeData;", "", "immediateCallbackLabel", "", "bookAppointmentLabel", "immediateCallbackDisclaimer", "selectedType", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentType;)V", "getImmediateCallbackLabel", "()Ljava/lang/String;", "getBookAppointmentLabel", "getImmediateCallbackDisclaimer", "getSelectedType", "()Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentType;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AppointmentTypeData {
        public static final int $stable = 0;
        private final String bookAppointmentLabel;
        private final String immediateCallbackDisclaimer;
        private final String immediateCallbackLabel;
        private final AppointmentType selectedType;

        public static /* synthetic */ AppointmentTypeData copy$default(AppointmentTypeData appointmentTypeData, String str, String str2, String str3, AppointmentType appointmentType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appointmentTypeData.immediateCallbackLabel;
            }
            if ((i & 2) != 0) {
                str2 = appointmentTypeData.bookAppointmentLabel;
            }
            if ((i & 4) != 0) {
                str3 = appointmentTypeData.immediateCallbackDisclaimer;
            }
            if ((i & 8) != 0) {
                appointmentType = appointmentTypeData.selectedType;
            }
            return appointmentTypeData.copy(str, str2, str3, appointmentType);
        }

        /* renamed from: component1, reason: from getter */
        public final String getImmediateCallbackLabel() {
            return this.immediateCallbackLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final String getBookAppointmentLabel() {
            return this.bookAppointmentLabel;
        }

        /* renamed from: component3, reason: from getter */
        public final String getImmediateCallbackDisclaimer() {
            return this.immediateCallbackDisclaimer;
        }

        /* renamed from: component4, reason: from getter */
        public final AppointmentType getSelectedType() {
            return this.selectedType;
        }

        public final AppointmentTypeData copy(String immediateCallbackLabel, String bookAppointmentLabel, String immediateCallbackDisclaimer, AppointmentType selectedType) {
            Intrinsics.checkNotNullParameter(immediateCallbackLabel, "immediateCallbackLabel");
            Intrinsics.checkNotNullParameter(bookAppointmentLabel, "bookAppointmentLabel");
            Intrinsics.checkNotNullParameter(immediateCallbackDisclaimer, "immediateCallbackDisclaimer");
            Intrinsics.checkNotNullParameter(selectedType, "selectedType");
            return new AppointmentTypeData(immediateCallbackLabel, bookAppointmentLabel, immediateCallbackDisclaimer, selectedType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppointmentTypeData)) {
                return false;
            }
            AppointmentTypeData appointmentTypeData = (AppointmentTypeData) other;
            return Intrinsics.areEqual(this.immediateCallbackLabel, appointmentTypeData.immediateCallbackLabel) && Intrinsics.areEqual(this.bookAppointmentLabel, appointmentTypeData.bookAppointmentLabel) && Intrinsics.areEqual(this.immediateCallbackDisclaimer, appointmentTypeData.immediateCallbackDisclaimer) && this.selectedType == appointmentTypeData.selectedType;
        }

        public int hashCode() {
            return (((((this.immediateCallbackLabel.hashCode() * 31) + this.bookAppointmentLabel.hashCode()) * 31) + this.immediateCallbackDisclaimer.hashCode()) * 31) + this.selectedType.hashCode();
        }

        public String toString() {
            return "AppointmentTypeData(immediateCallbackLabel=" + this.immediateCallbackLabel + ", bookAppointmentLabel=" + this.bookAppointmentLabel + ", immediateCallbackDisclaimer=" + this.immediateCallbackDisclaimer + ", selectedType=" + this.selectedType + ")";
        }

        public AppointmentTypeData(String immediateCallbackLabel, String bookAppointmentLabel, String immediateCallbackDisclaimer, AppointmentType selectedType) {
            Intrinsics.checkNotNullParameter(immediateCallbackLabel, "immediateCallbackLabel");
            Intrinsics.checkNotNullParameter(bookAppointmentLabel, "bookAppointmentLabel");
            Intrinsics.checkNotNullParameter(immediateCallbackDisclaimer, "immediateCallbackDisclaimer");
            Intrinsics.checkNotNullParameter(selectedType, "selectedType");
            this.immediateCallbackLabel = immediateCallbackLabel;
            this.bookAppointmentLabel = bookAppointmentLabel;
            this.immediateCallbackDisclaimer = immediateCallbackDisclaimer;
            this.selectedType = selectedType;
        }

        public final String getBookAppointmentLabel() {
            return this.bookAppointmentLabel;
        }

        public final String getImmediateCallbackDisclaimer() {
            return this.immediateCallbackDisclaimer;
        }

        public final String getImmediateCallbackLabel() {
            return this.immediateCallbackLabel;
        }

        public final AppointmentType getSelectedType() {
            return this.selectedType;
        }
    }

    /* compiled from: PhoneAppointmentUiState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$CallTypeData;", "", "headingLabel", "", "phoneIcon", "Lcom/mikepenz/iconics/typeface/IIcon;", "phoneLabel", "videoIcon", "videoLabel", "selectedType", "Lcom/moneyfarm/sections/contacts/models/CallType;", "alertData", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AlertData;", "<init>", "(Ljava/lang/String;Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/models/CallType;Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AlertData;)V", "getHeadingLabel", "()Ljava/lang/String;", "getPhoneIcon", "()Lcom/mikepenz/iconics/typeface/IIcon;", "getPhoneLabel", "getVideoIcon", "getVideoLabel", "getSelectedType", "()Lcom/moneyfarm/sections/contacts/models/CallType;", "getAlertData", "()Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AlertData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CallTypeData {
        public static final int $stable = 8;
        private final AlertData alertData;
        private final String headingLabel;
        private final IIcon phoneIcon;
        private final String phoneLabel;
        private final CallType selectedType;
        private final IIcon videoIcon;
        private final String videoLabel;

        public static /* synthetic */ CallTypeData copy$default(CallTypeData callTypeData, String str, IIcon iIcon, String str2, IIcon iIcon2, String str3, CallType callType, AlertData alertData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = callTypeData.headingLabel;
            }
            if ((i & 2) != 0) {
                iIcon = callTypeData.phoneIcon;
            }
            if ((i & 4) != 0) {
                str2 = callTypeData.phoneLabel;
            }
            if ((i & 8) != 0) {
                iIcon2 = callTypeData.videoIcon;
            }
            if ((i & 16) != 0) {
                str3 = callTypeData.videoLabel;
            }
            if ((i & 32) != 0) {
                callType = callTypeData.selectedType;
            }
            if ((i & 64) != 0) {
                alertData = callTypeData.alertData;
            }
            CallType callType2 = callType;
            AlertData alertData2 = alertData;
            String str4 = str3;
            String str5 = str2;
            return callTypeData.copy(str, iIcon, str5, iIcon2, str4, callType2, alertData2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeadingLabel() {
            return this.headingLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final IIcon getPhoneIcon() {
            return this.phoneIcon;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPhoneLabel() {
            return this.phoneLabel;
        }

        /* renamed from: component4, reason: from getter */
        public final IIcon getVideoIcon() {
            return this.videoIcon;
        }

        /* renamed from: component5, reason: from getter */
        public final String getVideoLabel() {
            return this.videoLabel;
        }

        /* renamed from: component6, reason: from getter */
        public final CallType getSelectedType() {
            return this.selectedType;
        }

        /* renamed from: component7, reason: from getter */
        public final AlertData getAlertData() {
            return this.alertData;
        }

        public final CallTypeData copy(String headingLabel, IIcon phoneIcon, String phoneLabel, IIcon videoIcon, String videoLabel, CallType selectedType, AlertData alertData) {
            Intrinsics.checkNotNullParameter(headingLabel, "headingLabel");
            Intrinsics.checkNotNullParameter(phoneIcon, "phoneIcon");
            Intrinsics.checkNotNullParameter(phoneLabel, "phoneLabel");
            Intrinsics.checkNotNullParameter(videoIcon, "videoIcon");
            Intrinsics.checkNotNullParameter(videoLabel, "videoLabel");
            Intrinsics.checkNotNullParameter(selectedType, "selectedType");
            return new CallTypeData(headingLabel, phoneIcon, phoneLabel, videoIcon, videoLabel, selectedType, alertData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallTypeData)) {
                return false;
            }
            CallTypeData callTypeData = (CallTypeData) other;
            return Intrinsics.areEqual(this.headingLabel, callTypeData.headingLabel) && Intrinsics.areEqual(this.phoneIcon, callTypeData.phoneIcon) && Intrinsics.areEqual(this.phoneLabel, callTypeData.phoneLabel) && Intrinsics.areEqual(this.videoIcon, callTypeData.videoIcon) && Intrinsics.areEqual(this.videoLabel, callTypeData.videoLabel) && this.selectedType == callTypeData.selectedType && Intrinsics.areEqual(this.alertData, callTypeData.alertData);
        }

        public int hashCode() {
            int hashCode = ((((((((((this.headingLabel.hashCode() * 31) + this.phoneIcon.hashCode()) * 31) + this.phoneLabel.hashCode()) * 31) + this.videoIcon.hashCode()) * 31) + this.videoLabel.hashCode()) * 31) + this.selectedType.hashCode()) * 31;
            AlertData alertData = this.alertData;
            return hashCode + (alertData == null ? 0 : alertData.hashCode());
        }

        public String toString() {
            return "CallTypeData(headingLabel=" + this.headingLabel + ", phoneIcon=" + this.phoneIcon + ", phoneLabel=" + this.phoneLabel + ", videoIcon=" + this.videoIcon + ", videoLabel=" + this.videoLabel + ", selectedType=" + this.selectedType + ", alertData=" + this.alertData + ")";
        }

        public CallTypeData(String headingLabel, IIcon phoneIcon, String phoneLabel, IIcon videoIcon, String videoLabel, CallType selectedType, AlertData alertData) {
            Intrinsics.checkNotNullParameter(headingLabel, "headingLabel");
            Intrinsics.checkNotNullParameter(phoneIcon, "phoneIcon");
            Intrinsics.checkNotNullParameter(phoneLabel, "phoneLabel");
            Intrinsics.checkNotNullParameter(videoIcon, "videoIcon");
            Intrinsics.checkNotNullParameter(videoLabel, "videoLabel");
            Intrinsics.checkNotNullParameter(selectedType, "selectedType");
            this.headingLabel = headingLabel;
            this.phoneIcon = phoneIcon;
            this.phoneLabel = phoneLabel;
            this.videoIcon = videoIcon;
            this.videoLabel = videoLabel;
            this.selectedType = selectedType;
            this.alertData = alertData;
        }

        public /* synthetic */ CallTypeData(String str, IIcon iIcon, String str2, IIcon iIcon2, String str3, CallType callType, AlertData alertData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, iIcon, str2, iIcon2, str3, callType, (i & 64) != 0 ? null : alertData);
        }

        public final String getHeadingLabel() {
            return this.headingLabel;
        }

        public final IIcon getPhoneIcon() {
            return this.phoneIcon;
        }

        public final String getPhoneLabel() {
            return this.phoneLabel;
        }

        public final IIcon getVideoIcon() {
            return this.videoIcon;
        }

        public final String getVideoLabel() {
            return this.videoLabel;
        }

        public final CallType getSelectedType() {
            return this.selectedType;
        }

        public final AlertData getAlertData() {
            return this.alertData;
        }
    }
}
