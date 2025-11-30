package com.moneyfarm.domain.entities.error;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: MfErrorEntity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001a\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u000b#$%&'()*+,-¨\u0006."}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getThrowable", "ApiErrorEntity", "AlreadyRegistered", "AuthenticationFailed", "BadRequest", "EmailValidationFailed", "InternalServerError", "MfaAuthorizationRequired", "MfaAuthorizationPending", "NotFound", "PasswordResetRequired", "PasswordResetRequiredNoRecentLogin", "PasswordResetRequiredDataBreach", "SuspiciousSignup", "TooManyAttempts", "ServerMaintenance", "UnknownServerError", "ApplicationError", "Canceled", "Offline", "ParsingError", "RequestTimeout", "Undefined", "EmptyError", "IncompatiblePortfolio", "MalformedContractException", "SerializationError", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApplicationError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$Canceled;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$EmptyError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$IncompatiblePortfolio;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$MalformedContractException;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$Offline;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ParsingError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$RequestTimeout;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$SerializationError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$Undefined;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class MfErrorEntity {
    private final Throwable cause;

    public /* synthetic */ MfErrorEntity(Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(th);
    }

    private MfErrorEntity(Throwable th) {
        this.cause = th;
    }

    public final Throwable getCause() {
        return this.cause;
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B9\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u000f\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "statusCode", "", "errorKey", "", "reportingError", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "errorDescriptions", "", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/domain/entities/error/ErrorReporting;Ljava/util/List;)V", "getStatusCode", "()I", "getErrorKey", "()Ljava/lang/String;", "getReportingError", "()Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "getErrorDescriptions", "()Ljava/util/List;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$AlreadyRegistered;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$AuthenticationFailed;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$BadRequest;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$EmailValidationFailed;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$InternalServerError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$MfaAuthorizationPending;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$MfaAuthorizationRequired;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$NotFound;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$PasswordResetRequired;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$PasswordResetRequiredDataBreach;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$PasswordResetRequiredNoRecentLogin;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ServerMaintenance;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$SuspiciousSignup;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$TooManyAttempts;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$UnknownServerError;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class ApiErrorEntity extends MfErrorEntity {
        private final List<String> errorDescriptions;
        private final String errorKey;
        private final ErrorReporting reportingError;
        private final int statusCode;

        public /* synthetic */ ApiErrorEntity(int i, String str, ErrorReporting errorReporting, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, errorReporting, list);
        }

        public /* synthetic */ ApiErrorEntity(int i, String str, ErrorReporting errorReporting, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : errorReporting, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, null);
        }

        public final List<String> getErrorDescriptions() {
            return this.errorDescriptions;
        }

        public final String getErrorKey() {
            return this.errorKey;
        }

        public final ErrorReporting getReportingError() {
            return this.reportingError;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        private ApiErrorEntity(int i, String str, ErrorReporting errorReporting, List<String> list) {
            super(new Throwable(errorReporting != null ? errorReporting.toString() : null), null);
            this.statusCode = i;
            this.errorKey = str;
            this.reportingError = errorReporting;
            this.errorDescriptions = list;
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$AlreadyRegistered;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class AlreadyRegistered extends ApiErrorEntity {
        public AlreadyRegistered(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$AuthenticationFailed;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "errorKey", "", "reportingError", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/domain/entities/error/ErrorReporting;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class AuthenticationFailed extends ApiErrorEntity {
        public AuthenticationFailed(int i, String str, ErrorReporting errorReporting) {
            super(i, str, errorReporting, null, 8, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$BadRequest;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "errorMessage", "", "statusCode", "", "errorKey", "reportingError", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/domain/entities/error/ErrorReporting;)V", "getErrorMessage", "()Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BadRequest extends ApiErrorEntity {
        private final String errorMessage;

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BadRequest(String str, int i, String str2, ErrorReporting reportingError) {
            super(i, str2, reportingError, null, 8, null);
            Intrinsics.checkNotNullParameter(reportingError, "reportingError");
            this.errorMessage = str;
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$EmailValidationFailed;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EmailValidationFailed extends ApiErrorEntity {
        public EmailValidationFailed(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$InternalServerError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "errorMessage", "", "statusCode", "", "errorKey", "reportingError", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/domain/entities/error/ErrorReporting;)V", "getErrorMessage", "()Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InternalServerError extends ApiErrorEntity {
        private final String errorMessage;

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InternalServerError(String str, int i, String str2, ErrorReporting reportingError) {
            super(i, str2, reportingError, null, 8, null);
            Intrinsics.checkNotNullParameter(reportingError, "reportingError");
            this.errorMessage = str;
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$MfaAuthorizationRequired;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/domain/entities/error/MfaAuthenticator;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "mfaToken", "", "authenticators", "", "statusCode", "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getMfaToken", "()Ljava/lang/String;", "getAuthenticators", "()Ljava/util/List;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MfaAuthorizationRequired<T extends MfaAuthenticator> extends ApiErrorEntity {
        private final List<T> authenticators;
        private final String mfaToken;

        public /* synthetic */ MfaAuthorizationRequired(String str, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, i);
        }

        public final List<T> getAuthenticators() {
            return this.authenticators;
        }

        public final String getMfaToken() {
            return this.mfaToken;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MfaAuthorizationRequired(String mfaToken, List<? extends T> authenticators, int i) {
            super(i, null, null, null, 14, null);
            Intrinsics.checkNotNullParameter(mfaToken, "mfaToken");
            Intrinsics.checkNotNullParameter(authenticators, "authenticators");
            this.mfaToken = mfaToken;
            this.authenticators = authenticators;
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$MfaAuthorizationPending;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "errorKey", "", "<init>", "(ILjava/lang/String;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MfaAuthorizationPending extends ApiErrorEntity {
        public MfaAuthorizationPending(int i, String str) {
            super(i, str, null, null, 12, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$NotFound;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "errorKey", "", "reportingError", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/domain/entities/error/ErrorReporting;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class NotFound extends ApiErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotFound(int i, String str, ErrorReporting reportingError) {
            super(i, str, reportingError, null, 8, null);
            Intrinsics.checkNotNullParameter(reportingError, "reportingError");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$PasswordResetRequired;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PasswordResetRequired extends ApiErrorEntity {
        public PasswordResetRequired(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$PasswordResetRequiredNoRecentLogin;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PasswordResetRequiredNoRecentLogin extends ApiErrorEntity {
        public PasswordResetRequiredNoRecentLogin(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$PasswordResetRequiredDataBreach;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PasswordResetRequiredDataBreach extends ApiErrorEntity {
        public PasswordResetRequiredDataBreach(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$SuspiciousSignup;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SuspiciousSignup extends ApiErrorEntity {
        public SuspiciousSignup(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$TooManyAttempts;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TooManyAttempts extends ApiErrorEntity {
        public TooManyAttempts(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ServerMaintenance;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "<init>", "(I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ServerMaintenance extends ApiErrorEntity {
        public ServerMaintenance(int i) {
            super(i, null, null, null, 14, null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$UnknownServerError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApiErrorEntity;", "statusCode", "", "errorKey", "", "reportingError", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "errorDescriptions", "", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/domain/entities/error/ErrorReporting;Ljava/util/List;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class UnknownServerError extends ApiErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownServerError(int i, String str, ErrorReporting reportingError, List<String> errorDescriptions) {
            super(i, str, reportingError, errorDescriptions, null);
            Intrinsics.checkNotNullParameter(reportingError, "reportingError");
            Intrinsics.checkNotNullParameter(errorDescriptions, "errorDescriptions");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ApplicationError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "additionalMessage", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "getAdditionalMessage", "()Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ApplicationError extends MfErrorEntity {
        private final String additionalMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplicationError(Throwable cause, String str) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.additionalMessage = str;
        }

        public /* synthetic */ ApplicationError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }

        public final String getAdditionalMessage() {
            return this.additionalMessage;
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$Canceled;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Canceled extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Canceled(Throwable cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$Offline;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Offline extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Offline(Throwable cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$ParsingError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ParsingError extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParsingError(Throwable cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$RequestTimeout;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RequestTimeout extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestTimeout(Throwable cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$Undefined;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Undefined extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Undefined(Throwable cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$EmptyError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EmptyError extends MfErrorEntity {
        public static final EmptyError INSTANCE = new EmptyError();

        private EmptyError() {
            super(new IllegalStateException("Error not provided"), null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$IncompatiblePortfolio;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class IncompatiblePortfolio extends MfErrorEntity {
        public static final IncompatiblePortfolio INSTANCE = new IncompatiblePortfolio();

        private IncompatiblePortfolio() {
            super(new UnsupportedOperationException("This portfolio is not suitable for this functionality"), null);
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$MalformedContractException;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MalformedContractException extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MalformedContractException(Exception cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* compiled from: MfErrorEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/error/MfErrorEntity$SerializationError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SerializationError extends MfErrorEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializationError(Throwable cause) {
            super(cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    public final Throwable getThrowable() {
        return new Throwable(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), this.cause);
    }
}
