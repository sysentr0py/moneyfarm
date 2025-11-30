package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertStyle;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSignature.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002'(BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState;", "", "headingTitle", "", "headingSubtitle", "caption", "alert", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$AlertData;", "internalState", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "networkLoading", "", "networkError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$AlertData;Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;ZZ)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingSubtitle", "getCaption", "getAlert", "()Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$AlertData;", "getInternalState", "()Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "getNetworkLoading", "()Z", "getNetworkError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "AlertData", "InternalState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaSignatureUiState {
    public static final int $stable = 8;
    private final AlertData alert;
    private final String caption;
    private final String headingSubtitle;
    private final String headingTitle;
    private final InternalState internalState;
    private final boolean networkError;
    private final boolean networkLoading;

    public static /* synthetic */ TransferIsaSignatureUiState copy$default(TransferIsaSignatureUiState transferIsaSignatureUiState, String str, String str2, String str3, AlertData alertData, InternalState internalState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaSignatureUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaSignatureUiState.headingSubtitle;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaSignatureUiState.caption;
        }
        if ((i & 8) != 0) {
            alertData = transferIsaSignatureUiState.alert;
        }
        if ((i & 16) != 0) {
            internalState = transferIsaSignatureUiState.internalState;
        }
        if ((i & 32) != 0) {
            z = transferIsaSignatureUiState.networkLoading;
        }
        if ((i & 64) != 0) {
            z2 = transferIsaSignatureUiState.networkError;
        }
        boolean z3 = z;
        boolean z4 = z2;
        InternalState internalState2 = internalState;
        String str4 = str3;
        return transferIsaSignatureUiState.copy(str, str2, str4, alertData, internalState2, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadingSubtitle() {
        return this.headingSubtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* renamed from: component4, reason: from getter */
    public final AlertData getAlert() {
        return this.alert;
    }

    /* renamed from: component5, reason: from getter */
    public final InternalState getInternalState() {
        return this.internalState;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getNetworkLoading() {
        return this.networkLoading;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getNetworkError() {
        return this.networkError;
    }

    public final TransferIsaSignatureUiState copy(String headingTitle, String headingSubtitle, String caption, AlertData alert, InternalState internalState, boolean networkLoading, boolean networkError) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingSubtitle, "headingSubtitle");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(alert, "alert");
        Intrinsics.checkNotNullParameter(internalState, "internalState");
        return new TransferIsaSignatureUiState(headingTitle, headingSubtitle, caption, alert, internalState, networkLoading, networkError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaSignatureUiState)) {
            return false;
        }
        TransferIsaSignatureUiState transferIsaSignatureUiState = (TransferIsaSignatureUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaSignatureUiState.headingTitle) && Intrinsics.areEqual(this.headingSubtitle, transferIsaSignatureUiState.headingSubtitle) && Intrinsics.areEqual(this.caption, transferIsaSignatureUiState.caption) && Intrinsics.areEqual(this.alert, transferIsaSignatureUiState.alert) && Intrinsics.areEqual(this.internalState, transferIsaSignatureUiState.internalState) && this.networkLoading == transferIsaSignatureUiState.networkLoading && this.networkError == transferIsaSignatureUiState.networkError;
    }

    public int hashCode() {
        return (((((((((((this.headingTitle.hashCode() * 31) + this.headingSubtitle.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.alert.hashCode()) * 31) + this.internalState.hashCode()) * 31) + Boolean.hashCode(this.networkLoading)) * 31) + Boolean.hashCode(this.networkError);
    }

    public String toString() {
        return "TransferIsaSignatureUiState(headingTitle=" + this.headingTitle + ", headingSubtitle=" + this.headingSubtitle + ", caption=" + this.caption + ", alert=" + this.alert + ", internalState=" + this.internalState + ", networkLoading=" + this.networkLoading + ", networkError=" + this.networkError + ")";
    }

    public TransferIsaSignatureUiState(String headingTitle, String headingSubtitle, String caption, AlertData alert, InternalState internalState, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingSubtitle, "headingSubtitle");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(alert, "alert");
        Intrinsics.checkNotNullParameter(internalState, "internalState");
        this.headingTitle = headingTitle;
        this.headingSubtitle = headingSubtitle;
        this.caption = caption;
        this.alert = alert;
        this.internalState = internalState;
        this.networkLoading = z;
        this.networkError = z2;
    }

    public /* synthetic */ TransferIsaSignatureUiState(String str, String str2, String str3, AlertData alertData, InternalState internalState, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, alertData, internalState, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final String getHeadingSubtitle() {
        return this.headingSubtitle;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final AlertData getAlert() {
        return this.alert;
    }

    public final InternalState getInternalState() {
        return this.internalState;
    }

    public final boolean getNetworkLoading() {
        return this.networkLoading;
    }

    public final boolean getNetworkError() {
        return this.networkError;
    }

    /* compiled from: TransferIsaSignature.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$AlertData;", "", "title", "", "message", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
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

    /* compiled from: TransferIsaSignature.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "", "Idle", "NoSignature", "AddSignature", "AlreadySigned", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AddSignature;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AlreadySigned;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$Idle;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$NoSignature;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface InternalState {

        /* compiled from: TransferIsaSignature.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$Idle;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Idle implements InternalState {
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
                return 573265136;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* compiled from: TransferIsaSignature.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$NoSignature;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "title", "", "subtitle", "ctaLabel", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCtaLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class NoSignature implements InternalState {
            public static final int $stable = 8;
            private final String ctaLabel;
            private final IconInterface icon;
            private final String subtitle;
            private final String title;

            public static /* synthetic */ NoSignature copy$default(NoSignature noSignature, IconInterface iconInterface, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    iconInterface = noSignature.icon;
                }
                if ((i & 2) != 0) {
                    str = noSignature.title;
                }
                if ((i & 4) != 0) {
                    str2 = noSignature.subtitle;
                }
                if ((i & 8) != 0) {
                    str3 = noSignature.ctaLabel;
                }
                return noSignature.copy(iconInterface, str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final IconInterface getIcon() {
                return this.icon;
            }

            /* renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component3, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* renamed from: component4, reason: from getter */
            public final String getCtaLabel() {
                return this.ctaLabel;
            }

            public final NoSignature copy(IconInterface icon, String title, String subtitle, String ctaLabel) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                return new NoSignature(icon, title, subtitle, ctaLabel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoSignature)) {
                    return false;
                }
                NoSignature noSignature = (NoSignature) other;
                return Intrinsics.areEqual(this.icon, noSignature.icon) && Intrinsics.areEqual(this.title, noSignature.title) && Intrinsics.areEqual(this.subtitle, noSignature.subtitle) && Intrinsics.areEqual(this.ctaLabel, noSignature.ctaLabel);
            }

            public int hashCode() {
                return (((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.ctaLabel.hashCode();
            }

            public String toString() {
                return "NoSignature(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", ctaLabel=" + this.ctaLabel + ")";
            }

            public NoSignature(IconInterface icon, String title, String subtitle, String ctaLabel) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                this.icon = icon;
                this.title = title;
                this.subtitle = subtitle;
                this.ctaLabel = ctaLabel;
            }

            public final String getCtaLabel() {
                return this.ctaLabel;
            }

            public final IconInterface getIcon() {
                return this.icon;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: TransferIsaSignature.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AddSignature;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "signature", "", "signatureTooSmall", "", "footerIcon", "Lcom/moneyfarm/ds/IconInterface;", "footerLabel", "ctaContinueLabel", "ctaContinueEnabled", "ctaClearLabel", "<init>", "(Ljava/lang/String;ZLcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getSignature", "()Ljava/lang/String;", "getSignatureTooSmall", "()Z", "getFooterIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getFooterLabel", "getCtaContinueLabel", "getCtaContinueEnabled", "getCtaClearLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class AddSignature implements InternalState {
            public static final int $stable = 8;
            private final String ctaClearLabel;
            private final boolean ctaContinueEnabled;
            private final String ctaContinueLabel;
            private final IconInterface footerIcon;
            private final String footerLabel;
            private final String signature;
            private final boolean signatureTooSmall;

            public static /* synthetic */ AddSignature copy$default(AddSignature addSignature, String str, boolean z, IconInterface iconInterface, String str2, String str3, boolean z2, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = addSignature.signature;
                }
                if ((i & 2) != 0) {
                    z = addSignature.signatureTooSmall;
                }
                if ((i & 4) != 0) {
                    iconInterface = addSignature.footerIcon;
                }
                if ((i & 8) != 0) {
                    str2 = addSignature.footerLabel;
                }
                if ((i & 16) != 0) {
                    str3 = addSignature.ctaContinueLabel;
                }
                if ((i & 32) != 0) {
                    z2 = addSignature.ctaContinueEnabled;
                }
                if ((i & 64) != 0) {
                    str4 = addSignature.ctaClearLabel;
                }
                boolean z3 = z2;
                String str5 = str4;
                String str6 = str3;
                IconInterface iconInterface2 = iconInterface;
                return addSignature.copy(str, z, iconInterface2, str2, str6, z3, str5);
            }

            /* renamed from: component1, reason: from getter */
            public final String getSignature() {
                return this.signature;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getSignatureTooSmall() {
                return this.signatureTooSmall;
            }

            /* renamed from: component3, reason: from getter */
            public final IconInterface getFooterIcon() {
                return this.footerIcon;
            }

            /* renamed from: component4, reason: from getter */
            public final String getFooterLabel() {
                return this.footerLabel;
            }

            /* renamed from: component5, reason: from getter */
            public final String getCtaContinueLabel() {
                return this.ctaContinueLabel;
            }

            /* renamed from: component6, reason: from getter */
            public final boolean getCtaContinueEnabled() {
                return this.ctaContinueEnabled;
            }

            /* renamed from: component7, reason: from getter */
            public final String getCtaClearLabel() {
                return this.ctaClearLabel;
            }

            public final AddSignature copy(String signature, boolean signatureTooSmall, IconInterface footerIcon, String footerLabel, String ctaContinueLabel, boolean ctaContinueEnabled, String ctaClearLabel) {
                Intrinsics.checkNotNullParameter(signature, "signature");
                Intrinsics.checkNotNullParameter(footerIcon, "footerIcon");
                Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
                Intrinsics.checkNotNullParameter(ctaContinueLabel, "ctaContinueLabel");
                return new AddSignature(signature, signatureTooSmall, footerIcon, footerLabel, ctaContinueLabel, ctaContinueEnabled, ctaClearLabel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AddSignature)) {
                    return false;
                }
                AddSignature addSignature = (AddSignature) other;
                return Intrinsics.areEqual(this.signature, addSignature.signature) && this.signatureTooSmall == addSignature.signatureTooSmall && Intrinsics.areEqual(this.footerIcon, addSignature.footerIcon) && Intrinsics.areEqual(this.footerLabel, addSignature.footerLabel) && Intrinsics.areEqual(this.ctaContinueLabel, addSignature.ctaContinueLabel) && this.ctaContinueEnabled == addSignature.ctaContinueEnabled && Intrinsics.areEqual(this.ctaClearLabel, addSignature.ctaClearLabel);
            }

            public int hashCode() {
                int hashCode = ((((((((((this.signature.hashCode() * 31) + Boolean.hashCode(this.signatureTooSmall)) * 31) + this.footerIcon.hashCode()) * 31) + this.footerLabel.hashCode()) * 31) + this.ctaContinueLabel.hashCode()) * 31) + Boolean.hashCode(this.ctaContinueEnabled)) * 31;
                String str = this.ctaClearLabel;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "AddSignature(signature=" + this.signature + ", signatureTooSmall=" + this.signatureTooSmall + ", footerIcon=" + this.footerIcon + ", footerLabel=" + this.footerLabel + ", ctaContinueLabel=" + this.ctaContinueLabel + ", ctaContinueEnabled=" + this.ctaContinueEnabled + ", ctaClearLabel=" + this.ctaClearLabel + ")";
            }

            public AddSignature(String signature, boolean z, IconInterface footerIcon, String footerLabel, String ctaContinueLabel, boolean z2, String str) {
                Intrinsics.checkNotNullParameter(signature, "signature");
                Intrinsics.checkNotNullParameter(footerIcon, "footerIcon");
                Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
                Intrinsics.checkNotNullParameter(ctaContinueLabel, "ctaContinueLabel");
                this.signature = signature;
                this.signatureTooSmall = z;
                this.footerIcon = footerIcon;
                this.footerLabel = footerLabel;
                this.ctaContinueLabel = ctaContinueLabel;
                this.ctaContinueEnabled = z2;
                this.ctaClearLabel = str;
            }

            public final String getSignature() {
                return this.signature;
            }

            public final boolean getSignatureTooSmall() {
                return this.signatureTooSmall;
            }

            public final IconInterface getFooterIcon() {
                return this.footerIcon;
            }

            public final String getFooterLabel() {
                return this.footerLabel;
            }

            public final String getCtaContinueLabel() {
                return this.ctaContinueLabel;
            }

            public final boolean getCtaContinueEnabled() {
                return this.ctaContinueEnabled;
            }

            public final String getCtaClearLabel() {
                return this.ctaClearLabel;
            }
        }

        /* compiled from: TransferIsaSignature.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState$AlreadySigned;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState$InternalState;", "signature", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "footerIcon", "Lcom/moneyfarm/ds/IconInterface;", "footerLabel", "", "ctaLabel", "<init>", "(Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;)V", "getSignature", "()Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "getFooterIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getFooterLabel", "()Ljava/lang/String;", "getCtaLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class AlreadySigned implements InternalState {
            public static final int $stable = 8;
            private final String ctaLabel;
            private final IconInterface footerIcon;
            private final String footerLabel;
            private final UserSignatureEntity signature;

            public static /* synthetic */ AlreadySigned copy$default(AlreadySigned alreadySigned, UserSignatureEntity userSignatureEntity, IconInterface iconInterface, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    userSignatureEntity = alreadySigned.signature;
                }
                if ((i & 2) != 0) {
                    iconInterface = alreadySigned.footerIcon;
                }
                if ((i & 4) != 0) {
                    str = alreadySigned.footerLabel;
                }
                if ((i & 8) != 0) {
                    str2 = alreadySigned.ctaLabel;
                }
                return alreadySigned.copy(userSignatureEntity, iconInterface, str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final UserSignatureEntity getSignature() {
                return this.signature;
            }

            /* renamed from: component2, reason: from getter */
            public final IconInterface getFooterIcon() {
                return this.footerIcon;
            }

            /* renamed from: component3, reason: from getter */
            public final String getFooterLabel() {
                return this.footerLabel;
            }

            /* renamed from: component4, reason: from getter */
            public final String getCtaLabel() {
                return this.ctaLabel;
            }

            public final AlreadySigned copy(UserSignatureEntity signature, IconInterface footerIcon, String footerLabel, String ctaLabel) {
                Intrinsics.checkNotNullParameter(signature, "signature");
                Intrinsics.checkNotNullParameter(footerIcon, "footerIcon");
                Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                return new AlreadySigned(signature, footerIcon, footerLabel, ctaLabel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AlreadySigned)) {
                    return false;
                }
                AlreadySigned alreadySigned = (AlreadySigned) other;
                return Intrinsics.areEqual(this.signature, alreadySigned.signature) && Intrinsics.areEqual(this.footerIcon, alreadySigned.footerIcon) && Intrinsics.areEqual(this.footerLabel, alreadySigned.footerLabel) && Intrinsics.areEqual(this.ctaLabel, alreadySigned.ctaLabel);
            }

            public int hashCode() {
                return (((((this.signature.hashCode() * 31) + this.footerIcon.hashCode()) * 31) + this.footerLabel.hashCode()) * 31) + this.ctaLabel.hashCode();
            }

            public String toString() {
                return "AlreadySigned(signature=" + this.signature + ", footerIcon=" + this.footerIcon + ", footerLabel=" + this.footerLabel + ", ctaLabel=" + this.ctaLabel + ")";
            }

            public AlreadySigned(UserSignatureEntity signature, IconInterface footerIcon, String footerLabel, String ctaLabel) {
                Intrinsics.checkNotNullParameter(signature, "signature");
                Intrinsics.checkNotNullParameter(footerIcon, "footerIcon");
                Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                this.signature = signature;
                this.footerIcon = footerIcon;
                this.footerLabel = footerLabel;
                this.ctaLabel = ctaLabel;
            }

            public final String getCtaLabel() {
                return this.ctaLabel;
            }

            public final IconInterface getFooterIcon() {
                return this.footerIcon;
            }

            public final String getFooterLabel() {
                return this.footerLabel;
            }

            public final UserSignatureEntity getSignature() {
                return this.signature;
            }
        }
    }
}
