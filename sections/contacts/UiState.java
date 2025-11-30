package com.moneyfarm.sections.contacts;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContactUsContent.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u000234Be\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010,\u001a\u00020\u0012HÆ\u0003Jy\u0010-\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState;", "", "avatarImageUrls", "", "", "title", "subTitle", "alert", "Lcom/moneyfarm/sections/contacts/UiState$Alert;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "state", "Lcom/moneyfarm/sections/contacts/UiState$State;", "isBottomSheet", "", "consultant", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "consultantPackageLevel", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/UiState$Alert;Ljava/util/List;Lcom/moneyfarm/sections/contacts/UiState$State;ZLcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;Lcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;)V", "getAvatarImageUrls", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getAlert", "()Lcom/moneyfarm/sections/contacts/UiState$Alert;", "getEntries", "getState", "()Lcom/moneyfarm/sections/contacts/UiState$State;", "()Z", "getConsultant", "()Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "getConsultantPackageLevel", "()Lcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "State", "Alert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class UiState {
    public static final int $stable = 8;
    private final Alert alert;
    private final List<String> avatarImageUrls;
    private final ContactUsViewModel.Consultant consultant;
    private final ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel;
    private final List<ContactUsViewModel.Entry> entries;
    private final boolean isBottomSheet;
    private final State state;
    private final String subTitle;
    private final String title;

    public static /* synthetic */ UiState copy$default(UiState uiState, List list, String str, String str2, Alert alert, List list2, State state, boolean z, ContactUsViewModel.Consultant consultant, ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = uiState.avatarImageUrls;
        }
        if ((i & 2) != 0) {
            str = uiState.title;
        }
        if ((i & 4) != 0) {
            str2 = uiState.subTitle;
        }
        if ((i & 8) != 0) {
            alert = uiState.alert;
        }
        if ((i & 16) != 0) {
            list2 = uiState.entries;
        }
        if ((i & 32) != 0) {
            state = uiState.state;
        }
        if ((i & 64) != 0) {
            z = uiState.isBottomSheet;
        }
        if ((i & 128) != 0) {
            consultant = uiState.consultant;
        }
        if ((i & 256) != 0) {
            consultantPackageLevel = uiState.consultantPackageLevel;
        }
        ContactUsViewModel.Consultant consultant2 = consultant;
        ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel2 = consultantPackageLevel;
        State state2 = state;
        boolean z2 = z;
        List list3 = list2;
        String str3 = str2;
        return uiState.copy(list, str, str3, alert, list3, state2, z2, consultant2, consultantPackageLevel2);
    }

    public final List<String> component1() {
        return this.avatarImageUrls;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final Alert getAlert() {
        return this.alert;
    }

    public final List<ContactUsViewModel.Entry> component5() {
        return this.entries;
    }

    /* renamed from: component6, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsBottomSheet() {
        return this.isBottomSheet;
    }

    /* renamed from: component8, reason: from getter */
    public final ContactUsViewModel.Consultant getConsultant() {
        return this.consultant;
    }

    /* renamed from: component9, reason: from getter */
    public final ContactUsViewModel.ConsultantPackageLevel getConsultantPackageLevel() {
        return this.consultantPackageLevel;
    }

    public final UiState copy(List<String> avatarImageUrls, String title, String subTitle, Alert alert, List<? extends ContactUsViewModel.Entry> entries, State state, boolean isBottomSheet, ContactUsViewModel.Consultant consultant, ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel) {
        Intrinsics.checkNotNullParameter(avatarImageUrls, "avatarImageUrls");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(consultantPackageLevel, "consultantPackageLevel");
        return new UiState(avatarImageUrls, title, subTitle, alert, entries, state, isBottomSheet, consultant, consultantPackageLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiState)) {
            return false;
        }
        UiState uiState = (UiState) other;
        return Intrinsics.areEqual(this.avatarImageUrls, uiState.avatarImageUrls) && Intrinsics.areEqual(this.title, uiState.title) && Intrinsics.areEqual(this.subTitle, uiState.subTitle) && Intrinsics.areEqual(this.alert, uiState.alert) && Intrinsics.areEqual(this.entries, uiState.entries) && Intrinsics.areEqual(this.state, uiState.state) && this.isBottomSheet == uiState.isBottomSheet && Intrinsics.areEqual(this.consultant, uiState.consultant) && this.consultantPackageLevel == uiState.consultantPackageLevel;
    }

    public int hashCode() {
        int hashCode = this.avatarImageUrls.hashCode() * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Alert alert = this.alert;
        int hashCode4 = (((((((hashCode3 + (alert == null ? 0 : alert.hashCode())) * 31) + this.entries.hashCode()) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.isBottomSheet)) * 31;
        ContactUsViewModel.Consultant consultant = this.consultant;
        return ((hashCode4 + (consultant != null ? consultant.hashCode() : 0)) * 31) + this.consultantPackageLevel.hashCode();
    }

    public String toString() {
        return "UiState(avatarImageUrls=" + this.avatarImageUrls + ", title=" + this.title + ", subTitle=" + this.subTitle + ", alert=" + this.alert + ", entries=" + this.entries + ", state=" + this.state + ", isBottomSheet=" + this.isBottomSheet + ", consultant=" + this.consultant + ", consultantPackageLevel=" + this.consultantPackageLevel + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiState(List<String> avatarImageUrls, String str, String str2, Alert alert, List<? extends ContactUsViewModel.Entry> entries, State state, boolean z, ContactUsViewModel.Consultant consultant, ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel) {
        Intrinsics.checkNotNullParameter(avatarImageUrls, "avatarImageUrls");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(consultantPackageLevel, "consultantPackageLevel");
        this.avatarImageUrls = avatarImageUrls;
        this.title = str;
        this.subTitle = str2;
        this.alert = alert;
        this.entries = entries;
        this.state = state;
        this.isBottomSheet = z;
        this.consultant = consultant;
        this.consultantPackageLevel = consultantPackageLevel;
    }

    public final List<String> getAvatarImageUrls() {
        return this.avatarImageUrls;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final Alert getAlert() {
        return this.alert;
    }

    public final List<ContactUsViewModel.Entry> getEntries() {
        return this.entries;
    }

    public final State getState() {
        return this.state;
    }

    public final boolean isBottomSheet() {
        return this.isBottomSheet;
    }

    public final ContactUsViewModel.Consultant getConsultant() {
        return this.consultant;
    }

    public final ContactUsViewModel.ConsultantPackageLevel getConsultantPackageLevel() {
        return this.consultantPackageLevel;
    }

    /* compiled from: ContactUsContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState$State;", "", "Error", "Idle", "Loading", "Success", "Lcom/moneyfarm/sections/contacts/UiState$State$Error;", "Lcom/moneyfarm/sections/contacts/UiState$State$Idle;", "Lcom/moneyfarm/sections/contacts/UiState$State$Loading;", "Lcom/moneyfarm/sections/contacts/UiState$State$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface State {

        /* compiled from: ContactUsContent.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState$State$Error;", "Lcom/moneyfarm/sections/contacts/UiState$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements State {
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
                return -2081311686;
            }

            public String toString() {
                return "Error";
            }

            private Error() {
            }
        }

        /* compiled from: ContactUsContent.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState$State$Idle;", "Lcom/moneyfarm/sections/contacts/UiState$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Idle implements State {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1868148894;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* compiled from: ContactUsContent.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState$State$Loading;", "Lcom/moneyfarm/sections/contacts/UiState$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements State {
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
                return -1165099282;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: ContactUsContent.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState$State$Success;", "Lcom/moneyfarm/sections/contacts/UiState$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Success implements State {
            public static final int $stable = 0;
            public static final Success INSTANCE = new Success();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 926047669;
            }

            public String toString() {
                return "Success";
            }

            private Success() {
            }
        }
    }

    /* compiled from: ContactUsContent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/contacts/UiState$Alert;", "", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "title", "", "message", "cta", "Lcom/moneyfarm/ds/composables/AlertCta;", "<init>", "(Lcom/moneyfarm/ds/composables/AlertStyle;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertCta;)V", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getTitle", "()Ljava/lang/String;", "getMessage", "getCta", "()Lcom/moneyfarm/ds/composables/AlertCta;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Alert {
        public static final int $stable = 8;
        private final AlertCta cta;
        private final String message;
        private final AlertStyle style;
        private final String title;

        public static /* synthetic */ Alert copy$default(Alert alert, AlertStyle alertStyle, String str, String str2, AlertCta alertCta, int i, Object obj) {
            if ((i & 1) != 0) {
                alertStyle = alert.style;
            }
            if ((i & 2) != 0) {
                str = alert.title;
            }
            if ((i & 4) != 0) {
                str2 = alert.message;
            }
            if ((i & 8) != 0) {
                alertCta = alert.cta;
            }
            return alert.copy(alertStyle, str, str2, alertCta);
        }

        /* renamed from: component1, reason: from getter */
        public final AlertStyle getStyle() {
            return this.style;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component4, reason: from getter */
        public final AlertCta getCta() {
            return this.cta;
        }

        public final Alert copy(AlertStyle style, String title, String message, AlertCta cta) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Alert(style, title, message, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Alert)) {
                return false;
            }
            Alert alert = (Alert) other;
            return Intrinsics.areEqual(this.style, alert.style) && Intrinsics.areEqual(this.title, alert.title) && Intrinsics.areEqual(this.message, alert.message) && Intrinsics.areEqual(this.cta, alert.cta);
        }

        public int hashCode() {
            int hashCode = ((((this.style.hashCode() * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31;
            AlertCta alertCta = this.cta;
            return hashCode + (alertCta == null ? 0 : alertCta.hashCode());
        }

        public String toString() {
            return "Alert(style=" + this.style + ", title=" + this.title + ", message=" + this.message + ", cta=" + this.cta + ")";
        }

        public Alert(AlertStyle style, String title, String message, AlertCta alertCta) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.style = style;
            this.title = title;
            this.message = message;
            this.cta = alertCta;
        }

        public /* synthetic */ Alert(AlertStyle alertStyle, String str, String str2, AlertCta alertCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(alertStyle, str, str2, (i & 8) != 0 ? null : alertCta);
        }

        public final AlertCta getCta() {
            return this.cta;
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
}
