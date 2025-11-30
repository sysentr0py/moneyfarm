package com.moneyfarm.domain.cache;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import io.sentry.protocol.Request;
import kotlin.Metadata;

/* compiled from: CachePolicy.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/cache/CachePolicy;", "", "CacheFirst", HttpHeaders.REFRESH, "Never", "ExpireIn", "ExpireAt", "Lcom/moneyfarm/domain/cache/CachePolicy$CacheFirst;", "Lcom/moneyfarm/domain/cache/CachePolicy$ExpireAt;", "Lcom/moneyfarm/domain/cache/CachePolicy$ExpireIn;", "Lcom/moneyfarm/domain/cache/CachePolicy$Never;", "Lcom/moneyfarm/domain/cache/CachePolicy$Refresh;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface CachePolicy {

    /* compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/cache/CachePolicy$CacheFirst;", "Lcom/moneyfarm/domain/cache/CachePolicy;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CacheFirst implements CachePolicy {
        public static final CacheFirst INSTANCE = new CacheFirst();

        private CacheFirst() {
        }
    }

    /* compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/cache/CachePolicy$Refresh;", "Lcom/moneyfarm/domain/cache/CachePolicy;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Refresh implements CachePolicy {
        public static final Refresh INSTANCE = new Refresh();

        private Refresh() {
        }
    }

    /* compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/cache/CachePolicy$Never;", "Lcom/moneyfarm/domain/cache/CachePolicy;", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Never implements CachePolicy {
        public static final Never INSTANCE = new Never();

        private Never() {
        }
    }

    /* compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/cache/CachePolicy$ExpireIn;", "Lcom/moneyfarm/domain/cache/CachePolicy;", "expireInMilliseconds", "", "<init>", "(J)V", "getExpireInMilliseconds", "()J", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ExpireIn implements CachePolicy {
        private final long expireInMilliseconds;

        public static /* synthetic */ ExpireIn copy$default(ExpireIn expireIn, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = expireIn.expireInMilliseconds;
            }
            return expireIn.copy(j);
        }

        /* renamed from: component1, reason: from getter */
        public final long getExpireInMilliseconds() {
            return this.expireInMilliseconds;
        }

        public final ExpireIn copy(long expireInMilliseconds) {
            return new ExpireIn(expireInMilliseconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExpireIn) && this.expireInMilliseconds == ((ExpireIn) other).expireInMilliseconds;
        }

        public int hashCode() {
            return Long.hashCode(this.expireInMilliseconds);
        }

        public String toString() {
            return "ExpireIn(expireInMilliseconds=" + this.expireInMilliseconds + ")";
        }

        public ExpireIn(long j) {
            this.expireInMilliseconds = j;
        }

        public final long getExpireInMilliseconds() {
            return this.expireInMilliseconds;
        }
    }

    /* compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/cache/CachePolicy$ExpireAt;", "Lcom/moneyfarm/domain/cache/CachePolicy;", "expireDate", "", "<init>", "(J)V", "getExpireDate", "()J", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ExpireAt implements CachePolicy {
        private final long expireDate;

        public static /* synthetic */ ExpireAt copy$default(ExpireAt expireAt, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = expireAt.expireDate;
            }
            return expireAt.copy(j);
        }

        /* renamed from: component1, reason: from getter */
        public final long getExpireDate() {
            return this.expireDate;
        }

        public final ExpireAt copy(long expireDate) {
            return new ExpireAt(expireDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExpireAt) && this.expireDate == ((ExpireAt) other).expireDate;
        }

        public int hashCode() {
            return Long.hashCode(this.expireDate);
        }

        public String toString() {
            return "ExpireAt(expireDate=" + this.expireDate + ")";
        }

        public ExpireAt(long j) {
            this.expireDate = j;
        }

        public final long getExpireDate() {
            return this.expireDate;
        }
    }
}
