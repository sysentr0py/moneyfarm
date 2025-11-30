package com.moneyfarm.sections.wizard.components.portfolioPreview.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CostsAndChargesUiState.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;", "", "headingTitle", "", "getHeadingTitle", "()Ljava/lang/String;", "Hidden", "Loading", "Error", "Success", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Error;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Hidden;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Loading;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface CostsAndChargesUiState {

    /* compiled from: CostsAndChargesUiState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static String getHeadingTitle(CostsAndChargesUiState costsAndChargesUiState) {
            return CostsAndChargesUiState.super.getHeadingTitle();
        }
    }

    default String getHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17831getWizardComponentPortfolioPreviewFeesSectionTitleJxLJQgU(), new MfSParam[0]);
    }

    /* compiled from: CostsAndChargesUiState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Hidden;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Hidden implements CostsAndChargesUiState {
        public static final int $stable = 0;
        public static final Hidden INSTANCE = new Hidden();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hidden)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 869392547;
        }

        public String toString() {
            return "Hidden";
        }

        private Hidden() {
        }

        @Override // com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState
        public String getHeadingTitle() {
            return super.getHeadingTitle();
        }
    }

    /* compiled from: CostsAndChargesUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Loading;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;", "skeletonTitle", "", "skeletonSubtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSkeletonTitle", "()Ljava/lang/String;", "getSkeletonSubtitle", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Loading implements CostsAndChargesUiState {
        public static final int $stable = 0;
        private final String skeletonSubtitle;
        private final String skeletonTitle;

        public static /* synthetic */ Loading copy$default(Loading loading, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loading.skeletonTitle;
            }
            if ((i & 2) != 0) {
                str2 = loading.skeletonSubtitle;
            }
            return loading.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSkeletonTitle() {
            return this.skeletonTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSkeletonSubtitle() {
            return this.skeletonSubtitle;
        }

        public final Loading copy(String skeletonTitle, String skeletonSubtitle) {
            Intrinsics.checkNotNullParameter(skeletonTitle, "skeletonTitle");
            Intrinsics.checkNotNullParameter(skeletonSubtitle, "skeletonSubtitle");
            return new Loading(skeletonTitle, skeletonSubtitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.areEqual(this.skeletonTitle, loading.skeletonTitle) && Intrinsics.areEqual(this.skeletonSubtitle, loading.skeletonSubtitle);
        }

        public int hashCode() {
            return (this.skeletonTitle.hashCode() * 31) + this.skeletonSubtitle.hashCode();
        }

        public String toString() {
            return "Loading(skeletonTitle=" + this.skeletonTitle + ", skeletonSubtitle=" + this.skeletonSubtitle + ")";
        }

        public Loading(String skeletonTitle, String skeletonSubtitle) {
            Intrinsics.checkNotNullParameter(skeletonTitle, "skeletonTitle");
            Intrinsics.checkNotNullParameter(skeletonSubtitle, "skeletonSubtitle");
            this.skeletonTitle = skeletonTitle;
            this.skeletonSubtitle = skeletonSubtitle;
        }

        @Override // com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState
        public String getHeadingTitle() {
            return super.getHeadingTitle();
        }

        public final String getSkeletonSubtitle() {
            return this.skeletonSubtitle;
        }

        public final String getSkeletonTitle() {
            return this.skeletonTitle;
        }
    }

    /* compiled from: CostsAndChargesUiState.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Error;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;", "errorLabel", "", "alertStyle", "Lcom/moneyfarm/ds/composables/AlertStyle;", "retryCta", "Lcom/moneyfarm/ds/composables/AlertCta;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;Lcom/moneyfarm/ds/composables/AlertCta;)V", "getErrorLabel", "()Ljava/lang/String;", "getAlertStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getRetryCta", "()Lcom/moneyfarm/ds/composables/AlertCta;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Error implements CostsAndChargesUiState {
        public static final int $stable = 8;
        private final AlertStyle alertStyle;
        private final String errorLabel;
        private final AlertCta retryCta;

        public static /* synthetic */ Error copy$default(Error error, String str, AlertStyle alertStyle, AlertCta alertCta, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.errorLabel;
            }
            if ((i & 2) != 0) {
                alertStyle = error.alertStyle;
            }
            if ((i & 4) != 0) {
                alertCta = error.retryCta;
            }
            return error.copy(str, alertStyle, alertCta);
        }

        /* renamed from: component1, reason: from getter */
        public final String getErrorLabel() {
            return this.errorLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final AlertStyle getAlertStyle() {
            return this.alertStyle;
        }

        /* renamed from: component3, reason: from getter */
        public final AlertCta getRetryCta() {
            return this.retryCta;
        }

        public final Error copy(String errorLabel, AlertStyle alertStyle, AlertCta retryCta) {
            Intrinsics.checkNotNullParameter(errorLabel, "errorLabel");
            Intrinsics.checkNotNullParameter(alertStyle, "alertStyle");
            Intrinsics.checkNotNullParameter(retryCta, "retryCta");
            return new Error(errorLabel, alertStyle, retryCta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.errorLabel, error.errorLabel) && Intrinsics.areEqual(this.alertStyle, error.alertStyle) && Intrinsics.areEqual(this.retryCta, error.retryCta);
        }

        public int hashCode() {
            return (((this.errorLabel.hashCode() * 31) + this.alertStyle.hashCode()) * 31) + this.retryCta.hashCode();
        }

        public String toString() {
            return "Error(errorLabel=" + this.errorLabel + ", alertStyle=" + this.alertStyle + ", retryCta=" + this.retryCta + ")";
        }

        public Error(String errorLabel, AlertStyle alertStyle, AlertCta retryCta) {
            Intrinsics.checkNotNullParameter(errorLabel, "errorLabel");
            Intrinsics.checkNotNullParameter(alertStyle, "alertStyle");
            Intrinsics.checkNotNullParameter(retryCta, "retryCta");
            this.errorLabel = errorLabel;
            this.alertStyle = alertStyle;
            this.retryCta = retryCta;
        }

        public /* synthetic */ Error(String str, AlertStyle.Error error, AlertCta alertCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? AlertStyle.Error.INSTANCE : error, alertCta);
        }

        public final AlertStyle getAlertStyle() {
            return this.alertStyle;
        }

        public final String getErrorLabel() {
            return this.errorLabel;
        }

        @Override // com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState
        public String getHeadingTitle() {
            return super.getHeadingTitle();
        }

        public final AlertCta getRetryCta() {
            return this.retryCta;
        }
    }

    /* compiled from: CostsAndChargesUiState.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;", "Landroid/os/Parcelable;", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "breakdown", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getBreakdown", "()Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Breakdown", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Success implements CostsAndChargesUiState, Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<Success> CREATOR = new Creator();
        private final Breakdown breakdown;
        private final IconInterface icon;
        private final String subtitle;
        private final String title;

        /* compiled from: CostsAndChargesUiState.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Creator implements Parcelable.Creator<Success> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Success(parcel.readString(), parcel.readString(), (IconInterface) parcel.readParcelable(Success.class.getClassLoader()), Breakdown.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success[] newArray(int i) {
                return new Success[i];
            }
        }

        public static /* synthetic */ Success copy$default(Success success, String str, String str2, IconInterface iconInterface, Breakdown breakdown, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.title;
            }
            if ((i & 2) != 0) {
                str2 = success.subtitle;
            }
            if ((i & 4) != 0) {
                iconInterface = success.icon;
            }
            if ((i & 8) != 0) {
                breakdown = success.breakdown;
            }
            return success.copy(str, str2, iconInterface, breakdown);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component3, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component4, reason: from getter */
        public final Breakdown getBreakdown() {
            return this.breakdown;
        }

        public final Success copy(String title, String subtitle, IconInterface icon, Breakdown breakdown) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(breakdown, "breakdown");
            return new Success(title, subtitle, icon, breakdown);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.title, success.title) && Intrinsics.areEqual(this.subtitle, success.subtitle) && Intrinsics.areEqual(this.icon, success.icon) && Intrinsics.areEqual(this.breakdown, success.breakdown);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.breakdown.hashCode();
        }

        public String toString() {
            return "Success(title=" + this.title + ", subtitle=" + this.subtitle + ", icon=" + this.icon + ", breakdown=" + this.breakdown + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.subtitle);
            dest.writeParcelable(this.icon, flags);
            this.breakdown.writeToParcel(dest, flags);
        }

        @Override // com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState
        public String getHeadingTitle() {
            return super.getHeadingTitle();
        }

        public Success(String title, String subtitle, IconInterface icon, Breakdown breakdown) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(breakdown, "breakdown");
            this.title = title;
            this.subtitle = subtitle;
            this.icon = icon;
            this.breakdown = breakdown;
        }

        public final Breakdown getBreakdown() {
            return this.breakdown;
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

        /* compiled from: CostsAndChargesUiState.kt */
        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003*+,B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;", "Landroid/os/Parcelable;", "title", "", "segments", "", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment;", "tables", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table;", "sumTable", "feesAlert", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$FeesAlert;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table;Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$FeesAlert;)V", "getTitle", "()Ljava/lang/String;", "getSegments", "()Ljava/util/List;", "getTables", "getSumTable", "()Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table;", "getFeesAlert", "()Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$FeesAlert;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Segment", "Table", "FeesAlert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Breakdown implements Parcelable {
            public static final int $stable = 8;
            public static final Parcelable.Creator<Breakdown> CREATOR = new Creator();
            private final FeesAlert feesAlert;
            private final List<Segment> segments;
            private final Table sumTable;
            private final List<Table> tables;
            private final String title;

            /* compiled from: CostsAndChargesUiState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<Breakdown> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Breakdown createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    String readString = parcel.readString();
                    int readInt = parcel.readInt();
                    ArrayList arrayList = new ArrayList(readInt);
                    for (int i = 0; i != readInt; i++) {
                        arrayList.add(Segment.CREATOR.createFromParcel(parcel));
                    }
                    ArrayList arrayList2 = arrayList;
                    int readInt2 = parcel.readInt();
                    ArrayList arrayList3 = new ArrayList(readInt2);
                    for (int i2 = 0; i2 != readInt2; i2++) {
                        arrayList3.add(Table.CREATOR.createFromParcel(parcel));
                    }
                    return new Breakdown(readString, arrayList2, arrayList3, Table.CREATOR.createFromParcel(parcel), FeesAlert.CREATOR.createFromParcel(parcel));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Breakdown[] newArray(int i) {
                    return new Breakdown[i];
                }
            }

            public static /* synthetic */ Breakdown copy$default(Breakdown breakdown, String str, List list, List list2, Table table, FeesAlert feesAlert, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = breakdown.title;
                }
                if ((i & 2) != 0) {
                    list = breakdown.segments;
                }
                if ((i & 4) != 0) {
                    list2 = breakdown.tables;
                }
                if ((i & 8) != 0) {
                    table = breakdown.sumTable;
                }
                if ((i & 16) != 0) {
                    feesAlert = breakdown.feesAlert;
                }
                FeesAlert feesAlert2 = feesAlert;
                List list3 = list2;
                return breakdown.copy(str, list, list3, table, feesAlert2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final List<Segment> component2() {
                return this.segments;
            }

            public final List<Table> component3() {
                return this.tables;
            }

            /* renamed from: component4, reason: from getter */
            public final Table getSumTable() {
                return this.sumTable;
            }

            /* renamed from: component5, reason: from getter */
            public final FeesAlert getFeesAlert() {
                return this.feesAlert;
            }

            public final Breakdown copy(String title, List<Segment> segments, List<Table> tables, Table sumTable, FeesAlert feesAlert) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(segments, "segments");
                Intrinsics.checkNotNullParameter(tables, "tables");
                Intrinsics.checkNotNullParameter(sumTable, "sumTable");
                Intrinsics.checkNotNullParameter(feesAlert, "feesAlert");
                return new Breakdown(title, segments, tables, sumTable, feesAlert);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Breakdown)) {
                    return false;
                }
                Breakdown breakdown = (Breakdown) other;
                return Intrinsics.areEqual(this.title, breakdown.title) && Intrinsics.areEqual(this.segments, breakdown.segments) && Intrinsics.areEqual(this.tables, breakdown.tables) && Intrinsics.areEqual(this.sumTable, breakdown.sumTable) && Intrinsics.areEqual(this.feesAlert, breakdown.feesAlert);
            }

            public int hashCode() {
                return (((((((this.title.hashCode() * 31) + this.segments.hashCode()) * 31) + this.tables.hashCode()) * 31) + this.sumTable.hashCode()) * 31) + this.feesAlert.hashCode();
            }

            public String toString() {
                return "Breakdown(title=" + this.title + ", segments=" + this.segments + ", tables=" + this.tables + ", sumTable=" + this.sumTable + ", feesAlert=" + this.feesAlert + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.title);
                List<Segment> list = this.segments;
                dest.writeInt(list.size());
                Iterator<Segment> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
                List<Table> list2 = this.tables;
                dest.writeInt(list2.size());
                Iterator<Table> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().writeToParcel(dest, flags);
                }
                this.sumTable.writeToParcel(dest, flags);
                this.feesAlert.writeToParcel(dest, flags);
            }

            public Breakdown(String title, List<Segment> segments, List<Table> tables, Table sumTable, FeesAlert feesAlert) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(segments, "segments");
                Intrinsics.checkNotNullParameter(tables, "tables");
                Intrinsics.checkNotNullParameter(sumTable, "sumTable");
                Intrinsics.checkNotNullParameter(feesAlert, "feesAlert");
                this.title = title;
                this.segments = segments;
                this.tables = tables;
                this.sumTable = sumTable;
                this.feesAlert = feesAlert;
            }

            public final FeesAlert getFeesAlert() {
                return this.feesAlert;
            }

            public final List<Segment> getSegments() {
                return this.segments;
            }

            public final Table getSumTable() {
                return this.sumTable;
            }

            public final List<Table> getTables() {
                return this.tables;
            }

            public final String getTitle() {
                return this.title;
            }

            /* compiled from: CostsAndChargesUiState.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment;", "Landroid/os/Parcelable;", "label", "", "type", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;)V", "getLabel", "()Ljava/lang/String;", "getType", "()Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final /* data */ class Segment implements Parcelable {
                public static final int $stable = 0;
                public static final Parcelable.Creator<Segment> CREATOR = new Creator();
                private final String label;
                private final Type type;

                /* compiled from: CostsAndChargesUiState.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes11.dex */
                public static final class Creator implements Parcelable.Creator<Segment> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Segment createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new Segment(parcel.readString(), Type.valueOf(parcel.readString()));
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Segment[] newArray(int i) {
                        return new Segment[i];
                    }
                }

                public static /* synthetic */ Segment copy$default(Segment segment, String str, Type type, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = segment.label;
                    }
                    if ((i & 2) != 0) {
                        type = segment.type;
                    }
                    return segment.copy(str, type);
                }

                /* renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                /* renamed from: component2, reason: from getter */
                public final Type getType() {
                    return this.type;
                }

                public final Segment copy(String label, Type type) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return new Segment(label, type);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Segment)) {
                        return false;
                    }
                    Segment segment = (Segment) other;
                    return Intrinsics.areEqual(this.label, segment.label) && this.type == segment.type;
                }

                public int hashCode() {
                    return (this.label.hashCode() * 31) + this.type.hashCode();
                }

                public String toString() {
                    return "Segment(label=" + this.label + ", type=" + this.type + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.label);
                    dest.writeString(this.type.name());
                }

                /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
                /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
                /* compiled from: CostsAndChargesUiState.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;", "", "<init>", "(Ljava/lang/String;I)V", "YEARLY", "MONTHLY", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes11.dex */
                public static final class Type {
                    private static final /* synthetic */ EnumEntries $ENTRIES;
                    private static final /* synthetic */ Type[] $VALUES;
                    public static final Type YEARLY = new Type("YEARLY", 0);
                    public static final Type MONTHLY = new Type("MONTHLY", 1);

                    private static final /* synthetic */ Type[] $values() {
                        return new Type[]{YEARLY, MONTHLY};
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

                public Segment(String label, Type type) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(type, "type");
                    this.label = label;
                    this.type = type;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final Type getType() {
                    return this.type;
                }
            }

            /* compiled from: CostsAndChargesUiState.kt */
            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table;", "Landroid/os/Parcelable;", "title", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry;", "footer", "moreInfo", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "getFooter", "getMoreInfo", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final /* data */ class Table implements Parcelable {
                public static final int $stable = 8;
                public static final Parcelable.Creator<Table> CREATOR = new Creator();
                private final List<Entry> entries;
                private final String footer;
                private final String moreInfo;
                private final String title;

                /* compiled from: CostsAndChargesUiState.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes11.dex */
                public static final class Creator implements Parcelable.Creator<Table> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Table createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        String readString = parcel.readString();
                        int readInt = parcel.readInt();
                        ArrayList arrayList = new ArrayList(readInt);
                        for (int i = 0; i != readInt; i++) {
                            arrayList.add(parcel.readParcelable(Table.class.getClassLoader()));
                        }
                        return new Table(readString, arrayList, parcel.readString(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Table[] newArray(int i) {
                        return new Table[i];
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Table copy$default(Table table, String str, List list, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = table.title;
                    }
                    if ((i & 2) != 0) {
                        list = table.entries;
                    }
                    if ((i & 4) != 0) {
                        str2 = table.footer;
                    }
                    if ((i & 8) != 0) {
                        str3 = table.moreInfo;
                    }
                    return table.copy(str, list, str2, str3);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                public final List<Entry> component2() {
                    return this.entries;
                }

                /* renamed from: component3, reason: from getter */
                public final String getFooter() {
                    return this.footer;
                }

                /* renamed from: component4, reason: from getter */
                public final String getMoreInfo() {
                    return this.moreInfo;
                }

                public final Table copy(String title, List<? extends Entry> entries, String footer, String moreInfo) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(entries, "entries");
                    return new Table(title, entries, footer, moreInfo);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Table)) {
                        return false;
                    }
                    Table table = (Table) other;
                    return Intrinsics.areEqual(this.title, table.title) && Intrinsics.areEqual(this.entries, table.entries) && Intrinsics.areEqual(this.footer, table.footer) && Intrinsics.areEqual(this.moreInfo, table.moreInfo);
                }

                public int hashCode() {
                    int hashCode = ((this.title.hashCode() * 31) + this.entries.hashCode()) * 31;
                    String str = this.footer;
                    int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.moreInfo;
                    return hashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                public String toString() {
                    return "Table(title=" + this.title + ", entries=" + this.entries + ", footer=" + this.footer + ", moreInfo=" + this.moreInfo + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.title);
                    List<Entry> list = this.entries;
                    dest.writeInt(list.size());
                    Iterator<Entry> it = list.iterator();
                    while (it.hasNext()) {
                        dest.writeParcelable(it.next(), flags);
                    }
                    dest.writeString(this.footer);
                    dest.writeString(this.moreInfo);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public Table(String title, List<? extends Entry> entries, String str, String str2) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(entries, "entries");
                    this.title = title;
                    this.entries = entries;
                    this.footer = str;
                    this.moreInfo = str2;
                }

                public /* synthetic */ Table(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
                }

                public final List<Entry> getEntries() {
                    return this.entries;
                }

                public final String getFooter() {
                    return this.footer;
                }

                public final String getMoreInfo() {
                    return this.moreInfo;
                }

                public final String getTitle() {
                    return this.title;
                }

                /* compiled from: CostsAndChargesUiState.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry;", "Landroid/os/Parcelable;", "Simple", "Free", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry$Free;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry$Simple;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes11.dex */
                public interface Entry extends Parcelable {

                    /* compiled from: CostsAndChargesUiState.kt */
                    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry$Simple;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry;", "label", "", "yearlyPercentage", "monthlyAmount", "note", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getYearlyPercentage", "getMonthlyAmount", "getNote", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    /* loaded from: classes11.dex */
                    public static final /* data */ class Simple implements Entry {
                        public static final int $stable = 0;
                        public static final Parcelable.Creator<Simple> CREATOR = new Creator();
                        private final String label;
                        private final String monthlyAmount;
                        private final String note;
                        private final String yearlyPercentage;

                        /* compiled from: CostsAndChargesUiState.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                        /* loaded from: classes11.dex */
                        public static final class Creator implements Parcelable.Creator<Simple> {
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // android.os.Parcelable.Creator
                            public final Simple createFromParcel(Parcel parcel) {
                                Intrinsics.checkNotNullParameter(parcel, "parcel");
                                return new Simple(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // android.os.Parcelable.Creator
                            public final Simple[] newArray(int i) {
                                return new Simple[i];
                            }
                        }

                        public static /* synthetic */ Simple copy$default(Simple simple, String str, String str2, String str3, String str4, int i, Object obj) {
                            if ((i & 1) != 0) {
                                str = simple.label;
                            }
                            if ((i & 2) != 0) {
                                str2 = simple.yearlyPercentage;
                            }
                            if ((i & 4) != 0) {
                                str3 = simple.monthlyAmount;
                            }
                            if ((i & 8) != 0) {
                                str4 = simple.note;
                            }
                            return simple.copy(str, str2, str3, str4);
                        }

                        /* renamed from: component1, reason: from getter */
                        public final String getLabel() {
                            return this.label;
                        }

                        /* renamed from: component2, reason: from getter */
                        public final String getYearlyPercentage() {
                            return this.yearlyPercentage;
                        }

                        /* renamed from: component3, reason: from getter */
                        public final String getMonthlyAmount() {
                            return this.monthlyAmount;
                        }

                        /* renamed from: component4, reason: from getter */
                        public final String getNote() {
                            return this.note;
                        }

                        public final Simple copy(String label, String yearlyPercentage, String monthlyAmount, String note) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(yearlyPercentage, "yearlyPercentage");
                            Intrinsics.checkNotNullParameter(monthlyAmount, "monthlyAmount");
                            return new Simple(label, yearlyPercentage, monthlyAmount, note);
                        }

                        @Override // android.os.Parcelable
                        public final int describeContents() {
                            return 0;
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof Simple)) {
                                return false;
                            }
                            Simple simple = (Simple) other;
                            return Intrinsics.areEqual(this.label, simple.label) && Intrinsics.areEqual(this.yearlyPercentage, simple.yearlyPercentage) && Intrinsics.areEqual(this.monthlyAmount, simple.monthlyAmount) && Intrinsics.areEqual(this.note, simple.note);
                        }

                        public int hashCode() {
                            int hashCode = ((((this.label.hashCode() * 31) + this.yearlyPercentage.hashCode()) * 31) + this.monthlyAmount.hashCode()) * 31;
                            String str = this.note;
                            return hashCode + (str == null ? 0 : str.hashCode());
                        }

                        public String toString() {
                            return "Simple(label=" + this.label + ", yearlyPercentage=" + this.yearlyPercentage + ", monthlyAmount=" + this.monthlyAmount + ", note=" + this.note + ")";
                        }

                        @Override // android.os.Parcelable
                        public final void writeToParcel(Parcel dest, int flags) {
                            Intrinsics.checkNotNullParameter(dest, "dest");
                            dest.writeString(this.label);
                            dest.writeString(this.yearlyPercentage);
                            dest.writeString(this.monthlyAmount);
                            dest.writeString(this.note);
                        }

                        public Simple(String label, String yearlyPercentage, String monthlyAmount, String str) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(yearlyPercentage, "yearlyPercentage");
                            Intrinsics.checkNotNullParameter(monthlyAmount, "monthlyAmount");
                            this.label = label;
                            this.yearlyPercentage = yearlyPercentage;
                            this.monthlyAmount = monthlyAmount;
                            this.note = str;
                        }

                        public /* synthetic */ Simple(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                            this(str, str2, str3, (i & 8) != 0 ? null : str4);
                        }

                        public final String getLabel() {
                            return this.label;
                        }

                        public final String getMonthlyAmount() {
                            return this.monthlyAmount;
                        }

                        public final String getNote() {
                            return this.note;
                        }

                        public final String getYearlyPercentage() {
                            return this.yearlyPercentage;
                        }
                    }

                    /* compiled from: CostsAndChargesUiState.kt */
                    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry$Free;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry;", "label", "", "yearlyPercentage", "monthlyAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getYearlyPercentage", "getMonthlyAmount", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    /* loaded from: classes11.dex */
                    public static final /* data */ class Free implements Entry {
                        public static final int $stable = 0;
                        public static final Parcelable.Creator<Free> CREATOR = new Creator();
                        private final String label;
                        private final String monthlyAmount;
                        private final String yearlyPercentage;

                        /* compiled from: CostsAndChargesUiState.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                        /* loaded from: classes11.dex */
                        public static final class Creator implements Parcelable.Creator<Free> {
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // android.os.Parcelable.Creator
                            public final Free createFromParcel(Parcel parcel) {
                                Intrinsics.checkNotNullParameter(parcel, "parcel");
                                return new Free(parcel.readString(), parcel.readString(), parcel.readString());
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // android.os.Parcelable.Creator
                            public final Free[] newArray(int i) {
                                return new Free[i];
                            }
                        }

                        public static /* synthetic */ Free copy$default(Free free, String str, String str2, String str3, int i, Object obj) {
                            if ((i & 1) != 0) {
                                str = free.label;
                            }
                            if ((i & 2) != 0) {
                                str2 = free.yearlyPercentage;
                            }
                            if ((i & 4) != 0) {
                                str3 = free.monthlyAmount;
                            }
                            return free.copy(str, str2, str3);
                        }

                        /* renamed from: component1, reason: from getter */
                        public final String getLabel() {
                            return this.label;
                        }

                        /* renamed from: component2, reason: from getter */
                        public final String getYearlyPercentage() {
                            return this.yearlyPercentage;
                        }

                        /* renamed from: component3, reason: from getter */
                        public final String getMonthlyAmount() {
                            return this.monthlyAmount;
                        }

                        public final Free copy(String label, String yearlyPercentage, String monthlyAmount) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(yearlyPercentage, "yearlyPercentage");
                            Intrinsics.checkNotNullParameter(monthlyAmount, "monthlyAmount");
                            return new Free(label, yearlyPercentage, monthlyAmount);
                        }

                        @Override // android.os.Parcelable
                        public final int describeContents() {
                            return 0;
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof Free)) {
                                return false;
                            }
                            Free free = (Free) other;
                            return Intrinsics.areEqual(this.label, free.label) && Intrinsics.areEqual(this.yearlyPercentage, free.yearlyPercentage) && Intrinsics.areEqual(this.monthlyAmount, free.monthlyAmount);
                        }

                        public int hashCode() {
                            return (((this.label.hashCode() * 31) + this.yearlyPercentage.hashCode()) * 31) + this.monthlyAmount.hashCode();
                        }

                        public String toString() {
                            return "Free(label=" + this.label + ", yearlyPercentage=" + this.yearlyPercentage + ", monthlyAmount=" + this.monthlyAmount + ")";
                        }

                        @Override // android.os.Parcelable
                        public final void writeToParcel(Parcel dest, int flags) {
                            Intrinsics.checkNotNullParameter(dest, "dest");
                            dest.writeString(this.label);
                            dest.writeString(this.yearlyPercentage);
                            dest.writeString(this.monthlyAmount);
                        }

                        public Free(String label, String yearlyPercentage, String monthlyAmount) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(yearlyPercentage, "yearlyPercentage");
                            Intrinsics.checkNotNullParameter(monthlyAmount, "monthlyAmount");
                            this.label = label;
                            this.yearlyPercentage = yearlyPercentage;
                            this.monthlyAmount = monthlyAmount;
                        }

                        public /* synthetic */ Free(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                            this(str, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13068getBadgesFreeJxLJQgU(), new MfSParam[0]) : str2, (i & 4) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13068getBadgesFreeJxLJQgU(), new MfSParam[0]) : str3);
                        }

                        public final String getLabel() {
                            return this.label;
                        }

                        public final String getMonthlyAmount() {
                            return this.monthlyAmount;
                        }

                        public final String getYearlyPercentage() {
                            return this.yearlyPercentage;
                        }
                    }
                }
            }

            /* compiled from: CostsAndChargesUiState.kt */
            @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$FeesAlert;", "Landroid/os/Parcelable;", "title", "", "subtitle", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;Lcom/moneyfarm/domain/entities/product/ProductEntity;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final /* data */ class FeesAlert implements Parcelable {
                public static final int $stable = 0;
                public static final Parcelable.Creator<FeesAlert> CREATOR = new Creator();
                private final PlatformEntity platform;
                private final ProductEntity product;
                private final String subtitle;
                private final String title;

                /* compiled from: CostsAndChargesUiState.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes11.dex */
                public static final class Creator implements Parcelable.Creator<FeesAlert> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final FeesAlert createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new FeesAlert(parcel.readString(), parcel.readString(), PlatformEntity.valueOf(parcel.readString()), ProductEntity.valueOf(parcel.readString()));
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final FeesAlert[] newArray(int i) {
                        return new FeesAlert[i];
                    }
                }

                public static /* synthetic */ FeesAlert copy$default(FeesAlert feesAlert, String str, String str2, PlatformEntity platformEntity, ProductEntity productEntity, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = feesAlert.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = feesAlert.subtitle;
                    }
                    if ((i & 4) != 0) {
                        platformEntity = feesAlert.platform;
                    }
                    if ((i & 8) != 0) {
                        productEntity = feesAlert.product;
                    }
                    return feesAlert.copy(str, str2, platformEntity, productEntity);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                /* renamed from: component3, reason: from getter */
                public final PlatformEntity getPlatform() {
                    return this.platform;
                }

                /* renamed from: component4, reason: from getter */
                public final ProductEntity getProduct() {
                    return this.product;
                }

                public final FeesAlert copy(String title, String subtitle, PlatformEntity platform, ProductEntity product) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(product, "product");
                    return new FeesAlert(title, subtitle, platform, product);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof FeesAlert)) {
                        return false;
                    }
                    FeesAlert feesAlert = (FeesAlert) other;
                    return Intrinsics.areEqual(this.title, feesAlert.title) && Intrinsics.areEqual(this.subtitle, feesAlert.subtitle) && this.platform == feesAlert.platform && this.product == feesAlert.product;
                }

                public int hashCode() {
                    return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.product.hashCode();
                }

                public String toString() {
                    return "FeesAlert(title=" + this.title + ", subtitle=" + this.subtitle + ", platform=" + this.platform + ", product=" + this.product + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.title);
                    dest.writeString(this.subtitle);
                    dest.writeString(this.platform.name());
                    dest.writeString(this.product.name());
                }

                public FeesAlert(String title, String subtitle, PlatformEntity platform, ProductEntity product) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(product, "product");
                    this.title = title;
                    this.subtitle = subtitle;
                    this.platform = platform;
                    this.product = product;
                }

                public final PlatformEntity getPlatform() {
                    return this.platform;
                }

                public final ProductEntity getProduct() {
                    return this.product;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getTitle() {
                    return this.title;
                }
            }
        }
    }
}
