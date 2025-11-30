package com.moneyfarm.domain.entities;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaginateEntity.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0003J=\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/PaginateEntity;", ExifInterface.GPS_DIRECTION_TRUE, "", MessageType.PAGE, "", "pageSize", "totalItems", "items", "", "<init>", "(IIILjava/util/List;)V", "getPage", "()I", "getPageSize", "getTotalItems", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PaginateEntity<T> {
    private final List<T> items;
    private final int page;
    private final int pageSize;
    private final int totalItems;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaginateEntity copy$default(PaginateEntity paginateEntity, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = paginateEntity.page;
        }
        if ((i4 & 2) != 0) {
            i2 = paginateEntity.pageSize;
        }
        if ((i4 & 4) != 0) {
            i3 = paginateEntity.totalItems;
        }
        if ((i4 & 8) != 0) {
            list = paginateEntity.items;
        }
        return paginateEntity.copy(i, i2, i3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalItems() {
        return this.totalItems;
    }

    public final List<T> component4() {
        return this.items;
    }

    public final PaginateEntity<T> copy(int page, int pageSize, int totalItems, List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new PaginateEntity<>(page, pageSize, totalItems, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginateEntity)) {
            return false;
        }
        PaginateEntity paginateEntity = (PaginateEntity) other;
        return this.page == paginateEntity.page && this.pageSize == paginateEntity.pageSize && this.totalItems == paginateEntity.totalItems && Intrinsics.areEqual(this.items, paginateEntity.items);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.page) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.totalItems)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "PaginateEntity(page=" + this.page + ", pageSize=" + this.pageSize + ", totalItems=" + this.totalItems + ", items=" + this.items + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaginateEntity(int i, int i2, int i3, List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.page = i;
        this.pageSize = i2;
        this.totalItems = i3;
        this.items = items;
    }

    public final List<T> getItems() {
        return this.items;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getTotalItems() {
        return this.totalItems;
    }
}
