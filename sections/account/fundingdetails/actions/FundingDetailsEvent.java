package com.moneyfarm.sections.account.fundingdetails.actions;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.router.AppRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsEvent.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "", "<init>", "()V", "NavigateTo", "OpenPDF", "ErrorException", "Failure", "Loading", "StopLoading", "CheckPermission", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$CheckPermission;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$ErrorException;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$Failure;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$Loading;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$NavigateTo;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$OpenPDF;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$StopLoading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class FundingDetailsEvent {
    public static final int $stable = 0;

    public /* synthetic */ FundingDetailsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$NavigateTo;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "appRoute", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Lcom/moneyfarm/router/AppRoute;)V", "getAppRoute", "()Lcom/moneyfarm/router/AppRoute;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateTo extends FundingDetailsEvent {
        public static final int $stable = 8;
        private final AppRoute appRoute;

        public static /* synthetic */ NavigateTo copy$default(NavigateTo navigateTo, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                appRoute = navigateTo.appRoute;
            }
            return navigateTo.copy(appRoute);
        }

        /* renamed from: component1, reason: from getter */
        public final AppRoute getAppRoute() {
            return this.appRoute;
        }

        public final NavigateTo copy(AppRoute appRoute) {
            Intrinsics.checkNotNullParameter(appRoute, "appRoute");
            return new NavigateTo(appRoute);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateTo) && Intrinsics.areEqual(this.appRoute, ((NavigateTo) other).appRoute);
        }

        public int hashCode() {
            return this.appRoute.hashCode();
        }

        public String toString() {
            return "NavigateTo(appRoute=" + this.appRoute + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateTo(AppRoute appRoute) {
            super(null);
            Intrinsics.checkNotNullParameter(appRoute, "appRoute");
            this.appRoute = appRoute;
        }

        public final AppRoute getAppRoute() {
            return this.appRoute;
        }
    }

    private FundingDetailsEvent() {
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$OpenPDF;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenPDF extends FundingDetailsEvent {
        public static final int $stable = 8;
        private final Uri uri;

        public static /* synthetic */ OpenPDF copy$default(OpenPDF openPDF, Uri uri, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = openPDF.uri;
            }
            return openPDF.copy(uri);
        }

        /* renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public final OpenPDF copy(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new OpenPDF(uri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenPDF) && Intrinsics.areEqual(this.uri, ((OpenPDF) other).uri);
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        public String toString() {
            return "OpenPDF(uri=" + this.uri + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenPDF(Uri uri) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        public final Uri getUri() {
            return this.uri;
        }
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$ErrorException;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ErrorException extends FundingDetailsEvent {
        public static final int $stable = 0;
        public static final ErrorException INSTANCE = new ErrorException();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorException)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -99162402;
        }

        public String toString() {
            return "ErrorException";
        }

        private ErrorException() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$Failure;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Failure extends FundingDetailsEvent {
        public static final int $stable = 8;
        private final MfErrorEntity error;

        public static /* synthetic */ Failure copy$default(Failure failure, MfErrorEntity mfErrorEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                mfErrorEntity = failure.error;
            }
            return failure.copy(mfErrorEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final Failure copy(MfErrorEntity error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(MfErrorEntity error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final MfErrorEntity getError() {
            return this.error;
        }
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$Loading;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading extends FundingDetailsEvent {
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
            return 906563941;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$StopLoading;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class StopLoading extends FundingDetailsEvent {
        public static final int $stable = 0;
        public static final StopLoading INSTANCE = new StopLoading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopLoading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -736182653;
        }

        public String toString() {
            return "StopLoading";
        }

        private StopLoading() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent$CheckPermission;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CheckPermission extends FundingDetailsEvent {
        public static final int $stable = 0;
        public static final CheckPermission INSTANCE = new CheckPermission();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckPermission)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1722078240;
        }

        public String toString() {
            return "CheckPermission";
        }

        private CheckPermission() {
            super(null);
        }
    }
}
