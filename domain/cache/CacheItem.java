package com.moneyfarm.domain.cache;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.cache.CachePolicy;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0005HÂ\u0003J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/cache/CacheItem;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "value", "createdAt", "", "<init>", "(Ljava/lang/Object;J)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isValid", "", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "component1", "component2", "copy", "(Ljava/lang/Object;J)Lcom/moneyfarm/domain/cache/CacheItem;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CacheItem<V> {
    private final long createdAt;
    private final V value;

    /* renamed from: component2, reason: from getter */
    private final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CacheItem copy$default(CacheItem cacheItem, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = cacheItem.value;
        }
        if ((i & 2) != 0) {
            j = cacheItem.createdAt;
        }
        return cacheItem.copy(obj, j);
    }

    public final V component1() {
        return this.value;
    }

    public final CacheItem<V> copy(V value, long createdAt) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new CacheItem<>(value, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheItem)) {
            return false;
        }
        CacheItem cacheItem = (CacheItem) other;
        return Intrinsics.areEqual(this.value, cacheItem.value) && this.createdAt == cacheItem.createdAt;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "CacheItem(value=" + this.value + ", createdAt=" + this.createdAt + ")";
    }

    public CacheItem(V value, long j) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.createdAt = j;
    }

    public /* synthetic */ CacheItem(Object obj, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? System.currentTimeMillis() : j);
    }

    public final V getValue() {
        return this.value;
    }

    public final boolean isValid(CachePolicy cachePolicy) {
        Intrinsics.checkNotNullParameter(cachePolicy, "cachePolicy");
        return cachePolicy instanceof CachePolicy.ExpireIn ? this.createdAt + ((CachePolicy.ExpireIn) cachePolicy).getExpireInMilliseconds() > System.currentTimeMillis() : cachePolicy instanceof CachePolicy.ExpireAt ? this.createdAt < ((CachePolicy.ExpireAt) cachePolicy).getExpireDate() : !(cachePolicy instanceof CachePolicy.Never);
    }
}
