package com.moneyfarm.domain.entities;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LiveDataResult.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/LiveDataResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Success", "Failure", "ErrorException", "Loading", "Lcom/moneyfarm/domain/entities/LiveDataResult$ErrorException;", "Lcom/moneyfarm/domain/entities/LiveDataResult$Failure;", "Lcom/moneyfarm/domain/entities/LiveDataResult$Loading;", "Lcom/moneyfarm/domain/entities/LiveDataResult$Success;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class LiveDataResult<T> {
    public /* synthetic */ LiveDataResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: LiveDataResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/LiveDataResult$Success;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/moneyfarm/domain/entities/LiveDataResult$Success;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Success<T> extends LiveDataResult<T> {
        private final T data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.data;
            }
            return success.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        public final Success<T> copy(T data) {
            return new Success<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        public int hashCode() {
            T t = this.data;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }

        public Success(T t) {
            super(null);
            this.data = t;
        }

        public final T getData() {
            return this.data;
        }
    }

    private LiveDataResult() {
    }

    /* compiled from: LiveDataResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/LiveDataResult$Failure;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/domain/entities/LiveDataResult;", NotificationCompat.CATEGORY_ERROR, "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getErr", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Failure<T> extends LiveDataResult<T> {
        private final MfErrorEntity err;

        public static /* synthetic */ Failure copy$default(Failure failure, MfErrorEntity mfErrorEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                mfErrorEntity = failure.err;
            }
            return failure.copy(mfErrorEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final MfErrorEntity getErr() {
            return this.err;
        }

        public final Failure<T> copy(MfErrorEntity err) {
            Intrinsics.checkNotNullParameter(err, "err");
            return new Failure<>(err);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.err, ((Failure) other).err);
        }

        public int hashCode() {
            return this.err.hashCode();
        }

        public String toString() {
            return "Failure(err=" + this.err + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(MfErrorEntity err) {
            super(null);
            Intrinsics.checkNotNullParameter(err, "err");
            this.err = err;
        }

        public final MfErrorEntity getErr() {
            return this.err;
        }
    }

    /* compiled from: LiveDataResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/LiveDataResult$ErrorException;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/domain/entities/LiveDataResult;", NotificationCompat.CATEGORY_ERROR, "", "<init>", "(Ljava/lang/Throwable;)V", "getErr", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ErrorException<T> extends LiveDataResult<T> {
        private final Throwable err;

        public static /* synthetic */ ErrorException copy$default(ErrorException errorException, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                th = errorException.err;
            }
            return errorException.copy(th);
        }

        /* renamed from: component1, reason: from getter */
        public final Throwable getErr() {
            return this.err;
        }

        public final ErrorException<T> copy(Throwable err) {
            return new ErrorException<>(err);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorException) && Intrinsics.areEqual(this.err, ((ErrorException) other).err);
        }

        public int hashCode() {
            Throwable th = this.err;
            if (th == null) {
                return 0;
            }
            return th.hashCode();
        }

        public String toString() {
            return "ErrorException(err=" + this.err + ")";
        }

        public ErrorException(Throwable th) {
            super(null);
            this.err = th;
        }

        public final Throwable getErr() {
            return this.err;
        }
    }

    /* compiled from: LiveDataResult.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/LiveDataResult$Loading;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "loading", "", "loadingMessage", "", "<init>", "(ZLjava/lang/String;)V", "getLoading", "()Z", "getLoadingMessage", "()Ljava/lang/String;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Loading<T> extends LiveDataResult<T> {
        private final boolean loading;
        private final String loadingMessage;

        /* JADX WARN: Multi-variable type inference failed */
        public Loading() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public Loading(boolean z, String str) {
            super(null);
            this.loading = z;
            this.loadingMessage = str;
        }

        public /* synthetic */ Loading(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : str);
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final String getLoadingMessage() {
            return this.loadingMessage;
        }
    }
}
