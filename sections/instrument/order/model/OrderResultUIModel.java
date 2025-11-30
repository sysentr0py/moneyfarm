package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderResultUIModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderResultUIModel;", "", "title", "", "description", "status", "Lcom/moneyfarm/sections/instrument/order/model/OrderResultStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/order/model/OrderResultStatus;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getStatus", "()Lcom/moneyfarm/sections/instrument/order/model/OrderResultStatus;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class OrderResultUIModel {
    public static final int $stable = 0;
    private final String description;
    private final OrderResultStatus status;
    private final String title;

    public static /* synthetic */ OrderResultUIModel copy$default(OrderResultUIModel orderResultUIModel, String str, String str2, OrderResultStatus orderResultStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderResultUIModel.title;
        }
        if ((i & 2) != 0) {
            str2 = orderResultUIModel.description;
        }
        if ((i & 4) != 0) {
            orderResultStatus = orderResultUIModel.status;
        }
        return orderResultUIModel.copy(str, str2, orderResultStatus);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final OrderResultStatus getStatus() {
        return this.status;
    }

    public final OrderResultUIModel copy(String title, String description, OrderResultStatus status) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(status, "status");
        return new OrderResultUIModel(title, description, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderResultUIModel)) {
            return false;
        }
        OrderResultUIModel orderResultUIModel = (OrderResultUIModel) other;
        return Intrinsics.areEqual(this.title, orderResultUIModel.title) && Intrinsics.areEqual(this.description, orderResultUIModel.description) && this.status == orderResultUIModel.status;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "OrderResultUIModel(title=" + this.title + ", description=" + this.description + ", status=" + this.status + ")";
    }

    public OrderResultUIModel(String title, String description, OrderResultStatus status) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(status, "status");
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public final String getDescription() {
        return this.description;
    }

    public final OrderResultStatus getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }
}
